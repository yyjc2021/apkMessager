package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.model.threads.ThreadSummary;

/* loaded from: classes7.dex */
public abstract class GEe {
    public static final C35533Gtw A00(Context context, FbUserSession fbUserSession, ThreadKey threadKey) {
        AbstractC93764aE.A13(context, fbUserSession, threadKey);
        GS9 gs9A00 = GS9.A00();
        GS9.A01(context, gs9A00, 2132023284);
        gs9A00.A02 = FND.A19;
        GS9.A02(EnumC34141dR.A0s, null, gs9A00);
        gs9A00.A00 = 590810567L;
        return C35533Gtw.A02(gs9A00, fbUserSession, threadKey, 18);
    }

    public static final boolean A01(ThreadKey threadKey, ThreadSummary threadSummary) {
        C24750yX.A0G(threadKey, 2);
        return (threadSummary != null ? threadSummary.BJ7() : null) == C2MT.A04 && ((C113355Tl) C271918d.A00(100163).get()).A09(threadSummary) && threadKey.A1L();
    }
}
