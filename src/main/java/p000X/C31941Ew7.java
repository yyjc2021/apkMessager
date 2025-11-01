package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mig.scheme.interfaces.MigColorScheme;

/* renamed from: X.Ew7, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C31941Ew7 extends C1H4 {
    public FbUserSession A00;
    public DBB A01;
    public C31726ErR A02;
    public MigColorScheme A03;
    public InterfaceC36401HRb A04;
    public String A05;
    public String A06;

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        boolean zA1b = AbstractC93734aB.A1b(c479229a);
        C26T c26tA07 = null;
        C29X c29xA0d = AbstractC165607oQ.A0d(null, new C61672qw(C0RG.A01, 1.0f, 1));
        MigColorScheme migColorScheme = this.A03;
        C29X c29xA0d2 = AbstractC165607oQ.A0d(c29xA0d, AbstractC22362AkN.A0m(migColorScheme));
        C41681s6 c41681s6 = c479229a.A06;
        C2H4 c2h4A00 = C1GB.A00(c41681s6);
        C41681s6 c41681s62 = c2h4A00.A00;
        C93934aX c93934aXA05 = C93914aV.A05(c41681s62);
        c93934aXA05.A2X(this.A06);
        c93934aXA05.A01.A09 = this.A05;
        c93934aXA05.A2T(migColorScheme);
        c93934aXA05.A2a(zA1b);
        AbstractC22358AkJ.A1I(c2h4A00, c93934aXA05, this.A04);
        C31726ErR c31726ErR = this.A02;
        if (c31726ErR != null) {
            FbUserSession fbUserSession = this.A00;
            C29X c29xA0Q = AbstractC22362AkN.A0Q(null, AbstractC22353AkE.A01(), zA1b ? 1 : 0);
            C2H4 c2h4A002 = C1GB.A00(c41681s62);
            int i = c31726ErR.A00;
            C49312Fh c49312FhA05 = C49302Fg.A05(c2h4A002.A00, zA1b ? 1 : 0);
            c49312FhA05.A2R(i);
            c49312FhA05.A2Q();
            c49312FhA05.A0t(AbstractC22353AkE.A02());
            c2h4A002.A00(new C25134Br1(fbUserSession, c49312FhA05.A2N(), null, null, new DSP(c31726ErR, 10), migColorScheme, null, null, c31726ErR.A04, c31726ErR.A02, null, c31726ErR.A03, zA1b, true));
            c26tA07 = C2H5.A07(c41681s62, c2h4A002, c29xA0Q);
        }
        c2h4A00.A00(c26tA07);
        return DBB.A00(c41681s6, c2h4A00, c29xA0d2, this.A01);
    }
}
