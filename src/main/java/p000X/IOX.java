package p000X;

import kotlin.jvm.functions.Function0;

/* loaded from: classes8.dex */
public final class IOX extends C1H4 {
    public final C29X A00;
    public final Function0 A01;

    public IOX(C29X c29x, Function0 function0) {
        C24750yX.A0G(c29x, 2);
        this.A00 = c29x;
        this.A01 = function0;
    }

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        C24750yX.A0G(c479229a, 0);
        C29X c29x = this.A00;
        long jA06 = AbstractC165617oR.A06();
        Integer num = C0RG.A08;
        C61682qx c61682qxA0s = AbstractC165607oQ.A0s(num, 0, jA06);
        if (c29x == C29X.A02) {
            c29x = null;
        }
        C29X c29xA0d = AbstractC165607oQ.A0d(c29x, c61682qxA0s);
        C41681s6 c41681s6 = c479229a.A06;
        C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s6);
        String strA08 = AbstractC480029j.A08(c2h4A0V, 2132026513);
        EnumC40028Iys enumC40028Iys = EnumC40028Iys.A0B;
        EnumC40033Iyx enumC40033Iyx = EnumC40033Iyx.A2w;
        C29X c29xA0O = AbstractC165637oT.A0O(null, num, 2.0d, 0);
        EnumC65342xb enumC65342xb = EnumC65342xb.TEXT_START;
        C39687ItF c39687ItF = C39687ItF.A00;
        c2h4A0V.A00(new IQY(null, c29xA0O, enumC65342xb, null, enumC40033Iyx, enumC40028Iys, c39687ItF, strA08, null, null, null, 1, 0, false));
        Function0 function0 = this.A01;
        if (function0 != null) {
            c2h4A0V.A00(new IQY(null, AbstractC22361AkM.A0P(AbstractC165637oT.A0O(null, num, 8.0d, 0), C43990Kol.A01(function0, 16)), enumC65342xb, null, enumC40033Iyx, EnumC40028Iys.A13, c39687ItF, AbstractC480029j.A08(c2h4A0V, 2132026495), null, null, null, 0, 0, false));
        }
        return C2H5.A0B(c41681s6, c2h4A0V, c29xA0d);
    }
}
