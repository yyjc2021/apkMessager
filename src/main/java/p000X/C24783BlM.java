package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mig.scheme.interfaces.MigColorScheme;

/* renamed from: X.BlM, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C24783BlM extends C1H4 {
    public FbUserSession A00;
    public InterfaceC30155EAp A01;
    public MigColorScheme A02;
    public InterfaceC36401HRb A03;
    public String A04;
    public String A05;
    public boolean A06;
    public boolean A07;
    public boolean A08;
    public boolean A09;

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        int i;
        C24750yX.A0G(c479229a, 0);
        boolean z = this.A09;
        boolean z2 = this.A07;
        if (z) {
            i = 2132033384;
            if (z2) {
                i = 2132033385;
            }
        } else {
            i = 2132031214;
            if (z2) {
                i = 2132030985;
            }
        }
        C29Y c29y = C29X.A02;
        MigColorScheme migColorScheme = this.A02;
        C29X c29xA0W = AbstractC22360AkL.A0W(AbstractC165637oT.A0V(C0RG.A00, AbstractC165607oQ.A0f(migColorScheme.BHB()), 2), C29816Dyx.A00, 2);
        C41681s6 c41681s6 = c479229a.A06;
        C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s6);
        C93934aX c93934aXA0X = AbstractC22355AkG.A0X(c2h4A0V.A00, false);
        c93934aXA0X.A2S(2132020410);
        c93934aXA0X.A2P();
        c93934aXA0X.A2V(this.A03);
        c93934aXA0X.A2a(false);
        c93934aXA0X.A2T(migColorScheme);
        AbstractC22355AkG.A1L(c2h4A0V, c93934aXA0X);
        return AbstractC165607oQ.A0Y(new C25196Bs1(this.A00, this.A01, migColorScheme, this.A05, AbstractC480029j.A08(c2h4A0V, i), this.A04, true, false, this.A08, z, this.A06), c41681s6, c2h4A0V, c29xA0W);
    }
}
