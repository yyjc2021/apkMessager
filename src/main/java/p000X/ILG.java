package p000X;

import android.graphics.Typeface;

/* loaded from: classes8.dex */
public final class ILG extends C1H4 {
    public int A00;
    public CharSequence A01;

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        boolean zA1b = AbstractC93734aB.A1b(c479229a);
        C28u c28u = C28u.CENTER;
        Integer num = C0RG.A00;
        C29X c29xA0G = AbstractC22362AkN.A0G(AbstractC165607oQ.A0d(null, AbstractC165607oQ.A0t(num, c28u, 1)), this.A00, zA1b ? 1 : 0);
        C41681s6 c41681s6 = c479229a.A06;
        C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s6);
        C29X c29xA0O = AbstractC165637oT.A0O(null, num, 404.0f > AbstractC40507JHa.A00(c2h4A0V) * 0.9f ? r2 : 404.0f, zA1b ? 1 : 0);
        long jDoubleToRawLongBits = Double.doubleToRawLongBits(22.0d);
        Integer num2 = C0RG.A0u;
        C29X c29xA0b = AbstractC22362AkN.A0b(AbstractC22362AkN.A0g(C61682qx.A00(c29xA0O, num2, zA1b ? 1 : 0, jDoubleToRawLongBits), num2, true), EnumC49692Gu.A06, C0RG.A0j, zA1b ? 1 : 0);
        CharSequence charSequence = this.A01;
        int iA03 = AbstractC42038JuL.A03(c2h4A0V, EnumC40033Iyx.A2w, null);
        Typeface typeface = Typeface.DEFAULT;
        long jA04 = AbstractC165617oR.A04();
        C2IM c2imA0Y = AbstractC165637oT.A0Y(c2h4A0V.A00, charSequence, zA1b ? 1 : 0, iA03);
        AbstractC165637oT.A1D(c2h4A0V, c2imA0Y, zA1b ? 1 : 0, Float.floatToRawIntBits(16.0f) | 9221683186994511872L);
        AbstractC165647oU.A0r(typeface, c2h4A0V, c2imA0Y, jA04);
        c2imA0Y.A2Q();
        AbstractC165647oU.A18(c2imA0Y, zA1b);
        AbstractC22361AkM.A1M(c2h4A0V, c2imA0Y, jA04);
        c2imA0Y.A01.A03 = AbstractC22358AkJ.A01(c2h4A0V, 9221683186994511872L | Float.floatToRawIntBits(19.0f));
        c2imA0Y.A2S();
        AbstractC165637oT.A1I(c2imA0Y, zA1b);
        AbstractC165637oT.A14(null, c2h4A0V, c29xA0b, c2imA0Y);
        return C2H5.A0Y(c41681s6, c2h4A0V, c29xA0G);
    }
}
