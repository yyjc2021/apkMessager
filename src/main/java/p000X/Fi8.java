package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.messages.ParticipantInfo;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.model.threads.ThreadParticipant;
import com.facebook.messaging.model.threads.ThreadSummary;

/* loaded from: classes7.dex */
public abstract class Fi8 {
    /* JADX WARN: Removed duplicated region for block: B:10:0x0030  */
    /* JADX WARN: Removed duplicated region for block: B:14:0x003c  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x0067 A[ORIG_RETURN, RETURN] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final boolean A00(FbUserSession fbUserSession, ThreadKey threadKey, ThreadSummary threadSummary) {
        boolean z;
        ParticipantInfo participantInfo;
        C24750yX.A0H(fbUserSession, 1, threadKey);
        C271918d c271918dA00 = C271918d.A00(101076);
        C271918d c271918dA002 = C271918d.A00(67550);
        C29931Lm c29931LmA0L = AbstractC93734aB.A0L(fbUserSession, 81932);
        if (threadSummary != null) {
            ThreadParticipant threadParticipantA02 = C2P5.A02(threadSummary);
            if (threadParticipantA02 == null || (participantInfo = threadParticipantA02.A05) == null) {
                z = false;
                c271918dA002.get();
                if (!C2P5.A0G(threadSummary) || z) {
                    if (C18N.A1V(C1DO.A0A, ECG.A0e(c271918dA00), 36322435343207294L)) {
                        return false;
                    }
                }
            } else {
                z = true;
                if (!participantInfo.A0I.A00(64)) {
                }
                c271918dA002.get();
                if (!C2P5.A0G(threadSummary)) {
                    if (C18N.A1V(C1DO.A0A, ECG.A0e(c271918dA00), 36322435343207294L)) {
                    }
                }
            }
        }
        GE9 ge9 = (GE9) c29931LmA0L.get();
        return GE9.A00(threadKey, ge9) && C18N.A1X(ge9.A00, 72343359687370628L);
    }
}
