package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.xapp.messaging.capability.vector.Capabilities;

/* renamed from: X.Fk2, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public abstract class AbstractC33106Fk2 {
    public static final boolean A00(FbUserSession fbUserSession, ThreadSummary threadSummary, Capabilities capabilities) {
        C18P.A1J(capabilities, fbUserSession);
        if (threadSummary == null) {
            return false;
        }
        C272118f.A01(100108);
        if (!C2PF.A00(fbUserSession, threadSummary)) {
            return false;
        }
        EnumC28011By enumC28011By = threadSummary.A0c;
        if ((enumC28011By != null && enumC28011By == EnumC28011By.A0E) || ECJ.A1U(threadSummary)) {
            return false;
        }
        AbstractC272018e.A05(66090);
        if (C2P5.A0G(threadSummary)) {
            return false;
        }
        return capabilities.A00(61);
    }
}
