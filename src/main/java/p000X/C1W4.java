package p000X;

import com.facebook.messaging.analytics.perf.efficiency.connection.MessagingConnectionBlackoutLogger;
import java.util.Iterator;

/* renamed from: X.1W4, reason: invalid class name */
/* loaded from: classes2.dex */
public final class C1W4 implements InterfaceC88434Ac {
    public final /* synthetic */ MessagingConnectionBlackoutLogger A00;

    public C1W4(MessagingConnectionBlackoutLogger messagingConnectionBlackoutLogger) {
        this.A00 = messagingConnectionBlackoutLogger;
    }

    @Override // p000X.InterfaceC88434Ac
    public void CH6(C61642qt c61642qt) {
        C24750yX.A0G(c61642qt, 0);
        MessagingConnectionBlackoutLogger messagingConnectionBlackoutLogger = this.A00;
        Iterator it = messagingConnectionBlackoutLogger.A0I.iterator();
        while (it.hasNext()) {
            int iIntValue = ((Number) it.next()).intValue();
            C1W0 c1w0A01 = MessagingConnectionBlackoutLogger.A01(messagingConnectionBlackoutLogger, iIntValue);
            C24750yX.A0G(c1w0A01, 1);
            MessagingConnectionBlackoutLogger.A08(messagingConnectionBlackoutLogger, new C61942rO(iIntValue, 0, messagingConnectionBlackoutLogger, c1w0A01, c61642qt), iIntValue);
        }
    }
}
