package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.user.model.User;
import com.facebook.xapp.messaging.capability.vector.Capabilities;
import com.google.common.collect.ImmutableList;

/* renamed from: X.7UG, reason: invalid class name */
/* loaded from: classes4.dex */
public abstract class C7UG {
    public static final boolean A00(Context context, FbUserSession fbUserSession, ThreadKey threadKey, ThreadSummary threadSummary, User user, Capabilities capabilities) {
        ImmutableList immutableList;
        C24750yX.A0G(context, 0);
        C18O.A1L(capabilities, 1, threadKey);
        C24750yX.A0G(fbUserSession, 5);
        if (((C34421dv) C272118f.A01(67655)).A01() || ((user != null && (user.A07 || user.A02() != C2MA.NOT_BLOCKED)) || (threadSummary != null && C5S5.A00.A01(threadSummary, user)))) {
            return false;
        }
        C271918d c271918dA00 = C271918d.A00(67734);
        if (capabilities.A00(76)) {
            c271918dA00.get();
            if (C113305Tg.A00(fbUserSession, threadKey).length != 0) {
                if (!((C4IH) C272118f.A01(67605)).A03(C5T5.A02(threadSummary)) && threadSummary != null && (immutableList = threadSummary.A1B) != null && immutableList.size() > 1) {
                    return true;
                }
            }
        }
        return false;
    }
}
