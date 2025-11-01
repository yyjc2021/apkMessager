package p000X;

/* loaded from: classes10.dex */
public final class RAS implements InterfaceC55821RqH {
    public final /* synthetic */ P2W A00;

    public RAS(P2W p2w) {
        this.A00 = p2w;
    }

    @Override // p000X.InterfaceC55821RqH
    public void CPH(InterfaceC55820RqG interfaceC55820RqG) {
        if (interfaceC55820RqG.BLR() == C8F8.A07) {
            AHL ahl = (AHL) interfaceC55820RqG;
            P2W p2w = this.A00;
            synchronized (p2w) {
                if (p2w.A05) {
                    p2w.A01 = ahl.A00;
                }
            }
        }
    }

    @Override // p000X.InterfaceC55821RqH
    public void D42(InterfaceC22205Ahf interfaceC22205Ahf) {
    }
}
