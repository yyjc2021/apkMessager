package com.facebook.common.dextricks;

import android.os.Build;
import android.util.Log;
import com.facebook.common.dextricks.achilles.Achilles;
import com.facebook.common.dextricks.classifier.NameClassifier;
import com.facebook.common.dextricks.fallback.FallbackDexLoader;
import com.facebook.common.dextricks.halfnosis.Halfnosis;
import dalvik.system.BaseDexClassLoader;
import dalvik.system.DelegateLastClassLoader;
import p000X.AbstractC16560id;
import p000X.AnonymousClass001;
import p000X.C09280Jv;

/* loaded from: classes.dex */
public abstract class ReflectionClassLoader extends ClassLoader {
    public static final ClassLoader APP_CLASSLOADER;
    public static final String TAG = "ReflectionClassLoader";
    public static volatile ReflectionClassLoader sInstalledClassLoader;
    public final ClassLoader mPutativeLoader;

    public static boolean allowedVersion(boolean z) {
        return z || Build.VERSION.SDK_INT >= 33;
    }

    static {
        try {
            APP_CLASSLOADER = ReflectionClassLoader.class.getClassLoader();
        } catch (Exception e) {
            throw AnonymousClass001.A0U(e);
        }
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public ReflectionClassLoader() {
        ClassLoader classLoader = APP_CLASSLOADER;
        super(classLoader.getParent());
        this.mPutativeLoader = classLoader;
    }

    public static ReflectionClassLoader createReflectionClassLoader() {
        return new ReflectionClassLoaderJava();
    }

    public static synchronized ReflectionClassLoader install() {
        ReflectionClassLoader reflectionClassLoader;
        if (sInstalledClassLoader != null) {
            reflectionClassLoader = sInstalledClassLoader;
        } else {
            boolean z = C09280Jv.class.getClassLoader() instanceof DelegateLastClassLoader;
            reflectionClassLoader = null;
            if (!allowedVersion(z)) {
                AbstractC16560id.A01(TAG, "Not targeting this build or os version.");
            } else if (ProcessHelper.isIsolatedOrAppZygoteProcess()) {
                AbstractC16560id.A01(TAG, "Not targeting isolated or app_zyoget process.");
            } else {
                try {
                    ReflectionClassLoaderJava reflectionClassLoaderJava = new ReflectionClassLoaderJava();
                    if (z) {
                        AnonymousClass001.A0r(ClassLoader.class, "parent").set(APP_CLASSLOADER, reflectionClassLoaderJava);
                        AbstractC16560id.A01(TAG, " Successfully install ReflectionClassLoader as parent!");
                    } else {
                        if (!Achilles.addTosharedLibraryLoadersAfter((BaseDexClassLoader) APP_CLASSLOADER, reflectionClassLoaderJava)) {
                            throw AnonymousClass001.A0T("ReflectionClassLoaderFailed to set reflection");
                        }
                        AbstractC16560id.A01(TAG, " Successfully set reflection on sharedLibraryLoadersAfter!");
                    }
                    sInstalledClassLoader = reflectionClassLoaderJava;
                    return reflectionClassLoaderJava;
                } catch (Exception e) {
                    Log.w(TAG, AbstractC16560id.A00(" Failed to install reflection class loader %s", e), e);
                }
            }
        }
        return reflectionClassLoader;
    }

    public static boolean isInstalled() {
        return sInstalledClassLoader != null;
    }

    public static final boolean maybeFallbackLoadDexes(String str) {
        FallbackDexLoader fallbackDexLoader = FallbackDexLoader.A00;
        if (fallbackDexLoader == null) {
            return false;
        }
        String strA00 = NameClassifier.A01(MultiDexClassLoaderJava.sEncodedLongtailUnrenamedTypes, str) ? Halfnosis.A00() : null;
        new ClassNotFoundException(str);
        return fallbackDexLoader.A02(str, strA00);
    }
}
