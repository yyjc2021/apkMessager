package com.facebook.omnistore.mqtt;

import com.facebook.rti.mqtt.protocol.messages.SubscribeTopic;
import com.google.common.collect.ImmutableMap;
import p000X.C0C1;
import p000X.C0RG;
import p000X.C24750yX;
import p000X.C26O;
import p000X.C473226f;
import p000X.InterfaceC89244Ed;

/* loaded from: classes2.dex */
public final class OmnistoreMqttTopicsSetProvider implements InterfaceC89244Ed {
    public static final C473226f Companion = new C473226f();
    public static final String OMNISTORE_SYNC_LOW_PRI_TOPIC = "/t_omnistore_sync_low_pri";
    public static final String OMNISTORE_SYNC_TOPIC = "/t_omnistore_sync";

    public static final boolean isOmnistoreTopic(String str) {
        C24750yX.A0G(str, 0);
        return OMNISTORE_SYNC_TOPIC.equals(str) || OMNISTORE_SYNC_LOW_PRI_TOPIC.equals(str);
    }

    @Override // p000X.InterfaceC89244Ed
    public ImmutableMap get() {
        int iA00 = C0C1.A00(C0RG.A01);
        SubscribeTopic subscribeTopic = new SubscribeTopic(OMNISTORE_SYNC_TOPIC, iA00);
        C26O c26o = C26O.A02;
        ImmutableMap immutableMapM425of = ImmutableMap.m425of((Object) subscribeTopic, (Object) c26o, (Object) new SubscribeTopic(OMNISTORE_SYNC_LOW_PRI_TOPIC, iA00), (Object) c26o);
        C24750yX.A0C(immutableMapM425of);
        return immutableMapM425of;
    }
}
