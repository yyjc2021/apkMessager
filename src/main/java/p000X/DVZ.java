package p000X;

/* loaded from: classes6.dex */
public final class DVZ implements C4FA {
    public final long A00;
    public final long A01;

    public DVZ(int i, int i2) {
        this.A01 = i | 9221401712017801216L;
        this.A00 = i2 | 9221401712017801216L;
    }

    @Override // p000X.C4FA
    /* renamed from: BX5 */
    public boolean isEquivalentTo(C4FA c4fa) {
        return AbstractC22359AkK.A1Z(c4fa, this);
    }

    @Override // p000X.C4FA
    public C2HS Bdb(C2HH c2hh, long j) {
        C24750yX.A0G(c2hh, 0);
        return AbstractC22356AkH.A0b(C2HI.A02(C2H6.A00(c2hh.BAl(), this.A01), j, C2H6.A00(c2hh.BAl(), this.A00)));
    }

    @Override // p000X.C4BZ
    public /* bridge */ /* synthetic */ boolean isEquivalentTo(Object obj) {
        return AbstractC22359AkK.A1Z(obj, this);
    }
}
