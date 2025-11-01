package p000X;

import com.facebook.messaging.model.messages.GenericAdminMessageInfo;
import com.facebook.messaging.model.messages.Message;
import com.facebook.messaging.model.messages.ParticipantInfo;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.model.threads.GroupThreadData;
import com.facebook.messaging.model.threads.ThreadParticipant;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.user.model.UserKey;
import com.facebook.xapp.messaging.capability.vector.Capabilities;
import com.google.common.collect.ImmutableList;

/* renamed from: X.5Tl */
/* loaded from: classes4.dex */
public final class C113355Tl {
    public static final boolean A00(Message message, boolean z) {
        String str;
        if (z) {
            GenericAdminMessageInfo genericAdminMessageInfo = message.A0D;
            if (genericAdminMessageInfo != null && ECE.A00(22).equals(genericAdminMessageInfo.A09) && (str = genericAdminMessageInfo.A0H) != null) {
                ParticipantInfo participantInfo = message.A0L;
                String str2 = participantInfo != null ? participantInfo.A0G.f3830id : null;
                UserKey userKey = (UserKey) AbstractC272018e.A05(66272);
                if (C24750yX.areEqual(userKey.f3830id, str) || C24750yX.areEqual(userKey.f3830id, str2)) {
                }
            }
            return false;
        }
        return true;
    }

    public static final boolean A01(ThreadSummary threadSummary) {
        Capabilities capabilities;
        return (threadSummary == null || (capabilities = threadSummary.A13) == null || !capabilities.A00(223)) ? false : true;
    }

    public final C2MG A02(ThreadSummary threadSummary, UserKey userKey) {
        ThreadParticipant threadParticipantA03;
        C2MG c2mgA00;
        return (threadSummary == null || !A04(threadSummary) || (threadParticipantA03 = C2P5.A03(threadSummary, userKey)) == null || (c2mgA00 = threadParticipantA03.A00()) == null) ? C2MG.A04 : c2mgA00;
    }

    public final boolean A03(ThreadSummary threadSummary) {
        if (threadSummary.Aqk().A04 != null || (A04(threadSummary) && !A07(threadSummary))) {
            return A09(threadSummary);
        }
        return true;
    }

    public final boolean A04(ThreadSummary threadSummary) {
        if (threadSummary == null) {
            return false;
        }
        if (!threadSummary.Aqk().A0D && !A07(threadSummary)) {
            ThreadKey threadKey = threadSummary.A0i;
            if (!ThreadKey.A0a(threadKey) && !ThreadKey.A0b(threadKey) && !C2TH.A07(threadSummary) && !threadKey.A11()) {
                return false;
            }
        }
        return true;
    }

    public final boolean A05(ThreadSummary threadSummary) {
        if (threadSummary == null || !A04(threadSummary)) {
            return false;
        }
        ImmutableList immutableList = threadSummary.A1B;
        C24750yX.A0C(immutableList);
        return !AbstractC68863Dj.A00(immutableList).isEmpty();
    }

    public final boolean A06(ThreadSummary threadSummary) {
        GroupThreadData groupThreadDataAqk;
        if (A07(threadSummary)) {
            return ((threadSummary == null || (groupThreadDataAqk = threadSummary.Aqk()) == null) ? null : groupThreadDataAqk.A05) == C2Mz.A02;
        }
        return false;
    }

    public final boolean A07(ThreadSummary threadSummary) {
        if (threadSummary == null) {
            return false;
        }
        ThreadKey threadKey = threadSummary.A0i;
        if (!threadKey.A1L() && !threadKey.A1P() && !ThreadKey.A0a(threadKey) && !ThreadKey.A0b(threadKey)) {
            return false;
        }
        GroupThreadData groupThreadDataAqk = threadSummary.Aqk();
        C5XY c5xyA00 = groupThreadDataAqk.A00();
        boolean z = groupThreadDataAqk.A0E;
        C24750yX.A0G(c5xyA00, 0);
        return z;
    }

    public final boolean A08(ThreadSummary threadSummary) {
        C24750yX.A0G(threadSummary, 0);
        if (A04(threadSummary)) {
            ImmutableList immutableList = threadSummary.A1B;
            C24750yX.A0C(immutableList);
            if (AbstractC68863Dj.A00(immutableList).size() == 1 && A09(threadSummary)) {
                return true;
            }
        }
        return false;
    }

    public final boolean A09(ThreadSummary threadSummary) {
        return A0B(threadSummary, (UserKey) AbstractC272018e.A05(66272));
    }

    public final boolean A0A(ThreadSummary threadSummary) {
        if (C2TH.A07(threadSummary)) {
            return A09(threadSummary) || A01(threadSummary);
        }
        return false;
    }

    public final boolean A0B(ThreadSummary threadSummary, UserKey userKey) {
        return !(A02(threadSummary, userKey) == C2MG.A04);
    }
}
