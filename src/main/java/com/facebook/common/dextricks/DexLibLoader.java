package com.facebook.common.dextricks;

import android.content.Context;
import android.content.pm.PackageManager;
import android.content.res.Resources;
import android.os.Build;
import com.facebook.common.dextricks.DexStore;
import com.facebook.endtoend.EndToEnd;
import com.facebook.quicklog.LightweightQuickPerformanceLogger;
import dalvik.annotation.optimization.NeverInline;
import dalvik.system.DexFile;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStream;
import java.lang.reflect.InvocationTargetException;
import java.util.ArrayList;
import java.util.zip.ZipEntry;
import java.util.zip.ZipFile;
import p000X.AbstractC10760Rg;
import p000X.AnonymousClass001;
import p000X.C0Fc;
import p000X.C0IK;

/* loaded from: classes.dex */
public final class DexLibLoader {
    public static final int LOAD_ALL_ASYNC_OPTIMIZATION = 4;
    public static final int LOAD_ALL_BETA_BUILD = 1;
    public static final int LOAD_ALL_INSTRUMENTATION_TEST = 16;
    public static final int LOAD_ALL_OPEN_ONLY = 2;
    public static final int LOAD_SECONDARY = 8;
    public static DexStore sMainDexStore;

    public final class ApkResProvider extends ResProvider {
        public static final String SECONDARY_PROGRAM_DEX_JARS = "secondary-program-dex-jars";
        public ZipFile mApkZip;
        public final Context mContext;

        @Override // com.facebook.common.dextricks.ResProvider, java.io.Closeable, java.lang.AutoCloseable
        public void close() throws IOException {
            C0096Fs.safeClose(this.mApkZip);
        }

        @Override // com.facebook.common.dextricks.ResProvider
        public void markRootRelative() throws PackageManager.NameNotFoundException {
            if (this.mApkZip != null) {
                return;
            }
            Context contextCreatePackageContext = this.mContext;
            try {
                contextCreatePackageContext = contextCreatePackageContext.createPackageContext(contextCreatePackageContext.getPackageName(), 0);
            } catch (PackageManager.NameNotFoundException unused) {
            }
            this.mApkZip = new ZipFile(contextCreatePackageContext.getApplicationInfo().sourceDir);
        }

        @Override // com.facebook.common.dextricks.ResProvider
        public InputStream open(String str) throws FileNotFoundException {
            ZipFile zipFile = this.mApkZip;
            if (zipFile == null || DexStoreUtils.SECONDARY_DEX_MANIFEST.equals(str)) {
                return this.mContext.getAssets().open(AbstractC10760Rg.A0Z("secondary-program-dex-jars/", str));
            }
            ZipEntry entry = zipFile.getEntry(str);
            if (entry != null) {
                return this.mApkZip.getInputStream(entry);
            }
            throw new FileNotFoundException(AbstractC10760Rg.A0Z("cannot find root-relative resource: ", str));
        }

        public ApkResProvider(Context context) {
            this.mContext = context;
        }
    }

    public final class ExoPackageResProvider extends ResProvider {
        public static final String EXOPACKAGE_DIR = "/data/local/tmp/exopackage";
        public final File mDirectory;

        @Override // com.facebook.common.dextricks.ResProvider
        public boolean isExoResProvider() {
            return true;
        }

        @Override // com.facebook.common.dextricks.ResProvider
        @NeverInline
        public InputStream open(String str) {
            return new FileInputStream(AnonymousClass001.A0F(this.mDirectory, str));
        }

        @NeverInline
        public ExoPackageResProvider(Context context) {
            this.mDirectory = AnonymousClass001.A0G(AbstractC10760Rg.A0k("/data/local/tmp/exopackage/", context.getPackageName(), "/secondary-dex"));
        }

        @Override // com.facebook.common.dextricks.ResProvider
        public String getFilePath(String str) {
            StringBuilder sbA0k = AnonymousClass001.A0k();
            sbA0k.append(this.mDirectory);
            sbA0k.append("/");
            return AnonymousClass001.A0e(str, sbA0k);
        }
    }

    public interface ResProviderShim {
        ResProvider install(ResProvider resProvider);
    }

    public static ResProvider obtainResProviderInternal(Context context, boolean z) throws IOException {
        ApkResProvider apkResProvider = new ApkResProvider(context);
        try {
            apkResProvider.open(DexStoreUtils.SECONDARY_DEX_MANIFEST).close();
            return apkResProvider;
        } catch (Resources.NotFoundException | FileNotFoundException unused) {
            if (z) {
                ExoPackageResProvider exoPackageResProvider = new ExoPackageResProvider(context);
                try {
                    exoPackageResProvider.open(DexStoreUtils.SECONDARY_DEX_MANIFEST).close();
                    return exoPackageResProvider;
                } catch (FileNotFoundException unused2) {
                    return null;
                }
            }
            return null;
        }
    }

