package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import redex.C$StoreFenceHelper;

/* renamed from: X.Bir, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C24628Bir extends C1H4 {
    public FbUserSession A00;
    public B5A A01;
    public MigColorScheme A02;
    public String A03;
    public String A04;
    public boolean A05;

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        CharSequence charSequenceA08;
        C57162hE c57162hE = (C57162hE) C2J4.A00(c479229a, C29422DsN.A00, AbstractC22352AkD.A1b(c479229a));
        C2JG c2jgA0T = AbstractC22352AkD.A0T(c479229a, C29423DsO.A00);
        Integer num = C0RG.A00;
        C29X c29xA0d = AbstractC165607oQ.A0d(null, AbstractC165607oQ.A0q(num, 100.0f, 0));
        Integer num2 = C0RG.A01;
        C29X c29xA00 = C61672qw.A00(c29xA0d, num2, 100.0f, 0);
        MigColorScheme migColorScheme = this.A02;
        C29X c29xA0Y = AbstractC165627oS.A0Y(AbstractC165637oT.A0R(C61692qy.A01(c29xA00, num, AbstractC22357AkI.A0M(migColorScheme), 2), num2, 2, true), num, C22404Al4.A0B(this, 38));
        C41681s6 c41681s6 = c479229a.A06;
        C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s6);
        C41681s6 c41681s62 = c2h4A0V.A00;
        C93994ad c93994adA05 = C93974ab.A05(c41681s62);
        FbUserSession fbUserSession = this.A00;
        c93994adA05.A2P(fbUserSession);
        c93994adA05.A2W(false);
        c93994adA05.A0q(100.0f);
        c93994adA05.A2S(EnumC34121dP.A03);
        c93994adA05.A2T(C28260DSg.A00(this, 20));
        c93994adA05.A2R(migColorScheme);
        c2h4A0V.A00(c93994adA05.A2N());
        C2HE c2heA0o = AbstractC165607oQ.A0o(c41681s62, false);
        c2heA0o.A2q(this.A03);
        c2heA0o.A2p(migColorScheme);
        c2heA0o.A2X();
        c2heA0o.A2U();
        c2heA0o.A2S();
        AbstractC165617oR.A1D(c2heA0o, EnumC45451zD.A04);
        AbstractC93744aC.A1H(c2h4A0V, c2heA0o);
        C22404Al4 c22404Al4A0B = C22404Al4.A0B(c2jgA0T, 39);
        C18O.A1L(fbUserSession, 1, c57162hE);
        C24402BfD c24402BfD = new C24402BfD();
        c24402BfD.A00 = fbUserSession;
        c24402BfD.A02 = migColorScheme;
        c24402BfD.A01 = c57162hE;
        c24402BfD.A03 = c22404Al4A0B;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        c2h4A0V.A00(c24402BfD);
        boolean zA1Y = AbstractC165627oS.A1Y(c2jgA0T);
        C29X c29xA002 = C61672qw.A00(null, num, 100.0f, 0);
        long jA08 = AbstractC22359AkK.A08(EnumC45451zD.A05);
        Integer num3 = C0RG.A06;
        C29X c29xA003 = C61682qx.A00(c29xA002, num3, 0, jA08);
        C2H4 c2h4A0V2 = AbstractC165627oS.A0V(c41681s62);
        C41681s6 c41681s63 = c2h4A0V2.A00;
        C2HE c2heA0o2 = AbstractC165607oQ.A0o(c41681s63, false);
        if (this.A05) {
            C0DK c0dkA0H = AbstractC165637oT.A0H(c41681s63.A0C);
            AbstractC22354AkF.A1A(c0dkA0H, c2h4A0V2, 2132031133);
            charSequenceA08 = AbstractC22362AkN.A07(c0dkA0H, AbstractC480029j.A08(c2h4A0V2, 2132031131));
        } else {
            charSequenceA08 = AbstractC480029j.A08(c2h4A0V2, 2132031132);
        }
        c2heA0o2.A2q(charSequenceA08);
        MigColorScheme migColorScheme2 = this.A02;
        c2heA0o2.A2p(migColorScheme2);
        c2heA0o2.A2o(C29T.A0B);
        C29V c29v = C29V.A0B;
        c2heA0o2.A2n(c29v);
        c2heA0o2.A2S();
        AbstractC93744aC.A1H(c2h4A0V2, c2heA0o2);
        AbstractC22358AkJ.A1C(new C25098BqR(AbstractC22362AkN.A0c(C61672qw.A00(null, num, 100.0f, 0), EnumC45451zD.A03, num3, 0), c29v, new DS7(13, c2h4A0V2, c57162hE, this), EnumC94054aj.A02, migColorScheme2, AbstractC480029j.A08(c2h4A0V2, 2132031130), null, null, null, zA1Y), c41681s62, c2h4A0V2, c2h4A0V, c29xA003);
        return C2H5.A0E(c41681s6, c2h4A0V, c29xA0Y);
    }
}
