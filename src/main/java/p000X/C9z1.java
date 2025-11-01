package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.auth.usersession.manager.FbUserSessionImpl;
import com.facebook.messaging.model.threads.ThreadParticipant;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.user.model.UserKey;
import com.facebook.xapp.messaging.capability.vector.Capabilities;

/* renamed from: X.9z1 */
/* loaded from: classes5.dex */
public final class C9z1 {
    public static final boolean A00(Context context, FbUserSession fbUserSession, ThreadSummary threadSummary, UserKey userKey, Capabilities capabilities) {
        boolean zA0Q = C24750yX.A0Q(0, fbUserSession, context);
        if (capabilities != null && userKey != null && capabilities.A00(83)) {
            UserKey userKeyA0a = C18N.A0a(((FbUserSessionImpl) fbUserSession).A00);
            AbstractC29061Hl.A06(fbUserSession, 16774);
            ThreadParticipant threadParticipantA04 = C2NJ.A04(threadSummary, userKeyA0a);
            if (threadParticipantA04 != null) {
                if (!threadParticipantA04.A0F && !threadParticipantA04.A0G) {
                    ThreadParticipant threadParticipantA042 = C2NJ.A04(threadSummary, userKey);
                    if (!((C182198hj) AbstractC272018e.A05(67838)).A00(fbUserSession, threadSummary, userKeyA0a) || (threadParticipantA042 != null && (threadParticipantA042.A0F || threadParticipantA042.A0G))) {
                    }
                }
                return zA0Q;
            }
        }
        return false;
    }
}
