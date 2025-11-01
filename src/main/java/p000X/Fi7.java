package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.messages.ParticipantInfo;
import com.facebook.messaging.model.threads.ThreadParticipant;
import com.facebook.messaging.model.threads.ThreadSummary;

/* loaded from: classes7.dex */
public abstract class Fi7 {
    /* JADX WARN: Removed duplicated region for block: B:11:0x002a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final boolean A00(FbUserSession fbUserSession, ThreadSummary threadSummary) {
        boolean z;
        ParticipantInfo participantInfo;
        C24750yX.A0G(fbUserSession, 2);
        C271918d c271918dA00 = C271918d.A00(101076);
        C271918d c271918dA002 = C271918d.A00(67550);
        ThreadParticipant threadParticipantA02 = threadSummary != null ? C2P5.A02(threadSummary) : null;
        if (threadParticipantA02 == null || (participantInfo = threadParticipantA02.A05) == null) {
            z = false;
        } else {
            z = true;
            if (!participantInfo.A0I.A00(64)) {
            }
        }
        if (threadSummary == null) {
            return true;
        }
        c271918dA002.get();
        if (C2P5.A0G(threadSummary) || z) {
            return !C18N.A1V(C1DO.A0A, ECG.A0e(c271918dA00), 36322435343207294L);
        }
        return true;
    }
}
