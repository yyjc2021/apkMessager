package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mig.scheme.interfaces.MigColorScheme;

/* renamed from: X.BgS */
/* loaded from: classes6.dex */
public final class C24479BgS extends C1H4 {
    public FbUserSession A00;
    public C26783CjU A01;
    public S2B A02;
    public MigColorScheme A03;
    public InterfaceC36401HRb A04;

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        C24750yX.A0G(c479229a, 0);
        C2JG c2jgA00 = C2JB.A00(c479229a, C29267Dps.A00);
        C2JG c2jgA002 = C2JB.A00(c479229a, C29265Dpq.A00);
        C2JG c2jgA0T = AbstractC22352AkD.A0T(c479229a, C29266Dpr.A00);
        int iBHB = this.A03.BHB();
        Integer num = C0RG.A00;
        C29X c29xA0d = AbstractC165607oQ.A0d(null, AbstractC22361AkM.A0d(num, iBHB));
        C41681s6 c41681s6 = c479229a.A06;
        C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s6);
        C93934aX c93934aXA0h = AbstractC22353AkE.A0h(c2h4A0V);
        c93934aXA0h.A2T(this.A03);
        c93934aXA0h.A2V(this.A04);
        c93934aXA0h.A20(AnonymousClass277.TOP, 100);
        c93934aXA0h.A2a(false);
        AbstractC22355AkG.A1L(c2h4A0V, c93934aXA0h);
        c2h4A0V.A00(new C25014Bp5(null, CJ9.A02, new BW5(null, null, AbstractC480029j.A08(c2h4A0V, 2132019696), null, AbstractC480029j.A08(c2h4A0V, 2132019699), null, true, true), null, this.A03, false));
        BRX brx = (!AbstractC165627oS.A1Y(c2jgA00) || AbstractC165627oS.A1Y(c2jgA0T)) ? null : new BRX(AbstractC480029j.A08(c2h4A0V, 2132019700), true);
        FbUserSession fbUserSession = this.A00;
        MigColorScheme migColorScheme = this.A03;
        String strA08 = AbstractC480029j.A08(c2h4A0V, 2132019697);
        C49332Fj c49332FjA0b = AbstractC165607oQ.A0b(C29979E3u.A00(c2jgA002, c2jgA0T, this, c2jgA00, 18));
        Integer num2 = C0RG.A1O;
        c2h4A0V.A00(new C25140Br7(fbUserSession, c49332FjA0b, null, C61672qw.A00(C61672qw.A00(C61672qw.A00(C61672qw.A00(null, num2, 50.0f, 1), C0RG.A0F, 16.0f, 0), C0RG.A0D, 5.0f, 0), C0RG.A0E, 5.0f, 0), C29T.A09, CJ7.A02, EnumC25925CJx.A04, brx, migColorScheme, strA08, 0, 32, AbstractC22353AkE.A01(), false));
        String strA0q = AbstractC22352AkD.A0q(c2jgA002);
        boolean zA1Y = AbstractC165627oS.A1Y(c2jgA0T);
        String strA082 = AbstractC480029j.A08(c2h4A0V, 2132019698);
        return AbstractC165607oQ.A0Y(new C25098BqR(AbstractC22360AkL.A0U(C61692qy.A01(AbstractC22361AkM.A0L(null, 1), num, C28u.STRETCH, 1), num2, 1), C29V.A0B, new DS8(c2h4A0V, c2jgA00, this, strA0q, zA1Y), EnumC94054aj.A02, this.A03, strA082, AbstractC480029j.A08(c2h4A0V, 2132019698), null, null, C18O.A1T(strA0q.length())), c41681s6, c2h4A0V, c29xA0d);
    }
}
