package p000X;

import android.graphics.Typeface;

/* loaded from: classes8.dex */
public final class IKR extends C1H4 {
    public int A00;
    public NG9 A01;

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        C41681s6 c41681s6A0N = AbstractC22352AkD.A0N(c479229a);
        String strA0P = c41681s6A0N.A0P(this.A00);
        JV7 jv7 = this.A01.A0G;
        int iA02 = C41601rw.A02.A02(jv7.A00);
        long jA0A = AbstractC165637oT.A0A(15.0f);
        Typeface typefaceA01 = AbstractC41982JtD.A01(jv7.A00, C41966Jsb.A02(c41681s6A0N), EnumC40022Iym.A06);
        if (typefaceA01 == null) {
            typefaceA01 = Typeface.DEFAULT;
            C24750yX.A0D(typefaceA01);
        }
        long jA04 = AbstractC165617oR.A04();
        C2IM c2imA0h = AbstractC165607oQ.A0h(c41681s6A0N, strA0P, 0);
        c2imA0h.A2z(null);
        c2imA0h.A2o(iA02);
        AbstractC165637oT.A1D(c479229a, c2imA0h, 0, jA0A);
        AbstractC165647oU.A0r(typefaceA01, c479229a, c2imA0h, jA04);
        c2imA0h.A30(null);
        AbstractC165647oU.A18(c2imA0h, false);
        AbstractC22361AkM.A1M(c479229a, c2imA0h, jA04);
        c2imA0h.A2S();
        AbstractC165637oT.A1I(c2imA0h, false);
        return AbstractC165607oQ.A0i(null, c2imA0h);
    }
}
