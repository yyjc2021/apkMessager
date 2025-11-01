package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.xapp.messaging.capability.vector.Capabilities;

/* renamed from: X.Mdy, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public abstract class AbstractC47190Mdy {
    public static final boolean A00(FbUserSession fbUserSession, ThreadKey threadKey, ThreadSummary threadSummary, Capabilities capabilities) {
        C24750yX.A0I(fbUserSession, capabilities);
        C24750yX.A0G(threadKey, 3);
        GE9 ge9A0X = ECI.A0X(fbUserSession);
        if (threadSummary != null) {
            return ((C34331dm) C272118f.A01(67365)).A03(fbUserSession, 55) && capabilities.A00(9) && !ge9A0X.A02(threadKey);
        }
        return false;
    }
}
