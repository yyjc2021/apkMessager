package p000X;

/* loaded from: classes10.dex */
public final class R27 implements InterfaceC55790Rpg {
    public final /* synthetic */ P2V A00;

    public R27(P2V p2v) {
        this.A00 = p2v;
    }

    @Override // p000X.InterfaceC55790Rpg
    public /* bridge */ /* synthetic */ void A7D(InterfaceC55622Rlk interfaceC55622Rlk, Object obj) {
        C53777Qau c53777Qau = (C53777Qau) obj;
        if (c53777Qau != null) {
            P2V p2v = this.A00;
            if (p2v.A07 != null) {
                c53777Qau.A07 = -p2v.A00;
                c53777Qau.A08 = 1;
                p2v.A07.A7B(c53777Qau);
            }
        }
    }

    @Override // p000X.InterfaceC55790Rpg
    public /* bridge */ /* synthetic */ void CpL(Object obj) {
        InterfaceC56152Rwr interfaceC56152Rwr;
        C53777Qau c53777Qau = (C53777Qau) obj;
        if (c53777Qau == null || (interfaceC56152Rwr = this.A00.A07) == null) {
            return;
        }
        interfaceC56152Rwr.CpK(c53777Qau);
    }
}
