package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mig.scheme.interfaces.MigColorScheme;

/* renamed from: X.5Cu */
/* loaded from: classes4.dex */
public final class C109775Cu implements InterfaceC163617kk {
    @Override // p000X.InterfaceC163617kk
    public /* bridge */ /* synthetic */ C1GB AKl(FbUserSession fbUserSession, C41681s6 c41681s6, E7D e7d, C79793nF c79793nF) {
        AnonymousClass573 anonymousClass573 = (AnonymousClass573) e7d;
        C53332Zj c53332ZjA05 = C53322Zi.A05(c41681s6);
        c53332ZjA05.A2P(fbUserSession);
        InterfaceC78183kB interfaceC78183kB = anonymousClass573.A04;
        c53332ZjA05.A2S(interfaceC78183kB);
        MigColorScheme migColorScheme = anonymousClass573.A03;
        c53332ZjA05.A2R(migColorScheme);
        c53332ZjA05.A2Q(anonymousClass573.A01);
        int iIntValue = interfaceC78183kB.BJa().intValue();
        int iBB9 = iIntValue != 1 ? iIntValue != 2 ? 0 : migColorScheme.BB9() : migColorScheme.BBA();
        C53322Zi c53322Zi = c53332ZjA05.A01;
        c53322Zi.A00 = iBB9;
        c53332ZjA05.A2L(null);
        c53332ZjA05.A1B(anonymousClass573.A00);
        c53322Zi.A07 = anonymousClass573.A02;
        c53332ZjA05.A0U(anonymousClass573.A06 ? 1.0f : 0.2f);
        c53322Zi.A0D = anonymousClass573.A05;
        return c53332ZjA05.A2N();
    }

    @Override // p000X.InterfaceC163617kk
    public Class BH9() {
        return AnonymousClass573.class;
    }
}
