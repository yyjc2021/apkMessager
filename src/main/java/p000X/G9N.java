package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.auth.usersession.manager.FbUserSessionImpl;
import com.facebook.messaging.model.threads.ThreadSummary;

/* loaded from: classes7.dex */
public final class G9N {
    public final C273418w A01 = C273518x.A00(67605);
    public final C273418w A00 = C273318u.A00(147471);

    public final boolean A00(FbUserSession fbUserSession, ThreadSummary threadSummary) {
        C24750yX.A0G(fbUserSession, 0);
        C273418w.A0G(this.A00);
        C113355Tl c113355Tl = (C113355Tl) AbstractC272018e.A05(100163);
        boolean zA09 = c113355Tl.A09(threadSummary);
        boolean zA04 = c113355Tl.A04(threadSummary);
        boolean zA07 = c113355Tl.A07(threadSummary);
        boolean zA11 = threadSummary.A0i.A11();
        if (C2P5.A0G(threadSummary)) {
            return false;
        }
        return (!zA04 || zA09 || zA07 || zA11) && !((C4IH) C273418w.A0D(this.A01)).A03(C5T5.A02(threadSummary)) && C5T5.A04(threadSummary, ((FbUserSessionImpl) fbUserSession).A00);
    }
}
