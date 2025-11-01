package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.auth.usersession.manager.FbUserSessionImpl;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.xapp.messaging.capability.vector.Capabilities;

/* renamed from: X.For, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public abstract class AbstractC33397For {
    public static final boolean A00(FbUserSession fbUserSession, ThreadSummary threadSummary, Capabilities capabilities) {
        EnumC28011By enumC28011By;
        C18Q.A0W(capabilities, threadSummary, fbUserSession);
        boolean zA04 = C5T5.A04(threadSummary, ((FbUserSessionImpl) fbUserSession).A00);
        if (!(threadSummary.A0i.A11() && (enumC28011By = threadSummary.A0c) != null && enumC28011By.A03()) && zA04 && capabilities.A00(28)) {
            return ECG.A1a(C1CO.A03(), 72341147779209816L);
        }
        return false;
    }
}
