package com.facebook.push.mqtt.service;

import android.content.Intent;
import p000X.AbstractServiceC44822L7e;
import p000X.C0M4;
import p000X.C271818c;
import p000X.C273618z;
import p000X.C45X;

/* loaded from: classes2.dex */
public class MqttPushHelperService extends AbstractServiceC44822L7e {
    public final C0M4 A00;
    public final C0M4 A01;

    public MqttPushHelperService() {
        super(MqttPushHelperService.class.getSimpleName());
        this.A01 = C271818c.A00(16644);
        this.A00 = C271818c.A00(67309);
    }

    @Override // p000X.AbstractServiceC44822L7e
    public void A08() {
    }

    @Override // p000X.AbstractServiceC44822L7e
    public void A09(Intent intent) {
        ((C273618z) this.A00.get()).A02();
        ((C45X) this.A01.get()).init();
    }
}
