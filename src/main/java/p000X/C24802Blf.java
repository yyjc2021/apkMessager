package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mig.scheme.interfaces.MigColorScheme;

/* renamed from: X.Blf */
/* loaded from: classes6.dex */
public final class C24802Blf extends C1H4 {
    public int A00;
    public int A01;
    public FbUserSession A02;
    public EnumC25885CIf A03;
    public AbstractC27651CzM A04;
    public MigColorScheme A05;
    public String A06;
    public String A07;
    public boolean A08;
    public boolean A09;
    public boolean A0A;

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        DBA dbaA01;
        DS3 ds3;
        C22766ArI c22766ArIA2N;
        C24750yX.A0G(c479229a, 0);
        C2JG c2jgA00 = C2JB.A00(c479229a, C29199Dok.A00);
        C2JG c2jgA0T = AbstractC22352AkD.A0T(c479229a, C29683Dwc.A01(this, 15));
        MigColorScheme migColorScheme = this.A05;
        int iBHB = migColorScheme.BHB();
        Integer num = C0RG.A00;
        C29X c29xA00 = C61672qw.A00(AbstractC165607oQ.A0d(null, AbstractC22361AkM.A0d(num, iBHB)), num, 100.0f, 0);
        Integer num2 = C0RG.A01;
        C29X c29xA002 = C61672qw.A00(c29xA00, num2, 100.0f, 0);
        C41681s6 c41681s6 = c479229a.A06;
        C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s6);
        Integer num3 = C0RG.A0C;
        C29X c29xA003 = C61672qw.A00(null, num3, 0.0f, 1);
        C41681s6 c41681s62 = c2h4A0V.A00;
        C2H4 c2h4A0V2 = AbstractC165627oS.A0V(c41681s62);
        FbUserSession fbUserSession = this.A02;
        EnumC25885CIf enumC25885CIf = this.A03;
        int iOrdinal = enumC25885CIf.ordinal();
        if (iOrdinal == 0) {
            int i = AbstractC93944aY.A00;
            dbaA01 = DBA.A01(c2h4A0V2, 2132024574);
            dbaA01.A02 = migColorScheme;
            ds3 = new DS3(c2jgA0T, this, 7);
        } else {
            if (iOrdinal != 1) {
                throw C18N.A16();
            }
            int i2 = AbstractC93944aY.A00;
            dbaA01 = DBA.A01(c2h4A0V2, 2132024575);
            dbaA01.A02 = migColorScheme;
            ds3 = new DS3(c2jgA0T, this, 8);
        }
        dbaA01.A0A(ds3);
        dbaA01.A05 = AbstractC165627oS.A1Y(c2jgA00);
        C93954aZ c93954aZA09 = dbaA01.A09();
        C41681s6 c41681s63 = c2h4A0V2.A00;
        C93934aX c93934aXA0f = AbstractC22360AkL.A0f(c41681s63, migColorScheme, false);
        c93934aXA0f.A2b(false);
        AbstractC22354AkF.A1W(c93934aXA0f, c2h4A0V2, 2132024248);
        c93934aXA0f.A2V(new DSZ(this, c2jgA00, 3));
        AbstractC22359AkK.A1M(c2h4A0V2, c93934aXA0f, c93954aZA09);
        C29X c29xA0M = AbstractC22361AkM.A0M(null, AbstractC22355AkG.A0f(num, 0), num3, 0.0f, 1);
        EnumC45451zD enumC45451zD = EnumC45451zD.A03;
        long jA05 = C18O.A05(enumC45451zD);
        EnumC45451zD enumC45451zD2 = EnumC45451zD.A05;
        C29X c29xA0L = AbstractC165637oT.A0L(c29xA0M, AbstractC165607oQ.A0r(0, jA05), 0, C18O.A05(enumC45451zD2));
        C2H4 c2h4A0V3 = AbstractC165627oS.A0V(c41681s63);
        C2HE c2heA0n = AbstractC165607oQ.A0n(c2h4A0V3.A00, migColorScheme, 0);
        AbstractC165627oS.A1O(c2heA0n, AbstractC480029j.A08(c2h4A0V3, 2132024572));
        AbstractC165627oS.A1H(c2heA0n.A2N(), c41681s63, c2h4A0V3, c2h4A0V2, c29xA0L);
        C24073BZu c24073BZuA06 = C24073BZu.A06(fbUserSession, c41681s63);
        c24073BZuA06.A2Y(this.A06);
        AbstractC165617oR.A1H(c24073BZuA06, enumC45451zD);
        AbstractC93744aC.A1E(c24073BZuA06, enumC45451zD2);
        AbstractC165617oR.A1G(c24073BZuA06, EnumC45451zD.A04);
        C24073BZu.A08(c24073BZuA06);
        C24073BZu.A0B(c24073BZuA06, new C29972E3n(46, c2jgA0T, c2jgA00, this));
        C24073BZu.A0A(c24073BZuA06, c2h4A0V2, 2132024248);
        c24073BZuA06.A2X(migColorScheme);
        C24073BZu.A09(c24073BZuA06, this.A01);
        c24073BZuA06.A2Q(20);
        c24073BZuA06.A2R(3);
        c24073BZuA06.A0Z(0.0f);
        C25502Bxe c25502BxeA2N = c24073BZuA06.A2N();
        C24750yX.A0C(c25502BxeA2N);
        AbstractC165627oS.A1I(c25502BxeA2N, c41681s62, c2h4A0V2, c2h4A0V, c29xA003);
        C29X c29xA0Q = AbstractC165647oU.A0Q(null, num2, num3, 1.0f, 1);
        C2H4 c2h4A0V4 = AbstractC165627oS.A0V(c41681s62);
        C53E c53eA0L = AbstractC22353AkE.A0L(c2h4A0V4);
        c53eA0L.A2S(AbstractC22360AkL.A0M(migColorScheme.BHB()));
        c53eA0L.A2R(null);
        AbstractC22354AkF.A1F(c53eA0L, "UgcInstructionEditFlowComponent");
        c53eA0L.A0Z(1.0f);
        c53eA0L.A0Y(1.0f);
        AbstractC165627oS.A1H(AbstractC22352AkD.A0F(c53eA0L), c41681s62, c2h4A0V4, c2h4A0V, c29xA0Q);
        if (enumC25885CIf == EnumC25885CIf.A02) {
            c22766ArIA2N = null;
        } else {
            C22765ArH c22765ArHA05 = C22766ArI.A05(c41681s62);
            c22765ArHA05.A2T(AbstractC480029j.A08(c2h4A0V, 2132018406));
            AbstractC165617oR.A1L(c22765ArHA05, C29962E3d.A00(this, 11));
            AbstractC165617oR.A1H(c22765ArHA05, enumC45451zD);
            AbstractC165617oR.A1F(c22765ArHA05, enumC45451zD2);
            c22765ArHA05.A01.A04 = EnumC112645Ps.A02;
            c22765ArHA05.A2R(migColorScheme);
            c22766ArIA2N = c22765ArHA05.A2N();
        }
        return AbstractC165607oQ.A0Y(c22766ArIA2N, c41681s6, c2h4A0V, c29xA002);
    }
}
