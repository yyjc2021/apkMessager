package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threads.ThreadSummary;

/* loaded from: classes7.dex */
public abstract class Fiw {
    public static final boolean A00(FbUserSession fbUserSession, ThreadSummary threadSummary) {
        C24750yX.A0G(fbUserSession, 2);
        C271918d c271918dA00 = C271918d.A00(67868);
        C271918d c271918dA002 = C271918d.A00(67867);
        if (threadSummary == null) {
            return false;
        }
        c271918dA00.get();
        if (C52952Xu.A00(threadSummary) || !C18O.A1Y(((G6M) c271918dA002.get()).A00(threadSummary), true)) {
            return false;
        }
        return ((C34189GBq) C272118f.A01(69492)).A00(threadSummary);
    }
}
