package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import redex.C$StoreFenceHelper;

/* renamed from: X.BhG, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C24529BhG extends C1H4 {
    public FbUserSession A00;
    public C26978Cmg A01;
    public MigColorScheme A02;
    public String A03;
    public String A04;

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        C45761zk c45761zkA0K = AbstractC22360AkL.A0K(c479229a, 0);
        C29Y c29y = C29X.A02;
        MigColorScheme migColorScheme = this.A02;
        C29X c29xA0d = AbstractC165607oQ.A0d(null, AbstractC165607oQ.A0t(C0RG.A00, AbstractC165607oQ.A0f(migColorScheme.BHB()), 2));
        C41681s6 c41681s6 = c479229a.A06;
        C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s6);
        FbUserSession fbUserSession = this.A00;
        C18P.A1J(fbUserSession, c45761zkA0K);
        boolean zA1D = AbstractC22364AkP.A1D(fbUserSession, c45761zkA0K, c2h4A0V, migColorScheme);
        String str = this.A04;
        String str2 = this.A03;
        C24750yX.A0G(fbUserSession, zA1D ? 1 : 0);
        C24404BfF c24404BfF = new C24404BfF();
        c24404BfF.A00 = fbUserSession;
        c24404BfF.A01 = migColorScheme;
        c24404BfF.A03 = str;
        c24404BfF.A02 = str2;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        C41681s6 c41681s6A0M = AbstractC22352AkD.A0M(c24404BfF, c2h4A0V);
        C2HE c2heA05 = C2H9.A05(c41681s6A0M, 0);
        c2heA05.A2h(2132019936);
        c2heA05.A2W();
        c2heA05.A2V();
        c2heA05.A2p(this.A02);
        c2heA05.A2Q();
        c2heA05.A0s(36.0f);
        EnumC45451zD enumC45451zD = EnumC45451zD.A03;
        AbstractC165617oR.A1H(c2heA05, enumC45451zD);
        C2H4 c2h4A0P = AbstractC22360AkL.A0P(c2heA05.A2N(), c41681s6A0M, c2h4A0V);
        C24067BZo c24067BZoA05 = C25457Bwv.A05(c2h4A0P.A00);
        c24067BZoA05.A2P(2132019935);
        AbstractC22357AkI.A1C(c24067BZoA05);
        c24067BZoA05.A2R(this.A02);
        AbstractC93744aC.A1E(c24067BZoA05, EnumC45451zD.A04);
        AbstractC165617oR.A1H(c24067BZoA05, enumC45451zD);
        AbstractC22361AkM.A1D(c24067BZoA05, null, C0RG.A1G, C22404Al4.A0B(this, 49), 2);
        AbstractC22359AkK.A1I(c24067BZoA05.A2N(), c41681s6A0M, c2h4A0P, c2h4A0V);
        return C2H5.A0F(c41681s6, c2h4A0V, c29xA0d);
    }
}
