package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.messages.ParticipantInfo;
import com.facebook.messaging.model.threads.ThreadParticipant;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;
import com.facebook.xapp.messaging.capability.vector.Capabilities;

/* renamed from: X.6j1 */
/* loaded from: classes4.dex */
public final class C141176j1 {
    public final C273418w A00 = C273518x.A00(65663);

    public static final boolean A00(ThreadParticipant threadParticipant) {
        ParticipantInfo participantInfo;
        return (threadParticipant == null || (participantInfo = threadParticipant.A05) == null || !participantInfo.A0I.A00(64)) ? false : true;
    }

    public static final boolean A01(ThreadSummary threadSummary) {
        int iOrdinal;
        C2M9 c2m9 = threadSummary.A0i.A06;
        return c2m9 != null && ((iOrdinal = c2m9.ordinal()) == 0 || iOrdinal == 9 || iOrdinal == 12);
    }

    public final boolean A02(FbUserSession fbUserSession, ThreadSummary threadSummary) {
        ThreadParticipant threadParticipantA02;
        C24750yX.A0G(fbUserSession, 0);
        if (!A03(threadSummary)) {
            if (((Boolean) AbstractC272018e.A05(98344)).booleanValue() || threadSummary == null || !A01(threadSummary) || (threadParticipantA02 = C2P5.A02(threadSummary)) == null || !A00(threadParticipantA02)) {
                return false;
            }
            Capabilities capabilities = threadSummary.A13;
            if ((capabilities != null && capabilities.A00(21)) || !((MobileConfigUnsafeContext) C1CO.A03()).Ac4(72339781981113235L) || threadParticipantA02.A01() != C2LD.A0F) {
                return false;
            }
        }
        return true;
    }

    public final boolean A03(ThreadSummary threadSummary) {
        ThreadParticipant threadParticipantA02;
        if (!((Boolean) AbstractC272018e.A05(98344)).booleanValue() || threadSummary == null || !A01(threadSummary) || (threadParticipantA02 = C2P5.A02(threadSummary)) == null) {
            return false;
        }
        Capabilities capabilities = threadSummary.A13;
        return (capabilities == null || !capabilities.A00(21)) && threadParticipantA02.A01() == C2LD.A02;
    }

    public final boolean A04(ThreadSummary threadSummary) {
        C2LD c2ldA01;
        C2LD c2ld;
        if (threadSummary != null && A01(threadSummary)) {
            ThreadParticipant threadParticipantA02 = C2P5.A02(threadSummary);
            Capabilities capabilities = threadSummary.A13;
            if (capabilities == null || !capabilities.A00(21)) {
                if (((Boolean) AbstractC272018e.A05(98344)).booleanValue()) {
                    c2ldA01 = threadParticipantA02 != null ? threadParticipantA02.A01() : null;
                    c2ld = C2LD.A01;
                } else if (A00(threadParticipantA02) && threadParticipantA02 != null) {
                    C4A5 c4a5A03 = C1CO.A03();
                    C1DO c1do = C1DO.A09;
                    if (((MobileConfigUnsafeContext) c4a5A03).AcD(c1do, 72339781981113235L) && threadParticipantA02.A01() == C2LD.A06) {
                        return true;
                    }
                    if (((MobileConfigUnsafeContext) C1CO.A03()).AcD(c1do, 72340980275288300L)) {
                        c2ldA01 = threadParticipantA02.A01();
                        c2ld = C2LD.A07;
                    }
                }
                if (c2ldA01 == c2ld) {
                    return true;
                }
            }
        }
        return false;
    }
}
