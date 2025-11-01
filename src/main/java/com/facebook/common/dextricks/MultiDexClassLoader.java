package com.facebook.common.dextricks;

import android.content.Context;
import android.os.Build;
import android.os.SystemProperties;
import com.facebook.common.dextricks.classifier.NameClassifier;
import com.facebook.common.dextricks.fallback.FallbackDexLoader;
import com.facebook.common.dextricks.halfnosis.Halfnosis;
import dalvik.system.DexFile;
import java.lang.reflect.Field;
import java.util.ArrayList;
import java.util.Arrays;
import p000X.AbstractC10760Rg;
import p000X.AbstractC19450o5;
import p000X.AbstractC19630oQ;
import p000X.AnonymousClass001;
import p000X.C19620oN;
import p000X.C21630ry;
import p000X.InterfaceC12750aj;

/* loaded from: classes.dex */
public abstract class MultiDexClassLoader extends ClassLoader implements ColdStartAwareClassLoader, DexFileAccessLoggingClassLoader {
    public static final ClassLoader APP_CLASSLOADER;
    public static final int BASE_DEX_RETRY_WAIT_MS = 500;
    public static final Field CLASSLOADER_PARENT_FIELD;
    public static final Object INSTALL_LOCK = AnonymousClass001.A0S();
    public static final int MAX_LOAD_DEX_RETRY = 3;
    public static final ClassLoader SYSTEM_CLASSLOADER;
    public static final String TAG = "MultiDexClassLoader";
    public static boolean sHadFancyLoaderFailure;
    public static volatile ClassLoader sInstalledClassLoader;
    public DexFileAccessListener dexFileAccessListener;
    public ClassLoaderConfiguration mConfig;
    public final ClassLoader mPutativeLoader;
    public DexFile[] subscribedDexFiles;

    /* renamed from: com.facebook.common.dextricks.MultiDexClassLoader$1 */
    public class C00971 implements InterfaceC12750aj {
        @Override // p000X.InterfaceC12750aj
        public String get() {
            ClassLoader classLoader = MultiDexClassLoader.sInstalledClassLoader;
            return classLoader instanceof MultiDexClassLoader ? Arrays.toString(((MultiDexClassLoader) classLoader).getRecentFailedClasses()) : "";
        }
    }

    /* renamed from: com.facebook.common.dextricks.MultiDexClassLoader$2 */
    public class C00982 implements InterfaceC12750aj {
        @Override // p000X.InterfaceC12750aj
        public String get() {
            return AnonymousClass001.A0Z(MultiDexClassLoader.sInstalledClassLoader, "", AnonymousClass001.A0k());
        }
    }

    public abstract void configure(ClassLoaderConfiguration classLoaderConfiguration);

    public abstract DexFile[] doGetConfiguredDexFiles();

    public abstract String[] getRecentFailedClasses();

    public abstract String verboseDescription();

    public MultiDexClassLoader() {
        super(SYSTEM_CLASSLOADER);
        this.dexFileAccessListener = null;
        this.subscribedDexFiles = null;
        this.mPutativeLoader = APP_CLASSLOADER;
    }

    public static boolean classInLongtailModule(String str) {
        if (sInstalledClassLoader instanceof MultiDexClassLoaderJava) {
            return NameClassifier.A01(MultiDexClassLoaderJava.sEncodedLongtailUnrenamedTypes, str);
        }
        return false;
    }

    public static ClassLoader createMultiDexClassLoader(Context context, ArrayList arrayList, ArrayList arrayList2) {
        SystemProperties.get("com.facebook.force_mdclj");
        return new MultiDexClassLoaderJava(context, arrayList, arrayList2);
    }

    public static void forceLoadProfiloIfPresent() throws ClassNotFoundException {
        try {
            Class.forName("com.facebook.profilo.logger.api.ProfiloClassLoadTracer");
        } catch (ClassNotFoundException unused) {
        }
    }

    public static ClassLoader get() {
        return sInstalledClassLoader;
    }

