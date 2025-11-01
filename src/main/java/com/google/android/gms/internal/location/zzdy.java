package com.google.android.gms.internal.location;

import com.google.android.gms.location.zzz;
import p000X.C0DX;
import p000X.MTA;
import p000X.O2Q;
import p000X.O3C;
import p000X.OSP;
import p000X.RunnableC49965O6c;
import redex.C$StoreFenceHelper;

/* loaded from: classes9.dex */
public final class zzdy extends zzb implements zzz {
    public OSP A00;

    public zzdy() {
        super("com.google.android.gms.location.ILocationListener");
        C0DX.A09(7030756, C0DX.A03(1900924458));
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
    }

    @Override // com.google.android.gms.location.zzz
    public final void DO9() {
        MTA mta;
        int iA03 = C0DX.A03(1962528958);
        O3C o3c = (O3C) this.A00;
        synchronized (o3c) {
            mta = o3c.A00;
        }
        O2Q o2q = new O2Q(this);
        RunnableC49965O6c runnableC49965O6c = new RunnableC49965O6c();
        runnableC49965O6c.A01 = mta;
        runnableC49965O6c.A00 = o2q;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        mta.A00.execute(runnableC49965O6c);
        C0DX.A09(-566608742, iA03);
    }
}
