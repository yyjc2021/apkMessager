package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threads.ThreadParticipant;
import com.facebook.messaging.model.threads.ThreadSummary;
import java.util.Map;

/* renamed from: X.CbE */
/* loaded from: classes6.dex */
public abstract class AbstractC26305CbE {
    public static final Map A00(Context context, FbUserSession fbUserSession, ThreadSummary threadSummary) {
        AbstractC93764aE.A13(fbUserSession, context, threadSummary);
        C182188hi c182188hi = (C182188hi) AbstractC272018e.A05(67832);
        ThreadParticipant threadParticipantA01 = c182188hi.A01(fbUserSession, threadSummary);
        String str = C182188hi.A00(threadParticipantA01) ? "admin" : (threadParticipantA01 == null || !threadParticipantA01.A0G) ? c182188hi.A02(threadParticipantA01) ? "chat_host" : "member" : "moderator";
        if (str.length() > 0) {
            return C18O.A0x("actor_type", str);
        }
        return null;
    }
}
