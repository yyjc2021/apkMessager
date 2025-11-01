package com.facebook.mqttbypass;

import com.facebook.jni.HybridData;
import p000X.C20050pB;

/* loaded from: classes3.dex */
public abstract class IMqttBypassClientHolder {
    public final HybridData mHybridData;

    static {
        C20050pB.loadLibrary("mqttbypass-interface-jni");
    }

    public IMqttBypassClientHolder(HybridData hybridData) {
        this.mHybridData = hybridData;
    }

    public abstract void blockConnectionCreationNative();

    public abstract void permitConnectionCreationNative();
}
