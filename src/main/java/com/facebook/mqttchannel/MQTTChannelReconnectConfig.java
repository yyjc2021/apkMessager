package com.facebook.mqttchannel;

import com.facebook.jni.HybridData;
import p000X.C20050pB;

/* loaded from: classes9.dex */
public abstract class MQTTChannelReconnectConfig {
    public final HybridData mHybridData;

    static {
        C20050pB.loadLibrary("mqttchannel");
    }

    public static native HybridData initHybrid(int i, int i2, int i3, int i4, int i5, int i6, boolean z);
}
