package p000X;

import android.graphics.Typeface;
import com.facebook.mig.scheme.interfaces.MigColorScheme;

/* renamed from: X.Baj, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C24124Baj extends C1H4 {
    public S2B A00;
    public MigColorScheme A01;

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        boolean zA1b = AbstractC93734aB.A1b(c479229a);
        Integer num = C0RG.A01;
        C29X c29xA0d = AbstractC165607oQ.A0d(null, AbstractC165607oQ.A0q(num, 100.0f, zA1b ? 1 : 0));
        Integer num2 = C0RG.A00;
        C29X c29xA0f = AbstractC22362AkN.A0f(C61672qw.A00(c29xA0d, num2, 100.0f, zA1b ? 1 : 0), num2, this.A01.BHB());
        C41681s6 c41681s6 = c479229a.A06;
        C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s6);
        c2h4A0V.A00(new C5LK(null, null, AbstractC22362AkN.A0K(null, 32.0d, zA1b ? 1 : 0), Integer.valueOf(AbstractC22359AkK.A0T().A03(CO9.A0i, this.A01)), null, null, null, 1.0f, 1, true));
        String strA08 = AbstractC480029j.A08(c2h4A0V, 2132027522);
        long jA0A = AbstractC165637oT.A0A(15.0f);
        int iB7T = this.A01.B7T();
        C29X c29xA0Q = AbstractC22362AkN.A0Q(null, 52.0d, zA1b ? 1 : 0);
        Typeface typeface = Typeface.DEFAULT;
        long jA04 = AbstractC165617oR.A04();
        C41681s6 c41681s62 = c2h4A0V.A00;
        C2IM c2imA0Y = AbstractC165637oT.A0Y(c41681s62, strA08, zA1b ? 1 : 0, iB7T);
        AbstractC165637oT.A1D(c2h4A0V, c2imA0Y, 1, jA0A);
        AbstractC165647oU.A0r(typeface, c2h4A0V, c2imA0Y, jA04);
        AbstractC22363AkO.A1M(c2imA0Y, zA1b);
        AbstractC165647oU.A17(c2imA0Y, AbstractC165627oS.A07(c2h4A0V, c2imA0Y, jA04), true, zA1b);
        AbstractC165637oT.A14(null, c2h4A0V, c29xA0Q, c2imA0Y);
        C29X c29xA00 = C61672qw.A00(null, num, 1.0f, 1);
        C2H4 c2h4A0V2 = AbstractC165627oS.A0V(c41681s62);
        String strA082 = AbstractC480029j.A08(c2h4A0V2, 2132027521);
        MigColorScheme migColorScheme = this.A01;
        c2h4A0V2.A00(new C25098BqR(null, C29V.A0B, this.A00, EnumC94054aj.A02, migColorScheme, strA082, null, null, null, true));
        return AbstractC165607oQ.A0Y(C2H5.A05(c41681s62, c2h4A0V2, c29xA00), c41681s6, c2h4A0V, c29xA0f);
    }
}
