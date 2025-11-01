package p000X;

/* renamed from: X.A9b, reason: case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C21119A9b implements InterfaceC22086AfT {
    public final /* synthetic */ InterfaceC22013AeB A00;
    public final /* synthetic */ C52667PrK A01;
    public final /* synthetic */ InterfaceC22228Ai6 A02;
    public final /* synthetic */ C8E4 A03;

    public C21119A9b(InterfaceC22013AeB interfaceC22013AeB, C52667PrK c52667PrK, InterfaceC22228Ai6 interfaceC22228Ai6, C8E4 c8e4) {
        this.A03 = c8e4;
        this.A02 = interfaceC22228Ai6;
        this.A00 = interfaceC22013AeB;
        this.A01 = c52667PrK;
    }

    @Override // p000X.InterfaceC22086AfT
    public void onError(Throwable th) {
        C8E4 c8e4 = this.A03;
        c8e4.A0C = this.A02;
        c8e4.A06(new C9TU(th));
        this.A00.C61();
    }

    @Override // p000X.InterfaceC22086AfT
    public void onSuccess() throws InterruptedException {
        C8E4 c8e4 = this.A03;
        if (c8e4.A08.BXU(118)) {
            c8e4.A0C = this.A02;
        }
        c8e4.A09(this.A00, this.A01, this.A02);
    }
}
