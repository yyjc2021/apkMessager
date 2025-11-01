package com.facebook.common.dextricks;

import android.content.pm.ApplicationInfo;
import android.os.Build;
import android.util.Log;
import com.facebook.common.dextricks.classifier.NameClassifier;
import com.facebook.common.dextricks.fallback.FallbackDexLoader;
import com.facebook.common.dextricks.halfnosis.Halfnosis;
import com.facebook.common.dextricks.halfnosis.HalfnosisClassNotFoundException;
import dalvik.system.DexFile;
import java.lang.reflect.Field;
import java.util.ArrayList;
import p000X.AbstractC10760Rg;
import p000X.AnonymousClass001;
import p000X.C0Fc;
import p000X.C0IK;

/* loaded from: classes.dex */
public class MultiDexClassLoaderLight extends ClassLoader implements ClassLoadsLoggingProvider {
    public static volatile MultiDexClassLoaderLight INSTANCE = null;
    public static final String[] REQUIRED_PRELOAD_CLASSES = {"com.facebook.common.dextricks.DexFileLoadNew", "com.facebook.common.dextricks.classifier.NameClassifier", "com.facebook.common.dextricks.StringTreeSet", "com.facebook.common.dextricks.MultiDexClassLoaderJava", "com.facebook.common.dextricks.halfnosis.Halfnosis", "com.facebook.common.dextricks.halfnosis.HalfnosisClassNotFoundException", "com.facebook.common.build.BuildConstants", "android.util.Log", "java.lang.StringBuilder", "com.facebook.common.dextricks.ClassLoadsListener", "com.facebook.common.dextricks.ClassLoadsLoggingProvider", "com.facebook.common.dextricks.ClassLoadsTracer", "com.facebook.common.dextricks.ClassLoadsNotifier", "com.facebook.common.dextricks.ClassLoadingStatsHolder", "com.facebook.common.dextricks.stats.ClassLoadingStats", "com.facebook.common.dextricks.stats.ClassLoadingStatsJava", "com.facebook.common.dextricks.stats.ClassLoadingStats$SnapshotStats", "com.facebook.common.dextricks.coverage.logger.ClassCoverageLogger", "com.facebook.common.dextricks.benchmarkhelper.ClassloadNameCollector"};
    public static final String TAG = "MDCLLight";
    public final DexFile mBaseApkDex;
    public final ClassLoadsNotifier mClassLoadsNotifier;
    public final ClassLoader mPutativeLoader;

    public static MultiDexClassLoaderLight getInstance() {
        return INSTANCE;
    }

    public static synchronized boolean install(ApplicationInfo applicationInfo, ClassLoader classLoader) {
        if (ProcessHelper.isIsolatedOrAppZygoteProcess()) {
            Log.w(TAG, "Not targeting isolated processes.");
        } else {
            if (Build.VERSION.SDK_INT >= 30) {
                if (INSTANCE == null || INSTANCE.mPutativeLoader != classLoader) {
                    try {
                        Field declaredField = ClassLoader.class.getDeclaredField("parent");
                        declaredField.setAccessible(true);
                        preloadRequiredClasses();
                        ArrayList arrayList = new ArrayList();
                        ArrayList arrayList2 = new ArrayList();
                        try {
                            C0IK.A00(applicationInfo, classLoader, arrayList, arrayList2);
                        } catch (C0Fc e) {
                            Log.w(TAG, "failure to locate primary/auxiliary dexes.", e);
                            arrayList.clear();
                            arrayList2.clear();
                        }
                        if (arrayList.isEmpty()) {
                            Log.e(TAG, "No dex primary files found, skipping install MDCLLight!");
                        } else {
                            ClassLoader parent = classLoader.getParent();
                            if (parent == null) {
                                Log.e(TAG, "Parent classloader is null, skipping install MDCLLight!");
                            } else {
                                if (arrayList.size() != 1) {
                                    Log.e(TAG, "More than 1 base.apk dex file found, something is unexpected!");
                                }
                                MultiDexClassLoaderLight multiDexClassLoaderLight = new MultiDexClassLoaderLight(parent, (DexFile) arrayList.get(0), classLoader);
                                ClassLoadsTracer.install(true, multiDexClassLoaderLight);
                                declaredField.set(classLoader, multiDexClassLoaderLight);
                                INSTANCE = multiDexClassLoaderLight;
                            }
                        }
                    } catch (Exception e2) {
                        Log.e(TAG, "Failed to install MultiDexClassLoaderLight", e2);
                    }
                } else {
                    Log.w(TAG, "MultiDexClassLoaderLight already installed");
                }
                return true;
            }
            Log.w(TAG, "Not targeting this build or os version.");
        }
        return false;
    }

    public static boolean isInstalled() {
        return INSTANCE != null;
    }

