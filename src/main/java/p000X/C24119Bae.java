package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mig.scheme.interfaces.MigColorScheme;

/* renamed from: X.Bae, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C24119Bae extends C1H4 {
    public FbUserSession A00;
    public MigColorScheme A01;

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        C24750yX.A0G(c479229a, 0);
        C29X c29xA0Q = AbstractC22361AkM.A0Q(C0RG.A06, 0, AbstractC22357AkI.A06());
        C41681s6 c41681s6 = c479229a.A06;
        C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s6);
        D9f d9fA0T = AbstractC22359AkK.A0T();
        MigColorScheme migColorScheme = this.A01;
        int iA03 = d9fA0T.A03(COA.A0z, migColorScheme);
        C41681s6 c41681s62 = c2h4A0V.A00;
        C49312Fh c49312FhA05 = C49302Fg.A05(c41681s62, 0);
        c49312FhA05.A2R(iA03);
        c49312FhA05.A0x(16.0f);
        c49312FhA05.A0p(112.0f);
        c49312FhA05.A0a(88.0f);
        AbstractC165607oQ.A1Q(c2h4A0V, c49312FhA05);
        C2HE c2heA0o = AbstractC165607oQ.A0o(c41681s62, false);
        AbstractC22356AkH.A1O(c2heA0o, 2132019400);
        c2heA0o.A2p(migColorScheme);
        c2heA0o.A0x(8.0f);
        c2heA0o.A2Q();
        C2HE c2heA0e = AbstractC22360AkL.A0e(c41681s62, c2h4A0V, c2heA0o, 0);
        c2heA0e.A2v(false);
        AbstractC22356AkH.A1N(c2heA0e, 2132019399);
        c2heA0e.A2p(migColorScheme);
        c2heA0e.A2Q();
        AbstractC93744aC.A1H(c2h4A0V, c2heA0e);
        return C2H5.A0E(c41681s6, c2h4A0V, c29xA0Q);
    }
}
