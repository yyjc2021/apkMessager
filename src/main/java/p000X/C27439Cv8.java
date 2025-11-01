package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.model.threads.ThreadSummary;

/* renamed from: X.Cv8 */
/* loaded from: classes6.dex */
public final class C27439Cv8 {
    public final C273418w A00 = C273318u.A00(67367);

    public final boolean A00(Context context, FbUserSession fbUserSession, ThreadSummary threadSummary) {
        if (threadSummary != null) {
            ThreadKey threadKey = threadSummary.A0i;
            if ((ThreadKey.A0a(threadKey) || C2TH.A07(threadSummary)) && !AbstractC52392Tx.A01(threadSummary)) {
                return ((C5TE) C273418w.A0D(this.A00)).A01(context, fbUserSession, threadKey, threadSummary, null, null).A00(159);
            }
        }
        return false;
    }
}
