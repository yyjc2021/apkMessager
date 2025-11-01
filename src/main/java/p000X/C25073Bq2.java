package p000X;

import android.content.Context;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import kotlin.jvm.functions.Function1;

/* renamed from: X.Bq2 */
/* loaded from: classes6.dex */
public final class C25073Bq2 extends C1H4 {
    public final int A00;
    public final Drawable A01;
    public final C1GB A02;
    public final InterfaceC22548AnS A03;
    public final Integer A04;
    public final String A05;
    public final String A06;
    public final Function1 A07;

    public C25073Bq2(Drawable drawable, C1GB c1gb, InterfaceC22548AnS interfaceC22548AnS, Integer num, String str, String str2, Function1 function1, int i) {
        AbstractC93764aE.A0k(1, interfaceC22548AnS, function1, drawable);
        this.A03 = interfaceC22548AnS;
        this.A00 = i;
        this.A07 = function1;
        this.A01 = drawable;
        this.A06 = str;
        this.A05 = str2;
        this.A02 = c1gb;
        this.A04 = num;
    }

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        boolean zA1b = AbstractC93734aB.A1b(c479229a);
        Integer num = this.A04;
        C29X c29xA0d = AbstractC165607oQ.A0d(null, AbstractC165607oQ.A0t(C0RG.A00, AbstractC165607oQ.A0f(num != null ? num.intValue() : this.A03.CsH(C0RG.A0u)), 2));
        Integer num2 = C0RG.A0C;
        C29X c29xA00 = C61672qw.A00(c29xA0d, num2, 0.0f, 1);
        C41681s6 c41681s6 = c479229a.A06;
        C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s6);
        C41681s6 c41681s62 = c2h4A0V.A00;
        C2GG c2ggA05 = C2GF.A05(c41681s62);
        c2ggA05.A2S(this.A00);
        AbstractC165607oQ.A1M(c2ggA05);
        c2ggA05.A17(2132023181);
        InterfaceC22548AnS interfaceC22548AnS = this.A03;
        InterfaceC22548AnS.A01(c2ggA05, interfaceC22548AnS, C0RG.A0B);
        long jFloatToRawIntBits = Float.floatToRawIntBits(12.0f) | 9221683186994511872L;
        AbstractC22361AkM.A1D(c2ggA05, C61682qx.A00(null, C0RG.A08, zA1b ? 1 : 0, jFloatToRawIntBits), C0RG.A1G, this.A07, 2);
        AbstractC165617oR.A17(c2ggA05, c2h4A0V);
        C49312Fh c49312FhA05 = C49302Fg.A05(c41681s62, zA1b ? 1 : 0);
        c49312FhA05.A2S(this.A01);
        c49312FhA05.A0k(0.8f);
        AbstractC49322Fi.A00(c49312FhA05, C61682qx.A00(C61682qx.A00(null, C0RG.A07, zA1b ? 1 : 0, jFloatToRawIntBits), C0RG.A05, zA1b ? 1 : 0, AbstractC22363AkO.A04(4.0f)));
        AbstractC165607oQ.A1Q(c2h4A0V, c49312FhA05);
        Integer num3 = C0RG.A01;
        C29X c29xA002 = C61672qw.A00(null, num3, 1.0f, 1);
        C2H4 c2h4A0V2 = AbstractC165627oS.A0V(c41681s62);
        String strA08 = this.A06;
        if (strA08 == null) {
            strA08 = AbstractC480029j.A08(c2h4A0V2, 2132023184);
        }
        int iCsH = interfaceC22548AnS.CsH(C0RG.A0c);
        long jA0A = AbstractC165637oT.A0A(16.0f);
        C41681s6 c41681s63 = c2h4A0V2.A00;
        Context context = c41681s63.A0C;
        Typeface typefaceA01 = C43911wQ.A01(context, num2);
        long jA04 = AbstractC165617oR.A04();
        C2IM c2imA0Y = AbstractC165637oT.A0Y(c41681s63, strA08, zA1b ? 1 : 0, iCsH);
        AbstractC165637oT.A1D(c2h4A0V2, c2imA0Y, zA1b ? 1 : 0, jA0A);
        AbstractC165647oU.A0r(typefaceA01, c2h4A0V2, c2imA0Y, jA04);
        AbstractC165637oT.A1G(c2imA0Y, null, zA1b);
        c2imA0Y.A2T();
        c2imA0Y.A33(null);
        AbstractC22361AkM.A1M(c2h4A0V2, c2imA0Y, jA04);
        c2imA0Y.A2Z(0.0f);
        AbstractC165637oT.A1I(c2imA0Y, zA1b);
        AbstractC165627oS.A1K(c2h4A0V2, c2imA0Y);
        String str = this.A05;
        int iCsH2 = interfaceC22548AnS.CsH(C0RG.A0e);
        Typeface typefaceA012 = C43911wQ.A01(context, num3);
        C2IM c2imA0Y2 = AbstractC165637oT.A0Y(c41681s63, str, zA1b ? 1 : 0, iCsH2);
        AbstractC165637oT.A1D(c2h4A0V2, c2imA0Y2, zA1b ? 1 : 0, jFloatToRawIntBits);
        AbstractC165647oU.A0r(typefaceA012, c2h4A0V2, c2imA0Y2, jA04);
        AbstractC165637oT.A1G(c2imA0Y2, null, zA1b);
        c2imA0Y2.A2T();
        c2imA0Y2.A33(null);
        AbstractC22361AkM.A1M(c2h4A0V2, c2imA0Y2, jA04);
        c2imA0Y2.A2Z(0.0f);
        AbstractC165637oT.A1I(c2imA0Y2, zA1b);
        AbstractC165627oS.A1I(AbstractC165607oQ.A0i(null, c2imA0Y2), c41681s62, c2h4A0V2, c2h4A0V, c29xA002);
        c2h4A0V.A00(this.A02);
        return C2H5.A0f(c41681s6, c2h4A0V, c29xA00);
    }
}
