package p000X;

import com.facebook.messaging.model.threads.ThreadParticipant;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.user.model.User;
import com.facebook.user.model.UserKey;
import java.util.Iterator;
import kotlin.Deprecated;

/* loaded from: classes7.dex */
public abstract class GF1 {
    @Deprecated(message = "Using user cache is deprecated. Please use asyncGetUserToBlockFromMarketplaceThread instead")
    public static final User A00(ThreadSummary threadSummary, C48332Ba c48332Ba, UserKey userKey) {
        C24750yX.A0G(c48332Ba, 1);
        if (threadSummary == null || !AbstractC118605iD.A01(threadSummary)) {
            return null;
        }
        Iterator<ThreadParticipant> it = C2P5.A04(threadSummary).iterator();
        while (it.hasNext()) {
            UserKey userKeyA00 = C2NN.A00(AbstractC93734aB.A0j(it));
            if (!userKeyA00.equals(userKey)) {
                return c48332Ba.A00(userKeyA00);
            }
        }
        return null;
    }

    public static final void A01(U9U u9u, C30299EHe c30299EHe, ThreadSummary threadSummary, UserKey userKey) {
        C24750yX.A0G(c30299EHe, 2);
        if (threadSummary == null || !AbstractC118605iD.A01(threadSummary) || C2P5.A04(threadSummary).size() > 2) {
            return;
        }
        Iterator<ThreadParticipant> it = C2P5.A04(threadSummary).iterator();
        while (it.hasNext()) {
            UserKey userKeyA00 = C2NN.A00(AbstractC93734aB.A0j(it));
            if (!userKeyA00.equals(userKey)) {
                c30299EHe.A03(u9u, userKeyA00);
                return;
            }
        }
    }
}