    public class CanaryLoaderImpl implements Runnable {
        @Override // java.lang.Runnable
        public void run() {
            try {
                for (DexStore dexStoreDexStoreListHead = DexStore.dexStoreListHead(); dexStoreDexStoreListHead != null; dexStoreDexStoreListHead = dexStoreDexStoreListHead.next) {
                    DexManifest dexManifest = dexStoreDexStoreListHead.mLoadedManifest;
                    if (dexManifest != null) {
                        for (int i = 0; i < dexManifest.dexes.length; i++) {
                            Class.forName(dexManifest.dexes[i].canaryClass);
                        }
                    }
                }
            } catch (Throwable th) {
                throw C0096Fs.runtimeExFrom(th);
            }
        }
    }

    public static synchronized DexStore getMainDexStore() {
        return sMainDexStore;
    }

    public static synchronized int loadAll(Context context, int i, LightweightQuickPerformanceLogger lightweightQuickPerformanceLogger) {
        return loadAll(context, i, lightweightQuickPerformanceLogger, null, null);
    }

    public static int loadAllImpl(Context context, int i, LightweightQuickPerformanceLogger lightweightQuickPerformanceLogger, ResProviderShim resProviderShim, DexStore.Config config) throws IllegalAccessException, PackageManager.NameNotFoundException, IOException, IllegalArgumentException, InvocationTargetException {
        DexErrorRecoveryInfo dexErrorRecoveryInfoLoadAll;
        int i2 = i & 1;
        boolean z = i2 != 0;
        if ((i & 16) != 0) {
            setupMainDexStoreConfigForInstrumentationTests(context, config);
        } else if (config != null) {
            throw AnonymousClass001.A0L("Do not specify a config outside of test mode.");
        }
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        Context contextCreatePackageContext = context;
        try {
            contextCreatePackageContext = context.createPackageContext(context.getPackageName(), 0);
        } catch (PackageManager.NameNotFoundException unused) {
        }
        try {
            C0IK.A00(contextCreatePackageContext.getApplicationInfo(), DexLibLoader.class.getClassLoader(), arrayList, arrayList2);
        } catch (C0Fc e) {
            Mlog.m62w(e, "failure to locate primary/auxiliary dexes: perf loss", new Object[0]);
            arrayList.clear();
            arrayList2.clear();
        }
        File mainDexStoreLocation = DexStoreUtils.getMainDexStoreLocation(context);
        File file = new File(contextCreatePackageContext.getApplicationInfo().sourceDir);
        if (!file.exists()) {
            if (arrayList.isEmpty()) {
                throw AnonymousClass001.A0T("Cannot determine base.apk");
            }
            file = AnonymousClass001.A0G(((DexFile) arrayList.get(0)).getName());
            Mlog.m61w("Main store will use %s as apk file.", file.getPath());
        }
        ResProvider resProviderObtainResProvider = obtainResProvider(context, resProviderShim, z);
        try {
            if (resProviderObtainResProvider == null) {
                DexErrorRecoveryInfo.setMainDexStoreLoadInformation(new DexErrorRecoveryInfo());
                return 0;
            }
            DexStore dexStoreOpen = DexStore.open(mainDexStoreLocation, file, resProviderObtainResProvider, arrayList, arrayList2);
            sMainDexStore = dexStoreOpen;
            if (Build.VERSION.SDK_INT >= 30) {
                dexStoreOpen.markArtMainStore(context);
            }
            if ((i & 2) == 0) {
                int i3 = i2 != 0 ? 1 : 0;
                if ((i & 8) != 0) {
                    i3 |= 16;
                }
                if ((i & 4) != 0) {
                    i3 |= 4;
                }
                EndToEnd.A04();
                Mlog.m61w("disabling background optimization", new Object[0]);
                dexErrorRecoveryInfoLoadAll = dexStoreOpen.loadAll((i3 & (-5)) | 1 | 8, lightweightQuickPerformanceLogger, context);
                if ((dexErrorRecoveryInfoLoadAll.loadResult & 8) != 0) {
                    DexErrorRecoveryInfo.sDeoptTaint = true;
                }
                dexErrorRecoveryInfoLoadAll.storeRegenFilename = dexStoreOpen.getRegenFile().getAbsolutePath();
            } else {
                dexErrorRecoveryInfoLoadAll = null;
            }
            DexErrorRecoveryInfo.setMainDexStoreLoadInformation(dexErrorRecoveryInfoLoadAll);
            resProviderObtainResProvider.close();
            return 0;
        } catch (Throwable th) {
            if (resProviderObtainResProvider == null) {
                throw th;
            }
            try {
                resProviderObtainResProvider.close();
                throw th;
            } catch (Throwable th2) {
                Throwable.class.getDeclaredMethod("addSuppressed", Throwable.class).invoke(th, th2);
                throw th;
            }
        }
    }

