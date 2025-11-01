package p000X;

/* renamed from: X.0tB, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C22340tB implements InterfaceC21720s7 {
    @Override // p000X.InterfaceC21720s7
    public void A7l(C20970qr c20970qr, Integer num) {
        InterfaceC20940qo interfaceC20940qo;
        C24750yX.A0G(num, 0);
        C24750yX.A0G(c20970qr, 1);
        if (num == C0RG.A1O) {
            interfaceC20940qo = new InterfaceC20940qo() { // from class: X.0t9
                @Override // p000X.InterfaceC20940qo
                public /* bridge */ /* synthetic */ Object AJC(C21070r1 c21070r1) {
                    C24750yX.A0G(c21070r1, 0);
                    return new C0HW(c21070r1.A08, C0RG.A00, InterfaceC12750aj.A00(c21070r1.A0O));
                }
            };
        } else if (num != C0RG.A02) {
            return;
        } else {
            interfaceC20940qo = new InterfaceC20940qo() { // from class: X.0tA
                @Override // p000X.InterfaceC20940qo
                public /* bridge */ /* synthetic */ Object AJC(C21070r1 c21070r1) {
                    C24750yX.A0G(c21070r1, 0);
                    return new C0HW(c21070r1.A08, C0RG.A0C, InterfaceC12750aj.A00(c21070r1.A0O));
                }
            };
        }
        c20970qr.A05(EnumC20320pd.LARGE_REPORT, interfaceC20940qo);
    }

    @Override // p000X.InterfaceC21720s7
    public void A7m(C0r3 c0r3, C21710s6 c21710s6) {
        C24750yX.A0G(c0r3, 1);
    }
}
