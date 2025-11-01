package com.facebook.mqttlite;

import android.content.Intent;
import p000X.AbstractC07770Ce;
import p000X.AbstractServiceC24500xv;
import p000X.C0DX;
import p000X.C0QE;

/* loaded from: classes.dex */
public class MqttService extends AbstractServiceC24500xv {
    @Override // p000X.AbstractServiceC24500xv
    public String A02() {
        return "com.facebook.mqttlite.MqttServiceDelegate";
    }

    @Override // p000X.AbstractServiceC24500xv, android.app.Service
    public int onStartCommand(Intent intent, int i, int i2) {
        int iA01 = AbstractC07770Ce.A01(this, -2102351232);
        int iA04 = C0DX.A04(-1774946580);
        super.onStartCommand(intent, i, i2);
        if (C0QE.A01(getApplicationContext())) {
            C0DX.A0A(2077879395, iA04);
            AbstractC07770Ce.A03(-1045700754, iA01);
            return 3;
        }
        C0DX.A0A(1040487802, iA04);
        AbstractC07770Ce.A03(1314168836, iA01);
        return 1;
    }
}
