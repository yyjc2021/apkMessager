package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.groups.invitelink.join.model.GroupInviteLinkData;
import com.facebook.mig.scheme.interfaces.MigColorScheme;

/* renamed from: X.Evo */
/* loaded from: classes7.dex */
public final class C31922Evo extends C1H4 {
    public FbUserSession A00;
    public InterfaceC36278HMe A01;
    public InterfaceC36279HMf A02;
    public GroupInviteLinkData A03;
    public MigColorScheme A04;

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        C45761zk c45761zkA0K = AbstractC22360AkL.A0K(c479229a, 0);
        C29Y c29y = C29X.A02;
        C29X c29xA0L = AbstractC165637oT.A0L(null, AbstractC165607oQ.A0s(C0RG.A06, 0, AbstractC22359AkK.A07()), 0, C18O.A05(EnumC45451zD.A04));
        C41681s6 c41681s6 = c479229a.A06;
        C2H4 c2h4A00 = C1GB.A00(c41681s6);
        FbUserSession fbUserSession = this.A00;
        MigColorScheme migColorScheme = this.A04;
        c2h4A00.A00(new C31966EwW(fbUserSession, c45761zkA0K, new C35031GjO(this, 5), new C35032GjP(this, 5), migColorScheme, true));
        ECL.A0J(c45761zkA0K, c2h4A00, this.A03, migColorScheme);
        C2HE c2heA0p = AbstractC165607oQ.A0p(c2h4A00, 0);
        AbstractC22358AkJ.A1P(c2heA0p, AbstractC480029j.A08(c2h4A00, 2132023346));
        AbstractC93744aC.A1E(c2heA0p, AbstractC22356AkH.A0P(this.A04, c2heA0p));
        AbstractC165617oR.A1G(c2heA0p, EnumC45451zD.A07);
        AbstractC93744aC.A1H(c2h4A00, c2heA0p);
        return C2H5.A0F(c41681s6, c2h4A00, c29xA0L);
    }
}
