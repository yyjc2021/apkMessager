package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.xapp.messaging.capability.vector.Capabilities;

/* renamed from: X.CcC, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public abstract class AbstractC26360CcC {
    public static final boolean A00(FbUserSession fbUserSession, ThreadKey threadKey, Capabilities capabilities) {
        AbstractC93764aE.A13(fbUserSession, capabilities, threadKey);
        for (CLW clw : CLW.values()) {
            if (capabilities.A00(clw.requireCapability)) {
                return ((GE9) C1C7.A05(fbUserSession, 81932)).A02(threadKey);
            }
        }
        return false;
    }
}
