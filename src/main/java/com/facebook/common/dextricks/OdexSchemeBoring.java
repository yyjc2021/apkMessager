package com.facebook.common.dextricks;

import android.os.Build;
import com.facebook.common.dextricks.DexManifest;
import com.facebook.common.dextricks.DexStore;
import com.facebook.common.dextricks.OdexScheme;
import dalvik.annotation.optimization.NeverInline;
import dalvik.system.DexFile;
import java.io.File;
import java.io.IOException;
import java.lang.reflect.InvocationTargetException;
import java.util.Iterator;
import java.util.Map;
import p000X.AbstractC10760Rg;
import p000X.AnonymousClass001;

/* loaded from: classes.dex */
public final class OdexSchemeBoring extends OdexScheme {

    public final class BoringCompiler extends OdexScheme.Compiler {
        public final DexStore mDexStore;
        public final int mFlags;
        public boolean mLowDiskSpace;
        public final Map mRenameTempToFinalOdexMap = AnonymousClass001.A0w();
        public final DexStore.TmpDir mTmpDir;

        private void onLowDiskSpaceLikelyDetected() {
            this.mLowDiskSpace = true;
            for (File file : this.mRenameTempToFinalOdexMap.keySet()) {
                file.delete();
                file.getAbsolutePath();
            }
            this.mRenameTempToFinalOdexMap.clear();
        }

        @Override // com.facebook.common.dextricks.OdexScheme.Compiler, java.io.Closeable, java.lang.AutoCloseable
        public void close() throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
            this.mTmpDir.close();
        }

        @Override // com.facebook.common.dextricks.OdexScheme.Compiler
        public void compile(InputDex inputDex) throws IllegalAccessException, IOException, IllegalArgumentException, InvocationTargetException {
            String strMakeDexName = OdexSchemeBoring.makeDexName(inputDex.dex);
            String strMakeOdexName = OdexSchemeBoring.makeOdexName(strMakeDexName);
            File fileA0F = AnonymousClass001.A0F(this.mDexStore.root, strMakeDexName);
            File fileA0F2 = AnonymousClass001.A0F(this.mDexStore.root, strMakeOdexName);
            if ((this.mFlags & 1) != 0 && fileA0F.exists() && fileA0F2.exists()) {
                return;
            }
            File fileA0F3 = AnonymousClass001.A0F(this.mTmpDir.directory, strMakeDexName);
            File fileA0F4 = !this.mLowDiskSpace ? AnonymousClass001.A0F(this.mTmpDir.directory, strMakeOdexName) : null;
            inputDex.extract(fileA0F3);
            if (Build.VERSION.SDK_INT > 33) {
                fileA0F3.setWritable(false);
            }
            DexFile.loadDex(fileA0F3.getAbsolutePath(), fileA0F4 != null ? fileA0F4.getAbsolutePath() : null, 0);
            C0096Fs.renameOrThrow(fileA0F3, fileA0F);
            if (fileA0F4 != null) {
                if (fileA0F4.exists()) {
                    this.mRenameTempToFinalOdexMap.put(fileA0F4, fileA0F2);
                } else {
                    Mlog.m61w("Odex file does not exist (likely because dex2oat failed due to low disk space).\n Failing back to using dex file: %s\n Odex file: %s", fileA0F, fileA0F4.getAbsolutePath());
                    onLowDiskSpaceLikelyDetected();
                }
            }
        }

        @Override // com.facebook.common.dextricks.OdexScheme.Compiler
        public void performFinishActions() throws IOException {
            Iterator itA12 = AnonymousClass001.A12(this.mRenameTempToFinalOdexMap);
            while (itA12.hasNext()) {
                Map.Entry entryA13 = AnonymousClass001.A13(itA12);
                ((File) entryA13.getKey()).getAbsolutePath();
                ((File) entryA13.getValue()).getAbsolutePath();
                C0096Fs.renameOrThrow((File) entryA13.getKey(), (File) entryA13.getValue());
            }
        }

        public BoringCompiler(DexStore dexStore, int i) {
            this.mDexStore = dexStore;
            this.mFlags = i;
            this.mTmpDir = dexStore.makeTemporaryDirectory("boring-compiler");
            this.mLowDiskSpace = AnonymousClass001.A1N(i & 32);
        }
    }

    public static ExpectedFileInfo[] makeExpectedFileList(DexManifest.Dex[] dexArr) {
        int length = dexArr.length;
        ExpectedFileInfo[] expectedFileInfoArr = new ExpectedFileInfo[length * 2];
        for (int i = 0; i < length; i++) {
            DexManifest.Dex dex = dexArr[i];
            String strMakeDexName = makeDexName(dex);
            int i2 = i * 2;
            expectedFileInfoArr[i2] = new ExpectedFileInfo(dex, strMakeDexName);
            int i3 = i2 + 1;
            ExpectedFileInfo expectedFileInfo = new ExpectedFileInfo(makeOdexName(strMakeDexName));
            expectedFileInfo.mIsOptional = true;
            expectedFileInfoArr[i3] = expectedFileInfo;
        }
        return expectedFileInfoArr;
    }

    @Override // com.facebook.common.dextricks.OdexScheme
    public void configureClassLoader(File file, ClassLoaderConfiguration classLoaderConfiguration) throws InterruptedException, IOException {
        int i = 0;
        while (true) {
            String[] strArr = this.expectedFiles;
            if (i >= strArr.length) {
                return;
            }
            File fileA0F = AnonymousClass001.A0F(file, strArr[i + 1]);
            File file2 = null;
            if (fileA0F.exists()) {
                file2 = fileA0F;
            }
            classLoaderConfiguration.addDex(AnonymousClass001.A0F(file, this.expectedFiles[i]), file2);
            i += 2;
        }
    }

    @NeverInline
    public OdexSchemeBoring(DexManifest.Dex[] dexArr) {
        super(8, makeExpectedFileList(dexArr));
    }

    public static String makeDexName(DexManifest.Dex dex) {
        String str = dex.assetName;
        boolean zEndsWith = str.endsWith(".dex.xz");
        String str2 = DexManifest.DEX_EXT;
        if (!zEndsWith && !str.endsWith(DexManifest.DEX_EXT)) {
            str2 = ".dex.jar";
        }
        return AbstractC10760Rg.A0k("prog-", dex.hash, str2);
    }

    @Override // com.facebook.common.dextricks.OdexScheme
    public String getSchemeName() {
        return "OdexSchemeBoring";
    }

    @Override // com.facebook.common.dextricks.OdexScheme
    public OdexScheme.Compiler makeCompiler(DexStore dexStore, int i) {
        return new BoringCompiler(dexStore, i);
    }

    public static String makeOdexName(String str) {
        return AbstractC10760Rg.A0Z(C0096Fs.stripLastExtension(str), DexManifest.ODEX_EXT);
    }
}
