package p000X;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* renamed from: X.INw */
/* loaded from: classes8.dex */
public final class C38503INw extends C1H4 {
    public C29X A00;
    public InterfaceC44260Kth A01;
    public C40966JZv A02;
    public Function0 A03;
    public Function1 A04;
    public Function1 A05;
    public Function1 A06;
    public Function1 A07;
    public Function1 A08;
    public boolean A09;
    public boolean A0A;
    public boolean A0B;

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        C29X c29xA0T;
        C1GB c1gbA0J;
        Object objA00 = C2J4.A00(c479229a, C43746KkU.A00(c479229a, 48), AbstractC22352AkD.A1b(c479229a));
        long jA0C = AbstractC36439HSu.A0C(c479229a, C43746KkU.A00(c479229a, 47), new Object[0]);
        C29X c29x = this.A00;
        boolean z = this.A0B;
        if (z) {
            C29Y c29y = C29X.A02;
            c29xA0T = AbstractC165637oT.A0T(null, C0RG.A00, objA00);
        } else {
            c29xA0T = null;
        }
        C29X c29xA00 = c29x.A00(c29xA0T);
        C41681s6 c41681s6 = c479229a.A06;
        C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s6);
        if (z) {
            c1gbA0J = new C38527IOu(AbstractC22363AkO.A0Q(AbstractC165637oT.A0S(null, C0RG.A0Y, C2GD.ABSOLUTE), C0RG.A00, 100.0f, 0), KPA.A00, false);
        } else {
            C2GD c2gd = C2GD.ABSOLUTE;
            Integer num = C0RG.A0Y;
            C29X c29xA01 = C61692qy.A01(null, num, c2gd, 1);
            long jA0G = AbstractC165627oS.A0G();
            C29X c29xA002 = C61682qx.A00(C61682qx.A00(c29xA01, C0RG.A0N, 1, jA0G), num, 1, jA0G);
            C41681s6 c41681s62 = c2h4A0V.A00;
            C2H4 c2h4A0V2 = AbstractC165627oS.A0V(c41681s62);
            if (this.A09 && this.A04 != null) {
                EnumC40032Iyw enumC40032Iyw = EnumC40032Iyw.A0U;
                Integer num2 = C0RG.A0C;
                C29X c29xA003 = C61682qx.A00(null, num2, 0, jA0C);
                Integer num3 = C0RG.A00;
                C29X c29xA004 = C61682qx.A00(c29xA003, num3, 0, jA0C);
                EnumC40033Iyx enumC40033Iyx = EnumC40033Iyx.A3h;
                EnumC40033Iyx enumC40033Iyx2 = EnumC40033Iyx.A3g;
                long jA07 = AbstractC22358AkJ.A07();
                C29X c29xA005 = C61682qx.A00(C61682qx.A00(null, num2, 0, jA07), num3, 0, jA07);
                long jA0F = AbstractC165627oS.A0F();
                c2h4A0V2.A00(new IR5(c29xA004, C61682qx.A00(c29xA005, C0RG.A0B, 0, jA0F), enumC40032Iyw, enumC40033Iyx, enumC40033Iyx2, num3, null, null, null, C43661Kj5.A00, C43986Kod.A00(this, 6), jA0F, true));
            }
            EnumC40032Iyw enumC40032Iyw2 = EnumC40032Iyw.A27;
            Integer num4 = C0RG.A0C;
            C29X c29xA006 = C61682qx.A00(null, num4, 0, jA0C);
            Integer num5 = C0RG.A00;
            C29X c29xA007 = C61682qx.A00(c29xA006, num5, 0, jA0C);
            EnumC40033Iyx enumC40033Iyx3 = EnumC40033Iyx.A3h;
            EnumC40033Iyx enumC40033Iyx4 = EnumC40033Iyx.A3g;
            long jA072 = AbstractC22358AkJ.A07();
            c1gbA0J = AbstractC165617oR.A0J(new IR5(c29xA007, C61682qx.A00(C61682qx.A00(null, num4, 0, jA072), num5, 0, jA072), enumC40032Iyw2, enumC40033Iyx3, enumC40033Iyx4, num5, null, null, "meta_ai_canvas_report_button", C43661Kj5.A00, C43987Koe.A00(c2h4A0V2, this, 22), AbstractC165627oS.A0F(), true), c41681s62, c2h4A0V2, c29xA002);
        }
        return AbstractC165617oR.A0J(c1gbA0J, c41681s6, c2h4A0V, c29xA00);
    }
}
