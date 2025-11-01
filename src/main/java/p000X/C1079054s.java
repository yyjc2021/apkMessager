package p000X;

import com.facebook.messaging.model.threads.ThreadParticipant;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.google.common.collect.ImmutableList;

/* renamed from: X.54s */
/* loaded from: classes4.dex */
public final class C1079054s {
    public final boolean A00(ThreadSummary threadSummary) {
        C2M9 c2m9;
        ImmutableList immutableList;
        if (threadSummary == null || (c2m9 = threadSummary.A0i.A06) == null) {
            return false;
        }
        int iOrdinal = c2m9.ordinal();
        if ((iOrdinal != 0 && iOrdinal != 9 && iOrdinal != 12) || (immutableList = threadSummary.A1B) == null) {
            return false;
        }
        C4GG it = immutableList.iterator();
        C24750yX.A0C(it);
        while (it.hasNext()) {
            ThreadParticipant threadParticipant = (ThreadParticipant) it.next();
            if (!C24750yX.areEqual(threadParticipant.A05.A0G.f3830id, threadSummary.A1r) && threadParticipant.A01() == C2LD.A03) {
                return true;
            }
        }
        return false;
    }
}
