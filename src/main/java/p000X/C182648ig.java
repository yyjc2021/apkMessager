package p000X;

import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.user.model.User;

/* renamed from: X.8ig */
/* loaded from: classes5.dex */
public final class C182648ig {
    public final C273418w A00 = C273318u.A00(67788);

    public final boolean A00(ThreadSummary threadSummary, User user) {
        return (A01(threadSummary, user) && user.A02() != C2MA.BLOCKED_ON_MESSENGER) || user.A02() == C2MA.FULLY_BLOCKED;
    }

    public final boolean A01(ThreadSummary threadSummary, User user) {
        if (!((C180958fI) AbstractC272018e.A05(101073)).A03()) {
            return (threadSummary == null || threadSummary.A29 || threadSummary.Adv() != C2MO.A02) ? false : true;
        }
        this.A00.A00.get();
        if (user != null) {
            return !(threadSummary == null ? user.A0r.A00(0) : user.A0r.A00(1));
        }
        return false;
    }

    public final boolean A02(ThreadSummary threadSummary, User user) {
        C24750yX.A0G(user, 0);
        return user.A02() != C2MA.NOT_BLOCKED || A01(threadSummary, user);
    }
}
