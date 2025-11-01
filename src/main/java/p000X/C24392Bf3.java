package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.google.common.collect.ImmutableList;

/* renamed from: X.Bf3 */
/* loaded from: classes6.dex */
public final class C24392Bf3 extends C1H4 {
    public FbUserSession A00;
    public MigColorScheme A01;
    public InterfaceC36401HRb A02;
    public ImmutableList A03;

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        C41681s6 c41681s6A0N = AbstractC22352AkD.A0N(c479229a);
        C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s6A0N);
        C41681s6 c41681s6 = c2h4A0V.A00;
        C93934aX c93934aXA05 = C93914aV.A05(c41681s6);
        c93934aXA05.A2X(c41681s6.A0P(2132033150));
        c93934aXA05.A2P();
        c93934aXA05.A2a(false);
        MigColorScheme migColorScheme = this.A01;
        c93934aXA05.A2T(migColorScheme);
        AbstractC22358AkJ.A1I(c2h4A0V, c93934aXA05, this.A02);
        C22957AuU c22957AuUA05 = C22945AuI.A05(c41681s6);
        AbstractC22353AkE.A1G(c22957AuUA05, migColorScheme);
        c22957AuUA05.A0J();
        c22957AuUA05.A2O(this.A03);
        c22957AuUA05.A0D();
        return AbstractC165617oR.A0H(c22957AuUA05.A01, c41681s6A0N, c2h4A0V);
    }
}
