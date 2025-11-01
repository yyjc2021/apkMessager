package p000X;

/* renamed from: X.Tco, reason: case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C58796Tco implements InterfaceC22222Ahz {
    public long A00;
    public C8DP A01;
    public Long A02;
    public C190688yP A03;
    public volatile boolean A06;
    public volatile boolean A07 = false;
    public final C58525TKw A05 = new C58525TKw(this);
    public final TM5 A04 = TM5.A01;

    @Override // p000X.InterfaceC22222Ahz
    public C190688yP BNK() {
        return this.A03;
    }

    @Override // p000X.InterfaceC22222Ahz
    public void C6u() {
        this.A04.A00(this.A05);
    }

    @Override // p000X.InterfaceC22222Ahz
    public void D6K(C190688yP c190688yP) {
        this.A03 = c190688yP;
    }

    @Override // p000X.InterfaceC22222Ahz
    public void DBc(C8DP c8dp) {
        this.A07 = false;
        this.A06 = true;
        this.A01 = c8dp;
        this.A04.A00(this.A05);
    }

    @Override // p000X.InterfaceC22222Ahz
    public void onFrameAvailable() {
    }

    @Override // p000X.InterfaceC22222Ahz
    public void stop() {
        this.A07 = true;
        this.A06 = false;
    }
}
