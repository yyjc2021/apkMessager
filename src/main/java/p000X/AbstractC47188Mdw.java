package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.xapp.messaging.capability.vector.Capabilities;

/* renamed from: X.Mdw, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public abstract class AbstractC47188Mdw {
    public static final boolean A00(FbUserSession fbUserSession, ThreadKey threadKey, Capabilities capabilities) {
        AbstractC93764aE.A13(fbUserSession, capabilities, threadKey);
        return capabilities.A00(7) && !ECI.A0X(fbUserSession).A01(threadKey);
    }
}
