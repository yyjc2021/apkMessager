package p000X;

import java.util.List;
import redex.C$StoreFenceHelper;

/* renamed from: X.Qjo, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public abstract class AbstractC53955Qjo {
    public static void A00(Integer num, InterfaceC56212RyG interfaceC56212RyG) {
        C24750yX.A0G(num, 1);
        C55400RhG c55400RhG = new C55400RhG(QDm.A01, 2);
        c55400RhG.A00 = num;
        interfaceC56212RyG.A60(RZM.A00(c55400RhG));
    }

    public static void A01(Integer num, InterfaceC56212RyG interfaceC56212RyG) {
        C24750yX.A0G(num, 1);
        C55401RhH c55401RhH = new C55401RhH(QDm.A02, 2);
        c55401RhH.A00 = num;
        interfaceC56212RyG.A60(RZM.A00(c55401RhH));
    }

    public static void A02(Integer num, InterfaceC56212RyG interfaceC56212RyG) {
        C24750yX.A0G(num, 1);
        C55403RhJ c55403RhJ = new C55403RhJ(QDm.A03, 2);
        c55403RhJ.A00 = num;
        interfaceC56212RyG.A60(RZM.A00(c55403RhJ));
    }

    public static void A03(InterfaceC56212RyG interfaceC56212RyG) {
        List list = C55395RhB.A02;
        C55392Rh8 c55392Rh8 = QDm.A00;
        C55395RhB c55395RhB = new C55395RhB();
        c55395RhB.A03 = c55392Rh8;
        ((RZE) c55395RhB).A01 = 1;
        ((RZE) c55395RhB).A00 = 9;
        c55395RhB.A02 = list;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        c55395RhB.A01 = 1;
        c55395RhB.A00 = 9;
        interfaceC56212RyG.A60(RZM.A00(c55395RhB));
    }
}
