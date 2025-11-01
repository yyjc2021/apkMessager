package p000X;

/* renamed from: X.8Da, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C174568Da implements InterfaceC22222Ahz {
    public C8DP A00;
    public C190688yP A01;
    public volatile boolean A02;

    @Override // p000X.InterfaceC22222Ahz
    public C190688yP BNK() {
        return this.A01;
    }

    @Override // p000X.InterfaceC22222Ahz
    public void C6u() {
    }

    @Override // p000X.InterfaceC22222Ahz
    public void D6K(C190688yP c190688yP) {
        this.A01 = c190688yP;
    }

    @Override // p000X.InterfaceC22222Ahz
    public void DBc(C8DP c8dp) {
        this.A00 = c8dp;
        this.A02 = true;
    }

    @Override // p000X.InterfaceC22222Ahz
    public void onFrameAvailable() {
        if (this.A00 == null || !this.A02) {
            return;
        }
        C8DP c8dp = this.A00;
        System.nanoTime();
        if (Thread.currentThread() == c8dp.A01) {
            c8dp.A03.A0I(this);
        } else {
            C8DP.A00(c8dp, this, 3);
        }
    }

    @Override // p000X.InterfaceC22222Ahz
    public void stop() {
        this.A00 = null;
        this.A02 = false;
    }
}
