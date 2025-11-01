package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mig.scheme.interfaces.MigColorScheme;

/* renamed from: X.9K2, reason: invalid class name */
/* loaded from: classes5.dex */
public final class C9K2 extends C1H4 {
    public FbUserSession A00;
    public MigColorScheme A01;

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        C24750yX.A0G(c479229a, 0);
        C79553mp c79553mp = (C79553mp) AbstractC29061Hl.A06(this.A00, 68591);
        MigColorScheme migColorScheme = this.A01;
        int iAz7 = migColorScheme.Az7();
        int iBCT = migColorScheme.BCT();
        C41681s6 c41681s6 = c479229a.A06;
        C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s6);
        C41681s6 c41681s62 = c2h4A0V.A00;
        C6G4 c6g4A05 = C6G3.A05(c41681s62);
        c6g4A05.A2i(true);
        c6g4A05.A2W(iAz7);
        C187068r8 c187068r8A06 = HUJ.A06(c41681s62);
        c187068r8A06.A10(12.0f);
        C187068r8.A06(c187068r8A06, c79553mp, iBCT);
        c6g4A05.A01.A0A = c187068r8A06.A2N();
        c6g4A05.A02.set(0);
        c6g4A05.A0c(30.0f);
        c6g4A05.A0s(4.0f);
        c6g4A05.A2S(12.0f);
        c6g4A05.A2U(0.0f);
        c2h4A0V.A00(c6g4A05.A2N());
        return C2H5.A0T(c41681s6, c2h4A0V);
    }
}
