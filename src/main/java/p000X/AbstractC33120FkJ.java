package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.auth.usersession.manager.FbUserSessionImpl;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.model.threads.ThreadSummary;

/* renamed from: X.FkJ, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public abstract class AbstractC33120FkJ {
    public static final boolean A00(FbUserSession fbUserSession, ThreadKey threadKey, ThreadSummary threadSummary) {
        boolean zA0Q = C24750yX.A0Q(0, fbUserSession, threadKey);
        String str = ((FbUserSessionImpl) fbUserSession).A00;
        if (ECJ.A1J() || (threadSummary != null && threadKey.A1P() && AbstractC118605iD.A02(threadSummary, str))) {
            return zA0Q;
        }
        return false;
    }
}
