package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mig.scheme.interfaces.MigColorScheme;

/* renamed from: X.9N4, reason: invalid class name */
/* loaded from: classes5.dex */
public final class C9N4 extends C1H4 {
    public final FbUserSession A00;
    public final C273418w A01;
    public final C273418w A02;
    public final C32998Fgy A03;

    public C9N4(FbUserSession fbUserSession, C32998Fgy c32998Fgy) {
        C24750yX.A0G(c32998Fgy, 2);
        this.A00 = fbUserSession;
        this.A03 = c32998Fgy;
        this.A01 = C273318u.A00(69385);
        this.A02 = C273318u.A00(66261);
    }

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        AnonymousClass835 anonymousClass835A2N;
        C24750yX.A0G(c479229a, 0);
        C41681s6 c41681s6 = c479229a.A06;
        C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s6);
        FbUserSession fbUserSession = this.A00;
        C41681s6 c41681s62 = c2h4A0V.A00;
        MigColorScheme migColorSchemeA0Z = AbstractC93754aD.A0Z(c41681s62.A0C, 66203);
        String str = this.A03.A00;
        if (str != null) {
            AnonymousClass837 anonymousClass837A05 = AnonymousClass835.A05(c41681s62);
            anonymousClass837A05.A01.A0H = AnonymousClass833.A01(new C21256AEl(this, 0), "Open Reel");
            C84Z c84zA06 = C84Z.A06(fbUserSession, c41681s62, migColorSchemeA0Z);
            C84Y c84y = c84zA06.A01;
            c84y.A09 = str;
            c84y.A00 = 0.5625f;
            anonymousClass837A05.A2Q(c84zA06.A2N());
            anonymousClass837A05.A2R(migColorSchemeA0Z);
            anonymousClass835A2N = anonymousClass837A05.A2N();
        } else {
            anonymousClass835A2N = null;
        }
        C29Y c29y = C29X.A02;
        C29X c29xA0I = AbstractC165637oT.A0I(null, 99.0d, 0);
        C2H4 c2h4A0V2 = AbstractC165627oS.A0V(c41681s62);
        C22594AoD c22594AoDA05 = C22593AoC.A05(c41681s62);
        c22594AoDA05.A2Y(anonymousClass835A2N);
        c22594AoDA05.A2P();
        c22594AoDA05.A2R(10.0f);
        c22594AoDA05.A2S(migColorSchemeA0Z.BHB());
        AbstractC165627oS.A1H(c22594AoDA05.A2N(), c41681s62, c2h4A0V2, c2h4A0V, c29xA0I);
        return C2H5.A0T(c41681s6, c2h4A0V);
    }
}
