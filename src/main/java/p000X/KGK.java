package p000X;

/* loaded from: classes8.dex */
public final class KGK implements C4FA {
    public static final KGK A00 = new KGK();

    @Override // p000X.C4FA
    public boolean BX5(C4FA c4fa) {
        return AbstractC114055Wq.A00(this, c4fa);
    }

    @Override // p000X.C4FA
    public C2HS Bdb(C2HH c2hh, long j) {
        C24750yX.A0G(c2hh, 0);
        int iA00 = C0CS.A00(c2hh.A00.A04, 60.0f);
        int iMin = iA00;
        if (C49502Gb.A08(j)) {
            iMin = C49502Gb.A01(j);
        } else if (C49502Gb.A06(j)) {
            iMin = Math.min(C49502Gb.A01(j), iA00);
        }
        if (C49502Gb.A07(j)) {
            iA00 = C49502Gb.A00(j);
        } else if (C49502Gb.A05(j)) {
            iA00 = Math.min(C49502Gb.A00(j), iA00);
        }
        return new C2HS(null, C2HJ.A00(iMin, iA00));
    }

    @Override // p000X.C4BZ
    public /* bridge */ /* synthetic */ boolean isEquivalentTo(Object obj) {
        return AbstractC114055Wq.A00(this, (C4FA) obj);
    }
}