    private Class maybeFallbackLoadClass(String str) {
        try {
            if (!maybeFallbackLoadDexes(str)) {
                Log.e(TAG, AbstractC10760Rg.A0Z("Fallback load dex failed for ", str));
                return null;
            }
            ClassLoader classLoader = MultiDexClassLoader.sInstalledClassLoader;
            if (classLoader != null) {
                return classLoader.loadClass(str);
            }
            Log.e(TAG, AbstractC10760Rg.A0k("MDCL wasn't installed although fallback load dexes for ", str, " had succeeded!"));
            return null;
        } catch (ClassNotFoundException | RuntimeException e) {
            Log.e(TAG, AbstractC10760Rg.A0Z("Failed to load class from MDCL: ", str), e);
            return null;
        }
    }

    private boolean maybeFallbackLoadDexes(String str) throws HalfnosisClassNotFoundException {
        boolean zA01 = NameClassifier.A01(MultiDexClassLoaderJava.sEncodedLongtailUnrenamedTypes, str);
        FallbackDexLoader fallbackDexLoader = FallbackDexLoader.A00;
        if (fallbackDexLoader != null) {
            String strA00 = zA01 ? Halfnosis.A00() : null;
            Log.w(TAG, AbstractC10760Rg.A0x("Trying to fallback load dex", str, " moduleHint = ", strA00));
            return fallbackDexLoader.A02(str, strA00);
        }
        if (!zA01) {
            Log.w(TAG, AbstractC10760Rg.A0Z("tryFallbackLoadDex: fallbackLoader is null, unable to fallback load dex for ", str));
            return false;
        }
        HalfnosisClassNotFoundException halfnosisClassNotFoundException = new HalfnosisClassNotFoundException(str);
        Log.e(TAG, AbstractC10760Rg.A0k("Halfnosis class load attempts ", str, " before fallback loader is setup, this needs to be fixed!"), halfnosisClassNotFoundException);
        throw halfnosisClassNotFoundException;
    }

    public static void preloadRequiredClasses() throws ClassNotFoundException {
        try {
            for (String str : REQUIRED_PRELOAD_CLASSES) {
                Class.forName(str);
            }
        } catch (ClassNotFoundException e) {
            throw AnonymousClass001.A0U(e);
        }
    }

    @Override // com.facebook.common.dextricks.ClassLoadsLoggingProvider
    public void addListener(ClassLoadsListener classLoadsListener) {
        this.mClassLoadsNotifier.addListener(classLoadsListener);
    }

    @Override // java.lang.ClassLoader
    public Class findClass(String str) throws ClassNotFoundException {
        Class clsLoadClassBinaryName = DexFileLoadNew.loadClassBinaryName(this.mBaseApkDex, str, this.mPutativeLoader);
        if (clsLoadClassBinaryName != null) {
            return clsLoadClassBinaryName;
        }
        throw new ClassNotFoundException(str);
    }

    public DexFile getBaseApkDex() {
        return this.mBaseApkDex;
    }

    public MultiDexClassLoaderLight(ClassLoader classLoader, DexFile dexFile, ClassLoader classLoader2) {
        super(classLoader);
        this.mClassLoadsNotifier = new ClassLoadsNotifier();
        this.mBaseApkDex = dexFile;
        this.mPutativeLoader = classLoader2;
    }

    private Class loadFromParent(String str) {
        try {
            return getParent().loadClass(str);
        } catch (ClassNotFoundException e) {
            Log.w(TAG, AbstractC10760Rg.A0Z("Failed to load class from parent: ", str), e);
            return null;
        }
    }

    @Override // java.lang.ClassLoader
    public Class loadClass(String str, boolean z) throws ClassNotFoundException {
        Class clsMaybeFallbackLoadClass;
        boolean z2;
        Class clsLoadFromParent;
        if (NameClassifier.A00(str)) {
            clsMaybeFallbackLoadClass = loadFromParent(str);
            z2 = clsMaybeFallbackLoadClass == null;
            return clsMaybeFallbackLoadClass;
        }
        this.mClassLoadsNotifier.notifyClassLoadBegin(str);
        Class clsLoadClassBinaryName = DexFileLoadNew.loadClassBinaryName(this.mBaseApkDex, str, this.mPutativeLoader);
        if (clsLoadClassBinaryName != null) {
            this.mClassLoadsNotifier.notifyClassLoaded(clsLoadClassBinaryName);
            return clsLoadClassBinaryName;
        }
        if (!z2 && (clsLoadFromParent = loadFromParent(str)) != null) {
            Log.w(TAG, AbstractC10760Rg.A0k("Class ", str, " was loaded on parent fallback. This should be fixed and added to the shouldAskParent method."));
            return clsLoadFromParent;
        }
        clsMaybeFallbackLoadClass = maybeFallbackLoadClass(str);
        if (clsMaybeFallbackLoadClass == null) {
            this.mClassLoadsNotifier.notifyClassNotFound(str);
            throw new ClassNotFoundException(str);
        }
        return clsMaybeFallbackLoadClass;
    }
}
