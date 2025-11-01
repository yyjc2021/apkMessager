package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.messages.Message;
import com.facebook.messaging.model.threadkey.ThreadKey;

/* renamed from: X.9vl */
/* loaded from: classes5.dex */
public final class C208639vl {
    public final C273418w A00 = C273318u.A00(67958);

    public final void A00(FbUserSession fbUserSession, Message message) {
        C24750yX.A0G(fbUserSession, 1);
        ThreadKey threadKey = message.A0V;
        if (threadKey == null || C18O.A1Y(message.A1F, true) || ((C181278g2) C1C7.A05(fbUserSession, 66539)).A00(message)) {
            return;
        }
        C0M4 c0m4 = this.A00.A00;
        if (((C82Y) c0m4.get()).A02(fbUserSession)) {
            C48c c48cA0A = C273418w.A0A(((C82Y) c0m4.get()).A00);
            C28051Cd c28051Cd = C1DM.A5F;
            C18N.A1I(c48cA0A, C5S3.A04(threadKey), true);
        }
    }
}
