package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.send.PendingSendQueueKey;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.model.threads.ThreadParticipant;
import com.facebook.messaging.model.threads.ThreadSummary;
import java.util.Map;
import java.util.Set;

/* renamed from: X.2U2 */
/* loaded from: classes2.dex */
public final class C2U2 {
    public final C273418w A00;
    public final FbUserSession A01;

    public C2U2(FbUserSession fbUserSession) {
        C24750yX.A0G(fbUserSession, 1);
        this.A01 = fbUserSession;
        this.A00 = AbstractC29061Hl.A02(fbUserSession, 16796);
    }

    /* JADX WARN: Removed duplicated region for block: B:104:0x000d  */
    /* JADX WARN: Removed duplicated region for block: B:140:0x00a0 A[Catch: all -> 0x00a2, DONT_GENERATE, TryCatch #0 {, blocks: (B:114:0x0033, B:116:0x003f, B:140:0x00a0, B:118:0x0045, B:120:0x004d, B:122:0x005c, B:124:0x0062, B:126:0x0068, B:128:0x0077, B:130:0x007d, B:132:0x0083, B:134:0x0092, B:136:0x0098, B:138:0x009e), top: B:183:0x0033 }] */
    /* JADX WARN: Removed duplicated region for block: B:151:0x00b7  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Integer A00(ThreadSummary threadSummary) {
        boolean z;
        boolean z2;
        boolean z3;
        C2U3 c2u3B3R;
        if (!threadSummary.A2A) {
            z = threadSummary.B3R() == C2U3.A03;
        }
        if (z) {
            return C0RG.A0Y;
        }
        C2U5 c2u5 = (C2U5) this.A00.A00.get();
        if (!threadSummary.A2G) {
            ThreadKey threadKey = threadSummary.A0i;
            if (!ThreadKey.A0t(threadKey)) {
                PendingSendQueueKey pendingSendQueueKey = new PendingSendQueueKey(C2U8.NORMAL, threadKey);
                synchronized (c2u5.A04) {
                    Map map = c2u5.A02.A00;
                    C2UC c2uc = (C2UC) map.get(pendingSendQueueKey);
                    if (c2uc == null || c2uc.A03()) {
                        Set set = c2u5.A03;
                        if (!set.contains(pendingSendQueueKey)) {
                            PendingSendQueueKey pendingSendQueueKey2 = new PendingSendQueueKey(C2U8.VIDEO, threadKey);
                            C2UC c2uc2 = (C2UC) map.get(pendingSendQueueKey2);
                            if ((c2uc2 == null || c2uc2.A03()) && !set.contains(pendingSendQueueKey2)) {
                                PendingSendQueueKey pendingSendQueueKey3 = new PendingSendQueueKey(C2U8.PHOTO, threadKey);
                                C2UC c2uc3 = (C2UC) map.get(pendingSendQueueKey3);
                                if ((c2uc3 == null || c2uc3.A03()) && !set.contains(pendingSendQueueKey3)) {
                                    PendingSendQueueKey pendingSendQueueKey4 = new PendingSendQueueKey(C2U8.LIGHT_MEDIA, threadKey);
                                    C2UC c2uc4 = (C2UC) map.get(pendingSendQueueKey4);
                                    if ((c2uc4 == null || c2uc4.A03()) && !set.contains(pendingSendQueueKey4)) {
                                        z2 = threadKey.A1U() && ((c2u3B3R = threadSummary.B3R()) == C2U3.A04 || c2u3B3R == C2U3.A05);
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
        if (z2) {
            return C0RG.A00;
        }
        boolean z4 = false;
        if (threadSummary.A0i.A11()) {
            C4GG it = threadSummary.A1B.iterator();
            C24750yX.A0C(it);
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                ThreadParticipant threadParticipant = (ThreadParticipant) it.next();
                C24750yX.A0F(threadParticipant);
                if (!C24750yX.areEqual(C2NN.A00(threadParticipant), AbstractC272018e.A05(66272)) && threadParticipant.A02 >= threadSummary.A0N) {
                    z4 = true;
                    break;
                }
            }
        }
        if (z4) {
            return C0RG.A0N;
        }
        C4GG it2 = threadSummary.A1B.iterator();
        C24750yX.A0C(it2);
        while (true) {
            if (!it2.hasNext()) {
                z3 = false;
                break;
            }
            ThreadParticipant threadParticipant2 = (ThreadParticipant) it2.next();
            C24750yX.A0F(threadParticipant2);
            if (!C24750yX.areEqual(C2NN.A00(threadParticipant2), AbstractC272018e.A05(66272)) && threadParticipant2.A01 >= threadSummary.A0N) {
                z3 = true;
                break;
            }
        }
        return z3 ? C0RG.A0C : C0RG.A01;
    }
}
