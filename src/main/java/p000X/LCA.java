package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.user.model.User;

/* loaded from: classes9.dex */
public final class LCA {
    public static final boolean A00(FbUserSession fbUserSession, ThreadKey threadKey) {
        User userA0f;
        return threadKey != null && ThreadKey.A0q(threadKey) && (userA0f = ECI.A0f((C48332Ba) C1C7.A05(fbUserSession, 65744), AbstractC93734aB.A15(threadKey))) != null && userA0f.A0D();
    }
}
