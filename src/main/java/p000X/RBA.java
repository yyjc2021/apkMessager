package p000X;

import redex.C$StoreFenceHelper;

/* loaded from: classes10.dex */
public final class RBA implements InterfaceC55726RnR {
    public RB9 A00 = new RB9();

    @Override // p000X.InterfaceC55726RnR
    public InterfaceC56022RuS AJM(InterfaceC56077RvR interfaceC56077RvR, InterfaceC55877RrW interfaceC55877RrW, QSX qsx, int i, boolean z) {
        C24750yX.A0I(interfaceC56077RvR, interfaceC55877RrW);
        C24750yX.A0G(qsx, 2);
        RB9 rb9 = this.A00;
        C24750yX.A0G(rb9, 2);
        RB7 rb7 = new RB7();
        rb7.A05 = interfaceC56077RvR;
        rb7.A0A = rb9;
        rb7.A0C = interfaceC55877RrW;
        rb7.A0D = qsx;
        rb7.A0F = z;
        rb7.A0E = AnonymousClass001.A0w();
        rb7.A04 = -1L;
        rb7.A01 = -1;
        rb7.A00 = -1;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return rb7;
    }
}
