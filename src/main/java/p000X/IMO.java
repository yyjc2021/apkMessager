package p000X;

import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import redex.C$StoreFenceHelper;

/* loaded from: classes8.dex */
public final class IMO extends C1H4 {
    public int A00;
    public C41754Jmz A01;
    public Function1 A02;
    public Function2 A03;

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        C24750yX.A0G(c479229a, 0);
        C41744Jmp c41744Jmp = (C41744Jmp) C2J4.A00(c479229a, C43743KkR.A00(this, 18), new Object[]{Integer.valueOf(this.A00), this.A01.A03});
        EnumC49622Gn enumC49622Gn = EnumC49622Gn.FLEX_END;
        C29Y c29y = C29X.A02;
        Integer num = C0RG.A00;
        C29X c29xA0d = AbstractC165607oQ.A0d(null, AbstractC22355AkG.A0f(num, 0));
        C41681s6 c41681s6 = c479229a.A06;
        C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s6);
        if (this.A02 != null) {
            EnumC49622Gn enumC49622Gn2 = EnumC49622Gn.CENTER;
            C28u c28u = C28u.CENTER;
            long jA06 = AbstractC165617oR.A06();
            C29X c29xA0K = AbstractC165637oT.A0K(null, AbstractC165607oQ.A0r(0, jA06), 0, AbstractC165627oS.A0G());
            C41681s6 c41681s62 = c2h4A0V.A00;
            C2H4 c2h4A0V2 = AbstractC165627oS.A0V(c41681s62);
            String strA08 = AbstractC480029j.A08(c2h4A0V2, 2132026473);
            C43743KkR c43743KkRA00 = C43743KkR.A00(this, 17);
            EnumC40033Iyx enumC40033Iyx = EnumC40033Iyx.A2J;
            EnumC40028Iys enumC40028Iys = EnumC40028Iys.A04;
            EnumC40033Iyx enumC40033Iyx2 = EnumC40033Iyx.A2t;
            long jA04 = AbstractC165617oR.A04();
            long jA0H = AbstractC165627oS.A0H();
            C29X c29xA0J = AbstractC165637oT.A0J(null, 32.0d, 0);
            EnumC40033Iyx enumC40033Iyx3 = EnumC40033Iyx.A0B;
            IR4 ir4 = new IR4();
            ir4.A0A = strA08;
            ir4.A0C = null;
            ir4.A0B = c43743KkRA00;
            ir4.A08 = enumC40033Iyx;
            ir4.A09 = enumC40028Iys;
            ir4.A06 = enumC40033Iyx2;
            ir4.A07 = enumC40033Iyx3;
            ir4.A00 = jA04;
            ir4.A02 = jA0H;
            ir4.A01 = jA0H;
            ir4.A05 = enumC49622Gn2;
            ir4.A03 = null;
            ir4.A04 = c29xA0J;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            c2h4A0V2.A00(ir4);
            c2h4A0V.A00(C2H5.A0l(c41681s62, c2h4A0V2, c29xA0K, c28u, enumC49622Gn2));
        }
        C28u c28u2 = C28u.FLEX_END;
        long jDoubleToRawLongBits = Double.doubleToRawLongBits(100.0d);
        Integer num2 = C0RG.A0C;
        C29X c29xA00 = C61682qx.A00(null, num2, 0, jDoubleToRawLongBits);
        C2GD c2gd = C2GD.ABSOLUTE;
        Integer num3 = C0RG.A0Y;
        C29X c29xA01 = C61692qy.A01(c29xA00, num3, c2gd, 1);
        long jA05 = AbstractC165617oR.A05();
        C29X c29xA002 = C61682qx.A00(C61682qx.A00(c29xA01, C0RG.A0N, 1, jA05), num3, 1, jA05);
        C41681s6 c41681s63 = c2h4A0V.A00;
        C2H4 c2h4A0V3 = AbstractC165627oS.A0V(c41681s63);
        C57162hE c57162hE = c41744Jmp.A00;
        String str = c41744Jmp.A01;
        C43753Kkb c43753KkbA00 = C43753Kkb.A00(this, c41744Jmp, 25);
        EnumC40032Iyw enumC40032Iyw = EnumC40032Iyw.A27;
        int iA03 = AbstractC42038JuL.A03(c2h4A0V3, EnumC40033Iyx.A30, null);
        int iAGo = C41837JqI.A00(AbstractC41986JtH.A03(c2h4A0V3)).AGo(EnumC40033Iyx.A2I, false);
        String strA082 = AbstractC480029j.A08(c2h4A0V3, 2132026509);
        long jA0C = AbstractC36440HSv.A0C();
        IQN iqn = new IQN(C61692qy.A01(C61682qx.A00(C61682qx.A00(null, num, 0, jA0C), num2, 0, jA0C), C0RG.A0D, str, 2), enumC40032Iyw, null, Integer.valueOf(iA03), Integer.valueOf(iAGo), strA082, c43753KkbA00, 40, true);
        AbstractC138016dJ.A00(iqn, c57162hE);
        c2h4A0V3.A00(iqn);
        c2h4A0V.A00(C2H5.A0l(c41681s63, c2h4A0V3, c29xA002, c28u2, enumC49622Gn));
        return C2H5.A05(c41681s6, c2h4A0V, c29xA0d);
    }
}
