package com.facebook.rtcactivity.common;

import com.facebook.jni.HybridData;
import p000X.C20050pB;
import p000X.C203819m2;

/* loaded from: classes5.dex */
public final class RtcActivityStartCallbackNative {
    public static final C203819m2 Companion = new C203819m2();
    public final HybridData mHybridData;

    static {
        C20050pB.loadLibrary("rtcactivity");
    }

    public RtcActivityStartCallbackNative(HybridData hybridData) {
        this.mHybridData = hybridData;
    }

    public final native void onActivityFinished();

    public native void sendActivityData(byte[] bArr);

    public native void sendActivityDataTransacted(byte[] bArr);
}
