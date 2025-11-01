package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.messages.ParticipantInfo;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.model.threads.ThreadParticipant;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.user.model.User;
import com.facebook.user.model.UserKey;
import com.google.common.base.Preconditions;
import com.google.common.collect.ImmutableList;
import java.util.Collection;

/* renamed from: X.5TM */
/* loaded from: classes4.dex */
public final class C5TM {
    public final C2NK A00;
    public final C2NJ A01;

    public C5TM(FbUserSession fbUserSession) {
        C24750yX.A0G(fbUserSession, 1);
        this.A00 = (C2NK) C1C7.A02(null, fbUserSession, 16775);
        this.A01 = (C2NJ) C1C7.A02(null, fbUserSession, 16774);
    }

    public static final ThreadParticipant A00(ThreadKey threadKey, ThreadSummary threadSummary, C5TM c5tm) {
        boolean zA0k = ThreadKey.A0k(threadKey);
        C2NJ c2nj = c5tm.A01;
        if (!zA0k) {
            return c2nj.A07(threadSummary);
        }
        C2M9 c2m9 = C2M9.A0B;
        if (threadSummary.A1B.size() < 1 || threadSummary.A0i.A06 != c2m9) {
            return null;
        }
        return c2nj.A08(threadSummary);
    }

    public static final C5TN A01(ThreadParticipant threadParticipant, ThreadSummary threadSummary, C5TM c5tm) {
        ParticipantInfo participantInfo;
        long j;
        String str;
        ImmutableList immutableListCopyOf;
        if (ThreadKey.A0a(threadSummary.A0i)) {
            str = threadSummary.A1s;
            immutableListCopyOf = ImmutableList.m410of();
            C24750yX.A0C(immutableListCopyOf);
            participantInfo = null;
            j = -1;
        } else {
            if (threadParticipant != null) {
                participantInfo = threadParticipant.A05;
                j = threadParticipant.A02;
            } else {
                participantInfo = null;
                j = -1;
            }
            str = threadSummary.A1s;
            immutableListCopyOf = ImmutableList.copyOf((Collection) c5tm.A01.A0A(threadSummary));
            C24750yX.A0C(immutableListCopyOf);
        }
        return new C5TN(participantInfo, immutableListCopyOf, str, j);
    }

    public static final C5TN A02(ThreadParticipant threadParticipant, ThreadSummary threadSummary, C5TM c5tm) {
        ParticipantInfo participantInfo;
        String strA0E;
        if (threadParticipant == null || (participantInfo = threadParticipant.A05) == null || threadSummary.BIp().A00 == null || ((strA0E = c5tm.A01.A0E(threadSummary, participantInfo.A0G.f3830id)) == null && (strA0E = c5tm.A00.A01(participantInfo)) == null)) {
            return null;
        }
        ImmutableList immutableListM411of = ImmutableList.m411of((Object) strA0E);
        C24750yX.A0C(immutableListM411of);
        return new C5TN(participantInfo, immutableListM411of, null, -1L);
    }

    public static final C5TN A03(User user) {
        if (user == null) {
            return null;
        }
        String strA00 = user.A0a.A00();
        C2MA c2ma = C2MA.NOT_BLOCKED;
        C1CS c1cs = C1CS.A05;
        UserKey userKey = user.A0n;
        C1CR c1cr = user.A0X;
        Preconditions.checkNotNull(userKey, AbstractC76793hO.A00(99));
        return new C5TN(new ParticipantInfo(c1cr, c2ma, userKey, null, c1cs, strA00, null, null, null, null, null, null, null, null, 0, 0, 0, -1L, 0L, 0L, 0L, 0L, false, false, false, false), AbstractC93734aB.A0y(strA00), null, -1L);
    }

    public final C5TN A04(ThreadSummary threadSummary) {
        C5TN c5tnA01;
        int i;
        C02M.A05("MessengerThreadNameViewDataFactory.getThreadNameViewData", 590693418);
        if (threadSummary == null) {
            C02M.A00(-1722340207);
            return null;
        }
        try {
            ThreadKey threadKey = threadSummary.A0i;
            C24750yX.A0C(threadKey);
            ThreadParticipant threadParticipantA00 = A00(threadKey, threadSummary, this);
            if (!ThreadKey.A0k(threadKey) || (c5tnA01 = A02(threadParticipantA00, threadSummary, this)) == null) {
                c5tnA01 = A01(threadParticipantA00, threadSummary, this);
                i = -1802508269;
            } else {
                i = 461241157;
            }
            C02M.A00(i);
            return c5tnA01;
        } catch (Throwable th) {
            C02M.A00(-157357739);
            throw th;
        }
    }
}
