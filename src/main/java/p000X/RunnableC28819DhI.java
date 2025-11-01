package p000X;

import java.util.Iterator;
import java.util.Set;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;

/* renamed from: X.DhI, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class RunnableC28819DhI implements Runnable {
    public static final String __redex_internal_original_name = "OpenMessagesPerformanceLoggerImpl$maybeStartTimeoutCallback$1";
    public final /* synthetic */ long A00;
    public final /* synthetic */ C110905Ic A01;
    public final /* synthetic */ C03G A02;

    public RunnableC28819DhI(C110905Ic c110905Ic, C03G c03g, long j) {
        this.A01 = c110905Ic;
        this.A00 = j;
        this.A02 = c03g;
    }

    @Override // java.lang.Runnable
    public final void run() {
        C110905Ic c110905Ic = this.A01;
        Object obj = c110905Ic.A05;
        long j = this.A00;
        C03G c03g = this.A02;
        synchronized (obj) {
            long jA00 = C273418w.A00(c110905Ic.A02) - c110905Ic.A00;
            if (1000 + jA00 > j) {
                Set set = c110905Ic.A06;
                Iterator it = set.iterator();
                while (it.hasNext()) {
                    long jA002 = C110905Ic.A00(c110905Ic, C18P.A08(it));
                    if (C110905Ic.A01(c110905Ic).isOngoingFlow(jA002)) {
                        C110905Ic.A01(c110905Ic).flowAnnotate(jA002, "timeout_reason", "manual_timer");
                        C110905Ic.A01(c110905Ic).flowEndTimeout(jA002);
                    }
                }
                set.clear();
                c110905Ic.A01 = false;
            } else {
                long j2 = j - jA00;
                ScheduledExecutorService scheduledExecutorServiceA0z = AbstractC93754aD.A0z(c110905Ic.A04);
                Object obj2 = c03g.element;
                if (obj2 == null) {
                    C24750yX.A0O(C18M.A00(597));
                    throw C0RU.createAndThrow();
                }
                scheduledExecutorServiceA0z.schedule((Runnable) obj2, j2, TimeUnit.MILLISECONDS);
            }
        }
    }
}
