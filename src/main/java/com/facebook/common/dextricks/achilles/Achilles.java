package com.facebook.common.dextricks.achilles;

import android.content.pm.PackageManager;
import android.os.Build;
import android.util.Log;
import com.facebook.common.build.BuildConstants;
import dalvik.system.BaseDexClassLoader;
import java.lang.Thread;
import java.util.List;
import p000X.C10340Pf;
import p000X.C20050pB;

/* loaded from: classes.dex */
public class Achilles implements Runnable {
    public final Object ctx;
    public Throwable exc;
    public final long func;

    public static native long addccl();

    public static native long derp();

    public static native long existsNDLWS();

    public static native long ferp();

    public static native long getSLL();

    public static native long getrep();

    public static native long performDOPTS();

    public static native long recSDF();

    public static native long setrep();

    public static native long srclc();

    @Override // java.lang.Runnable
    public native void run();

    public class Arrow {
        public final List chain;

        /* renamed from: cl */
        public final BaseDexClassLoader f3514cl;
        public final List classPaths;
        public final String[] codePaths;
        public final String compilerFilter;
        public final ClassLoader customClassLoader;
        public boolean dexOptResult;
        public boolean existsNDLWS;
        public final boolean force;
        public final String loaderIsa;
        public final String packageName;

        /* renamed from: pm */
        public final PackageManager f3515pm;
        public final String profileFile;
        public Object reporter;
        public final int sdk;
        public boolean sharedLibraryLoadersAfterAppended;
        public ClassLoader[] slCl;

        public Arrow(BaseDexClassLoader baseDexClassLoader, ClassLoader classLoader) {
            this.sdk = Build.VERSION.SDK_INT;
            this.existsNDLWS = false;
            this.slCl = null;
            this.dexOptResult = false;
            this.sharedLibraryLoadersAfterAppended = false;
            this.f3514cl = baseDexClassLoader;
            this.customClassLoader = classLoader;
            this.profileFile = null;
            this.codePaths = null;
            this.chain = null;
            this.classPaths = null;
            this.packageName = null;
            this.loaderIsa = null;
            this.f3515pm = null;
            this.compilerFilter = "";
            this.force = false;
        }

        public Arrow(BaseDexClassLoader baseDexClassLoader) {
            this.sdk = Build.VERSION.SDK_INT;
            this.existsNDLWS = false;
            this.slCl = null;
            this.dexOptResult = false;
            this.sharedLibraryLoadersAfterAppended = false;
            this.f3514cl = baseDexClassLoader;
            this.profileFile = null;
            this.codePaths = null;
            this.chain = null;
            this.classPaths = null;
            this.packageName = null;
            this.loaderIsa = null;
            this.f3515pm = null;
            this.compilerFilter = "";
            this.force = false;
            this.customClassLoader = null;
        }

        public Arrow(String[] strArr, BaseDexClassLoader baseDexClassLoader, List list, List list2, String str, String str2, PackageManager packageManager, boolean z) {
            this.sdk = Build.VERSION.SDK_INT;
            this.slCl = null;
            this.dexOptResult = false;
            this.sharedLibraryLoadersAfterAppended = false;
            this.codePaths = strArr;
            this.f3514cl = baseDexClassLoader;
            this.chain = list;
            this.classPaths = list2;
            this.profileFile = null;
            this.packageName = str;
            this.loaderIsa = str2;
            this.f3515pm = packageManager;
            this.existsNDLWS = z;
            this.compilerFilter = "";
            this.force = false;
            this.customClassLoader = null;
        }

        public Arrow(BaseDexClassLoader baseDexClassLoader, String str, String str2, PackageManager packageManager, boolean z) {
            this.sdk = Build.VERSION.SDK_INT;
            this.slCl = null;
            this.dexOptResult = false;
            this.sharedLibraryLoadersAfterAppended = false;
            this.f3514cl = baseDexClassLoader;
            this.chain = null;
            this.classPaths = null;
            this.codePaths = null;
            this.profileFile = null;
            this.packageName = str;
            this.loaderIsa = str2;
            this.f3515pm = packageManager;
            this.existsNDLWS = z;
            this.compilerFilter = "";
            this.force = false;
            this.customClassLoader = null;
        }

        public Arrow(String str, String str2, boolean z, PackageManager packageManager) {
            this.sdk = Build.VERSION.SDK_INT;
            this.slCl = null;
            this.dexOptResult = false;
            this.sharedLibraryLoadersAfterAppended = false;
            this.f3514cl = null;
            this.chain = null;
            this.classPaths = null;
            this.codePaths = null;
            this.profileFile = null;
            this.packageName = str;
            this.loaderIsa = null;
            this.f3515pm = packageManager;
            this.existsNDLWS = false;
            this.compilerFilter = str2;
            this.force = z;
            this.customClassLoader = null;
        }

