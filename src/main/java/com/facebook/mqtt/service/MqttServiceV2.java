package com.facebook.mqtt.service;

import p000X.AbstractServiceC24500xv;
import p000X.AnonymousClass001;
import p000X.C02S;
import p000X.C18960nH;

/* loaded from: classes2.dex */
public final class MqttServiceV2 extends AbstractServiceC24500xv {
    public final String A00;

    public MqttServiceV2() {
        String str;
        if (C02S.A07 != null) {
            str = "com.facebook.push.mqtt.service.xplat.MqttXplatServiceDelegate";
        } else {
            StringBuilder sbA0k = AnonymousClass001.A0k();
            sbA0k.append("No xplat service delegate for ");
            sbA0k.append((Object) null);
            C18960nH.A0E("MqttServiceV2", AnonymousClass001.A0e(". Mqtt will not run without a delegate", sbA0k));
            str = "com.facebook.mqtt.service.NoOpDelegate";
        }
        this.A00 = str;
    }

    @Override // p000X.AbstractServiceC24500xv
    public String A02() {
        return this.A00;
    }
}
