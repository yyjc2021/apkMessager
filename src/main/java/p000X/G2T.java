package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.model.threads.ThreadSummary;

/* loaded from: classes7.dex */
public final class G2T {
    public C1Ae A00;
    public C273418w A01;
    public C273418w A02;

    /* JADX WARN: Removed duplicated region for block: B:32:0x0033  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final boolean A00(FbUserSession fbUserSession, ThreadSummary threadSummary, G2T g2t) {
        C40321pS c40321pSA0Q = ECH.A0Q(g2t.A02);
        ThreadKey threadKey = threadSummary.A0i;
        boolean zA0B = true;
        if (threadKey != null) {
            if (threadKey.A15()) {
                if (threadSummary.B2U().A02() || !threadSummary.AdG().A02()) {
                    zA0B = false;
                }
            } else if (threadKey.A1T()) {
                c40321pSA0Q.A02.get();
                if (threadSummary.B2U().A02()) {
                    zA0B = false;
                }
            } else {
                zA0B = c40321pSA0Q.A0B(fbUserSession, threadKey);
            }
        }
        return !zA0B;
    }
}
