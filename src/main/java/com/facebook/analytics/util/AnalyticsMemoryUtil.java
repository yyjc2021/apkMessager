package com.facebook.analytics.util;

import p000X.C20050pB;

/* loaded from: classes9.dex */
public final class AnalyticsMemoryUtil {
    static {
        C20050pB.loadLibrary("analyticsutil-jni");
    }

    public static native String[] getLoadedLibraries();

    public static native long getPeakRss();
}
