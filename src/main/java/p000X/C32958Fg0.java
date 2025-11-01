package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.xapp.messaging.capability.vector.Capabilities;

/* renamed from: X.Fg0 */
/* loaded from: classes7.dex */
public final class C32958Fg0 {
    public C1Ae A00;

    public final void A00(C0X0 c0x0, FbUserSession fbUserSession, ThreadKey threadKey, ThreadSummary threadSummary) {
        AbstractC93764aE.A13(fbUserSession, c0x0, threadKey);
        A01(c0x0, fbUserSession, threadKey, threadSummary, EnumC113315Th.A0M);
    }

    public final void A01(C0X0 c0x0, FbUserSession fbUserSession, ThreadKey threadKey, ThreadSummary threadSummary, EnumC113315Th enumC113315Th) {
        Capabilities capabilities;
        AbstractC93764aE.A13(fbUserSession, c0x0, threadKey);
        InterfaceC76673fl interfaceC76673fl = this.A00.A00.A00;
        HRJ hrj = (HRJ) AbstractC272018e.A09(interfaceC76673fl, 65696);
        C273318u.A06(interfaceC76673fl, 100071);
        boolean zA00 = (threadSummary == null || (capabilities = threadSummary.A13) == null) ? false : capabilities.A00(30);
        if (threadKey.A15() || AbstractC113405Tq.A00(threadSummary)) {
            if (threadSummary != null) {
                hrj.D9s(c0x0, fbUserSession, threadSummary, enumC113315Th);
            }
        } else {
            if ((threadSummary == null || zA00) && !threadKey.A1L() && !threadKey.A1P() && !threadKey.A18()) {
                hrj.D9t(c0x0, fbUserSession, threadKey, threadSummary, enumC113315Th);
                return;
            }
            EnumC113335Tj enumC113335TjA00 = ((C113325Ti) AbstractC272018e.A09(interfaceC76673fl, 67969)).A00(fbUserSession, threadSummary, C0RG.A00);
            if (enumC113335TjA00 != null) {
                hrj.DA0(c0x0, fbUserSession, enumC113335TjA00, threadSummary, enumC113315Th);
            }
        }
    }
}
