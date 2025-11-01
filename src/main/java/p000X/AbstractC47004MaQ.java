package p000X;

import redex.C$StoreFenceHelper;

/* renamed from: X.MaQ, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public abstract class AbstractC47004MaQ {
    public static NMA A00(NMA nma, int i, int i2) {
        if (nma == null) {
            return null;
        }
        C46922MWl c46922MWl = new C46922MWl();
        c46922MWl.A01 = i;
        c46922MWl.A00 = i2;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        if (nma.A03 == null) {
            return nma;
        }
        synchronized (nma) {
            C06A c06a = nma.A02;
            LNB lnb = new LNB("type");
            lnb.A00 = c46922MWl;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            c06a.put("type", lnb);
        }
        return nma;
    }
}
