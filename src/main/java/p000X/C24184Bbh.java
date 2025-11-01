package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.user.model.UserKey;

/* renamed from: X.Bbh */
/* loaded from: classes6.dex */
public final class C24184Bbh extends C1H4 {
    public FbUserSession A00;
    public BTO A01;
    public MigColorScheme A02;

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        C41681s6 c41681s6A0N = AbstractC22352AkD.A0N(c479229a);
        C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s6A0N);
        FbUserSession fbUserSession = this.A00;
        C41681s6 c41681s6 = c2h4A0V.A00;
        C53402Zq c53402ZqA0g = AbstractC22354AkF.A0g(fbUserSession, c41681s6);
        c53402ZqA0g.A2Q(AbstractC53282Ze.A0A);
        c53402ZqA0g.A2R(this.A02);
        c53402ZqA0g.A0G();
        c53402ZqA0g.A2S((UserKey) this.A01.A00);
        EnumC45451zD enumC45451zD = EnumC45451zD.A06;
        AbstractC93744aC.A1E(c53402ZqA0g, enumC45451zD);
        AbstractC22354AkF.A1N(c2h4A0V, c53402ZqA0g);
        C29Y c29y = C29X.A02;
        C29X c29xA0I = AbstractC22363AkO.A0I(AbstractC22363AkO.A0J(null, enumC45451zD, 0), EnumC45451zD.A04, 0);
        C2H4 c2h4A0V2 = AbstractC165627oS.A0V(c41681s6);
        C2HE c2heA05 = C2H9.A05(c41681s6, 0);
        BTO bto = this.A01;
        AbstractC22358AkJ.A1T(c2heA05, bto.A01);
        MigColorScheme migColorScheme = this.A02;
        c2heA05.A2p(migColorScheme);
        c2heA05.A2Q();
        C2HE c2heA0e = AbstractC22360AkL.A0e(c41681s6, c2h4A0V2, c2heA05, 0);
        AbstractC22358AkJ.A1P(c2heA0e, bto.A02);
        c2heA0e.A2p(migColorScheme);
        c2heA0e.A2Q();
        AbstractC22361AkM.A1E(c41681s6, c2h4A0V2, c2h4A0V, c29xA0I, c2heA0e);
        return C2H5.A03(c41681s6A0N, c2h4A0V);
    }
}
