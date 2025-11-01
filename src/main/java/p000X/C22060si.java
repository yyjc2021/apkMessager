package p000X;

/* renamed from: X.0si */
/* loaded from: classes.dex */
public final class C22060si implements InterfaceC21720s7 {
    public final C24320xZ A00;
    public final InterfaceC20940qo A01 = new C269117a(this, 11);

    @Override // p000X.InterfaceC21720s7
    public void A7l(C20970qr c20970qr, Integer num) {
        C24750yX.A0G(num, 0);
        C24750yX.A0G(c20970qr, 1);
        if (num == C0RG.A0N || num == C0RG.A1O || num == C0RG.A0u || num == C0RG.A0Y) {
            c20970qr.A05(EnumC20320pd.CRITICAL_REPORT, this.A01);
        }
    }

    @Override // p000X.InterfaceC21720s7
    public void A7m(C0r3 c0r3, C21710s6 c21710s6) {
        C24750yX.A0G(c0r3, 1);
    }

    public C22060si(C24320xZ c24320xZ) {
        this.A00 = c24320xZ;
    }
}
