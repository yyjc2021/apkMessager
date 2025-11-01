package p000X;

import kotlin.jvm.functions.Function1;
import redex.C$StoreFenceHelper;

/* loaded from: classes8.dex */
public final class IMN extends C1H4 {
    public C29X A00;
    public C40318J9n A01;
    public String A02;
    public Function1 A03;

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        C24750yX.A0G(c479229a, 0);
        C29X c29x = this.A00;
        Integer num = C0RG.A00;
        C61672qw c61672qwA0q = AbstractC165607oQ.A0q(num, 100.0f, 0);
        if (c29x == C29X.A02) {
            c29x = null;
        }
        C29X c29xA0d = AbstractC165607oQ.A0d(c29x, c61672qwA0q);
        EnumC49622Gn enumC49622Gn = EnumC49622Gn.FLEX_END;
        C28u c28u = C28u.CENTER;
        C41681s6 c41681s6 = c479229a.A06;
        C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s6);
        C40318J9n c40318J9n = this.A01;
        Function1 function1 = this.A03;
        C29X c29xA01 = C61692qy.A01(AbstractC22363AkO.A0Q(null, num, 100.0f, 0), num, c28u, 1);
        C24750yX.A0H(c40318J9n, 1, function1);
        C38439ILk c38439ILk = new C38439ILk();
        c38439ILk.A01 = c40318J9n;
        c38439ILk.A02 = function1;
        c38439ILk.A00 = c29xA01;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        c2h4A0V.A00(c38439ILk);
        long jA0G = AbstractC165627oS.A0G();
        C29X c29xA0K = AbstractC22362AkN.A0K(null, 8.0d, 0);
        Integer num2 = C0RG.A0D;
        C29X c29xA00 = C61682qx.A00(c29xA0K, num2, 0, jA0G);
        C41681s6 c41681s62 = c2h4A0V.A00;
        C2H4 c2h4A0V2 = AbstractC165627oS.A0V(c41681s62);
        String str = this.A02;
        if (str != null) {
            c2h4A0V2.A00(new IQY(null, AbstractC165637oT.A0O(null, num2, 4.0d, 0), EnumC65342xb.TEXT_START, null, EnumC40033Iyx.A2w, EnumC40028Iys.A08, C39687ItF.A00, str, null, null, null, 0, 0, false));
        }
        return AbstractC22354AkF.A0Z(C2H5.A0E(c41681s62, c2h4A0V2, c29xA00), c41681s6, c2h4A0V, c29xA0d, enumC49622Gn);
    }
}
