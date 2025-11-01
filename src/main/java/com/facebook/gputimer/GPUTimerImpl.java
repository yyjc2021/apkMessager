package com.facebook.gputimer;

import com.facebook.jni.HybridData;
import p000X.C18960nH;
import p000X.C20050pB;
import p000X.C202099iO;

/* loaded from: classes5.dex */
public final class GPUTimerImpl {
    public static final C202099iO Companion = new C202099iO();
    public static final Class TAG = GPUTimerImpl.class;
    public final HybridData mHybridData = initHybrid();

    static {
        try {
            C20050pB.loadLibrary("gputimer-jni");
        } catch (UnsatisfiedLinkError e) {
            C18960nH.A08(GPUTimerImpl.class, "Failed to load: %s", e, "gputimer-jni");
        }
    }

    public static final native HybridData initHybrid();

    public native void beginFrame();

    public native void beginMarker(int i);

    public native int createTimerHandle(String str);

    public native void endFrame();

    public native void endMarker();
}
