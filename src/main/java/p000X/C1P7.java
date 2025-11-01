package p000X;

import com.facebook.account.common.logging.AccountSwitchPerfLogger;
import com.facebook.messenger.platform_logger.MPLTracker;
import com.facebook.tigon.tigonhuc.HucClient;
import com.facebook.xapp.messaging.pre.event.PRELoggingEvent;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.atomic.AtomicBoolean;

/* renamed from: X.1P7 */
/* loaded from: classes2.dex */
public final class C1P7 implements InterfaceC30531Og {
    public static final List A04 = AbstractC16250gj.A1H(2293791, 2305672);
    public final C273418w A00 = C273518x.A00(131476);
    public final C273418w A01 = C273518x.A00(67031);
    public final AtomicBoolean A03 = new AtomicBoolean(false);
    public final C273418w A02 = C273518x.A00(131090);

    private final void A00(int i) {
        Iterator it = A04.iterator();
        while (it.hasNext()) {
            MPLTracker.expectQuery(C18P.A08(it), 0, "thread_list", i, C18N.A1X((InterfaceC88924Cq) C273418w.A0D(this.A02), 18309578728363089L) ? ((AccountSwitchPerfLogger) C273418w.A0D(this.A00)).A01 : 0L, 0L);
        }
    }

    @Override // p000X.InterfaceC30531Og
    public void BUn(InterfaceC872644c interfaceC872644c, String str) {
        C24750yX.A0G(interfaceC872644c, 0);
        C24750yX.A0G(str, 1);
        if (str.equals("com.facebook.messaging.analytics.ttrc.surface.inbox.event.OnInboxDataRendered")) {
            PRELoggingEvent pRELoggingEvent = (PRELoggingEvent) interfaceC872644c;
            C24750yX.A0G(pRELoggingEvent, 0);
            Iterator it = A04.iterator();
            while (it.hasNext()) {
                MPLTracker.queryContentDisplayed(((Number) it.next()).intValue(), 0, "thread_list", pRELoggingEvent.A00, "");
            }
            return;
        }
        if (!str.equals("com.facebook.messaging.analytics.ttrc.surface.inbox.event.MsysThreadListObserverCreate")) {
            throw C18P.A0c(str);
        }
        PRELoggingEvent pRELoggingEvent2 = (PRELoggingEvent) interfaceC872644c;
        C24750yX.A0G(pRELoggingEvent2, 0);
        if (!((AccountSwitchPerfLogger) this.A00.A00.get()).A06() || this.A03.getAndSet(true)) {
            return;
        }
        Iterator it2 = A04.iterator();
        while (it2.hasNext()) {
            MPLTracker.trackInteraction(C18P.A08(it2), 0, pRELoggingEvent2.A00, new C34A(this, 0), true, true);
        }
        A00(1);
        if (!C18P.A1O()) {
            A00(HucClient.DEFAULT_CONNECT_TIMEOUT_MILLISECONDS);
        }
    }
}
