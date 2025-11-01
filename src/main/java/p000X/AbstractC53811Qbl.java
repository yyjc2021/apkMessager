package p000X;

import redex.C$StoreFenceHelper;

/* renamed from: X.Qbl, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public abstract class AbstractC53811Qbl {
    public static void A00(Integer num, InterfaceC56210RyE interfaceC56210RyE) {
        C24750yX.A0G(num, 1);
        C55399RhF c55399RhF = new C55399RhF(QDU.A01, num == C0RG.A01 ? 2 : 1);
        c55399RhF.A00 = num;
        interfaceC56210RyE.A5y(RZM.A00(c55399RhF));
    }

    public static void A01(Integer num, InterfaceC56210RyE interfaceC56210RyE) {
        C24750yX.A0G(num, 1);
        C55402RhI c55402RhI = new C55402RhI(QDU.A03, 2);
        c55402RhI.A00 = num;
        interfaceC56210RyE.A5y(RZM.A00(c55402RhI));
    }

    public static void A02(Integer num, InterfaceC56210RyE interfaceC56210RyE) {
        C24750yX.A0G(num, 1);
        C55392Rh8 c55392Rh8 = QDU.A00;
        C55398RhE c55398RhE = new C55398RhE();
        c55398RhE.A02 = c55392Rh8;
        ((RZD) c55398RhE).A00 = 4;
        c55398RhE.A01 = 4;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        c55398RhE.A00 = num;
        interfaceC56210RyE.A5y(RZM.A00(c55398RhE));
    }
}
