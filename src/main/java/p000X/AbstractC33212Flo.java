package p000X;

import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.user.model.User;

/* renamed from: X.Flo */
/* loaded from: classes7.dex */
public abstract class AbstractC33212Flo {
    public static boolean A00(ThreadSummary threadSummary, User user) {
        C2MA c2maA02;
        C2MA c2ma;
        C273418w c273418wA0M = ECG.A0M();
        if (threadSummary != null && C2P5.A0D(threadSummary)) {
            c2maA02 = user.A02();
            c2ma = C2MA.BLOCKED_ON_MESSENGER;
        } else {
            if (!C18N.A1X((InterfaceC88924Cq) C273418w.A0D(c273418wA0M), 18308870057250935L)) {
                return user.A1u;
            }
            c2maA02 = user.A02();
            c2ma = C2MA.FULLY_BLOCKED;
        }
        return c2maA02 == c2ma;
    }
}
