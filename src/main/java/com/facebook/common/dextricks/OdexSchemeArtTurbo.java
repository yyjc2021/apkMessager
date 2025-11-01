package com.facebook.common.dextricks;

import android.os.Build;
import com.facebook.common.dextricks.DexManifest;
import com.facebook.common.dextricks.DexStore;
import com.facebook.common.dextricks.OdexScheme;
import dalvik.annotation.optimization.NeverInline;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.io.RandomAccessFile;
import java.lang.reflect.InvocationTargetException;
import java.util.ArrayList;
import java.util.List;
import p000X.AbstractC10760Rg;
import p000X.AbstractC17090jc;
import p000X.AnonymousClass001;
import p000X.C10340Pf;

/* loaded from: classes.dex */
public class OdexSchemeArtTurbo extends OdexScheme {
    public static final String OREO_ODEX_DIR = "oat";
    public static boolean sAttemptedArtHackInstallation;

    public final class TurboArtCompiler extends OdexScheme.Compiler {
        public final DexStore mDexStore;
        public final int mFlags;
        public final DexStore.TmpDir mTmpDir;

        @Override // com.facebook.common.dextricks.OdexScheme.Compiler, java.io.Closeable, java.lang.AutoCloseable
        public void close() throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
            this.mTmpDir.close();
        }

        @Override // com.facebook.common.dextricks.OdexScheme.Compiler
        public void compile(InputDex inputDex) throws IllegalAccessException, IOException, IllegalArgumentException, InvocationTargetException {
            String strMakeDexName = inputDex.dex.makeDexName();
            File fileA0F = AnonymousClass001.A0F(this.mDexStore.root, strMakeDexName);
            if ((this.mFlags & 1) == 0 || !fileA0F.exists()) {
                File fileA0F2 = AnonymousClass001.A0F(this.mTmpDir.directory, strMakeDexName);
                InputStream dexContents = inputDex.getDexContents();
                try {
                    inputDex.getSizeHint(dexContents);
                    RandomAccessFile randomAccessFile = new RandomAccessFile(fileA0F2, "rw");
                    try {
                        byte[] bArr = new byte[Constants.LOAD_RESULT_PGO];
                        boolean z = AbstractC17090jc.A00;
                        int i = 0;
                        do {
                            int iMin = Math.min(Constants.LOAD_RESULT_PGO, Integer.MAX_VALUE - i);
                            int i2 = 0;
                            while (true) {
                                if (i2 >= iMin) {
                                    break;
                                }
                                int i3 = dexContents.read(bArr, i2, iMin - i2);
                                if (i3 < 0) {
                                    if (i3 != -1 || i2 != 0) {
                                        break;
                                    } else {
                                        break;
                                    }
                                }
                                i2 += i3;
                            }
                            if (i2 == -1) {
                                break;
                            }
                            randomAccessFile.write(bArr, 0, i2);
                            i += i2;
                        } while (i < Integer.MAX_VALUE);
                        randomAccessFile.close();
                        if (dexContents != null) {
                            dexContents.close();
                        }
                        C0096Fs.renameOrThrow(fileA0F2, AnonymousClass001.A0F(this.mDexStore.root, strMakeDexName));
                    } finally {
                    }
                } catch (Throwable th) {
                    if (dexContents != null) {
                        try {
                            dexContents.close();
                            throw th;
                        } catch (Throwable th2) {
                            Throwable.class.getDeclaredMethod("addSuppressed", Throwable.class).invoke(th, th2);
                            throw th;
                        }
                    }
                    throw th;
                }
            }
        }

        public TurboArtCompiler(DexStore dexStore, int i) {
            this.mDexStore = dexStore;
            this.mFlags = i;
            this.mTmpDir = dexStore.makeTemporaryDirectory("turbo-art-compiler");
        }
    }

    public static List makeExpectedFileInfoList(DexManifest.Dex[] dexArr, String str) {
        int length = dexArr.length;
        if (str != null) {
            length++;
        }
        ArrayList arrayList = new ArrayList(length);
        for (DexManifest.Dex dex : dexArr) {
            arrayList.add(new ExpectedFileInfo(dex));
        }
        if (str != null) {
            arrayList.add(new ExpectedFileInfo(str));
        }
        return arrayList;
    }

    public static String getArch() {
        String str = Build.SUPPORTED_32_BIT_ABIS[0];
        if (str.equals("x86")) {
            return "x86";
        }
        if (str.equals("armeabi-v7a")) {
            return "arm";
        }
        throw AbstractC10760Rg.A06("Unknown ABI ", str);
    }

    public static String getOreoOdexOutputDirectory(File file, boolean z) throws IOException {
        File fileA01 = AbstractC10760Rg.A01("oat/", getArch(), file);
        if (z) {
            C0096Fs.mkdirOrThrow(fileA01);
        }
        return AbstractC10760Rg.A0Z(fileA01.getPath(), "/");
    }

    public static String[] makeExpectedFileListFrom(List list) {
        if (list == null) {
            return null;
        }
        int size = list.size();
        String[] strArr = new String[size];
        for (int i = 0; i < size; i++) {
            strArr[i] = ((ExpectedFileInfo) list.get(i)).toExpectedFileString();
        }
        return strArr;
    }

    @Override // com.facebook.common.dextricks.OdexScheme
    public void configureClassLoader(File file, ClassLoaderConfiguration classLoaderConfiguration) {
        int i = Build.VERSION.SDK_INT;
        int i2 = i < 29 ? 6 : 0;
        if (!sAttemptedArtHackInstallation) {
            sAttemptedArtHackInstallation = true;
            try {
                int iInstallArtHacks = DalvikInternals.installArtHacks(i2, i);
                if ((i2 & 2) != 0 && (iInstallArtHacks & 2) == 0) {
                    C10340Pf.A02("OdexSchemeArtTurbo", AbstractC10760Rg.A0Z("Could not install 0x", Integer.toHexString(2)), null, 100);
                }
            } catch (Exception e) {
                Mlog.m62w(e, "failed to install verifier-disabling ART hacks; continuing slowly", new Object[0]);
            }
        }
        int enabledThreadArtHacks = DalvikInternals.getEnabledThreadArtHacks();
        DalvikInternals.setEnabledThreadArtHacks(i2 | enabledThreadArtHacks);
        int i3 = 0;
        while (true) {
            try {
                String[] strArr = this.expectedFiles;
                if (i3 >= strArr.length) {
                    return;
                }
                if (!strArr[i3].equals(OREO_ODEX_DIR)) {
                    classLoaderConfiguration.addDex(AnonymousClass001.A0F(file, strArr[i3]), true);
                }
                i3++;
            } finally {
                DalvikInternals.setEnabledThreadArtHacks(enabledThreadArtHacks);
            }
        }
    }

    @Override // com.facebook.common.dextricks.OdexScheme
    public String getSchemeName() {
        return "OdexSchemeArtTurbo";
    }

    @Override // com.facebook.common.dextricks.OdexScheme
    public final OdexScheme.Compiler makeCompiler(DexStore dexStore, int i) {
        return new TurboArtCompiler(dexStore, i);
    }

    public static String[] makeExpectedFileList(DexManifest.Dex[] dexArr, String str) {
        return makeExpectedFileListFrom(makeExpectedFileInfoList(dexArr, str));
    }

    public OdexSchemeArtTurbo(int i, String[] strArr) {
        super(i, strArr);
    }

    @NeverInline
    public OdexSchemeArtTurbo(DexManifest.Dex[] dexArr) {
        super(8, makeExpectedFileListFrom(makeExpectedFileInfoList(dexArr, null)));
    }
}
