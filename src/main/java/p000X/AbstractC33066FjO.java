package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.model.threads.ThreadSummary;

/* renamed from: X.FjO, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public abstract class AbstractC33066FjO {
    public static final boolean A00(FbUserSession fbUserSession, ThreadKey threadKey, ThreadSummary threadSummary) {
        boolean zA0Q = C24750yX.A0Q(0, fbUserSession, threadKey);
        if (threadKey.A1B() && threadSummary != null && threadSummary.A2M == zA0Q && C18N.A1X(C1CO.A08(), 36324758920451967L)) {
            return zA0Q;
        }
        return false;
    }
}
