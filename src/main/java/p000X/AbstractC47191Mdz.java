package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.xapp.messaging.capability.vector.Capabilities;

/* renamed from: X.Mdz, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public abstract class AbstractC47191Mdz {
    public static final boolean A00(FbUserSession fbUserSession, ThreadKey threadKey, Capabilities capabilities) {
        AbstractC93764aE.A13(fbUserSession, capabilities, threadKey);
        return capabilities.A00(6) && !ECI.A0X(fbUserSession).A02(threadKey);
    }
}
