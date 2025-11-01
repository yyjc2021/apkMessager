package com.facebook.errorreporting.lacrima.detector.broadcast;

import android.content.Context;
import android.content.Intent;
import p000X.AbstractC22500tS;
import p000X.AbstractC22510tT;
import p000X.AnonymousClass001;
import p000X.C0FU;
import p000X.C0NL;
import p000X.C19740oc;
import p000X.C22800u2;

/* loaded from: classes.dex */
public class ProtectedLockScreenBroadcastReceiver extends AbstractC22510tT {
    @Override // p000X.C0Mf
    public void A05(Context context, Intent intent, C0NL c0nl) {
        C19740oc c19740oc;
        C22800u2 c22800u2A0C;
        C19740oc c19740oc2;
        C22800u2 c22800u2A0C2;
        if (C0FU.A00(intent.getAction(), "android.intent.action.SCREEN_OFF") && (c19740oc2 = AbstractC22500tS.A00) != null && (c22800u2A0C2 = AnonymousClass001.A0C(c19740oc2)) != null) {
            c22800u2A0C2.A06(false);
        }
        if (!C0FU.A00(intent.getAction(), "android.intent.action.SCREEN_ON") || (c19740oc = AbstractC22500tS.A00) == null || (c22800u2A0C = AnonymousClass001.A0C(c19740oc)) == null) {
            return;
        }
        c22800u2A0C.A06(true);
    }
}
