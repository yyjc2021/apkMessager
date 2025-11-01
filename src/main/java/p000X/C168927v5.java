package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;

/* renamed from: X.7v5 */
/* loaded from: classes5.dex */
public final class C168927v5 {
    public final C273418w A00 = C273518x.A00(67762);

    public final int A00(FbUserSession fbUserSession, ThreadKey threadKey, int i, boolean z) {
        C24750yX.A0G(fbUserSession, 0);
        if (threadKey == null || !threadKey.A13() || z) {
            return i;
        }
        C273418w.A0G(this.A00);
        if (C24750yX.areEqual(C18O.A0g(threadKey), C34781ei.A0E(fbUserSession))) {
            return 2132029669;
        }
        return i;
    }
}
