package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mig.scheme.interfaces.MigColorScheme;

/* renamed from: X.Bim, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C24623Bim extends C1H4 {
    public int A00;
    public FbUserSession A01;
    public EAL A02;
    public MigColorScheme A03;
    public String A04;
    public String A05;

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        C24750yX.A0G(c479229a, 0);
        FbUserSession fbUserSession = this.A01;
        MigColorScheme migColorScheme = this.A03;
        C49312Fh c49312FhA05 = C49302Fg.A05(c479229a.A06, 0);
        c49312FhA05.A2R(this.A00);
        c49312FhA05.A2Q();
        AbstractC165617oR.A1E(c49312FhA05, EnumC45451zD.A04);
        AbstractC22357AkI.A1D(c49312FhA05);
        return new C25134Br1(fbUserSession, c49312FhA05.A2N(), null, null, this.A02, migColorScheme, null, null, this.A05, this.A04, null, null, true, true);
    }
}
