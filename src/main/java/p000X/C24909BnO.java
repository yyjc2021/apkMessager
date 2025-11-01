package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mig.scheme.interfaces.MigColorScheme;

/* renamed from: X.BnO, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C24909BnO extends C1H4 {
    public FbUserSession A00;
    public C26871Ckv A01;
    public MigColorScheme A02;

    private final C5D2 A05(EnumC34131dQ enumC34131dQ) {
        int iA04 = AbstractC93754aD.A0O().A04(enumC34131dQ);
        MigColorScheme migColorScheme = this.A02;
        return AbstractC27714D0z.A01("", iA04, migColorScheme.Ab7(), migColorScheme.B7S());
    }

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        C24750yX.A0G(c479229a, 0);
        D9f d9fA0T = AbstractC22359AkK.A0T();
        C29Y c29y = C29X.A02;
        int iBHB = this.A02.BHB();
        Integer num = C0RG.A00;
        C29X c29xA0d = AbstractC165607oQ.A0d(null, AbstractC22361AkM.A0d(num, iBHB));
        C41681s6 c41681s6 = c479229a.A06;
        C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s6);
        C41681s6 c41681s62 = c2h4A0V.A00;
        C93934aX c93934aXA0X = AbstractC22355AkG.A0X(c41681s62, false);
        MigColorScheme migColorScheme = this.A02;
        c93934aXA0X.A2T(migColorScheme);
        c93934aXA0X.A2a(false);
        C28261DSh.A03(c93934aXA0X, this, 133);
        c93934aXA0X.A2U(EnumC34121dP.A06);
        AbstractC22361AkM.A1G(c2h4A0V, migColorScheme, c93934aXA0X);
        EnumC45451zD enumC45451zD = EnumC45451zD.A06;
        C29X c29xA0G = AbstractC22362AkN.A0G(null, AbstractC22352AkD.A00(enumC45451zD), 0);
        C2H4 c2h4A0V2 = AbstractC165627oS.A0V(c41681s62);
        C41681s6 c41681s63 = c2h4A0V2.A00;
        C49312Fh c49312FhA05 = C49302Fg.A05(c41681s63, 0);
        c49312FhA05.A2R(d9fA0T.A03(COA.A0r, this.A02));
        c49312FhA05.A0p(570.0f);
        c49312FhA05.A0a(150.0f);
        AbstractC165607oQ.A1Q(c2h4A0V2, c49312FhA05);
        C2HE c2heA0o = AbstractC165607oQ.A0o(c41681s63, false);
        c2heA0o.A2h(2132023615);
        c2heA0o.A2p(this.A02);
        c2heA0o.A2a();
        c2heA0o.A2U();
        AbstractC165617oR.A1G(c2heA0o, EnumC45451zD.A05);
        float f = AbstractC26689Chx.A00;
        c2heA0o.A0u(f);
        c2heA0o.A2Q();
        C2HE c2heA0e = AbstractC22360AkL.A0e(c41681s63, c2h4A0V2, c2heA0o, 0);
        c2heA0e.A2v(false);
        c2heA0e.A2h(2132023614);
        c2heA0e.A2p(this.A02);
        c2heA0e.A2c();
        c2heA0e.A2V();
        c2heA0e.A0u(f);
        c2heA0e.A2Q();
        AbstractC22358AkJ.A1C(c2heA0e.A2N(), c41681s62, c2h4A0V2, c2h4A0V, c29xA0G);
        DBB dbbA00 = AbstractC22358AkJ.A0k().A00(c41681s62, this.A02);
        CJ8 cj8 = CJ8.REGULAR;
        dbbA00.A0F(new C27378Ctr(A05(EnumC34131dQ.A5A), null, DRS.A00(this, 80), null, cj8, AbstractC480029j.A08(c2h4A0V, 2132023611), AbstractC480029j.A08(c2h4A0V, 2132023610), num, "android.widget.Button", null, 0L, true, false, false));
        dbbA00.A0F(new C27378Ctr(A05(EnumC34131dQ.A1j), null, DRS.A00(this, 81), null, cj8, AbstractC480029j.A08(c2h4A0V, 2132023609), AbstractC480029j.A08(c2h4A0V, 2132023608), num, "android.widget.Button", null, 0L, true, false, false));
        dbbA00.A0F(new C27378Ctr(A05(EnumC34131dQ.A28), null, DRS.A00(this, 82), null, cj8, AbstractC480029j.A08(c2h4A0V, 2132023613), AbstractC480029j.A08(c2h4A0V, 2132023612), num, "android.widget.Button", null, 0L, true, false, false));
        C29X c29xA0K = AbstractC22363AkO.A0K(AbstractC22362AkN.A0T(null, AbstractC22355AkG.A0d(C0RG.A01), 1), enumC45451zD, 0);
        AbstractC165627oS.A1I(dbbA00.A0A(), c41681s62, AbstractC165627oS.A0V(c41681s62), c2h4A0V, c29xA0K);
        return C2H5.A0F(c41681s6, c2h4A0V, c29xA0d);
    }
}
