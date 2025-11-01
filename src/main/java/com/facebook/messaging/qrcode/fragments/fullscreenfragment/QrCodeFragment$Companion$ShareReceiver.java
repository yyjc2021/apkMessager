package com.facebook.messaging.qrcode.fragments.fullscreenfragment;

import android.content.BroadcastReceiver;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.os.Parcelable;
import p000X.AbstractC272018e;
import p000X.C07950Cz;
import p000X.C0DX;
import p000X.C18M;
import p000X.C18O;
import p000X.C24750yX;
import p000X.C273418w;
import p000X.C62112rg;
import p000X.GLO;

/* loaded from: classes7.dex */
public final class QrCodeFragment$Companion$ShareReceiver extends BroadcastReceiver {
    @Override // android.content.BroadcastReceiver
    public void onReceive(Context context, Intent intent) {
        String packageName;
        int i;
        ComponentName componentName;
        int iA01 = C0DX.A01(1773343743);
        C24750yX.A0I(context, intent);
        if (C07950Cz.A03().A04(context, intent, this)) {
            GLO glo = (GLO) AbstractC272018e.A05(99091);
            String stringExtra = intent.getStringExtra("hash");
            Parcelable parcelableExtra = intent.getParcelableExtra("android.intent.extra.CHOSEN_COMPONENT");
            if (!(parcelableExtra instanceof ComponentName) || (componentName = (ComponentName) parcelableExtra) == null || (packageName = componentName.getPackageName()) == null) {
                packageName = "";
            }
            if (stringExtra == null) {
                stringExtra = "";
            }
            C62112rg c62112rgA0A = C18O.A0A(C273418w.A03(glo.A00), C18M.A00(577));
            if (c62112rgA0A.isSampled()) {
                c62112rgA0A.A7f("qr_unique_id", stringExtra);
                c62112rgA0A.A7f("share_target", packageName);
                c62112rgA0A.Beo();
            }
            i = 1897098661;
        } else {
            i = -1739069058;
        }
        C0DX.A0D(i, iA01, intent);
    }
}
