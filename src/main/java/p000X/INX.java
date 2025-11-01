package p000X;

import android.graphics.Typeface;

/* loaded from: classes8.dex */
public final class INX extends C1H4 {
    public float A00;
    public int A01;
    public long A02;
    public C26217CYz A03;
    public String A04;
    public boolean A05;
    public boolean A06;

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        IPG ipg;
        AbstractC40954JZj abstractC40954JZj = (AbstractC40954JZj) C2J4.A00(c479229a, C43763Kkl.A00(c479229a, this, 49), AbstractC22352AkD.A1b(c479229a));
        C26217CYz c26217CYz = this.A03;
        boolean zA1U = AnonymousClass001.A1U(C2J4.A00(c479229a, AbstractC36435HSq.A1N(this, 17), new Object[]{c26217CYz}));
        C2JG c2jgA00 = C2JB.A00(c479229a, C43726KkA.A00);
        abstractC40954JZj.A02 = new JPG(c2jgA00);
        C43763Kkl.A01(c479229a, abstractC40954JZj, this, new Object[]{this.A04}, 48);
        C29Y c29y = C29X.A02;
        C28u c28u = C28u.CENTER;
        Integer num = C0RG.A00;
        C29X c29xA0d = AbstractC165607oQ.A0d(null, AbstractC165607oQ.A0t(num, c28u, 1));
        long jA0E = AbstractC165627oS.A0E();
        C29X c29xA00 = C61682qx.A00(c29xA0d, C0RG.A1O, 0, jA0E);
        Integer num2 = C0RG.A03;
        C29X c29xA0O = AbstractC165637oT.A0O(C61682qx.A00(c29xA00, num2, 0, jA0E), num, 345.0f > AbstractC40507JHa.A00(c479229a) * 0.88f ? r14 : 345.0f, 0);
        C41681s6 c41681s6 = c479229a.A06;
        C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s6);
        c2h4A0V.A00((c26217CYz != null && c26217CYz.A01 && this.A05) ? new IPG(AbstractC165637oT.A0N(null, AbstractC165607oQ.A0s(num2, 0, AbstractC165617oR.A03()), num, c28u, 1), EnumC65342xb.CENTER, num, null) : null);
        if (zA1U) {
            ipg = new IPG(AbstractC165637oT.A0N(null, AbstractC165607oQ.A0s(num2, 0, AbstractC165627oS.A0G()), num, c28u, 1), EnumC65342xb.CENTER, C0RG.A01, c26217CYz != null ? c26217CYz.A00 : null);
        } else {
            ipg = null;
        }
        c2h4A0V.A00(ipg);
        C29X c29xA0Y = AbstractC165627oS.A0Y(AbstractC22362AkN.A0b(AbstractC22362AkN.A0g(null, C0RG.A0u, true), EnumC49692Gu.A06, C0RG.A0j, 0), C0RG.A01, C43982KoZ.A00(abstractC40954JZj, 26));
        String str = (String) c2jgA00.A00();
        EnumC49722Gy enumC49722Gy = EnumC49722Gy.A03;
        long jFloatToRawIntBits = Float.floatToRawIntBits(10.0f / AbstractC36438HSt.A05(AbstractC480329m.A00(c2h4A0V))) | 9221683186994511872L;
        long jA04 = AbstractC22363AkO.A04(this.A00);
        boolean z = this.A05;
        int i = !z ? 1 : 0;
        int iA03 = z ? AbstractC42038JuL.A03(c2h4A0V, EnumC40033Iyx.A2Q, null) : AbstractC42038JuL.A03(c2h4A0V, EnumC40033Iyx.A2w, null);
        Typeface typeface = Typeface.DEFAULT;
        long jA042 = AbstractC165617oR.A04();
        C2IM c2imA0Y = AbstractC165637oT.A0Y(c2h4A0V.A00, str, 0, iA03);
        AbstractC165637oT.A1D(c2h4A0V, c2imA0Y, i, jA04);
        AbstractC165647oU.A0r(typeface, c2h4A0V, c2imA0Y, jA042);
        c2imA0Y.A2Q();
        c2imA0Y.A2k(0);
        c2imA0Y.A31(enumC49722Gy);
        c2imA0Y.A2V();
        c2imA0Y.A37(false);
        c2imA0Y.A2m(0);
        c2imA0Y.A2T();
        c2imA0Y.A33(null);
        AbstractC22361AkM.A1M(c2h4A0V, c2imA0Y, jA042);
        c2imA0Y.A01.A01 = AbstractC22358AkJ.A01(c2h4A0V, jFloatToRawIntBits);
        c2imA0Y.A2S();
        c2imA0Y.A39(false);
        c2imA0Y.A35(false);
        c2imA0Y.A38(false);
        c2imA0Y.A36(true);
        c2imA0Y.A1m(null);
        AbstractC165637oT.A14(null, c2h4A0V, c29xA0Y, c2imA0Y);
        return C2H5.A0F(c41681s6, c2h4A0V, c29xA0O);
    }
}