        public Arrow(String str, PackageManager packageManager) {
            this.sdk = Build.VERSION.SDK_INT;
            this.slCl = null;
            this.dexOptResult = false;
            this.sharedLibraryLoadersAfterAppended = false;
            this.f3514cl = null;
            this.chain = null;
            this.classPaths = null;
            this.codePaths = null;
            this.profileFile = null;
            this.packageName = str;
            this.loaderIsa = null;
            this.f3515pm = packageManager;
            this.existsNDLWS = false;
            this.compilerFilter = "";
            this.force = false;
            this.customClassLoader = null;
        }

        public Arrow(String str, String[] strArr) {
            this.sdk = Build.VERSION.SDK_INT;
            this.existsNDLWS = false;
            this.slCl = null;
            this.dexOptResult = false;
            this.sharedLibraryLoadersAfterAppended = false;
            this.profileFile = str;
            this.codePaths = strArr;
            this.f3514cl = null;
            this.chain = null;
            this.classPaths = null;
            this.packageName = null;
            this.loaderIsa = null;
            this.f3515pm = null;
            this.compilerFilter = "";
            this.force = false;
            this.customClassLoader = null;
        }

        public Arrow() {
            this.sdk = Build.VERSION.SDK_INT;
            this.slCl = null;
            this.dexOptResult = false;
            this.sharedLibraryLoadersAfterAppended = false;
            this.f3514cl = null;
            this.profileFile = null;
            this.codePaths = null;
            this.chain = null;
            this.classPaths = null;
            this.packageName = null;
            this.loaderIsa = null;
            this.f3515pm = null;
            this.existsNDLWS = false;
            this.compilerFilter = "";
            this.force = false;
            this.customClassLoader = null;
        }
    }

    static {
        Log.w("Achilles", "Loading achilles-jni.so with SoLoader");
        C20050pB.loadLibrary("achilles-jni");
        Log.w("Achilles", "achilles-jni.so is loaded");
    }

    public static boolean addTosharedLibraryLoadersAfter(BaseDexClassLoader baseDexClassLoader, ClassLoader classLoader) throws InterruptedException {
        Arrow arrow = new Arrow(baseDexClassLoader, classLoader);
        attack(arrow, addccl());
        return arrow.sharedLibraryLoadersAfterAppended;
    }

    public static void attack(Object obj, long j) throws InterruptedException {
        Achilles achilles = new Achilles(obj, j);
        Thread thread = new Thread(achilles);
        thread.setUncaughtExceptionHandler(new Thread.UncaughtExceptionHandler() { // from class: X.0iB
            @Override // java.lang.Thread.UncaughtExceptionHandler
            public void uncaughtException(Thread thread2, Throwable th) {
                C10340Pf.A00("Achilles", "Uncaught exception in Achilles thread", th);
            }
        });
        thread.start();
        try {
            thread.join();
        } catch (InterruptedException e) {
            Log.w("Achilles", "Failed to join on achilles thread: %s", e);
        }
        if (achilles.exc != null) {
            if (BuildConstants.A02()) {
                C10340Pf.A01("Achilles", "Caught exception in Achilles thread", achilles.exc);
            } else {
                C10340Pf.A00("Achilles", "Caught exception in Achilles thread", achilles.exc);
            }
        }
    }

    public static boolean existsNotifyDexLoadWithStatus() throws InterruptedException {
        Arrow arrow = new Arrow();
        attack(arrow, existsNDLWS());
        return arrow.existsNDLWS;
    }

    public static Object getDexLoadReporter() {
        Arrow arrow = new Arrow();
        attack(arrow, getrep());
        return arrow.reporter;
    }

    public static void registerAppInfo(String str, String[] strArr) {
        attack(new Arrow(str, strArr), derp());
    }

    public static void reportClassLoaderChain(BaseDexClassLoader baseDexClassLoader) {
        attack(new Arrow(baseDexClassLoader), ferp());
    }

    public static void setDexLoadReporter(Object obj) {
        Arrow arrow = new Arrow();
        arrow.reporter = obj;
        attack(arrow, setrep());
    }

    public static void simulateReportClassLoaderChainQ(String[] strArr, BaseDexClassLoader baseDexClassLoader, List list, List list2, String str, String str2, PackageManager packageManager, boolean z) {
        attack(new Arrow(strArr, baseDexClassLoader, list, list2, "com.facebook.orca", str2, packageManager, z), srclc());
    }

    public static void simulateReportClassLoaderChainR(BaseDexClassLoader baseDexClassLoader, String str, String str2, PackageManager packageManager, boolean z) {
        attack(new Arrow(baseDexClassLoader, "com.facebook.orca", str2, packageManager, z), srclc());
    }

    public Achilles(Object obj, long j) {
        this.ctx = obj;
        this.func = j;
    }
}
