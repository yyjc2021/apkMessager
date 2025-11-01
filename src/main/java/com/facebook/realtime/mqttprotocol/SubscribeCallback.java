package com.facebook.realtime.mqttprotocol;

import com.facebook.jni.HybridData;
import p000X.C20050pB;

/* loaded from: classes4.dex */
public class SubscribeCallback {
    public final HybridData mHybridData;

    static {
        C20050pB.loadLibrary("mqttprotocol-jni");
    }

    public SubscribeCallback(HybridData hybridData) {
        this.mHybridData = hybridData;
    }

    public native void onConnected();

    public native void onConnecting();

    public native void onDisconnected();

    public native void onResponse(byte[] bArr);
}
