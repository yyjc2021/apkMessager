package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mig.scheme.interfaces.MigColorScheme;

/* renamed from: X.9KH, reason: invalid class name */
/* loaded from: classes5.dex */
public final class C9KH extends C1H4 {
    public FbUserSession A00;
    public MigColorScheme A01;
    public CharSequence A02;

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        boolean zA1b = AbstractC93734aB.A1b(c479229a);
        C29X c29xA00 = C61682qx.A00(null, C0RG.A1O, zA1b ? 1 : 0, C18O.A05(EnumC45451zD.A04));
        C41681s6 c41681s6 = c479229a.A06;
        C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s6);
        C2HE c2heA0p = AbstractC165607oQ.A0p(c2h4A0V, zA1b ? 1 : 0);
        AbstractC165627oS.A1O(c2heA0p, this.A02);
        c2heA0p.A2p(this.A01);
        c2heA0p.A0u(56.0f);
        c2heA0p.A2Q();
        c2heA0p.A2v(true);
        AbstractC93744aC.A1H(c2h4A0V, c2heA0p);
        return C2H5.A0Z(c41681s6, c2h4A0V, c29xA00);
    }
}
