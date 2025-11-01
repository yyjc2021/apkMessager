package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;

/* renamed from: X.2Nf */
/* loaded from: classes2.dex */
public final class C50952Nf {
    public static final C50952Nf A00 = new C50952Nf();

    public static final C26u A00(C0X0 c0x0, FbUserSession fbUserSession, C41681s6 c41681s6, C50932Nd c50932Nd, EnumC28021Bz enumC28021Bz, MigColorScheme migColorScheme, C0WF c0wf, C0WF c0wf2, C0WF c0wf3, long j, long j2, boolean z) {
        C61862rG c61862rG = new C61862rG(9, fbUserSession, c50932Nd);
        C26u c26uA01 = C26D.A01(c41681s6, null, 0);
        c26uA01.A1t(AnonymousClass277.ALL, 9.0f);
        c26uA01.A2F(false);
        c26uA01.A2P(new C2Ng(c0x0, fbUserSession, enumC28021Bz, migColorScheme, c61862rG, c0wf, c0wf2, c0wf3, j, j2, ((MobileConfigUnsafeContext) C1CO.A08()).Ac4(36321052381955255L), z));
        c26uA01.A25(C2GD.ABSOLUTE);
        c26uA01.A1v(AnonymousClass277.BOTTOM, 0.0f);
        c26uA01.A1v(AnonymousClass277.END, 0.0f);
        return c26uA01;
    }

    public final C26u A01(C0X0 c0x0, FbUserSession fbUserSession, C41681s6 c41681s6, C50932Nd c50932Nd, EnumC28021Bz enumC28021Bz, MigColorScheme migColorScheme, C0WF c0wf, C0WF c0wf2, C0WF c0wf3, boolean z) {
        C24750yX.A0G(c41681s6, 0);
        C24750yX.A0G(migColorScheme, 1);
        C24750yX.A0G(fbUserSession, 2);
        C24750yX.A0G(c50932Nd, 4);
        C24750yX.A0G(enumC28021Bz, 5);
        if (!z && c0wf2 == null) {
            C26u c26uA00 = A00(c0x0, fbUserSession, c41681s6, c50932Nd, enumC28021Bz, migColorScheme, c0wf, c0wf2, c0wf3, ((MobileConfigUnsafeContext) C1CO.A08()).AxI(36602527360031018L), ((MobileConfigUnsafeContext) C1CO.A08()).AxI(36602527359965481L), false);
            c26uA00.A1s(AnonymousClass277.BOTTOM, 4.0f);
            c26uA00.A1s(AnonymousClass277.END, 4.0f);
            return c26uA00;
        }
        C26u c26uA01 = C26D.A01(c41681s6, null, 0);
        c26uA01.A15(0);
        c26uA01.A0q(100.0f);
        c26uA01.A0a(54.0f);
        c26uA01.A2O(A00(c0x0, fbUserSession, c41681s6, c50932Nd, enumC28021Bz, migColorScheme, c0wf, c0wf2, c0wf3, ((MobileConfigUnsafeContext) C1CO.A08()).AxI(36602527360031018L), ((MobileConfigUnsafeContext) C1CO.A08()).AxI(36602527359965481L), z));
        return c26uA01;
    }
}
