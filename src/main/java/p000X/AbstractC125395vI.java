package p000X;

import com.facebook.messaging.model.messages.ParticipantInfo;
import com.facebook.messaging.model.threads.ThreadParticipant;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.xapp.messaging.capability.vector.Capabilities;
import com.google.common.collect.ImmutableList;
import dalvik.annotation.optimization.NeverInline;
import java.util.Iterator;

/* renamed from: X.5vI, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public abstract class AbstractC125395vI {
    public static final Capabilities A00(ThreadSummary threadSummary, String str) {
        Object next;
        ParticipantInfo participantInfo;
        ParticipantInfo participantInfo2;
        ImmutableList immutableList = threadSummary.A1B;
        C24750yX.A0C(immutableList);
        Iterator<E> it = immutableList.iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            if (((ThreadParticipant) next).A05.A0G.f3830id.equals(str)) {
                break;
            }
        }
        ThreadParticipant threadParticipant = (ThreadParticipant) next;
        C1DG c1dg = Capabilities.A01;
        long[] jArr = new long[2];
        long j = 0;
        jArr[0] = (threadParticipant == null || (participantInfo2 = threadParticipant.A05) == null) ? 0L : participantInfo2.A05;
        if (threadParticipant != null && (participantInfo = threadParticipant.A05) != null) {
            j = participantInfo.A06;
        }
        jArr[1] = j;
        return c1dg.A03(jArr);
    }

    public static final boolean A01(ThreadSummary threadSummary, String str) {
        if (threadSummary == null || ((C1YA) C272118f.A01(67656)).A00()) {
            return false;
        }
        Capabilities capabilitiesA00 = A00(threadSummary, str);
        return !capabilitiesA00.A00(87) && capabilitiesA00.A00(89);
    }

    public static final boolean A02(ThreadSummary threadSummary, String str) {
        if (threadSummary == null || AbstractC93764aE.A1G()) {
            return false;
        }
        Capabilities capabilitiesA00 = A00(threadSummary, str);
        return capabilitiesA00.A00(87) && !capabilitiesA00.A00(89);
    }

    public static final boolean A03(ThreadSummary threadSummary, String str) {
        return ((C1YA) C272118f.A01(67656)).A00() || (threadSummary != null && A00(threadSummary, str).A00(87));
    }

    @NeverInline
    public static final boolean A04(ThreadSummary threadSummary, String str) {
        Capabilities capabilitiesA00 = A00(threadSummary, str);
        C82O.A00 = capabilitiesA00.A00(91);
        return capabilitiesA00.A00(91);
    }
}
