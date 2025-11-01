package p000X;

import android.graphics.Typeface;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import redex.C$StoreFenceHelper;

/* renamed from: X.Bh1 */
/* loaded from: classes6.dex */
public final class C24514Bh1 extends C1H4 {
    public long A00;
    public FbUserSession A01;
    public MigColorScheme A02;
    public String A03;
    public String A04;

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        boolean zA1b = AbstractC93734aB.A1b(c479229a);
        C29X c29xA0d = AbstractC165607oQ.A0d(null, AbstractC165607oQ.A0q(C0RG.A00, 90.0f, zA1b ? 1 : 0));
        long jA0E = AbstractC165627oS.A0E();
        int iAeB = this.A02.AeB();
        long jA0H = AbstractC165627oS.A0H();
        C41681s6 c41681s6 = c479229a.A06;
        C6G4 c6g4A05 = C6G3.A05(c41681s6);
        c6g4A05.A2i(true);
        AbstractC22361AkM.A1L(c479229a, c6g4A05, iAeB, jA0E);
        AbstractC22360AkL.A1H(c479229a, c6g4A05, jA0H);
        c6g4A05.A2X(zA1b ? 1 : 0);
        c6g4A05.A2R();
        c6g4A05.A2Q();
        AbstractC22361AkM.A1N(c6g4A05, zA1b);
        C29X c29xA0P = AbstractC22362AkN.A0P(null, 16.0d, zA1b ? 1 : 0);
        C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s6);
        c2h4A0V.A00(new IRE(SY2.A1G, EnumC40079Izt.SIZE_24, EnumC40081Izv.FILLED, EnumC41571rt.A01, (HTO) I1I.A06(HTO.A00, AbstractC22352AkD.A0f(jA0H))));
        C29X c29xA0I = AbstractC22362AkN.A0I(null, 8.0d, zA1b ? 1 : 0);
        C41681s6 c41681s62 = c2h4A0V.A00;
        C2H4 c2h4A0V2 = AbstractC165627oS.A0V(c41681s62);
        FbUserSession fbUserSession = this.A01;
        MigColorScheme migColorScheme = this.A02;
        String str = this.A04;
        long j = this.A00;
        AbstractC93764aE.A0j(1, fbUserSession, migColorScheme, str);
        C24953Bo6 c24953Bo6 = new C24953Bo6();
        c24953Bo6.A01 = fbUserSession;
        c24953Bo6.A02 = migColorScheme;
        c24953Bo6.A03 = str;
        c24953Bo6.A00 = j;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        c2h4A0V2.A00(c24953Bo6);
        String str2 = this.A03;
        int iBCT = migColorScheme.BCT();
        C41681s6 c41681s63 = c2h4A0V2.A00;
        Typeface typefaceA01 = C43911wQ.A01(c41681s63.A0C, C0RG.A01);
        long jA0A = AbstractC165637oT.A0A(14.0f);
        long jA04 = AbstractC165617oR.A04();
        C2IM c2imA0Y = AbstractC165637oT.A0Y(c41681s63, str2, zA1b ? 1 : 0, iBCT);
        AbstractC165637oT.A1D(c2h4A0V2, c2imA0Y, zA1b ? 1 : 0, jA0A);
        AbstractC165647oU.A0r(typefaceA01, c2h4A0V2, c2imA0Y, jA04);
        c2imA0Y.A30(null);
        AbstractC165647oU.A18(c2imA0Y, zA1b);
        AbstractC165647oU.A17(c2imA0Y, AbstractC165627oS.A07(c2h4A0V2, c2imA0Y, jA04), true, zA1b);
        AbstractC165627oS.A1I(AbstractC165607oQ.A0i(null, c2imA0Y), c41681s62, c2h4A0V2, c2h4A0V, c29xA0I);
        return AbstractC22359AkK.A0Q(C2H5.A0W(c41681s6, c2h4A0V, c29xA0P), c29xA0d, c6g4A05);
    }
}
