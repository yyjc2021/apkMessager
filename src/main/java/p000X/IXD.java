package p000X;

/* loaded from: classes8.dex */
public final class IXD extends C4BD {
    public int A00;
    public C1GB A01;
    public C41681s6 A02;
    public C2G5 A03;
    public C20H A04;

    @Override // p000X.C4BD
    public /* bridge */ /* synthetic */ InterfaceC88704Bn A03() {
        C41681s6 c41681s6 = this.A02;
        return C23g.A00(this.A01, c41681s6, this.A03, this, this.A04, "LithoResolveTreeFuture", this.A00, A02());
    }

    @Override // p000X.C4BD
    public /* bridge */ /* synthetic */ InterfaceC88704Bn A04(InterfaceC88704Bn interfaceC88704Bn) {
        C2G5 c2g5 = (C2G5) interfaceC88704Bn;
        if (c2g5 != null) {
            return C23g.A01(c2g5, null);
        }
        throw C18N.A0j();
    }

    @Override // p000X.C4BD
    public String A05() {
        return "LithoResolveTreeFuture";
    }

    @Override // p000X.C4BD
    public boolean A07(C4BD c4bd) {
        if (!(c4bd instanceof IXD)) {
            return false;
        }
        IXD ixd = (IXD) c4bd;
        return this.A01.mId == ixd.A01.mId && this.A02.A07 == ixd.A02.A07;
    }
}
