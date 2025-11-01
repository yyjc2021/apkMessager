package p000X;

import android.content.Context;
import android.graphics.Typeface;
import android.text.SpannableStringBuilder;

/* loaded from: classes8.dex */
public final class IPO extends C1H4 {
    public final int A00;
    public final int A01;
    public final int A02;
    public final NG9 A03;
    public final String A04;

    public IPO(NG9 ng9, String str, int i, int i2, int i3) {
        C24750yX.A0G(ng9, 1);
        this.A03 = ng9;
        this.A02 = i;
        this.A00 = i2;
        this.A01 = i3;
        this.A04 = str;
    }

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        boolean zA1b = AbstractC93734aB.A1b(c479229a);
        C29X c29xA00 = C61682qx.A00(null, C0RG.A07, zA1b ? 1 : 0, AbstractC165627oS.A0B());
        C28u c28u = C28u.FLEX_START;
        C41681s6 c41681s6 = c479229a.A06;
        C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s6);
        NG9 ng9 = this.A03;
        C41681s6 c41681s62 = c2h4A0V.A00;
        int i = this.A01;
        JV7 jv7 = ng9.A0G;
        EnumC41571rt enumC41571rt = EnumC41571rt.A1x;
        Context context = jv7.A00;
        C41611rx c41611rx = C41601rw.A02;
        int iA03 = c41611rx.A03(context, enumC41571rt);
        long jA0E = AbstractC165627oS.A0E();
        c2h4A0V.A00(AbstractC41926Jrr.A03(ng9, c41681s62, Integer.valueOf(iA03), null, 0.0f, i, jA0E, jA0E));
        C29X c29xA002 = C61682qx.A00(C61682qx.A00(null, C0RG.A1G, zA1b ? 1 : 0, AbstractC165617oR.A06()), C0RG.A04, 1, AbstractC165627oS.A0F());
        C2H4 c2h4A0V2 = AbstractC165627oS.A0V(c41681s62);
        C41681s6 c41681s63 = c2h4A0V2.A00;
        String strA0P = c41681s63.A0P(this.A02);
        int iA02 = c41611rx.A02(jv7.A00);
        long jA0A = AbstractC165637oT.A0A(14.0f);
        Context context2 = jv7.A00;
        C41966Jsb c41966Jsb = C41922Jrn.A05;
        Typeface typefaceA01 = C41966Jsb.A01(context2, c41966Jsb, c41681s63);
        long jA04 = AbstractC165617oR.A04();
        C2IM c2imA0Y = AbstractC165637oT.A0Y(c41681s63, strA0P, zA1b ? 1 : 0, iA02);
        AbstractC165637oT.A1D(c2h4A0V2, c2imA0Y, zA1b ? 1 : 0, jA0A);
        AbstractC165647oU.A0r(typefaceA01, c2h4A0V2, c2imA0Y, jA04);
        c2imA0Y.A30(null);
        AbstractC165647oU.A18(c2imA0Y, zA1b);
        AbstractC22361AkM.A1M(c2h4A0V2, c2imA0Y, jA04);
        c2imA0Y.A2Z(0.0f);
        AbstractC165637oT.A1I(c2imA0Y, zA1b);
        AbstractC165627oS.A1K(c2h4A0V2, c2imA0Y);
        SpannableStringBuilder spannableStringBuilderA00 = AbstractC41926Jrr.A00(ng9, this.A04, this.A00);
        int iA00 = JV7.A00(jv7, EnumC41571rt.A20);
        Typeface typefaceA00 = C41966Jsb.A00(jv7.A00, c41966Jsb, c41681s63);
        C2IM c2imA0Y2 = AbstractC165637oT.A0Y(c41681s63, spannableStringBuilderA00, zA1b ? 1 : 0, iA00);
        AbstractC165637oT.A1D(c2h4A0V2, c2imA0Y2, zA1b ? 1 : 0, jA0A);
        AbstractC165647oU.A0r(typefaceA00, c2h4A0V2, c2imA0Y2, jA04);
        c2imA0Y2.A30(null);
        AbstractC165647oU.A18(c2imA0Y2, zA1b);
        AbstractC22361AkM.A1M(c2h4A0V2, c2imA0Y2, jA04);
        c2imA0Y2.A2Z(0.0f);
        AbstractC165637oT.A1I(c2imA0Y2, zA1b);
        AbstractC165627oS.A1I(AbstractC165607oQ.A0i(null, c2imA0Y2), c41681s62, c2h4A0V2, c2h4A0V, c29xA002);
        return C2H5.A0j(c41681s6, c2h4A0V, c29xA00, c28u);
    }
}
