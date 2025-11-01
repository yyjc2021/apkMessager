package com.facebook.omnistore.mqtt;

import dalvik.annotation.optimization.NeverInline;
import p000X.C24750yX;
import p000X.C272118f;
import p000X.InterfaceC76233en;

/* loaded from: classes4.dex */
public final class OmnistoreMqttPushHandler implements InterfaceC76233en {
    public final FacebookOmnistoreMqtt facebookOmnistoreMqtt = (FacebookOmnistoreMqtt) C272118f.A01(66616);

    @NeverInline
    public OmnistoreMqttPushHandler() {
    }

    @Override // p000X.InterfaceC76233en
    public String getHandlerName() {
        return "OmnistoreMqttPushHandler";
    }

    @Override // p000X.InterfaceC76233en
    public void onMessage(String str, byte[] bArr, int i, long j, Long l) {
        C24750yX.A0G(str, 0);
        C24750yX.A0G(bArr, 1);
        if (OmnistoreMqttTopicsSetProvider.OMNISTORE_SYNC_TOPIC.equals(str) || OmnistoreMqttTopicsSetProvider.OMNISTORE_SYNC_LOW_PRI_TOPIC.equals(str)) {
            this.facebookOmnistoreMqtt.handleOmnistoreSyncMessage(bArr);
        }
    }
}
