package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.xapp.messaging.capability.vector.Capabilities;

/* renamed from: X.Fop, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public abstract class AbstractC33395Fop {
    public static final boolean A00(FbUserSession fbUserSession, ThreadSummary threadSummary, EnumC35341fo enumC35341fo) {
        EnumC28011By enumC28011By;
        Capabilities capabilities;
        EnumC28011By enumC28011By2;
        Capabilities capabilities2;
        C24750yX.A0G(fbUserSession, 0);
        C18P.A1I(threadSummary, enumC35341fo);
        if (!ECJ.A1J()) {
            ThreadKey threadKey = threadSummary.A0i;
            if (threadKey.A17()) {
                if (!threadSummary.A2Y && enumC35341fo == EnumC35341fo.A06) {
                }
            } else if (threadSummary.A2X) {
                return false;
            }
            C0M4 c0m4 = AbstractC53212Yw.A04.A00;
            if (AnonymousClass001.A1U(c0m4.get()) && (enumC28011By2 = threadSummary.A0c) != null && enumC28011By2 == EnumC28011By.A0M && ((ThreadKey.A0Y(threadKey) || ((capabilities2 = threadSummary.A13) != null && capabilities2.A00(129))) && C2TH.A04(threadSummary))) {
                return true;
            }
            if (!AnonymousClass001.A1U(c0m4.get())) {
                if (AbstractC53212Yw.A02(threadSummary)) {
                    return true;
                }
                if (!C2TH.A04(threadSummary) && (enumC28011By = threadSummary.A0c) != null && enumC28011By == EnumC28011By.A0M && (ThreadKey.A0Y(threadKey) || ((capabilities = threadSummary.A13) != null && capabilities.A00(129)))) {
                    InterfaceC90164Io interfaceC90164IoA08 = C1CO.A08();
                    C1DO c1do = C1DO.A09;
                    if (C18N.A1V(c1do, interfaceC90164IoA08, 36320193370865726L)) {
                        return true;
                    }
                    if (AbstractC22357AkI.A0P(AbstractC53212Yw.A00).A1T(AbstractC93744aC.A0n(threadKey)) && C18N.A1V(c1do, C1CO.A08(), 36320193370931263L)) {
                        return true;
                    }
                }
            }
            if (AbstractC53212Yw.A00(threadSummary) || AbstractC53212Yw.A01(threadSummary)) {
                return true;
            }
            String strA0v = C18N.A0v(C1CO.A08(), 36875803226866297L);
            if (strA0v != null && strA0v.length() != 0 && C18N.A1X(C1CO.A08(), 36325123994572933L)) {
                return true;
            }
        }
        return false;
    }
}
