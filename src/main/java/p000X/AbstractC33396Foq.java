package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.model.threads.ThreadSummary;

/* renamed from: X.Foq, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public abstract class AbstractC33396Foq {
    public static final boolean A00(FbUserSession fbUserSession, ThreadSummary threadSummary, EnumC35341fo enumC35341fo) {
        C24750yX.A0G(fbUserSession, 0);
        C18P.A1I(threadSummary, enumC35341fo);
        ThreadKey threadKey = threadSummary.A0i;
        if (threadKey.A17()) {
            if (threadSummary.A2Y && enumC35341fo == EnumC35341fo.A06) {
            }
        }
        if (!threadSummary.A2X) {
            return false;
        }
        if (C273418w.A0K(AbstractC53212Yw.A04) || AbstractC53212Yw.A02(threadSummary)) {
            return true;
        }
        InterfaceC90164Io interfaceC90164IoA08 = C1CO.A08();
        C1DO c1do = C1DO.A09;
        if (C18N.A1V(c1do, interfaceC90164IoA08, 36320193370865726L)) {
            return true;
        }
        return (AbstractC22357AkI.A0P(AbstractC53212Yw.A00).A1T(AbstractC93744aC.A0n(threadKey)) && C18N.A1V(c1do, C1CO.A08(), 36320193370931263L)) || AbstractC53212Yw.A00(threadSummary) || AbstractC53212Yw.A01(threadSummary);
    }
}
