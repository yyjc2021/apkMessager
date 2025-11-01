package p000X;

import com.facebook.messaging.analytics.ttrc.surface.threadview.event.MsysThreadViewObserverQueryEnd;
import com.facebook.messaging.analytics.ttrc.surface.threadview.event.MsysThreadViewObserverQueryStart;
import com.facebook.xapp.messaging.pre.event.PRELoggingEvent;
import com.facebook.xapp.messaging.threadpre.tltv.logger.ThreadPRETltvLogger;

/* renamed from: X.5OX */
/* loaded from: classes4.dex */
public final class C5OX implements InterfaceC30531Og {
    @Override // p000X.InterfaceC30531Og
    public void BUn(InterfaceC872644c interfaceC872644c, String str) {
        ThreadPRETltvLogger threadPRETltvLoggerA00;
        ThreadPRETltvLogger threadPRETltvLoggerA002;
        C24750yX.A0G(interfaceC872644c, 0);
        C24750yX.A0G(str, 1);
        if (str.equals("com.facebook.messaging.analytics.ttrc.surface.threadview.event.MsysThreadViewObserverQueryStart")) {
            MsysThreadViewObserverQueryStart msysThreadViewObserverQueryStart = (MsysThreadViewObserverQueryStart) interfaceC872644c;
            C24750yX.A0G(msysThreadViewObserverQueryStart, 0);
            Integer numA0e = AbstractC18180ln.A0e(msysThreadViewObserverQueryStart.A01);
            if (numA0e == null || (threadPRETltvLoggerA002 = C5OY.A00(numA0e.intValue())) == null) {
                return;
            }
            threadPRETltvLoggerA002.addStartPointWithIndex(((PRELoggingEvent) msysThreadViewObserverQueryStart).A01, ((PRELoggingEvent) msysThreadViewObserverQueryStart).A00);
            return;
        }
        if (!str.equals("com.facebook.messaging.analytics.ttrc.surface.threadview.event.MsysThreadViewObserverQueryEnd")) {
            throw C18P.A0c(str);
        }
        MsysThreadViewObserverQueryEnd msysThreadViewObserverQueryEnd = (MsysThreadViewObserverQueryEnd) interfaceC872644c;
        C24750yX.A0G(msysThreadViewObserverQueryEnd, 0);
        Integer numA0e2 = AbstractC18180ln.A0e(msysThreadViewObserverQueryEnd.A01);
        if (numA0e2 == null || (threadPRETltvLoggerA00 = C5OY.A00(numA0e2.intValue())) == null) {
            return;
        }
        threadPRETltvLoggerA00.addEndPointWithIndex(((PRELoggingEvent) msysThreadViewObserverQueryEnd).A01, ((PRELoggingEvent) msysThreadViewObserverQueryEnd).A00);
    }
}