    public static ClassLoaderConfiguration getConfiguration() {
        ClassLoader classLoader = sInstalledClassLoader;
        if (classLoader instanceof MultiDexClassLoader) {
            return ((MultiDexClassLoader) classLoader).mConfig;
        }
        return null;
    }

    public static DexFile[] getConfiguredDexFiles() {
        ClassLoader classLoader = sInstalledClassLoader;
        return !(classLoader instanceof MultiDexClassLoader) ? new DexFile[0] : ((MultiDexClassLoader) classLoader).doGetConfiguredDexFiles();
    }

    public static ClassLoader getSysClassloader() {
        return SYSTEM_CLASSLOADER;
    }

    public static boolean hadFancyLoaderFailure() {
        return sHadFancyLoaderFailure;
    }

    public static ClassLoader install(Context context, ArrayList arrayList, ArrayList arrayList2) {
        ClassLoader classLoaderCreateMultiDexClassLoader;
        ClassLoader classLoader = sInstalledClassLoader;
        if (classLoader != null) {
            return classLoader;
        }
        synchronized (INSTALL_LOCK) {
            classLoaderCreateMultiDexClassLoader = sInstalledClassLoader;
            if (classLoaderCreateMultiDexClassLoader == null) {
                try {
                    Class.forName("com.facebook.common.dextricks.FatalDexError");
                    Class.forName("com.facebook.common.dextricks.DexFileLoadOld");
                    Class.forName("com.facebook.common.dextricks.DexFileLoadNew");
                    Class.forName("com.facebook.common.dextricks.classifier.NameClassifier");
                    Class.forName("com.facebook.common.dextricks.ClassLoadingStatsHolder");
                    Class.forName("com.facebook.common.dextricks.stats.ClassLoadingStatsJava");
                    Class.forName("com.facebook.common.dextricks.stats.ClassLoadingStats");
                    Class.forName("com.facebook.common.dextricks.stats.ClassLoadingStats$SnapshotStats");
                    Class.forName("com.facebook.common.dextricks.classtracing.logger.ClassTracingLogger");
                    Class.forName("com.facebook.common.dextricks.classtracing.logger.ClassTracingLoggerNativeHolder");
                    Class.forName("com.facebook.common.dextricks.classtracing.logger.ClassTracingLoggerLite");
                    Class.forName("com.facebook.common.dextricks.coverage.logger.ClassCoverageLogger");
                    Class.forName("com.facebook.common.dextricks.benchmarkhelper.ClassloadNameCollector");
                    Class.forName("com.facebook.common.dextricks.classid.ClassId");
                    Class.forName("com.facebook.common.dextricks.StringTreeSet");
                    Class.forName("com.facebook.common.dextricks.fallback.FallbackDexLoader");
                    Class.forName("com.facebook.common.dextricks.ClassLoadsListener");
                    Class.forName("com.facebook.common.dextricks.ClassLoadsLoggingProvider");
                    Class.forName("com.facebook.common.dextricks.ClassLoadsTracer");
                    Class.forName("com.facebook.common.dextricks.ClassLoadsNotifier");
                    Class.forName("com.facebook.common.appcomponentfactory.doppelganger.DoppelDexStatus");
                    forceLoadProfiloIfPresent();
                    C21630ry c21630ry = AbstractC19450o5.A00;
                    if (c21630ry != null) {
                        c21630ry.A02(C19620oN.A00("recentClassLoadFailures"), new InterfaceC12750aj() { // from class: com.facebook.common.dextricks.MultiDexClassLoader.1
                            @Override // p000X.InterfaceC12750aj
                            public String get() {
                                ClassLoader classLoader2 = MultiDexClassLoader.sInstalledClassLoader;
                                return classLoader2 instanceof MultiDexClassLoader ? Arrays.toString(((MultiDexClassLoader) classLoader2).getRecentFailedClasses()) : "";
                            }
                        });
                        c21630ry.A02(AbstractC19630oQ.A84, new InterfaceC12750aj() { // from class: com.facebook.common.dextricks.MultiDexClassLoader.2
                            @Override // p000X.InterfaceC12750aj
                            public String get() {
                                return AnonymousClass001.A0Z(MultiDexClassLoader.sInstalledClassLoader, "", AnonymousClass001.A0k());
                            }
                        });
                    }
                    classLoaderCreateMultiDexClassLoader = createMultiDexClassLoader(context, arrayList, arrayList2);
                    try {
                        ClassLoadsTracer.install((MultiDexClassLoaderJava) classLoaderCreateMultiDexClassLoader);
                        CLASSLOADER_PARENT_FIELD.set(((MultiDexClassLoader) classLoaderCreateMultiDexClassLoader).mPutativeLoader, classLoaderCreateMultiDexClassLoader);
                        sInstalledClassLoader = classLoaderCreateMultiDexClassLoader;
                    } catch (IllegalAccessException e) {
                        throw AnonymousClass001.A0U(e);
                    }
                } catch (ClassNotFoundException e2) {
                    throw AnonymousClass001.A0U(e2);
                }
            }
        }
        return classLoaderCreateMultiDexClassLoader;
    }

