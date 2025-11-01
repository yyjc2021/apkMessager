package com.facebook.memorytimeline.renderthread;

import p000X.C20050pB;

/* loaded from: classes9.dex */
public class RenderThreadStatsMemoryTimelineMetricSource$NativeImpl {
    static {
        C20050pB.loadLibrary("renderthread");
    }

    public static native String nativeGetNativeRenderThreadStats(int i);
}
