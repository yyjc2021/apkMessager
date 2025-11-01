package com.facebook.common.frameratelimiter;

/* loaded from: classes5.dex */
public final class FrameRateLimiterNative {
    public static final FrameRateLimiterNative INSTANCE = new FrameRateLimiterNative();
    public static final int[] METRIC_RET = new int[9];
    public static final Object LOCK = new Object();

    public static final native boolean nativeDisable();

    public static final native boolean nativeEnable();

    public static final native void nativeEndCriticalSection();

    public static final native boolean nativeForceFastHook();

    public static final native boolean nativeGetStateMetrics(int[] iArr);

    public static final native boolean nativeIsCurrentlyLimiting();

    public static final native void nativeStartCriticalSection();

    public static final native boolean nativeStartLimiting(boolean z, int i, boolean z2, boolean z3, int i2, int i3, boolean z4, int i4, int i5, boolean z5, String str);

    public static final void notifyFpsTurnedOff() {
    }

    public static final void notifyFpsTurnedOn() {
    }
}
