package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.google.common.collect.ImmutableList;

/* renamed from: X.Ew2 */
/* loaded from: classes7.dex */
public final class C31936Ew2 extends C1H4 {
    public FbUserSession A00;
    public InterfaceC82763se A01;
    public MigColorScheme A02;
    public InterfaceC36401HRb A03;
    public ImmutableList A04;
    public boolean A05;

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        C1GB c1gbA2N;
        boolean zA1b = AbstractC93734aB.A1b(c479229a);
        MigColorScheme migColorScheme = this.A02;
        int iBHB = migColorScheme.BHB();
        Integer num = C0RG.A00;
        C29X c29xA0d = AbstractC165607oQ.A0d(null, new C61692qy(num, new C480229l(iBHB), 2));
        C41681s6 c41681s6 = c479229a.A06;
        C2H4 c2h4A00 = C1GB.A00(c41681s6);
        FbUserSession fbUserSession = this.A00;
        InterfaceC36401HRb interfaceC36401HRb = this.A03;
        C41681s6 c41681s62 = c2h4A00.A00;
        C93934aX c93934aXA05 = C93914aV.A05(c41681s62);
        c93934aXA05.A2S(2132019284);
        c93934aXA05.A2Q();
        c93934aXA05.A2a(zA1b);
        c93934aXA05.A2T(migColorScheme);
        AbstractC22358AkJ.A1I(c2h4A00, c93934aXA05, interfaceC36401HRb);
        InterfaceC82763se interfaceC82763se = this.A01;
        C480129k c480129kA05 = C29h.A05(c41681s62);
        c480129kA05.A2P(fbUserSession);
        String strA08 = AbstractC480029j.A08(c2h4A00, 2132029776);
        C29h c29h = c480129kA05.A01;
        c29h.A0A = strA08;
        AbstractC22353AkE.A1G(c480129kA05, migColorScheme);
        AbstractC22356AkH.A1I(c480129kA05, migColorScheme);
        c480129kA05.A2Q(C35290GpX.A00);
        c29h.A05 = interfaceC82763se;
        c29h.A00 = 268435456;
        c2h4A00.A00(c480129kA05.A2N());
        if (this.A05) {
            C29X c29xA0Q = AbstractC165637oT.A0Q(C61672qw.A00(null, C0RG.A01, 1.0f, 1), num, migColorScheme.BHB(), 2);
            c1gbA2N = AbstractC165607oQ.A0Y(new C24936Bnp(null, EnumC45781zm.A02, migColorScheme, null), c41681s62, C1GB.A00(c41681s62), c29xA0Q);
        } else {
            ImmutableList immutableList = this.A04;
            C31881Euy c31881EuyA05 = C32014Exa.A05(c41681s62);
            c31881EuyA05.A2R(fbUserSession);
            AbstractC22353AkE.A1G(c31881EuyA05, migColorScheme);
            c31881EuyA05.A0K();
            c31881EuyA05.A2S(immutableList);
            c1gbA2N = c31881EuyA05.A2N();
            C24750yX.A0C(c1gbA2N);
        }
        return AbstractC165607oQ.A0Y(c1gbA2N, c41681s6, c2h4A00, c29xA0d);
    }
}
