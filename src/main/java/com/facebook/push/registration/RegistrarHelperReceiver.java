package com.facebook.push.registration;

import android.content.Context;
import android.content.Intent;
import p000X.AbstractC93724aA;
import p000X.AbstractServiceC21140rA;
import p000X.C0LS;
import p000X.C0NL;
import p000X.C18960nH;

/* loaded from: classes7.dex */
public class RegistrarHelperReceiver extends C0LS {
    @Override // p000X.C0Mf
    public void A05(Context context, Intent intent, C0NL c0nl) {
        if (intent != null) {
            String action = intent.getAction();
            if ((AbstractC93724aA.A00(1046).equals(action) || "com.facebook.push.registration.ACTION_TOKEN_REQUEST_RETRY_GCM".equals(action) || "com.facebook.push.registration.ACTION_TOKEN_REQUEST_RETRY_FBNS".equals(action)) && intent.hasExtra("serviceType")) {
                Intent intent2 = new Intent(intent);
                intent2.setClass(context, RegistrarHelperService.class);
                AbstractServiceC21140rA.A01(context, intent2, RegistrarHelperService.class);
                return;
            }
        }
        C18960nH.A0C(RegistrarHelperReceiver.class, "Incorrect intent %s", intent);
    }
}
