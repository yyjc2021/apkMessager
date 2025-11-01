package com.facebook.mqtt.service;

/* loaded from: classes4.dex */
public interface MqttSubscribeListener {
    void onData(String str, byte[] bArr, long j);

    void onSubscriptionResponse(String str, boolean z, int i);
}
