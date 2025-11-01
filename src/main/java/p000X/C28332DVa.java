package p000X;

/* renamed from: X.DVa, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C28332DVa implements C4FA {
    public final long A00;
    public final long A01;

    public C28332DVa(long j, long j2) {
        this.A01 = j;
        this.A00 = j2;
    }

    @Override // p000X.C4FA
    /* renamed from: BX5 */
    public boolean isEquivalentTo(C4FA c4fa) {
        return AbstractC22359AkK.A1Z(c4fa, this);
    }

    @Override // p000X.C4FA
    public C2HS Bdb(C2HH c2hh, long j) {
        C24750yX.A0G(c2hh, 0);
        return AbstractC22362AkN.A0n(c2hh, C2H6.A00(c2hh.BAl(), this.A01), this.A00);
    }

    @Override // p000X.C4BZ
    public /* bridge */ /* synthetic */ boolean isEquivalentTo(Object obj) {
        return AbstractC22359AkK.A1Z(obj, this);
    }
}
