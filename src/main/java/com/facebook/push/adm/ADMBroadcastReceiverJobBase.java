package com.facebook.push.adm;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import com.amazon.device.messaging.ADMMessageHandlerJobBase;
import java.util.concurrent.atomic.AtomicInteger;
import p000X.AbstractC58892l4;
import p000X.C0T3;
import p000X.C18960nH;
import p000X.C18N;
import p000X.C24750yX;

/* loaded from: classes9.dex */
public class ADMBroadcastReceiverJobBase extends ADMMessageHandlerJobBase {
    static {
        try {
            Class.forName("com.amazon.device.messaging.ADMMessageHandlerJobBase");
        } catch (ClassNotFoundException e) {
            C18960nH.A0H("ADMBroadcastReceiverJobBase", "ADMMessageHandlerJobBase is not available. Need to fall back to legacy implementation", e);
        }
    }

    public void onMessage(Context context, Intent intent) {
        AtomicInteger atomicInteger = AbstractC58892l4.A01;
        C24750yX.A0G(context, 0);
        Bundle extras = intent.getExtras();
        Intent intentA0E = C18N.A0E(context, ADMJobIntentService.class);
        intentA0E.setAction("message_received");
        intentA0E.putExtra("bundle", extras);
        C0T3.A00(context, intentA0E, ADMJobIntentService.class, 1020);
    }

    public void onRegistered(Context context, String str) {
        AtomicInteger atomicInteger = AbstractC58892l4.A01;
        C24750yX.A0G(context, 0);
        Intent intentA0E = C18N.A0E(context, ADMService.class);
        intentA0E.setAction("registration");
        intentA0E.putExtra("registration_id", str);
        C0T3.A00(context, intentA0E, ADMJobIntentService.class, 1020);
    }

    public void onRegistrationError(Context context, String str) {
        AtomicInteger atomicInteger = AbstractC58892l4.A01;
        C24750yX.A0G(context, 0);
        Intent intentA0E = C18N.A0E(context, ADMJobIntentService.class);
        intentA0E.setAction("registration_error");
        intentA0E.putExtra("registration_error_id", str);
        C0T3.A00(context, intentA0E, ADMJobIntentService.class, 1020);
    }

    public void onUnregistered(Context context, String str) {
        AtomicInteger atomicInteger = AbstractC58892l4.A01;
        C24750yX.A0G(context, 0);
    }
}
