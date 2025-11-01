package p000X;

import com.facebook.messaging.model.threads.ThreadParticipant;
import com.facebook.user.model.UserKey;

/* renamed from: X.2NN, reason: invalid class name */
/* loaded from: classes2.dex */
public abstract class C2NN {
    public static final UserKey A00(ThreadParticipant threadParticipant) {
        C24750yX.A0G(threadParticipant, 0);
        UserKey userKey = threadParticipant.A05.A0G;
        C24750yX.A0B(userKey);
        return userKey;
    }

    public static final String A01(ThreadParticipant threadParticipant) {
        C24750yX.A0G(threadParticipant, 0);
        return threadParticipant.A05.A0A.A00;
    }

    public static final String A02(ThreadParticipant threadParticipant) {
        C24750yX.A0G(threadParticipant, 0);
        String str = threadParticipant.A05.A0G.f3830id;
        if (str != null) {
            return str;
        }
        C24750yX.A08();
        throw C0RU.createAndThrow();
    }

    public static final boolean A03(ThreadParticipant threadParticipant) {
        C24750yX.A0G(threadParticipant, 0);
        return threadParticipant.A05.A08 == C1CR.A05;
    }
}
