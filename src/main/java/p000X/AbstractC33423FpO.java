package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.model.threads.ThreadParticipant;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.user.model.User;
import com.facebook.xapp.messaging.capability.vector.Capabilities;
import com.google.common.collect.ImmutableList;

/* renamed from: X.FpO, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public abstract class AbstractC33423FpO {
    /* JADX WARN: Multi-variable type inference failed */
    public static final boolean A00(Context context, FbUserSession fbUserSession, ThreadSummary threadSummary, Capabilities capabilities) {
        C24750yX.A0G(context, 0);
        C18Q.A0W(threadSummary, capabilities, fbUserSession);
        ThreadKey threadKeyA0b = AbstractC22352AkD.A0b(threadSummary);
        if (!ThreadKey.A0s(threadKeyA0b)) {
            C271918d c271918dA0J = AbstractC22352AkD.A0J(context, 100127);
            if (ThreadKey.A0W(threadKeyA0b)) {
                Fh6 fh6 = (Fh6) c271918dA0J.get();
                ImmutableList immutableList = threadSummary.A1B;
                C24750yX.A0C(immutableList);
                if (immutableList.size() != 1 || C273418w.A0D(fh6.A04) == null || !C24750yX.areEqual(ECH.A0y(ECH.A0i(fh6.A04)), ((ThreadParticipant) immutableList.get(0)).A05.A0G.f3830id)) {
                    return true;
                }
            } else {
                if (threadKeyA0b.A1O()) {
                    return capabilities.A00(10);
                }
                if (threadSummary.A2W) {
                    Fh6 fh62 = (Fh6) c271918dA0J.get();
                    User userA02 = ((C1072752b) AbstractC93754aD.A0m(fh62.A00, fbUserSession, 49244)).A02(threadKeyA0b);
                    if (userA02 != null && fh62.A01(fbUserSession, userA02)) {
                        return true;
                    }
                }
            }
        }
        return false;
    }
}
