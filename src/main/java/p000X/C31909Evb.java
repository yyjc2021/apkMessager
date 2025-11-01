package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mig.scheme.interfaces.MigColorScheme;

/* renamed from: X.Evb, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C31909Evb extends C1H4 {
    public FbUserSession A00;
    public InterfaceC82763se A01;
    public MigColorScheme A02;
    public InterfaceC36401HRb A03;

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        C41681s6 c41681s6A0N = AbstractC22352AkD.A0N(c479229a);
        C2H4 c2h4A00 = C1GB.A00(c41681s6A0N);
        FbUserSession fbUserSession = this.A00;
        MigColorScheme migColorScheme = this.A02;
        InterfaceC36401HRb interfaceC36401HRb = this.A03;
        C41681s6 c41681s6 = c2h4A00.A00;
        C93934aX c93934aXA05 = C93914aV.A05(c41681s6);
        c93934aXA05.A2S(2132019284);
        c93934aXA05.A2Q();
        c93934aXA05.A2a(false);
        c93934aXA05.A2T(migColorScheme);
        AbstractC22358AkJ.A1I(c2h4A00, c93934aXA05, interfaceC36401HRb);
        InterfaceC82763se interfaceC82763se = this.A01;
        C480129k c480129kA05 = C29h.A05(c41681s6);
        c480129kA05.A2P(fbUserSession);
        String strA08 = AbstractC480029j.A08(c2h4A00, 2132029776);
        C29h c29h = c480129kA05.A01;
        c29h.A0A = strA08;
        AbstractC22353AkE.A1G(c480129kA05, migColorScheme);
        AbstractC22356AkH.A1I(c480129kA05, migColorScheme);
        c480129kA05.A2Q(C35289GpW.A00);
        c29h.A05 = interfaceC82763se;
        c29h.A00 = 268435456;
        return AbstractC165617oR.A0H(c480129kA05.A2N(), c41681s6A0N, c2h4A00);
    }
}
