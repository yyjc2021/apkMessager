package p000X;

/* loaded from: classes8.dex */
public final class IXC extends C4BD {
    public int A00;
    public long A01;
    public C2HB A02;
    public C2G5 A03;

    @Override // p000X.C4BD
    public /* bridge */ /* synthetic */ InterfaceC88704Bn A03() {
        C2G5 c2g5 = this.A03;
        long j = this.A01;
        int i = this.A00;
        int iA02 = A02();
        C20H c20h = new C20H(c2g5.A07);
        C2HB c2hb = this.A02;
        return AbstractC49572Gi.A00(c2hb != null ? c2hb.A09.A07 : null, c2hb, c2g5, this, c20h, i, iA02, j);
    }

    @Override // p000X.C4BD
    public /* bridge */ /* synthetic */ InterfaceC88704Bn A04(InterfaceC88704Bn interfaceC88704Bn) {
        throw AnonymousClass001.A0q("LithoLayoutTreeFuture cannot be resumed.");
    }

    @Override // p000X.C4BD
    public String A05() {
        return "LithoLayoutTreeFuture";
    }

    @Override // p000X.C4BD
    public boolean A07(C4BD c4bd) {
        if (!(c4bd instanceof IXC)) {
            return false;
        }
        long j = this.A01;
        IXC ixc = (IXC) c4bd;
        long j2 = ixc.A01;
        C49502Gb c49502Gb = C49502Gb.$redex_init_class;
        return j == j2 && C24750yX.areEqual(this.A03, ixc.A03);
    }
}
