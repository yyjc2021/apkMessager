package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.auth.usersession.manager.FbUserSessionImpl;
import com.facebook.prefs.shared.FbSharedPreferences;

/* renamed from: X.3M4 */
/* loaded from: classes2.dex */
public final class C3M4 {
    public final FbSharedPreferences A00 = C18P.A0W();

    public static final C28051Cd A00(FbUserSession fbUserSession) {
        C28051Cd c28051CdA0S = C18N.A0S(C23A.A0I.A06(AbstractC10760Rg.A0Z(((FbUserSessionImpl) fbUserSession).A00, "/")), "should_show_faq_banner");
        C24750yX.A0C(c28051CdA0S);
        return c28051CdA0S;
    }

    public static final C28051Cd A01(FbUserSession fbUserSession) {
        C28051Cd c28051CdA0S = C18N.A0S(C23A.A0I.A06(AbstractC10760Rg.A0Z(((FbUserSessionImpl) fbUserSession).A00, "/")), "already_showed_faq_banner");
        C24750yX.A0C(c28051CdA0S);
        return c28051CdA0S;
    }
}
