package p000X;

/* renamed from: X.0sW, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C21940sW implements InterfaceC21720s7 {
    @Override // p000X.InterfaceC21720s7
    public void A7l(C20970qr c20970qr, Integer num) {
        InterfaceC20940qo interfaceC20940qo;
        C24750yX.A0G(num, 0);
        C24750yX.A0G(c20970qr, 1);
        if (num == C0RG.A0C || num == C0RG.A0j || num == C0RG.A04) {
            interfaceC20940qo = AbstractC21980sa.A00;
        } else {
            if (num != C0RG.A0Y && num != C0RG.A1O) {
                if (num == C0RG.A15) {
                    interfaceC20940qo = AbstractC21980sa.A00;
                    c20970qr.A06(EnumC20320pd.CRITICAL_REPORT, interfaceC20940qo);
                    c20970qr.A06(enumC20320pd, interfaceC20940qo);
                }
                return;
            }
            interfaceC20940qo = AbstractC21980sa.A01;
        }
        EnumC20320pd enumC20320pd = !AbstractC20300pb.A00() ? EnumC20320pd.CRITICAL_REPORT : EnumC20320pd.LARGE_REPORT;
        c20970qr.A06(enumC20320pd, interfaceC20940qo);
    }

    @Override // p000X.InterfaceC21720s7
    public void A7m(C0r3 c0r3, C21710s6 c21710s6) {
        C24750yX.A0G(c0r3, 1);
        C0r3.A00(c0r3, 10);
    }
}
