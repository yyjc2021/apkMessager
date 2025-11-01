package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;

/* loaded from: classes5.dex */
public final class AKE implements InterfaceC30531Og {
    public final C273418w A00;
    public final ThreadKey A01;

    public AKE(ThreadKey threadKey) {
        C24750yX.A0G(threadKey, 1);
        this.A01 = threadKey;
        this.A00 = C273318u.A00(67958);
    }

    @Override // p000X.InterfaceC30531Og
    public void BUn(InterfaceC872644c interfaceC872644c, String str) {
        C24750yX.A0G(str, 1);
        if (!str.equals("com.facebook.xapp.messaging.threadview.messagelist.event.OnUnsentMessageDetected")) {
            throw C18P.A0c(str);
        }
        FbUserSession fbUserSessionA02 = C1BN.A02();
        ThreadKey threadKey = this.A01;
        if (threadKey.A1S()) {
            C0M4 c0m4 = this.A00.A00;
            if (((C82Y) c0m4.get()).A02(fbUserSessionA02)) {
                C48c c48cA0A = C273418w.A0A(((C82Y) c0m4.get()).A00);
                C28051Cd c28051Cd = C1DM.A5F;
                C18N.A1I(c48cA0A, C5S3.A04(threadKey), true);
            }
        }
    }
}
