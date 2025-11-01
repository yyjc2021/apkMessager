package p000X;

import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;

/* renamed from: X.2NS, reason: invalid class name */
/* loaded from: classes2.dex */
public final class C2NS {
    public final Map A00;
    public final Map A01;
    public final long A02;
    public final long A03;
    public final ScheduledExecutorService A04;

    public C2NS(ScheduledExecutorService scheduledExecutorService, long j, long j2) {
        C24750yX.A0G(scheduledExecutorService, 3);
        if (j <= 0) {
            throw AnonymousClass001.A0P("Check failed.");
        }
        if (j2 <= j && j2 != 0) {
            throw AnonymousClass001.A0P("Check failed.");
        }
        this.A02 = j;
        this.A03 = j2;
        this.A04 = scheduledExecutorService;
        this.A00 = new HashMap();
        this.A01 = new HashMap();
    }

    private final void A00(final Object obj, final Runnable runnable, long j) {
        C02M.A05("TaskDebouncer.scheduleTask", 1166617737);
        try {
            this.A01.put(obj, this.A04.schedule(new Runnable() { // from class: X.2OF
                public static final String __redex_internal_original_name = "TaskDebouncer$wrap$1";

                @Override // java.lang.Runnable
                public final void run() {
                    C2NS c2ns = this.A00;
                    Object obj2 = obj;
                    synchronized (c2ns) {
                        c2ns.A00.remove(obj2);
                    }
                    runnable.run();
                }
            }, j, TimeUnit.MILLISECONDS));
            C02M.A00(-1136225891);
        } catch (Throwable th) {
            C02M.A00(-1921165698);
            throw th;
        }
    }

    public final synchronized void A01(Runnable runnable, Object obj) {
        int i;
        C24750yX.A0G(runnable, 1);
        C02M.A05("TaskDebouncer.executeWithDebounce", -1070882761);
        try {
            ScheduledFuture scheduledFuture = (ScheduledFuture) this.A01.get(obj);
            if (scheduledFuture != null && !scheduledFuture.isDone()) {
                if (obj != null) {
                    obj.hashCode();
                }
                scheduledFuture.cancel(false);
            }
            long j = this.A03;
            if (j == 0) {
                A00(obj, runnable, this.A02);
                i = 1298568280;
            } else {
                long jCurrentTimeMillis = System.currentTimeMillis();
                Map map = this.A00;
                Long lValueOf = (Long) map.get(obj);
                if (lValueOf == null) {
                    lValueOf = Long.valueOf(jCurrentTimeMillis);
                    map.put(obj, lValueOf);
                }
                long jMin = Math.min(this.A02, j - (jCurrentTimeMillis - lValueOf.longValue()));
                A00(obj, runnable, jMin >= 0 ? jMin : 0L);
                i = -1817500088;
            }
            C02M.A00(i);
        } catch (Throwable th) {
            C02M.A00(-110338608);
            throw th;
        }
    }
}
