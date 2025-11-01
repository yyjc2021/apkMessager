package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.auth.usersession.manager.FbUserSessionImpl;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.xapp.messaging.capability.vector.Capabilities;

/* renamed from: X.Fm3, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public abstract class AbstractC33227Fm3 {
    public static final boolean A00(FbUserSession fbUserSession, ThreadKey threadKey, ThreadSummary threadSummary, Capabilities capabilities) {
        AbstractC93764aE.A0j(0, fbUserSession, capabilities, threadKey);
        C272118f.A01(100054);
        if (!capabilities.A00(19) || (threadSummary != null && (C2P5.A0G(threadSummary) || (threadKey.A1P() && AbstractC118605iD.A02(threadSummary, ((FbUserSessionImpl) fbUserSession).A00))))) {
            return false;
        }
        return !ECI.A0X(fbUserSession).A04(threadKey);
    }
}
