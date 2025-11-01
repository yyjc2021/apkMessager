package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threads.ThreadSummary;

/* loaded from: classes7.dex */
public final class EJL {
    public static final C5DM A00(FbUserSession fbUserSession, ThreadSummary threadSummary) {
        C5TN c5tnA04 = ((C5TM) C1C7.A05(fbUserSession, 65584)).A04(threadSummary);
        if (c5tnA04 != null) {
            return new C5DM(c5tnA04);
        }
        throw AnonymousClass001.A0O();
    }
}
