package com.facebook.xapp.messaging.clockskew;

import android.content.Context;
import android.content.Intent;
import android.provider.Settings;
import p000X.AbstractC93744aC;
import p000X.C02P;
import p000X.C0M4;
import p000X.C1068650b;
import p000X.C182788iw;
import p000X.C18N;
import p000X.C271818c;
import p000X.HBZ;
import p000X.L7A;

/* renamed from: com.facebook.xapp.messaging.clockskew.ClockSkewChecker$ClockSkewCheckerOnInitBroadcastReceiverRegistration */
/* loaded from: classes7.dex */
public final class C0372x69b2e8f6 extends L7A {
    public final C0M4 A00;
    public final C0M4 A01;
    public final C0M4 A02;
    public final C0M4 A03;
    public final C0M4 A04;

    public C0372x69b2e8f6() {
        super(C271818c.A00(9), C271818c.A00(100838));
        this.A01 = C271818c.A00(100838);
        this.A04 = C271818c.A00(131141);
        this.A00 = AbstractC93744aC.A0I(49239);
        this.A02 = C271818c.A00(66542);
        this.A03 = C271818c.A00(65728);
    }

    @Override // p000X.L7A
    public /* bridge */ /* synthetic */ void A01(Context context, Intent intent, Object obj) {
        if (this.A04.get() == C02P.A0Q) {
            boolean z = Settings.Global.getInt(((C1068650b) this.A00.get()).A02, "auto_time", 0) != 0;
            C182788iw c182788iw = (C182788iw) this.A02.get();
            if (z) {
                c182788iw.A00(0L);
                return;
            }
            long jNow = c182788iw.A06.now() - c182788iw.A03.now();
            c182788iw.A00(c182788iw.A01 + (jNow - c182788iw.A00));
            c182788iw.A00 = jNow;
            C18N.A14(this.A03).execute(new HBZ(this));
        }
    }
}
