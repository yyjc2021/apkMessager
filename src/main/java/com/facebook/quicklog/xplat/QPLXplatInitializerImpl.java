package com.facebook.quicklog.xplat;

import com.facebook.jni.HybridData;
import com.facebook.quicklog.QuickPerformanceLoggerGKs;
import com.facebook.xanalytics.XAnalyticsHolder;
import p000X.C20050pB;
import p000X.C29891Lh;

/* loaded from: classes2.dex */
public final class QPLXplatInitializerImpl {
    public static final C29891Lh Companion = new C29891Lh();
    public final HybridData mHybridData = initHybrid();

    static {
        C20050pB.loadLibrary("perfloggerxplat_init");
    }

    public static final native HybridData initHybrid();

    public static final native void onConfigBeenUpdatedNative();

    public static final native void setReleaseFlagsNative(QuickPerformanceLoggerGKs quickPerformanceLoggerGKs);

    public static final native void setupNativeQPLWithXAnalyticsHolder(XAnalyticsHolder xAnalyticsHolder);
}
