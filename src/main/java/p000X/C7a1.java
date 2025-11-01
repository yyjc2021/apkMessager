package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.messages.Message;
import com.facebook.messaging.model.threadkey.ThreadKey;

/* renamed from: X.7a1 */
/* loaded from: classes4.dex */
public abstract class C7a1 {
    public static final boolean A00(FbUserSession fbUserSession, Message message, boolean z) {
        C24750yX.A0G(fbUserSession, 0);
        if (message == null || !ThreadKey.A0a(message.A0V)) {
            return false;
        }
        C272118f.A01(68362);
        return C18N.A1V(z ? C1DO.A09 : C1DO.A0A, C1CO.A08(), 36319574895115727L);
    }

    public static final boolean A01(FbUserSession fbUserSession, ThreadKey threadKey) {
        C24750yX.A0G(fbUserSession, 0);
        if (!ThreadKey.A0a(threadKey)) {
            return false;
        }
        C272118f.A01(68362);
        return C18N.A1X(C1CO.A08(), 36319574895181264L);
    }
}
