package com.facebook.realtime.mqttprotocol;

import com.facebook.jni.HybridData;
import p000X.C20050pB;

/* loaded from: classes4.dex */
public class PublishCallback {
    public final HybridData mHybridData;

    static {
        C20050pB.loadLibrary("mqttprotocol-jni");
    }

    public PublishCallback(HybridData hybridData) {
        this.mHybridData = hybridData;
    }

    public native void onFailure();

    public native void onSuccess(double d);
}