    public static boolean isNativeHookUseable() {
        return false;
    }

    public static final boolean maybeFallbackLoadDexes(String str, Throwable th) {
        FallbackDexLoader fallbackDexLoader = FallbackDexLoader.A00;
        if (fallbackDexLoader == null) {
            return false;
        }
        return fallbackDexLoader.A02(str, classInLongtailModule(str) ? Halfnosis.A00() : null);
    }

    public void configureArtHacks(ClassLoaderConfiguration classLoaderConfiguration) {
        if (classLoaderConfiguration.disableVerifier) {
            DalvikInternals.installArtHacks(4, Build.VERSION.SDK_INT);
        }
    }

    public ClassLoaderConfiguration getConfig() {
        return this.mConfig;
    }

    public void observeDexFileLoad(DexFile dexFile, Class cls) {
        DexFile[] dexFileArr;
        DexFileAccessListener dexFileAccessListener;
        if (cls == null || (dexFileArr = this.subscribedDexFiles) == null || (dexFileAccessListener = this.dexFileAccessListener) == null) {
            return;
        }
        for (DexFile dexFile2 : dexFileArr) {
            if (dexFile == dexFile2) {
                dexFileAccessListener.onClassLoadedFromDexFile(cls, dexFile);
                return;
            }
        }
    }

    @Override // com.facebook.common.dextricks.ColdStartAwareClassLoader
    public void onColdstartDone() {
    }

    @Override // com.facebook.common.dextricks.DexFileAccessLoggingClassLoader
    public void subscribeToDexFileAccesses(DexFile[] dexFileArr, DexFileAccessListener dexFileAccessListener) {
        this.subscribedDexFiles = dexFileArr;
        this.dexFileAccessListener = dexFileAccessListener;
    }

    static {
        try {
            ClassLoader classLoader = MultiDexClassLoader.class.getClassLoader();
            APP_CLASSLOADER = classLoader;
            Field declaredField = ClassLoader.class.getDeclaredField("parent");
            CLASSLOADER_PARENT_FIELD = declaredField;
            declaredField.setAccessible(true);
            SYSTEM_CLASSLOADER = (ClassLoader) declaredField.get(classLoader);
        } catch (Exception e) {
            throw AnonymousClass001.A0U(e);
        }
    }

    public final Class maybeFallbackLoadClass(String str, Throwable th) throws ClassNotFoundException {
        try {
            if (maybeFallbackLoadDexes(str, th)) {
                Class<?> clsFindClass = findClass(str);
                if (clsFindClass != null) {
                    return clsFindClass;
                }
                AbstractC10760Rg.A1F("findClass failed without throwing for ", str, TAG);
            }
            if (th instanceof ClassNotFoundException) {
                throw ((ClassNotFoundException) th);
            }
            throw new ClassNotFoundException(str, th);
        } catch (RuntimeException e) {
            throw new ClassNotFoundException(AbstractC10760Rg.A0Z("Fallback class load failed for ", str), e);
        }
    }
}
