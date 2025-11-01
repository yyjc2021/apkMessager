package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.xapp.messaging.capability.vector.Capabilities;

/* renamed from: X.61o */
/* loaded from: classes4.dex */
public final class C1281061o {
    public static final boolean A00(ThreadKey threadKey) {
        return ThreadKey.A0i(threadKey) || ThreadKey.A0b(threadKey);
    }

    public static final boolean A01(ThreadKey threadKey) {
        if (threadKey != null) {
            return threadKey.A1L() || ThreadKey.A0q(threadKey);
        }
        return false;
    }

    public final boolean A02(FbUserSession fbUserSession, ThreadKey threadKey, Capabilities capabilities) {
        C24750yX.A0G(fbUserSession, 0);
        return capabilities != null && capabilities.A00(156) && capabilities.A00(139) && A00(threadKey);
    }
}
