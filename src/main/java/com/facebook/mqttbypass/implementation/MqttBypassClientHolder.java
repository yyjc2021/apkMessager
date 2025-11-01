package com.facebook.mqttbypass.implementation;

import com.facebook.jni.HybridData;
import com.facebook.mqttbypass.IMqttBypassClientHolder;
import p000X.C20050pB;
import p000X.C3EL;

/* loaded from: classes2.dex */
public final class MqttBypassClientHolder extends IMqttBypassClientHolder {
    public static final C3EL Companion = new C3EL();

    static {
        C20050pB.loadLibrary("mqttbypass-jni");
    }

    public static final native HybridData initHybrid(MqttBypassConfig mqttBypassConfig);

    @Override // com.facebook.mqttbypass.IMqttBypassClientHolder
    public native void blockConnectionCreationNative();

    @Override // com.facebook.mqttbypass.IMqttBypassClientHolder
    public native void permitConnectionCreationNative();
}
