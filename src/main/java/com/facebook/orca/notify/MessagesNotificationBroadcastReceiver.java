package com.facebook.orca.notify;

import android.content.Context;
import android.content.Intent;
import p000X.AbstractC24210xN;
import p000X.AbstractServiceC21140rA;
import p000X.AnonymousClass001;
import p000X.C0NL;

/* loaded from: classes7.dex */
public class MessagesNotificationBroadcastReceiver extends AbstractC24210xN {
    @Override // p000X.C0Mf
    public void A05(Context context, Intent intent, C0NL c0nl) {
        String action = intent.getAction();
        if (action != null) {
            Intent intentA08 = AnonymousClass001.A08(action);
            intentA08.setClass(context, MessagesNotificationService.class);
            intentA08.putExtra("notification", intent.getParcelableExtra("notification"));
            AbstractServiceC21140rA.A01(context, intentA08, MessagesNotificationService.class);
        }
    }
}
