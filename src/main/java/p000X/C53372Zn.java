package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.presence.DefaultPresenceManager;
import com.facebook.user.model.UserKey;
import com.google.common.collect.ImmutableList;

/* renamed from: X.2Zn */
/* loaded from: classes2.dex */
public final class C53372Zn {
    public final C273418w A00 = C273518x.A00(65608);

    /* JADX WARN: Multi-variable type inference failed */
    public final String A00(FbUserSession fbUserSession, ImmutableList immutableList) {
        C24750yX.A0G(fbUserSession, 0);
        if (immutableList.isEmpty()) {
            return null;
        }
        ImmutableList immutableListA00 = ((C51272Or) C1C7.A01(null, null, fbUserSession, 16784)).A00(immutableList);
        C24750yX.A0C(immutableListA00);
        if (immutableListA00.isEmpty()) {
            return null;
        }
        E e = immutableListA00.get(0);
        C24750yX.A0C(e);
        UserKey userKey = (UserKey) e;
        C24750yX.A0G(userKey, 0);
        DefaultPresenceManager defaultPresenceManager = (DefaultPresenceManager) ((C46M) this.A00.A00.get());
        Long lAvK = defaultPresenceManager.AvK(userKey);
        if (lAvK != null) {
            return defaultPresenceManager.AvL(lAvK);
        }
        return null;
    }
}
