package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.prefs.shared.FbSharedPreferences;

/* renamed from: X.1dw */
/* loaded from: classes2.dex */
public final class C34431dw {
    public static final boolean A00(FbUserSession fbUserSession) {
        String str = C1CL.A02(fbUserSession).mUserId;
        if (str == null || str.length() == 0) {
            return false;
        }
        C28051Cd c28051CdA0S = C18N.A0S(C1YB.A06, str);
        C24750yX.A0C(c28051CdA0S);
        return ((FbSharedPreferences) C272118f.A01(65663)).Ac7(c28051CdA0S, false);
    }
}
