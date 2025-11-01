package p000X;

/* renamed from: X.0sP, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C21880sP implements InterfaceC21720s7 {
    @Override // p000X.InterfaceC21720s7
    public void A7l(C20970qr c20970qr, Integer num) {
        C24750yX.A0G(num, 0);
        C24750yX.A0G(c20970qr, 1);
        if (num == C0RG.A00) {
            c20970qr.A05(EnumC20320pd.CRITICAL_REPORT, new InterfaceC20940qo() { // from class: X.0sN
                @Override // p000X.InterfaceC20940qo
                public /* bridge */ /* synthetic */ Object AJC(C21070r1 c21070r1) {
                    C24750yX.A0G(c21070r1, 0);
                    return new C19880or(c21070r1.A08, C0RG.A00);
                }
            });
        } else if (num == C0RG.A0N || num == C0RG.A0Y || num == C0RG.A1O) {
            c20970qr.A06(EnumC20320pd.CRITICAL_REPORT, new InterfaceC20940qo() { // from class: X.0sO
                @Override // p000X.InterfaceC20940qo
                public /* bridge */ /* synthetic */ Object AJC(C21070r1 c21070r1) {
                    C24750yX.A0G(c21070r1, 0);
                    return new C19880or(c21070r1.A08, C0RG.A01);
                }
            });
        }
    }

    @Override // p000X.InterfaceC21720s7
    public void A7m(C0r3 c0r3, C21710s6 c21710s6) {
        C24750yX.A0G(c0r3, 1);
    }
}
