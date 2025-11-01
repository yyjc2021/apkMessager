package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mig.scheme.interfaces.MigColorScheme;

/* renamed from: X.9LF, reason: invalid class name */
/* loaded from: classes5.dex */
public final class C9LF extends C1H4 {
    public FbUserSession A00;
    public MigColorScheme A01;
    public String A02;
    public String A03;
    public boolean A04;

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        AnonymousClass271 anonymousClass271A0J;
        AnonymousClass271 anonymousClass271A0Y;
        C24750yX.A0G(c479229a, 0);
        FbUserSession fbUserSession = this.A00;
        String str = this.A03;
        if (str == null) {
            anonymousClass271A0J = null;
        } else {
            C56812gb c56812gb = new C56812gb(C24750yX.A07(str), null);
            C29Y c29y = C29X.A02;
            C29X c29xA00 = C61672qw.A00(C61682qx.A00(null, C0RG.A02, 0, AbstractC165627oS.A0B()), C0RG.A01, 0.0f, 1);
            Integer num = C0RG.A0C;
            C29X c29xA002 = C61672qw.A00(c29xA00, num, 0.0f, 1);
            C41681s6 c41681s6 = c479229a.A06;
            anonymousClass271A0J = AbstractC165617oR.A0J(new C56822gc(fbUserSession, C61672qw.A00(null, num, 0.0f, 1), this.A01, c56812gb, Float.valueOf(24.0f), null, null, null, 1, 0, false, false), c41681s6, AbstractC165627oS.A0V(c41681s6), c29xA002);
        }
        String str2 = this.A02;
        if (str2 == null) {
            anonymousClass271A0Y = null;
        } else {
            C29Y c29y2 = C29X.A02;
            C29X c29xA003 = C61672qw.A00(C61672qw.A00(null, C0RG.A01, 1.0f, 1), C0RG.A0C, 1.0f, 1);
            C41681s6 c41681s62 = c479229a.A06;
            C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s62);
            C2HE c2heA0p = AbstractC165607oQ.A0p(c2h4A0V, 0);
            c2heA0p.A2p(this.A01);
            c2heA0p.A2q(str2);
            c2heA0p.A2n(this.A04 ? C29V.A0G : C29V.A09);
            c2heA0p.A2b();
            c2heA0p.A2g(1);
            AbstractC93744aC.A1H(c2h4A0V, c2heA0p);
            anonymousClass271A0Y = C2H5.A0Y(c41681s62, c2h4A0V, c29xA003);
        }
        C29Y c29y3 = C29X.A02;
        C29X c29xA0P = AbstractC165637oT.A0P(null, C0RG.A00, 0);
        C41681s6 c41681s63 = c479229a.A06;
        C2H4 c2h4A0V2 = AbstractC165627oS.A0V(c41681s63);
        c2h4A0V2.A00(anonymousClass271A0J);
        return AbstractC165607oQ.A0c(anonymousClass271A0Y, c41681s63, c2h4A0V2, c29xA0P);
    }
}
