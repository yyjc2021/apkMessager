package p000X;

import com.facebook.messaging.model.threads.ThreadParticipant;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.google.common.collect.ImmutableList;

/* renamed from: X.FjG, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public abstract class AbstractC33059FjG {
    public static final boolean A00(ThreadSummary threadSummary) {
        ImmutableList immutableList = threadSummary.A1B;
        if (immutableList.size() != 2) {
            return false;
        }
        C4GG c4ggA0e = C18N.A0e(immutableList);
        while (c4ggA0e.hasNext()) {
            ThreadParticipant threadParticipantA0j = AbstractC93734aB.A0j(c4ggA0e);
            if (threadParticipantA0j.A05.A0G.f3830id != threadSummary.A1r && threadParticipantA0j.A01() == C2LD.A0D) {
                return true;
            }
        }
        return false;
    }
}
