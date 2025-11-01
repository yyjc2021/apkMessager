package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.model.threads.ThreadSummary;

/* renamed from: X.GEd */
/* loaded from: classes7.dex */
public final class C34237GEd {
    public static final boolean A00(FbUserSession fbUserSession, ThreadSummary threadSummary) {
        ThreadKey threadKey;
        C24750yX.A0G(fbUserSession, 0);
        if (threadSummary == null || (threadKey = threadSummary.A0g) == null) {
            return false;
        }
        long jA0w = threadKey.A0w();
        if (Long.valueOf(jA0w) == null || !ECF.A1b(threadSummary)) {
            return false;
        }
        return ((C52712Wn) C1C7.A05(fbUserSession, 67855)).A00(76, jA0w);
    }
}
