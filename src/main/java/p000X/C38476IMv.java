package p000X;

import android.graphics.drawable.Drawable;
import android.widget.ImageView;
import kotlin.jvm.functions.Function0;

/* renamed from: X.IMv, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C38476IMv extends C1H4 {
    public C23105AxC A00;
    public J92 A01;
    public Function0 A02;
    public Function0 A03;
    public Function0 A04;

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        int i;
        String strA09;
        C03R c03rA13;
        C24750yX.A0G(c479229a, 0);
        EnumC40032Iyw enumC40032Iyw = EnumC40032Iyw.A12;
        C24750yX.A0I(c479229a, enumC40032Iyw);
        Drawable drawableA09 = AbstractC42038JuL.A09(c479229a, enumC40032Iyw, null, null);
        Object objA00 = C2J4.A00(c479229a, C43760Kki.A01(this, 39), new Object[0]);
        EnumC40032Iyw enumC40032Iyw2 = EnumC40032Iyw.A0U;
        C24750yX.A0I(c479229a, enumC40032Iyw2);
        Drawable drawableA092 = AbstractC42038JuL.A09(c479229a, enumC40032Iyw2, null, null);
        Object objA002 = AbstractC41083Jbs.A00(this.A00.A07, c479229a);
        C2JG c2jgA00 = C2JB.A00(c479229a, C43760Kki.A01(objA002, 38));
        C29Y c29y = C29X.A02;
        Integer num = C0RG.A00;
        C29X c29xA0d = AbstractC165607oQ.A0d(null, AbstractC165607oQ.A0q(num, 100.0f, 0));
        long jA06 = AbstractC165617oR.A06();
        C29X c29xA0T = AbstractC22360AkL.A0T(c29xA0d, 0, jA06);
        C28u c28u = C28u.CENTER;
        C29X c29xA01 = C61692qy.A01(c29xA0T, num, c28u, 1);
        C41681s6 c41681s6 = c479229a.A06;
        C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s6);
        C29X c29xA00 = C61672qw.A00(null, num, 100.0f, 0);
        C41681s6 c41681s62 = c2h4A0V.A00;
        C2H4 c2h4A0V2 = AbstractC165627oS.A0V(c41681s62);
        C41681s6 c41681s63 = c2h4A0V2.A00;
        C2H4 c2h4A0V3 = AbstractC165627oS.A0V(c41681s63);
        C41681s6 c41681s64 = c2h4A0V3.A00;
        C2H4 c2h4A0V4 = AbstractC165627oS.A0V(c41681s64);
        long jA062 = AbstractC22356AkH.A06();
        Integer num2 = C0RG.A0C;
        C29X c29xA002 = C61682qx.A00(null, num2, 0, jA062);
        Integer num3 = C0RG.A0Y;
        C29X c29xA0U = AbstractC22360AkL.A0U(C61672qw.A00(c29xA002, num3, 1.0f, 1), num2, 1);
        Integer num4 = C0RG.A0B;
        C29X c29xA0T2 = AbstractC165637oT.A0T(C61682qx.A00(c29xA0U, num4, 0, jA06), num, objA00);
        C41681s6 c41681s65 = c2h4A0V4.A00;
        C2H4 c2h4A0V5 = AbstractC165627oS.A0V(c41681s65);
        Integer num5 = C0RG.A01;
        AbstractC22363AkO.A0w(drawableA09, c2h4A0V5.A00, c2h4A0V5, AbstractC22362AkN.A0P(AbstractC22361AkM.A0M(null, AbstractC165607oQ.A0q(num5, 100.0f, 0), num3, 1.0f, 1), 8.0d, 0), 0);
        AbstractC22354AkF.A1J(c41681s65, c2h4A0V5, c2h4A0V4, c29xA0T2);
        String strA08 = AbstractC480029j.A08(c2h4A0V4, 2132026364);
        EnumC40028Iys enumC40028Iys = EnumC40028Iys.A0Q;
        EnumC40033Iyx enumC40033Iyx = EnumC40033Iyx.A2Q;
        EnumC65342xb enumC65342xb = EnumC65342xb.TEXT_START;
        long jA0E = AbstractC165627oS.A0E();
        C29X c29xA003 = C61682qx.A00(null, num4, 0, jA0E);
        C39687ItF c39687ItF = C39687ItF.A00;
        AbstractC22359AkK.A1I(new IQY(null, c29xA003, enumC65342xb, null, enumC40033Iyx, enumC40028Iys, c39687ItF, strA08, null, null, null, 0, 3, false), c41681s64, c2h4A0V4, c2h4A0V3);
        String strA082 = AbstractC480029j.A08(c2h4A0V3, 2132026359);
        AbstractC165627oS.A1G(new IQY(null, C61682qx.A00(C61682qx.A00(null, C0RG.A0A, 0, jA06), num4, 0, jA06), enumC65342xb, null, enumC40033Iyx, EnumC40028Iys.A0B, c39687ItF, strA082, null, null, null, 0, 0, false), c41681s63, c2h4A0V3, c2h4A0V2);
        C29X c29xA004 = C61682qx.A00(AbstractC22361AkM.A0M(C61672qw.A00(C61672qw.A00(null, num3, 1.0f, 1), num, 40.0f, 0), AbstractC165607oQ.A0t(num, c28u, 1), num2, 0.0f, 1), C0RG.A09, 0, jA06);
        ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER_CROP;
        C49312Fh c49312FhA0g = AbstractC165607oQ.A0g(drawableA092, c41681s63, 0);
        c49312FhA0g.A2T(scaleType);
        c49312FhA0g.A2P();
        AbstractC22359AkK.A1J(AbstractC22354AkF.A0e(c29xA004, c49312FhA0g), c41681s62, c2h4A0V2, c2h4A0V, c29xA00);
        if (!(objA002 instanceof C25806CDs)) {
            if (objA002 instanceof C25805CDr) {
                strA09 = AbstractC480029j.A08(c2h4A0V, 2132026362);
            } else if ((objA002 instanceof EC4) || !(objA002 instanceof C25812CDy)) {
                i = 2132026361;
            } else {
                strA09 = AbstractC480029j.A09(c2h4A0V, Integer.valueOf((int) (AbstractC22358AkJ.A02(c2jgA00) * 100.0f)), 2132026360);
            }
            c03rA13 = AbstractC22357AkI.A13(strA09, false);
            String str = (String) c03rA13.first;
            boolean zA1U = AnonymousClass001.A1U(c03rA13.second);
            C29X c29xA005 = new C29X(null, null).A00(C61682qx.A00(null, C0RG.A0H, 0, jA0E));
            EnumC40028Iys enumC40028Iys2 = EnumC40028Iys.A0G;
            C43764Kkm c43764KkmA00 = C43764Kkm.A00(c2h4A0V, objA002, this, 27);
            Integer numA0n = AbstractC36436HSr.A0n();
            return AbstractC165607oQ.A0Y(new C38563IQe(c29xA005, null, null, null, null, null, enumC40028Iys2, str, num5, num, num5, numA0n, numA0n, c43764KkmA00, zA1U), c41681s6, c2h4A0V, c29xA01);
        }
        i = 2132026363;
        c03rA13 = C18N.A17(AbstractC480029j.A08(c2h4A0V, i), true);
        String str2 = (String) c03rA13.first;
        boolean zA1U2 = AnonymousClass001.A1U(c03rA13.second);
        C29X c29xA0052 = new C29X(null, null).A00(C61682qx.A00(null, C0RG.A0H, 0, jA0E));
        EnumC40028Iys enumC40028Iys22 = EnumC40028Iys.A0G;
        C43764Kkm c43764KkmA002 = C43764Kkm.A00(c2h4A0V, objA002, this, 27);
        Integer numA0n2 = AbstractC36436HSr.A0n();
        return AbstractC165607oQ.A0Y(new C38563IQe(c29xA0052, null, null, null, null, null, enumC40028Iys22, str2, num5, num, num5, numA0n2, numA0n2, c43764KkmA002, zA1U2), c41681s6, c2h4A0V, c29xA01);
    }
}
