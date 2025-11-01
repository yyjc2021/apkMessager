package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.user.model.User;

/* loaded from: classes7.dex */
public final class Fh6 {
    public C1Ae A00;
    public C273418w A01;
    public C273418w A02;
    public C273418w A03;
    public C273418w A04;
    public C273418w A05;
    public C273418w A06;

    public final boolean A00(FbUserSession fbUserSession, User user) {
        User userA0i;
        if (user.A2E || user.A0D() || (userA0i = ECH.A0i(this.A04)) == null || userA0i.A2E || !((C34331dm) C273418w.A0D(this.A01)).A03(fbUserSession, 40)) {
            return false;
        }
        C273418w.A0G(this.A02);
        return (user.A1l || user.A0X == C1CR.A05 || AbstractC93754aD.A1Y(this.A05) || user.A05) ? false : true;
    }

    public final boolean A01(FbUserSession fbUserSession, User user) {
        C24750yX.A0G(fbUserSession, 0);
        if (C273418w.A0D(this.A06) != C02P.A0Q || C273418w.A0D(this.A04) == null || C24750yX.areEqual(ECH.A0y(ECH.A0i(this.A04)), user.A17) || !((C34331dm) C273418w.A0D(this.A01)).A03(fbUserSession, 31) || user.A2H) {
            return false;
        }
        C273418w.A0G(this.A02);
        return true;
    }

    public final boolean A02(ThreadSummary threadSummary, User user) {
        boolean zA1P = ECJ.A1P(this.A00, 98344);
        if (C273418w.A0D(this.A06) != C02P.A0Q || C24750yX.areEqual(ECH.A0y(ECH.A0i(this.A04)), user.A17) || !zA1P || threadSummary == null || !C2TH.A04(threadSummary) || user.A2H) {
            return false;
        }
        C273418w.A0G(this.A02);
        return true;
    }
}
