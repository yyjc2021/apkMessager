package com.facebook.common.dextricks;

import com.facebook.common.dextricks.benchmarkhelper.ClassloadNameCollector;
import com.facebook.common.dextricks.classtracing.logger.ClassTracingLogger;
import com.facebook.common.dextricks.coverage.logger.ClassCoverageLogger;
import com.facebook.common.dextricks.stats.ClassLoadingStats;
import com.facebook.profilo.logger.api.ProfiloClassLoadTracer;
import com.facebook.profilo.logger.api.ProfiloLogger;
import java.util.List;
import p000X.AbstractC10760Rg;
import p000X.AbstractC16520iV;
import p000X.AbstractC16560id;
import p000X.AnonymousClass001;

/* loaded from: classes.dex */
public class ClassLoadsTracer implements ClassLoadsListener {
    public static final String TAG = "ClassLoadsTracer";
    public static volatile boolean sTracingLoggerInitialized;
    public static final ClassLoadsTracer sInstance = new ClassLoadsTracer();
    public static final ClassLoadingStats mClassLoadingStats = ClassLoadingStatsHolder.sClassLoadingStats;

    public static boolean preloadClasses() throws ClassNotFoundException {
        try {
            Class.forName("com.facebook.common.dextricks.classtracing.logger.ClassTracingLogger");
            Class.forName("com.facebook.common.dextricks.classtracing.logger.ClassTracingLoggerNativeHolder");
            Class.forName("com.facebook.common.dextricks.classtracing.logger.ClassTracingLoggerLite");
            Class.forName("com.facebook.common.dextricks.classid.ClassId");
            Class.forName("com.facebook.profilo.logger.api.ProfiloClassLoadTracer");
            return true;
        } catch (ClassNotFoundException e) {
            AbstractC16560id.A03(TAG, "Could not preload class", e);
            return false;
        }
    }

    public static synchronized void install(boolean z, ClassLoadsLoggingProvider classLoadsLoggingProvider) {
        String str;
        String str2;
        Object[] objArr;
        if (!AbstractC16520iV.A01) {
            AbstractC16560id.A01(TAG, "ClassTracingLogger not initialized, waiting for callback.");
            ClassLoadsTracer$$ExternalSyntheticLambda0 classLoadsTracer$$ExternalSyntheticLambda0 = new ClassLoadsTracer$$ExternalSyntheticLambda0(z);
            boolean z2 = ClassTracingLogger.A04;
            synchronized (ClassTracingLogger.class) {
                ClassTracingLogger.A00.add(classLoadsTracer$$ExternalSyntheticLambda0);
            }
        } else if (!z || preloadClasses()) {
            sTracingLoggerInitialized = true;
        } else {
            str = TAG;
            str2 = "Failed to install ClassLoadsTracer, could not preload class.";
            objArr = new Object[0];
            AbstractC16560id.A03(str, str2, objArr);
        }
        classLoadsLoggingProvider.addListener(sInstance);
        str = TAG;
        str2 = "Installed ClassLoadsTracer to %s.";
        objArr = new Object[]{classLoadsLoggingProvider};
        AbstractC16560id.A03(str, str2, objArr);
    }

    public static /* synthetic */ void lambda$install$0(boolean z, boolean z2) {
        String strA0Z;
        if (!z || preloadClasses()) {
            sTracingLoggerInitialized = z2;
            strA0Z = AbstractC10760Rg.A0Z("ClassTracingLogger initialized=", String.valueOf(sTracingLoggerInitialized));
        } else {
            strA0Z = "Failed to preload classes, could not initialize ClassTracingLogger.";
        }
        AbstractC16560id.A01(TAG, strA0Z);
    }

    @Override // com.facebook.common.dextricks.ClassLoadsListener
    public void onClassLoadBegin(String str) {
        if (sTracingLoggerInitialized) {
            if (ProfiloClassLoadTracer.sTracer != null) {
                ProfiloLogger.classLoadStart();
            }
            ClassTracingLogger.beginClassLoad(str);
        }
        mClassLoadingStats.incrementClassLoadsAttempted();
    }

    @Override // com.facebook.common.dextricks.ClassLoadsListener
    public void onClassLoaded(Class cls) {
        if (sTracingLoggerInitialized) {
            ClassTracingLogger.classLoaded(cls);
            if (ProfiloClassLoadTracer.sTracer != null) {
                ProfiloLogger.classLoadEnd(cls);
            }
        }
        boolean z = ClassCoverageLogger.A02;
        String name = cls.getName();
        if (!ClassCoverageLogger.A01.isEmpty() && name.startsWith(ClassCoverageLogger.A01)) {
            throw AnonymousClass001.A0q(AbstractC10760Rg.A0Z("Class load disallowed: ", name));
        }
        if (ClassCoverageLogger.A02) {
            ClassCoverageLogger.A00.add(name);
        }
        List list = ClassloadNameCollector.A00;
    }

    @Override // com.facebook.common.dextricks.ClassLoadsListener
    public void onClassNotFound(String str) {
        if (sTracingLoggerInitialized) {
            ClassTracingLogger.classNotFound();
            if (ProfiloClassLoadTracer.sTracer != null) {
                ProfiloLogger.classLoadFailed();
            }
        }
        mClassLoadingStats.incrementClassLoadsFailed();
    }

    public static synchronized void install(ClassLoadsLoggingProvider classLoadsLoggingProvider) {
        install(false, classLoadsLoggingProvider);
    }
}
