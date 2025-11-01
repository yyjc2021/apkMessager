package p000X;

import android.graphics.Typeface;
import android.text.SpannableStringBuilder;

/* loaded from: classes8.dex */
public final class IP3 extends C1H4 {
    public final int A00;
    public final NG9 A01;
    public final C29W A02;
    public final String A03;

    public IP3(NG9 ng9, C29W c29w, String str, int i) {
        C24750yX.A0G(ng9, 1);
        this.A01 = ng9;
        this.A00 = i;
        this.A02 = c29w;
        this.A03 = str;
    }

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        C24750yX.A0G(c479229a, 0);
        NG9 ng9 = this.A01;
        SpannableStringBuilder spannableStringBuilderA00 = AbstractC41926Jrr.A00(ng9, this.A03, this.A00);
        JV7 jv7 = ng9.A0G;
        int iA00 = JV7.A00(jv7, EnumC41571rt.A20);
        long jA0A = AbstractC165637oT.A0A(12.0f);
        C41681s6 c41681s6 = c479229a.A06;
        Typeface typefaceA00 = C41966Jsb.A00(jv7.A00, C41922Jrn.A05, c41681s6);
        C29W c29w = this.A02;
        long jA04 = AbstractC165617oR.A04();
        C2IM c2imA0Y = AbstractC165637oT.A0Y(c41681s6, spannableStringBuilderA00, 0, iA00);
        AbstractC165637oT.A1D(c479229a, c2imA0Y, 0, jA0A);
        AbstractC165647oU.A0r(typefaceA00, c479229a, c2imA0Y, jA04);
        c2imA0Y.A30(c29w);
        AbstractC165647oU.A18(c2imA0Y, false);
        AbstractC22361AkM.A1M(c479229a, c2imA0Y, jA04);
        c2imA0Y.A2S();
        AbstractC165637oT.A1I(c2imA0Y, false);
        return AbstractC165607oQ.A0i(null, c2imA0Y);
    }
}
