package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.communitymessaging.model.MessengerJoinRequestApprovalSetting;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.model.threads.GroupThreadData;
import com.facebook.messaging.model.threads.ThreadSummary;

/* loaded from: classes6.dex */
public final class CY6 {
    public FbUserSession A00;
    public C273418w A01;

    public final boolean A00(long j) {
        return ((C52712Wn) C273418w.A0D(this.A01)).A00(1, j);
    }

    public final boolean A01(ThreadSummary threadSummary) {
        ThreadKey threadKey;
        GroupThreadData groupThreadDataAqk = threadSummary.Aqk();
        if (groupThreadDataAqk.A05 != C2Mz.A02) {
            return false;
        }
        if (!(groupThreadDataAqk.A03 == MessengerJoinRequestApprovalSetting.A03 && threadSummary.A2W) && ((threadKey = threadSummary.A0g) == null || !A00(threadKey.A0w()))) {
            return false;
        }
        return ((C27618Cyj) C272118f.A01(83061)).A02(this.A00, threadSummary.A06);
    }
}
