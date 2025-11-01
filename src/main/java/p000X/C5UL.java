package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.util.TriState;
import com.facebook.presence.DefaultPresenceManager;
import com.facebook.user.model.User;
import com.facebook.user.model.UserKey;

/* renamed from: X.5UL */
/* loaded from: classes4.dex */
public final class C5UL {
    public final C273418w A00 = C273518x.A00(65608);

    public static final boolean A00(FbUserSession fbUserSession, UserKey userKey) {
        C24750yX.A0G(fbUserSession, 0);
        User userA0O = AbstractC93764aE.A0O(userKey, fbUserSession);
        if (userA0O != null) {
            return userA0O.A2E;
        }
        return false;
    }

    public final boolean A01(FbUserSession fbUserSession) {
        return A00(fbUserSession, C18P.A0Y().A0n);
    }

    public final boolean A02(FbUserSession fbUserSession, UserKey userKey) {
        C24750yX.A0G(fbUserSession, 0);
        TriState triState = ((DefaultPresenceManager) ((C46M) C273418w.A0D(this.A00))).B6u(userKey, -1).A04;
        if (triState == null) {
            triState = TriState.UNSET;
        }
        if (triState.isSet()) {
            return triState.asBoolean();
        }
        User userA0O = AbstractC93764aE.A0O(userKey, fbUserSession);
        if (userA0O != null) {
            return userA0O.A1j || userA0O.A1e;
        }
        return false;
    }
}
