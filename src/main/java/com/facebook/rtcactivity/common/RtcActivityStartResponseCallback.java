package com.facebook.rtcactivity.common;

import com.facebook.jni.HybridData;
import p000X.C20050pB;
import p000X.C203829m3;

/* loaded from: classes5.dex */
public final class RtcActivityStartResponseCallback {
    public static final C203829m3 Companion = new C203829m3();
    public final HybridData mHybridData;

    static {
        C20050pB.loadLibrary("rtcactivity");
    }

    public RtcActivityStartResponseCallback(HybridData hybridData) {
        this.mHybridData = hybridData;
    }

    public native void abort();

    public native void readyToStart();

    public native void readyToStartWithFeatures(Iterable iterable);
}
