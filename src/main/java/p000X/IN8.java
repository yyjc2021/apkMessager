package p000X;

import android.graphics.drawable.GradientDrawable;
import kotlin.jvm.functions.Function2;

/* loaded from: classes8.dex */
public final class IN8 extends C1H4 {
    public InterfaceC44493Kxa A00;
    public InterfaceC44640Kzz A01;
    public C41780JnQ A02;
    public C40977Ja7 A03;
    public C40348JAr A04;
    public Function2 A05;

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        C24750yX.A0G(c479229a, 0);
        C40348JAr c40348JAr = this.A04;
        InterfaceC44188KsW interfaceC44188KsW = c40348JAr.A01;
        int i = interfaceC44188KsW instanceof C42867KOp ? ((C42867KOp) interfaceC44188KsW).A00 : -1;
        Boolean boolValueOf = Boolean.valueOf(c40348JAr.A06);
        C40977Ja7 c40977Ja7 = this.A03;
        Object objA00 = C2J4.A00(c479229a, new C22457Alx(i, 48, this), new Object[]{boolValueOf, c40977Ja7, Integer.valueOf(i)});
        C2JG c2jgA01 = C2JB.A01(c479229a, new C43749KkX(objA00, 5), new Object[]{objA00});
        String str = c40977Ja7.A00;
        InterfaceC44640Kzz interfaceC44640Kzz = this.A01;
        C2JI.A00(c479229a, C43751KkZ.A00(c2jgA01, this, 27), new Object[]{str, interfaceC44640Kzz});
        String strA08 = AbstractC480029j.A08(c479229a, 2132026779);
        float fA02 = AbstractC42038JuL.A02(c479229a, EnumC40030Iyu.A11);
        Float f = c40348JAr.A05;
        float fFloatValue = f != null ? f.floatValue() : 0.0f;
        C41681s6 c41681s6 = c479229a.A06;
        C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s6);
        C41681s6 c41681s62 = c2h4A0V.A00;
        C2H4 c2h4A0V2 = AbstractC165627oS.A0V(c41681s62);
        c2h4A0V2.A00((C1GB) ((!AbstractC165627oS.A1Y(c2jgA01) || objA00 == null) ? this.A05.invoke(c40977Ja7, true) : this.A05.invoke(objA00, false)));
        if (AbstractC165627oS.A1Y(c2jgA01) && objA00 != null && c40348JAr.A07) {
            EnumC40033Iyx enumC40033Iyx = c40348JAr.A02;
            long j = c40348JAr.A00;
            GradientDrawable gradientDrawable = new GradientDrawable(GradientDrawable.Orientation.BOTTOM_TOP, new int[]{AbstractC42038JuL.A03(c2h4A0V2, enumC40033Iyx, this.A02.A04), 0});
            C29Y c29y = C29X.A02;
            C29X c29xA0i = AbstractC36438HSt.A0i(AbstractC165637oT.A0I(AbstractC22361AkM.A0L(null, 1), 0.0d, 1), 0, j);
            Integer num = C0RG.A00;
            AbstractC22355AkG.A1K(c2h4A0V2.A00, c2h4A0V2, AbstractC165637oT.A0N(c29xA0i, AbstractC22355AkG.A0f(num, 0), num, gradientDrawable, 2));
        }
        c2h4A0V.A00(C2H5.A03(c41681s62, c2h4A0V2));
        if (AbstractC165627oS.A1Y(c2jgA01) && objA00 != null) {
            String str2 = this.A02.A04;
            EnumC40033Iyx enumC40033Iyx2 = c40348JAr.A03;
            EnumC40028Iys enumC40028Iys = c40348JAr.A04;
            boolean z = c40348JAr.A08;
            C29Y c29y2 = C29X.A02;
            Integer num2 = C0RG.A00;
            C29X c29xA0W = AbstractC22360AkL.A0W(C61672qw.A00(null, num2, 100.0f, 0), new C22400Al0(29, interfaceC44640Kzz, c2jgA01, z), 2);
            C2H4 c2h4A0V3 = AbstractC165627oS.A0V(c41681s62);
            C29X c29xA0L = AbstractC165637oT.A0L(AbstractC22361AkM.A0M(null, AbstractC165607oQ.A0s(C0RG.A0j, 1, AbstractC165617oR.A04()), num2, 100.0f, 0), AbstractC165607oQ.A0r(0, AbstractC22352AkD.A04(fA02)), 0, AbstractC22352AkD.A04(fFloatValue));
            EnumC49622Gn enumC49622Gn = EnumC49622Gn.FLEX_START;
            C28u c28u = C28u.FLEX_END;
            C41681s6 c41681s63 = c2h4A0V3.A00;
            C2H4 c2h4A0V4 = AbstractC165627oS.A0V(c41681s63);
            c2h4A0V4.A00(new IQY(null, null, EnumC65342xb.TEXT_START, null, enumC40033Iyx2, enumC40028Iys, C39687ItF.A00, strA08, null, null, str2, 0, 0, false));
            AbstractC165627oS.A1H(C2H5.A0m(c41681s63, c2h4A0V4, c29xA0L, c28u, enumC49622Gn), c41681s62, c2h4A0V3, c2h4A0V, c29xA0W);
        }
        return C2H5.A03(c41681s6, c2h4A0V);
    }
}
