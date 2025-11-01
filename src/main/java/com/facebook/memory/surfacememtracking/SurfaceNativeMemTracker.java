package com.facebook.memory.surfacememtracking;

import com.facebook.jni.HybridData;
import p000X.C20050pB;

/* loaded from: classes5.dex */
public abstract class SurfaceNativeMemTracker {
    public HybridData mHybridData;

    static {
        C20050pB.loadLibrary("surfacenativemem");
    }

    private native void getAccumulatedAndMaxSizeAndMaybeStopTrackingSurface(int i, boolean z, Object obj);

    private native int getAllocatorLibrary();

    public static native HybridData initHybrid(int i, int i2, int i3);

    private native int setCurrentSurface(int i);

    private native void startTracking();

    private native long stopCurrentTag();

    private native void stopTracking();

    public native void getMapStats(Object obj);
}
