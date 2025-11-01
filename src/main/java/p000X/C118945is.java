package p000X;

import android.net.Uri;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.auth.usersession.manager.FbUserSessionImpl;
import com.facebook.prefs.shared.FbSharedPreferences;

/* renamed from: X.5is */
/* loaded from: classes4.dex */
public final class C118945is {
    public final C273418w A01 = C273518x.A00(65663);
    public final C273418w A00 = C273518x.A00(131160);

    public final void A00(FbUserSession fbUserSession, String str, int i, boolean z) {
        C24750yX.A0G(fbUserSession, 2);
        FbUserSessionImpl fbUserSessionImpl = (FbUserSessionImpl) fbUserSession;
        if (fbUserSessionImpl.A04) {
            return;
        }
        C0M4 c0m4 = this.A01.A00;
        C48c c48cA0U = C18P.A0U(c0m4);
        String str2 = fbUserSessionImpl.A00;
        C18N.A1I(c48cA0U, AbstractC118955it.A00(str2, str, i), true);
        if (z) {
            C18P.A13(this.A00.A00, C18P.A0U(c0m4), AbstractC118955it.A01(str2, str, i));
        }
    }

    public final boolean A01(FbUserSession fbUserSession, String str, int i) {
        C24750yX.A0G(fbUserSession, 2);
        FbUserSessionImpl fbUserSessionImpl = (FbUserSessionImpl) fbUserSession;
        if (fbUserSessionImpl.A04) {
            return false;
        }
        if (i == 0) {
            C0M4 c0m4 = this.A01.A00;
            FbSharedPreferences fbSharedPreferences = (FbSharedPreferences) c0m4.get();
            C28051Cd c28051Cd = AbstractC118955it.A00;
            String strEncode = Uri.encode(str);
            C28051Cd c28051Cd2 = C1DM.A46;
            C4JC c4jcA06 = c28051Cd2.A06(strEncode).A06("/show_proactive_warning_scam_banner");
            C24750yX.A0C(c4jcA06);
            if (fbSharedPreferences.Ac7((C28051Cd) c4jcA06, false)) {
                A00(fbUserSession, str, i, false);
                C48c c48cA0U = C18P.A0U(c0m4);
                c48cA0U.CkB(AbstractC118955it.A01(fbUserSessionImpl.A00, str, 0), 1L);
                c48cA0U.commit();
                C48c c48cA0U2 = C18P.A0U(c0m4);
                c48cA0U2.Co4(C18O.A0K(c28051Cd2.A06(Uri.encode(str)), "/show_proactive_warning_scam_banner"));
                c48cA0U2.commit();
                return true;
            }
        }
        return ((FbSharedPreferences) this.A01.A00.get()).Ac7(AbstractC118955it.A00(fbUserSessionImpl.A00, str, i), false);
    }
}
