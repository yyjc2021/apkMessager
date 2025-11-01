package com.facebook.bugreporter.core.scheduler;

import android.content.Context;
import android.content.Intent;
import p000X.AbstractC22520tV;
import p000X.AbstractC93754aD;
import p000X.C0NL;
import p000X.C24750yX;
import p000X.C273318u;
import p000X.C273418w;
import p000X.C48014Ms6;
import p000X.ECH;
import p000X.RunnableC49980O7a;

/* loaded from: classes9.dex */
public final class AlarmsBroadcastReceiver extends AbstractC22520tV {
    public final C273418w A00 = C273318u.A00(131585);

    @Override // p000X.C0Mf
    public void A05(Context context, Intent intent, C0NL c0nl) {
        C24750yX.A0G(context, 0);
        AbstractC93754aD.A13(context);
        C48014Ms6 c48014Ms6 = (C48014Ms6) C273418w.A0D(this.A00);
        C24750yX.A0C(ECH.A0p(c48014Ms6.A02).submit(new RunnableC49980O7a(c48014Ms6)));
    }
}
