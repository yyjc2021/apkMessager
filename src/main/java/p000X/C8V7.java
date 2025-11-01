package p000X;

import com.facebook.messaging.model.messages.ParticipantInfo;
import com.facebook.messaging.model.threads.ThreadParticipant;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.user.model.User;
import com.facebook.xapp.messaging.capability.vector.Capabilities;

/* renamed from: X.8V7 */
/* loaded from: classes5.dex */
public final class C8V7 {
    public final C273418w A03 = C273518x.A00(66287);
    public final C273418w A02 = C273318u.A00(66638);
    public final C273418w A04 = C273318u.A00(68011);
    public final C45761zk A01 = (C45761zk) C272118f.A01(16710);
    public final HT1 A05 = (HT1) C272118f.A01(65574);
    public C125465vQ A00 = (C125465vQ) AbstractC272018e.A05(66391);

    public static final boolean A00(ThreadSummary threadSummary, User user) {
        if (user == null) {
            return false;
        }
        C4GG it = threadSummary.A1B.iterator();
        C24750yX.A0C(it);
        while (it.hasNext()) {
            ParticipantInfo participantInfo = ((ThreadParticipant) it.next()).A05;
            if (participantInfo.A0G.equals(user.A0n)) {
                Capabilities capabilities = participantInfo.A0I;
                C24750yX.A0C(capabilities);
                return capabilities.A00(23);
            }
        }
        return false;
    }
}
