package p000X;

import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.Future;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;

/* renamed from: X.25g */
/* loaded from: classes2.dex */
public final class C470925g {
    public InterfaceC89264Eg A00;
    public final Map A01 = new HashMap();
    public final ScheduledExecutorService A02 = (ScheduledExecutorService) C272118f.A01(16426);

    public final void A00() {
        Map map = this.A01;
        for (Future future : map.values()) {
            if (!future.isDone()) {
                future.cancel(true);
            }
        }
        map.clear();
    }

    public final void A01(final String str, long j) {
        Map map = this.A01;
        Future future = (Future) map.remove(str);
        if (future != null && !future.isDone()) {
            future.cancel(true);
        }
        ScheduledFuture<?> scheduledFutureSchedule = this.A02.schedule(new Runnable(str) { // from class: X.3YD
            public static final String __redex_internal_original_name = "TimeoutManager$NotifyOnTimeout";
            public final String A00;

            {
                this.A00 = str;
            }

            @Override // java.lang.Runnable
            public void run() {
                C470925g c470925g = this.A01;
                Map map2 = c470925g.A01;
                String str2 = this.A00;
                map2.remove(str2);
                InterfaceC89264Eg interfaceC89264Eg = c470925g.A00;
                if (interfaceC89264Eg != null) {
                    interfaceC89264Eg.CaE(str2);
                }
            }
        }, j, TimeUnit.MILLISECONDS);
        C24750yX.A0C(scheduledFutureSchedule);
        map.put(str, scheduledFutureSchedule);
    }
}
