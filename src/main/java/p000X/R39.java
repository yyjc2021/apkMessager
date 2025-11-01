package p000X;

/* loaded from: classes10.dex */
public final class R39 implements InterfaceC22161Agp {
    public final /* synthetic */ R6D A00;

    public R39(R6D r6d) {
        this.A00 = r6d;
    }

    @Override // p000X.InterfaceC22161Agp
    public C8DN Akx() {
        InterfaceC55992Rtt interfaceC55992Rtt = this.A00.A03;
        if (interfaceC55992Rtt != null) {
            return interfaceC55992Rtt.Akx();
        }
        return null;
    }

    @Override // p000X.InterfaceC22161Agp
    public void Blv(InterfaceC22256Aic interfaceC22256Aic) {
        InterfaceC55685Rmm interfaceC55685Rmm = this.A00.A04;
        if (interfaceC55685Rmm != null) {
            interfaceC55685Rmm.onFrameAvailable();
        }
    }

    @Override // p000X.InterfaceC22161Agp
    public void CzO(C9Y1 c9y1, InterfaceC22256Aic interfaceC22256Aic) {
    }
}
