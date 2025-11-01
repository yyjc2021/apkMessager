package com.facebook.push.mqtt.ipc;

import android.os.IInterface;

/* loaded from: classes11.dex */
public interface MqttPubAckCallback extends IInterface {
    void C4S(int i, String str);

    void CNA(int i);

    void onSuccess(int i);
}
