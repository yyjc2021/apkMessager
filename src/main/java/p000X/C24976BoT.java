package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mig.scheme.interfaces.MigColorScheme;

/* renamed from: X.BoT */
/* loaded from: classes6.dex */
public final class C24976BoT extends C1H4 {
    public static final long A04 = C18O.A05(EnumC45451zD.A07);
    public FbUserSession A00;
    public MigColorScheme A01;
    public C27044Cnv A02;
    public boolean A03;

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        C1GB c1gbA2N;
        C1GB c1gbA03;
        C24750yX.A0G(c479229a, 0);
        C2JG c2jgA0T = AbstractC22352AkD.A0T(c479229a, C29525Du2.A00);
        C29X c29xA0d = AbstractC165607oQ.A0d(null, AbstractC22362AkN.A0m(this.A01));
        C41681s6 c41681s6 = c479229a.A06;
        C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s6);
        long j = A04;
        C29X c29xA00 = C61672qw.A00(C61682qx.A00(C61682qx.A00(null, C0RG.A0A, 0, j), C0RG.A0E, 0, j), C0RG.A0C, 0.0f, 1);
        C41681s6 c41681s62 = c2h4A0V.A00;
        C2H4 c2h4A0V2 = AbstractC165627oS.A0V(c41681s62);
        C45761zk c45761zkA0F = AbstractC22355AkG.A0F();
        C94034ah c94034ahA05 = C94024ag.A05(c2h4A0V2.A00);
        MigColorScheme migColorScheme = this.A01;
        c94034ahA05.A2T(migColorScheme);
        AbstractC165607oQ.A1M(c94034ahA05);
        c94034ahA05.A2P(48.0f);
        EnumC34121dP enumC34121dP = EnumC34121dP.A02;
        AbstractC22353AkE.A1F(enumC34121dP.iconName, c45761zkA0F, c94034ahA05);
        c94034ahA05.A2R(migColorScheme.B7P());
        c94034ahA05.A17(enumC34121dP.contentDescriptionResId);
        c94034ahA05.A01.A09 = true;
        c94034ahA05.A0Z(0.0f);
        AbstractC165617oR.A1L(c94034ahA05, C29978E3t.A00(c2jgA0T, this, 25));
        AbstractC165627oS.A1H(c94034ahA05.A2N(), c41681s62, c2h4A0V2, c2h4A0V, c29xA00);
        C29X c29xA0I = AbstractC22361AkM.A0I(C61682qx.A00(null, C0RG.A09, 0, j));
        C2H4 c2h4A0V3 = AbstractC165627oS.A0V(c41681s62);
        if (AbstractC165627oS.A1Y(c2jgA0T)) {
            C38390IJn c38390IJnA05 = C38693IVi.A05(c2h4A0V3.A00);
            c38390IJnA05.A0q(50.0f);
            String strA08 = AbstractC480029j.A08(c2h4A0V3, 2132029262);
            C38693IVi c38693IVi = c38390IJnA05.A01;
            c38693IVi.A0S = strA08;
            c38693IVi.A0G = 16;
            c38693IVi.A0B = 1;
            c38693IVi.A07 = 268435456;
            c38390IJnA05.A27(ECE.A00(202));
            MigColorScheme migColorScheme2 = this.A01;
            AbstractC22353AkE.A1G(c38390IJnA05, migColorScheme2);
            int iB7S = migColorScheme2.B7S();
            C38693IVi c38693IVi2 = c38390IJnA05.A01;
            c38693IVi2.A0F = iB7S;
            c38693IVi2.A0W = true;
            c38693IVi2.A0X = true;
            c38390IJnA05.A01.A0P = AbstractC165607oQ.A0b(new C29977E3s(this, 47));
            C38390IJn.A06(c38390IJnA05);
            c38390IJnA05.A0D();
            c1gbA2N = c38390IJnA05.A01;
            C24750yX.A0C(c1gbA2N);
        } else {
            FbUserSession fbUserSession = this.A00;
            String strA082 = AbstractC480029j.A08(c2h4A0V3, 2132029264);
            C22887AtJ c22887AtJ = new C22887AtJ(c2h4A0V3.A00, new C22886AtI());
            c22887AtJ.A2P(fbUserSession);
            c22887AtJ.A2S(this.A01);
            c22887AtJ.A2T(strA082);
            c22887AtJ.A2L(strA082);
            c22887AtJ.A2R(C29T.A08);
            c22887AtJ.A2Q(C29V.A09);
            c22887AtJ.A2D(true);
            c1gbA2N = c22887AtJ.A2N();
        }
        C2H4 c2h4A0P = AbstractC22360AkL.A0P(AbstractC165607oQ.A0c(c1gbA2N, c41681s62, c2h4A0V3, c29xA0I), c41681s62, c2h4A0V);
        if (AbstractC165627oS.A1Y(c2jgA0T)) {
            c1gbA03 = null;
        } else {
            C45761zk c45761zkA0F2 = AbstractC22355AkG.A0F();
            int i = AbstractC93944aY.A00;
            C141436jZ c141436jZA0W = AbstractC22363AkO.A0W(c2h4A0P, 2132029262);
            AbstractC22353AkE.A1E(EnumC34131dQ.A4s, c45761zkA0F2, c141436jZA0W);
            c141436jZA0W.A09 = true;
            MigColorScheme migColorScheme3 = this.A01;
            c141436jZA0W.A00(migColorScheme3);
            c1gbA03 = AbstractC22354AkF.A0m(new DS1(c2jgA0T, 1), c141436jZA0W).A03(c2h4A0P.A00, migColorScheme3.B7P(), 48);
        }
        c2h4A0P.A00(c1gbA03);
        C2H4 c2h4A0P2 = AbstractC22360AkL.A0P(C2H5.A0V(c41681s62, c2h4A0P), c41681s62, c2h4A0V);
        int i2 = AbstractC93944aY.A00;
        DBA dbaA01 = DBA.A01(c2h4A0P2, 2132029263);
        dbaA01.A05 = this.A03;
        MigColorScheme migColorScheme4 = this.A01;
        dbaA01.A0B(migColorScheme4);
        dbaA01.A0A(new DS1(this, 0));
        AbstractC22359AkK.A1I(dbaA01.A09().A03(c2h4A0P2.A00, migColorScheme4.B7P(), 48), c41681s62, c2h4A0P2, c2h4A0V);
        return C2H5.A0Y(c41681s6, c2h4A0V, c29xA0d);
    }
}
