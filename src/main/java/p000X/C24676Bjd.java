package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.google.common.collect.ImmutableList;
import java.util.Collection;
import java.util.List;

/* renamed from: X.Bjd, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C24676Bjd extends C1H4 {
    public AbstractC89334Eq A00;
    public FbUserSession A01;
    public InterfaceC82763se A02;
    public MigColorScheme A03;
    public InterfaceC36401HRb A04;
    public List A05;
    public boolean A06;

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        C1GB c1gbA2N;
        C24750yX.A0G(c479229a, 0);
        boolean z = this.A06;
        FbUserSession fbUserSession = this.A01;
        C41681s6 c41681s6 = c479229a.A06;
        if (z) {
            C29Y c29y = C29X.A02;
            C29X c29xA0S = AbstractC93754aD.A0S(C0RG.A01, 1.0f, 1);
            C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s6);
            BZP bzpA05 = C25452Bwq.A05(c41681s6);
            bzpA05.A2Q(fbUserSession);
            bzpA05.A2P();
            bzpA05.A0G();
            bzpA05.A2R(this.A03);
            c1gbA2N = AbstractC22355AkG.A0I(bzpA05.A2N(), c41681s6, c2h4A0V, c29xA0S);
        } else {
            List list = this.A05;
            if (list != null) {
                C31881Euy c31881EuyA05 = C32014Exa.A05(c41681s6);
                c31881EuyA05.A2R(fbUserSession);
                c31881EuyA05.A2S(ImmutableList.copyOf((Collection) list));
                c31881EuyA05.A0K();
                c31881EuyA05.A01.A02 = this.A00;
                c1gbA2N = c31881EuyA05.A2N();
            } else {
                c1gbA2N = null;
            }
        }
        C29Y c29y2 = C29X.A02;
        MigColorScheme migColorScheme = this.A03;
        C29X c29xA0R = AbstractC165637oT.A0R(AbstractC165607oQ.A0d(null, AbstractC165607oQ.A0t(C0RG.A00, AbstractC165607oQ.A0f(migColorScheme.BHB()), 2)), C0RG.A01, 2, true);
        C2H4 c2h4A0V2 = AbstractC165627oS.A0V(c41681s6);
        String strA08 = AbstractC480029j.A08(c2h4A0V2, 2132023494);
        C480129k c480129kA05 = C29h.A05(AbstractC22352AkD.A0M(new C25018Bp9(fbUserSession, null, migColorScheme, EnumC34121dP.A03, this.A04, strA08), c2h4A0V2));
        c480129kA05.A2P(fbUserSession);
        MigColorScheme migColorScheme2 = this.A03;
        AbstractC22353AkE.A1G(c480129kA05, migColorScheme2);
        AbstractC22356AkH.A1I(c480129kA05, migColorScheme2);
        InterfaceC82763se interfaceC82763se = this.A02;
        C29h c29h = c480129kA05.A01;
        c29h.A05 = interfaceC82763se;
        c29h.A00 = 268435456;
        c2h4A0V2.A00(c480129kA05.A2N());
        return AbstractC165607oQ.A0Y(c1gbA2N, c41681s6, c2h4A0V2, c29xA0R);
    }
}
