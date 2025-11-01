package com.facebook.mqtt.service.ipc;

import android.os.IInterface;

/* loaded from: classes3.dex */
public interface IMqttXplatService extends IInterface {
    boolean AHm(long j);

    int Ag2();

    int Cjm(IMqttPublishListener iMqttPublishListener, String str, byte[] bArr, int i);

    int Cjn(String str, byte[] bArr, int i, long j);

    int Cjo(IMqttPublishExtListener iMqttPublishExtListener, String str, byte[] bArr, int i);

    boolean isConnected();

    boolean isConnectedOrConnecting();

    boolean verifyAuthToken(String str);
}
