package p000X;

import android.content.Context;
import android.content.Intent;

/* renamed from: X.8BD */
/* loaded from: classes5.dex */
public final class C8BD {
    public final C273418w A00;
    public final C273418w A01;
    public final C273418w A02;
    public final C273418w A03;
    public final C273418w A04;
    public final C273418w A05;
    public final C1Ae A06;

    public C8BD(C1Ae c1Ae) {
        this.A06 = c1Ae;
        C273418w c273418wA03 = C273318u.A03(c1Ae.A00.A00, 66026);
        this.A03 = c273418wA03;
        this.A01 = C27791Ba.A00((Context) c273418wA03.A00.get(), 65619);
        this.A04 = C27791Ba.A00((Context) this.A03.A00.get(), 16843);
        this.A05 = C273518x.A00(16424);
        this.A02 = C273518x.A00(16736);
        this.A00 = C273518x.A00(16750);
    }

    public static final void A00(C8BD c8bd) {
        Intent intent = new Intent();
        intent.setAction(AnonymousClass000.A00(295));
        ((C49Y) C273418w.A0D(c8bd.A01)).Cur(intent);
    }
}
