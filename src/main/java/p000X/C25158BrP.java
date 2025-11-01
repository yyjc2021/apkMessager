package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mig.scheme.interfaces.MigColorScheme;

/* renamed from: X.BrP, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C25158BrP extends C1H4 {
    public FbUserSession A00;
    public C26861Ckl A01;
    public MigColorScheme A02;
    public boolean A03;

    private final C22825AsJ A05(InterfaceC881248q interfaceC881248q) {
        C22824AsI c22824AsIA05 = C22825AsJ.A05(interfaceC881248q.AgU());
        c22824AsIA05.A2R(this.A02);
        c22824AsIA05.A2L("");
        c22824AsIA05.A2Q(2132023117);
        AbstractC165617oR.A1L(c22824AsIA05, E3Y.A00(this, 22));
        AbstractC165617oR.A1G(c22824AsIA05, EnumC45451zD.A03);
        return c22824AsIA05.A2N();
    }

    public static C2HE A06(AbstractC88894Cm abstractC88894Cm, InterfaceC881248q interfaceC881248q, C25158BrP c25158BrP) {
        abstractC88894Cm.A21(AnonymousClass277.HORIZONTAL, EnumC45451zD.A03.sizeRes);
        C2HE c2heA05 = C2H9.A05(interfaceC881248q.AgU(), 0);
        c2heA05.A2p(c25158BrP.A02);
        c2heA05.A2h(2132023119);
        c2heA05.A2U();
        c2heA05.A2a();
        c2heA05.A2Q();
        return c2heA05;
    }

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        C24750yX.A0G(c479229a, 0);
        if (!this.A03) {
            C29Y c29y = C29X.A02;
            C29X c29xA0J = AbstractC22362AkN.A0J(null, 40.0d, 0);
            C41681s6 c41681s6 = c479229a.A06;
            C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s6);
            FbUserSession fbUserSession = this.A00;
            CAZ cazA00 = CAZ.A00(COA.A0K, null);
            C41681s6 c41681s62 = c2h4A0V.A00;
            C24069BZq c24069BZqA05 = C25448Bwm.A05(c41681s62);
            c24069BZqA05.A2O(fbUserSession);
            C24069BZq.A07(c24069BZqA05, cazA00, this.A02);
            c24069BZqA05.A1M(0);
            C25448Bwm c25448BwmA06 = C24069BZq.A06(c24069BZqA05);
            C24750yX.A0C(c25448BwmA06);
            c2h4A0V.A00(c25448BwmA06);
            C22790Arh c22790ArhA05 = C22789Arg.A05(c41681s62);
            c22790ArhA05.A0K();
            c22790ArhA05.A2P(EnumC45451zD.A04.sizeRes);
            AbstractC22353AkE.A1G(c22790ArhA05, this.A02);
            C22790Arh.A07(c22790ArhA05, A06(c22790ArhA05, c2h4A0V, this), AnonymousClass277.TOP, 0);
            C2HE c2heA0X = AbstractC22364AkP.A0X(c2h4A0V);
            c2heA0X.A2p(this.A02);
            c2heA0X.A2h(2132023118);
            AbstractC22357AkI.A1N(c2heA0X);
            c2heA0X.A1M(EnumC45451zD.A06.sizeRes);
            c22790ArhA05.A2Q(c2heA0X.A2N());
            return AbstractC165607oQ.A0Y(C22790Arh.A06(A05(c2h4A0V), c22790ArhA05), c41681s6, c2h4A0V, c29xA0J);
        }
        D9f d9fA0T = AbstractC22359AkK.A0T();
        C29Y c29y2 = C29X.A02;
        C2GD c2gd = C2GD.ABSOLUTE;
        Integer num = C0RG.A0Y;
        C29X c29xA0f = AbstractC22362AkN.A0f(AbstractC165637oT.A0S(null, num, c2gd), C0RG.A00, 0);
        C41681s6 c41681s63 = c479229a.A06;
        C2H4 c2h4A0V2 = AbstractC165627oS.A0V(c41681s63);
        FbUserSession fbUserSession2 = this.A00;
        MigColorScheme migColorScheme = this.A02;
        int iA03 = d9fA0T.A03(CO9.A0O, migColorScheme);
        CAY cay = new CAY(null, Integer.valueOf(iA03), d9fA0T.A03(CO9.A0N, migColorScheme), 247, this.A03);
        C41681s6 c41681s64 = c2h4A0V2.A00;
        C24069BZq c24069BZqA052 = C25448Bwm.A05(c41681s64);
        c24069BZqA052.A2O(fbUserSession2);
        C24069BZq.A07(c24069BZqA052, cay, migColorScheme);
        AnonymousClass277 anonymousClass277 = AnonymousClass277.TOP;
        c24069BZqA052.A1z(anonymousClass277, 0);
        EnumC45451zD enumC45451zD = EnumC45451zD.A06;
        c24069BZqA052.A1M(enumC45451zD.sizeRes);
        C25448Bwm c25448BwmA062 = C24069BZq.A06(c24069BZqA052);
        C24750yX.A0C(c25448BwmA062);
        c2h4A0V2.A00(c25448BwmA062);
        C22790Arh c22790ArhA052 = C22789Arg.A05(c41681s64);
        c22790ArhA052.A0K();
        c22790ArhA052.A2P(EnumC45451zD.A04.sizeRes);
        AbstractC22353AkE.A1G(c22790ArhA052, this.A02);
        C22790Arh.A07(c22790ArhA052, A06(c22790ArhA052, c2h4A0V2, this), anonymousClass277, 0);
        C2HE c2heA0X2 = AbstractC22364AkP.A0X(c2h4A0V2);
        c2heA0X2.A2p(this.A02);
        c2heA0X2.A2h(2132023118);
        AbstractC22357AkI.A1N(c2heA0X2);
        c2heA0X2.A1M(enumC45451zD.sizeRes);
        c22790ArhA052.A2Q(c2heA0X2.A2N());
        c2h4A0V2.A00(C22790Arh.A06(A05(c2h4A0V2), c22790ArhA052));
        C29X c29xA0K = AbstractC22362AkN.A0K(AbstractC165637oT.A0S(null, num, c2gd), 9.0d, 0);
        C2H4 c2h4A0V3 = AbstractC165627oS.A0V(c41681s64);
        C93934aX c93934aXA0h = AbstractC22353AkE.A0h(c2h4A0V3);
        c93934aXA0h.A2T(this.A02);
        c93934aXA0h.A2Q();
        c93934aXA0h.A2Z(false);
        c93934aXA0h.A0F();
        C28261DSh.A03(c93934aXA0h, this, 122);
        c93934aXA0h.A2a(false);
        AbstractC165627oS.A1I(c93934aXA0h.A2N(), c41681s64, c2h4A0V3, c2h4A0V2, c29xA0K);
        return C2H5.A0F(c41681s63, c2h4A0V2, c29xA0f);
    }
}
