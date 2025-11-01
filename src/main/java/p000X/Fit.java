package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threads.ThreadSummary;

/* loaded from: classes7.dex */
public abstract class Fit {
    public static final boolean A00(FbUserSession fbUserSession, ThreadSummary threadSummary) {
        boolean zA0Q = C24750yX.A0Q(0, threadSummary, fbUserSession);
        if (!C2P5.A0H(threadSummary)) {
            C272118f.A01(67967);
            if (C18N.A1X(C1CO.A08(), 36324140445947122L)) {
                return zA0Q;
            }
        }
        return false;
    }
}
