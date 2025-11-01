package com.facebook.push.adm;

import android.content.Intent;
import android.os.Bundle;
import com.amazon.device.messaging.ADMMessageHandlerBase;
import p000X.C0T3;
import p000X.C18N;

/* loaded from: classes9.dex */
public class ADMBroadcastReceiver extends ADMMessageHandlerBase {
    public ADMBroadcastReceiver(String str) {
        super(str);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void onMessage(Intent intent) {
        Bundle extras = intent.getExtras();
        Intent intentA0E = C18N.A0E(this, ADMJobIntentService.class);
        intentA0E.setAction("message_received");
        intentA0E.putExtra("bundle", extras);
        C0T3.A00(this, intentA0E, ADMJobIntentService.class, 1020);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void onRegistered(String str) {
        Intent intentA0E = C18N.A0E(this, ADMService.class);
        intentA0E.setAction("registration");
        intentA0E.putExtra("registration_id", str);
        startService(intentA0E);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void onRegistrationError(String str) {
        Intent intentA0E = C18N.A0E(this, ADMService.class);
        intentA0E.setAction("registration_error");
        intentA0E.putExtra("registration_error_id", str);
        startService(intentA0E);
    }

    public void onUnregistered(String str) {
    }

    public ADMBroadcastReceiver() {
        super(ADMBroadcastReceiver.class.getName());
    }
}
