package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.communitymessaging.model.Community;
import com.facebook.messaging.model.threads.ThreadParticipant;
import com.facebook.messaging.model.threads.ThreadSummary;

/* renamed from: X.Cbz, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public abstract class AbstractC26347Cbz {
    public static final boolean A00(Context context, FbUserSession fbUserSession, ThreadSummary threadSummary, C33901cz c33901cz) {
        C182188hi c182188hi;
        ThreadParticipant threadParticipantA01;
        AbstractC93764aE.A0j(0, context, c33901cz, fbUserSession);
        if (c33901cz.A01(Community.class) == null || (threadParticipantA01 = (c182188hi = (C182188hi) AbstractC272018e.A05(67832)).A01(fbUserSession, threadSummary)) == null) {
            return false;
        }
        return c182188hi.A02(threadParticipantA01);
    }
}
