package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;

/* renamed from: X.SsO, reason: case insensitive filesystem */
/* loaded from: classes11.dex */
public abstract class AbstractC57647SsO {
    public static final boolean A00(FbUserSession fbUserSession, ThreadKey threadKey) {
        C18P.A1I(threadKey, fbUserSession);
        C271918d c271918dA00 = C271918d.A00(101075);
        if (!threadKey.A1F()) {
            return false;
        }
        c271918dA00.get();
        return C18N.A1V(C1DO.A0A, C1CO.A08(), 36322435343272831L);
    }
}
