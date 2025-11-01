package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.auth.usersession.manager.FbUserSessionImpl;
import com.facebook.prefs.shared.FbSharedPreferences;

/* loaded from: classes9.dex */
public final class N2D {
    public static final C28051Cd A03;
    public static final C28051Cd A04;
    public static final C28051Cd A05;

    @Deprecated
    public static final C28051Cd A06;
    public C0M4 A00;
    public InterfaceC76673fl A01;
    public C46974MYt A02;

    static {
        C28051Cd c28051CdA0S = C18N.A0S(AbstractC28041Cc.A05, "payment-pin/");
        A05 = c28051CdA0S;
        A06 = C18N.A0S(c28051CdA0S, "fingerprint_authentication_enabled");
        A03 = C18N.A0S(c28051CdA0S, "fingerprint_authentication_enabled/");
        A04 = C18N.A0S(c28051CdA0S, "is_auth_token_migrated_to_ptt/");
    }

    public void A00(FbUserSession fbUserSession, boolean z) {
        C18N.A1I(C18P.A0V(this.A00), C18N.A0S(A03, ((FbUserSessionImpl) fbUserSession).A00), z);
    }

    public boolean A01(FbUserSession fbUserSession) {
        C0M4 c0m4 = this.A00;
        FbSharedPreferences fbSharedPreferencesA0Q = C18N.A0Q(c0m4);
        String str = ((FbUserSessionImpl) fbUserSession).A00;
        C28051Cd c28051Cd = A03;
        if (!fbSharedPreferencesA0Q.BRj(C18N.A0S(c28051Cd, str))) {
            FbSharedPreferences fbSharedPreferencesA0Q2 = C18N.A0Q(c0m4);
            C28051Cd c28051Cd2 = A06;
            A00(fbUserSession, fbSharedPreferencesA0Q2.Ac7(c28051Cd2, false));
            AbstractC93754aD.A1G(C18N.A0Q(c0m4), c28051Cd2);
        }
        return this.A02.A01() && C18N.A0Q(c0m4).Ac7(C18N.A0S(c28051Cd, str), false);
    }
}
