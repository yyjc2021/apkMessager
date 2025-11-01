package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mig.scheme.interfaces.MigColorScheme;

/* renamed from: X.Bgz, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C24512Bgz extends C1H4 {
    public FbUserSession A00;
    public C45761zk A01;
    public CU3 A02;
    public BOZ A03;
    public MigColorScheme A04;

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        boolean zA1b = AbstractC93734aB.A1b(c479229a);
        Integer num = C0RG.A01;
        C29X c29xA0g = AbstractC22362AkN.A0g(AbstractC93754aD.A0S(num, 1.0f, 1), num, true);
        EnumC45451zD enumC45451zD = EnumC45451zD.A05;
        C29X c29xA0G = AbstractC22362AkN.A0G(AbstractC22362AkN.A0J(c29xA0g, AbstractC22352AkD.A00(enumC45451zD), zA1b ? 1 : 0), AbstractC22352AkD.A00(enumC45451zD), zA1b ? 1 : 0);
        C41681s6 c41681s6 = c479229a.A06;
        C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s6);
        C58H c58hA0X = AbstractC22353AkE.A0X(c2h4A0V);
        C1083656w c1083656wA0c = AbstractC22352AkD.A0c();
        c1083656wA0c.A08(AbstractC480329m.A00(c2h4A0V).getString(2132035273));
        MigColorScheme migColorScheme = this.A04;
        c1083656wA0c.A05(migColorScheme);
        AbstractC22364AkP.A0j(AbstractC480329m.A00(c2h4A0V), C5D0.A05, c1083656wA0c, migColorScheme, this.A01.A04(EnumC34131dQ.A0J));
        DRR.A00(c1083656wA0c, c2h4A0V, this, 24);
        AbstractC22359AkK.A1L(c2h4A0V, c1083656wA0c.A00(), c58hA0X);
        return C2H5.A0F(c41681s6, c2h4A0V, c29xA0G);
    }
}
