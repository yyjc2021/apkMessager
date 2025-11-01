package com.facebook.contacts.service;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import p000X.AbstractC22510tT;
import p000X.AbstractServiceC21140rA;
import p000X.C0NL;

/* loaded from: classes9.dex */
public class ContactLocaleChangeReceiver extends AbstractC22510tT {
    @Override // p000X.C0Mf
    public final void A05(Context context, Intent intent, C0NL c0nl) {
        Intent intent2 = new Intent(intent);
        intent2.setComponent(new ComponentName(context, (Class<?>) ContactLocaleChangeService.class));
        AbstractServiceC21140rA.A01(context, intent2, ContactLocaleChangeService.class);
    }
}
