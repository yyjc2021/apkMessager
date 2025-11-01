package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.auth.usersession.manager.FbUserSessionImpl;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.model.threads.ThreadSummary;

/* renamed from: X.8kx */
/* loaded from: classes5.dex */
public final class C183858kx {
    public final boolean A00(FbUserSession fbUserSession, ThreadKey threadKey, ThreadSummary threadSummary) {
        EnumC52332Tp enumC52332Tp;
        AbstractC93754aD.A1K(threadKey, fbUserSession);
        if (threadKey.A1L() && threadSummary != null && (((enumC52332Tp = threadSummary.A0U) == null || enumC52332Tp == EnumC52332Tp.A0E) && C5T5.A04(threadSummary, ((FbUserSessionImpl) fbUserSession).A00) && C18N.A1X(C1CO.A08(), 36320811845436260L))) {
            return true;
        }
        if (ThreadKey.A0q(threadKey) && C18N.A1X(C1CO.A08(), 36320811846222704L)) {
            return true;
        }
        return threadKey.A15() && C18N.A1X(C1CO.A08(), 36320811845698408L);
    }
}