    public static void ensureConfig(Context context, DexStore.Config config, boolean z) throws IllegalAccessException, IOException, IllegalArgumentException, InvocationTargetException {
        File mainDexStoreLocation = DexStoreUtils.getMainDexStoreLocation(context);
        C0096Fs.mkdirOrThrow(mainDexStoreLocation);
        if (config != null) {
            File fileA0F = AnonymousClass001.A0F(mainDexStoreLocation, DexStore.CONFIG_FILENAME);
            if (!fileA0F.exists() || z) {
                config.writeAndSync(fileA0F);
            }
        }
    }

    public static DexErrorRecoveryInfo getMainDexStoreLoadInformation() {
        return DexErrorRecoveryInfo.getMainDexStoreLoadInformation();
    }

    @NeverInline
    public static void handleUnoptimizedCodeForPerftest(Context context) {
        if (EndToEnd.A04()) {
            throw AnonymousClass001.A0P(AbstractC10760Rg.A0Z("In ct-scan mode, but not running optimized code. Out of disk space? Bad config? Load result: 0x", Integer.toHexString(DexErrorRecoveryInfo.getMainDexStoreLoadInformation().loadResult)));
        }
    }

    public static ResProvider obtainResProvider(Context context, ResProviderShim resProviderShim, boolean z) {
        try {
            ResProvider resProviderObtainResProviderInternal = obtainResProviderInternal(context, z);
            return resProviderShim != null ? resProviderShim.install(resProviderObtainResProviderInternal) : resProviderObtainResProviderInternal;
        } catch (IOException e) {
            throw AnonymousClass001.A0U(e);
        }
    }

    @NeverInline
    public static void setupMainDexStoreConfigForInstrumentationTests(Context context, DexStore.Config config) throws IllegalAccessException, IOException, IllegalArgumentException, InvocationTargetException {
        File mainDexStoreLocation = DexStoreUtils.getMainDexStoreLocation(context);
        C0096Fs.deleteRecursive(mainDexStoreLocation);
        C0096Fs.mkdirOrThrow(mainDexStoreLocation);
        if (config != null) {
            config.writeAndSync(AnonymousClass001.A0F(mainDexStoreLocation, DexStore.CONFIG_FILENAME));
        }
    }

    public static boolean shouldSynchronouslyGenerateOatFiles() {
        EndToEnd.A04();
        return true;
    }

    public static boolean wasMainDexStoreRegenerated() {
        return (DexErrorRecoveryInfo.getMainDexStoreLoadInformation().loadResult & 1) != 0;
    }

    public static int loadAll(Context context) {
        return loadAll(context, 1, (LightweightQuickPerformanceLogger) null);
    }

    public static ResProvider obtainResProvider(Context context, boolean z) {
        return obtainResProvider(context, null, z);
    }

    public static int loadAll(Context context, boolean z, LightweightQuickPerformanceLogger lightweightQuickPerformanceLogger) {
        return loadAll(context, 1, lightweightQuickPerformanceLogger);
    }

    public static synchronized int loadAll(Context context, int i, LightweightQuickPerformanceLogger lightweightQuickPerformanceLogger, ResProviderShim resProviderShim, DexStore.Config config) {
        int iLoadAllImpl;
        if (DexErrorRecoveryInfo.getMainDexStoreLoadInformationNoThrow() == null) {
            try {
                iLoadAllImpl = loadAllImpl(context, i, lightweightQuickPerformanceLogger, resProviderShim, config);
                CanaryLoader.setInstance(new CanaryLoaderImpl());
                if (DexErrorRecoveryInfo.sDeoptTaint) {
                    handleUnoptimizedCodeForPerftest(context);
                }
            } catch (IOException e) {
                throw AnonymousClass001.A0U(e);
            }
        } else {
            throw AnonymousClass001.A0J("loadAll already loaded dex files");
        }
        return iLoadAllImpl;
    }

    public static int loadAll(Context context, boolean z) {
        return loadAll(context, 1, (LightweightQuickPerformanceLogger) null);
    }
}
