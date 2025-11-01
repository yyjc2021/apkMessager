package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mig.scheme.interfaces.MigColorScheme;

/* renamed from: X.BeA, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C24337BeA extends C1H4 {
    public FbUserSession A00;
    public S2B A01;
    public MigColorScheme A02;
    public InterfaceC36401HRb A03;

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        boolean zA1b = AbstractC93734aB.A1b(c479229a);
        int iBHB = this.A02.BHB();
        Integer num = C0RG.A00;
        C29X c29xA0d = AbstractC165607oQ.A0d(null, AbstractC165607oQ.A0t(num, AbstractC165607oQ.A0f(iBHB), 2));
        C41681s6 c41681s6 = c479229a.A06;
        C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s6);
        MigColorScheme migColorScheme = this.A02;
        C29X c29xA0Q = AbstractC165637oT.A0Q(null, num, migColorScheme.BHB(), 2);
        C41681s6 c41681s62 = c2h4A0V.A00;
        C2H4 c2h4A0V2 = AbstractC165627oS.A0V(c41681s62);
        CAX cax = new CAX(CO9.A0I, 2.0f, zA1b);
        String strA08 = AbstractC480029j.A08(c2h4A0V2, 2132019705);
        EnumC34131dQ enumC34131dQ = EnumC34131dQ.A1o;
        String strA082 = AbstractC480029j.A08(c2h4A0V2, 2132019702);
        C29V c29v = C29V.A09;
        C29T c29t = C29T.A0D;
        AbstractC165627oS.A1I(new C25014Bp5(null, CJ9.A02, new BW5(null, cax, null, null, strA08, AbstractC22356AkH.A10(BSR.A00(enumC34131dQ, c29v, c29t, strA082), BSR.A00(enumC34131dQ, c29v, c29t, AbstractC480029j.A08(c2h4A0V2, 2132019704)), BSR.A00(enumC34131dQ, c29v, c29t, AbstractC480029j.A08(c2h4A0V2, 2132019703))), true, true), null, migColorScheme, zA1b), c41681s62, c2h4A0V2, c2h4A0V, c29xA0Q);
        C93934aX c93934aXA05 = C93914aV.A05(c41681s62);
        c93934aXA05.A2Q();
        c93934aXA05.A2T(this.A02);
        C2GD c2gd = C2GD.ABSOLUTE;
        c93934aXA05.A25(c2gd);
        c93934aXA05.A2V(this.A03);
        c93934aXA05.A2a(zA1b);
        c93934aXA05.A20(AnonymousClass277.TOP, 35);
        c93934aXA05.A2Z(zA1b);
        AbstractC22355AkG.A1L(c2h4A0V, c93934aXA05);
        String strA083 = AbstractC480029j.A08(c2h4A0V, 2132019701);
        MigColorScheme migColorScheme2 = this.A02;
        return AbstractC165607oQ.A0Y(new C25098BqR(AbstractC22360AkL.A0U(C61692qy.A01(C61692qy.A01(null, C0RG.A0Y, c2gd, 1), num, C28u.STRETCH, 1), C0RG.A1O, 1), C29V.A0B, this.A01, EnumC94054aj.A02, migColorScheme2, strA083, null, null, null, true), c41681s6, c2h4A0V, c29xA0d);
    }
}
