package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.xapp.messaging.capability.vector.Capabilities;

/* renamed from: X.Fiy, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public abstract class AbstractC33041Fiy {
    public static final boolean A00(FbUserSession fbUserSession, ThreadSummary threadSummary) {
        Boolean boolA00;
        ThreadKey threadKey;
        C24750yX.A0G(fbUserSession, 2);
        G6M g6m = (G6M) AbstractC272018e.A05(67867);
        AbstractC272018e.A05(67868);
        boolean zA00 = C52952Xu.A00(threadSummary);
        if (threadSummary == null || (threadKey = threadSummary.A0i) == null || !threadKey.A1L() || C2TH.A04(threadSummary)) {
            boolA00 = g6m.A00(threadSummary);
        } else {
            Capabilities capabilities = threadSummary.A13;
            boolA00 = capabilities != null ? Boolean.valueOf(capabilities.A00(249)) : null;
        }
        boolean zAreEqual = C24750yX.areEqual(boolA00, true);
        if (zA00 && zAreEqual) {
            return ((C34189GBq) C272118f.A01(69492)).A01(threadSummary);
        }
        return false;
    }
}
