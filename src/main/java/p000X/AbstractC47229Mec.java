package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.xapp.messaging.capability.vector.Capabilities;

/* renamed from: X.Mec, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public abstract class AbstractC47229Mec {
    public static final boolean A00(FbUserSession fbUserSession, ThreadKey threadKey, ThreadSummary threadSummary, Capabilities capabilities) {
        C24750yX.A0I(fbUserSession, capabilities);
        C24750yX.A0G(threadKey, 3);
        return threadSummary != null && capabilities.A00(34) && ECI.A0X(fbUserSession).A02(threadKey);
    }
}
