package p000X;

import android.content.Context;
import android.graphics.Typeface;

/* renamed from: X.BaE, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C24093BaE extends C1H4 {
    public InterfaceC22548AnS A00;

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        boolean zA1b = AbstractC93734aB.A1b(c479229a);
        C29X c29xA00 = C61682qx.A00(null, C0RG.A1O, zA1b ? 1 : 0, AbstractC22357AkI.A08());
        C41681s6 c41681s6 = c479229a.A06;
        C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s6);
        long jDoubleToRawLongBits = Double.doubleToRawLongBits(118.0d);
        Integer num = C0RG.A0A;
        C29X c29xA002 = C61682qx.A00(null, num, zA1b ? 1 : 0, jDoubleToRawLongBits);
        Integer num2 = C0RG.A0C;
        C29X c29xA003 = C61672qw.A00(c29xA002, num2, 0.0f, 1);
        String strA08 = AbstractC480029j.A08(c2h4A0V, 2132023153);
        InterfaceC22548AnS interfaceC22548AnS = this.A00;
        int iCsH = interfaceC22548AnS.CsH(C0RG.A0c);
        C41681s6 c41681s62 = c2h4A0V.A00;
        Context context = c41681s62.A0C;
        Typeface typefaceA01 = C43911wQ.A01(context, C0RG.A0N);
        long jA04 = AbstractC165617oR.A04();
        C2IM c2imA0Y = AbstractC165637oT.A0Y(c41681s62, strA08, zA1b ? 1 : 0, iCsH);
        AbstractC165637oT.A1D(c2h4A0V, c2imA0Y, zA1b ? 1 : 0, Float.floatToRawIntBits(20.0f) | 9221683186994511872L);
        AbstractC165647oU.A0r(typefaceA01, c2h4A0V, c2imA0Y, jA04);
        c2imA0Y.A2Q();
        AbstractC165647oU.A18(c2imA0Y, zA1b);
        AbstractC22361AkM.A1M(c2h4A0V, c2imA0Y, jA04);
        c2imA0Y.A2Z(0.0f);
        AbstractC165637oT.A1I(c2imA0Y, zA1b);
        AbstractC165637oT.A14(null, c2h4A0V, c29xA003, c2imA0Y);
        C29X c29xA0M = AbstractC22361AkM.A0M(C61682qx.A00(null, C0RG.A0G, zA1b ? 1 : 0, AbstractC22357AkI.A0A()), AbstractC165607oQ.A0s(num, zA1b ? 1 : 0, AbstractC165627oS.A0G()), num2, 0.0f, 1);
        String strA082 = AbstractC480029j.A08(c2h4A0V, 2132023152);
        int iCsH2 = interfaceC22548AnS.CsH(C0RG.A0e);
        long jA042 = AbstractC22363AkO.A04(16.0f);
        Typeface typefaceA012 = C43911wQ.A01(context, C0RG.A01);
        C2IM c2imA0Y2 = AbstractC165637oT.A0Y(c41681s62, strA082, zA1b ? 1 : 0, iCsH2);
        AbstractC165637oT.A1D(c2h4A0V, c2imA0Y2, zA1b ? 1 : 0, jA042);
        AbstractC165647oU.A0r(typefaceA012, c2h4A0V, c2imA0Y2, jA04);
        c2imA0Y2.A2Q();
        AbstractC165647oU.A18(c2imA0Y2, zA1b);
        AbstractC22361AkM.A1M(c2h4A0V, c2imA0Y2, jA04);
        c2imA0Y2.A2Z(0.0f);
        AbstractC165637oT.A1I(c2imA0Y2, zA1b);
        AbstractC165637oT.A14(null, c2h4A0V, c29xA0M, c2imA0Y2);
        return C2H5.A0F(c41681s6, c2h4A0V, c29xA00);
    }
}
