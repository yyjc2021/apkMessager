package p000X;

import java.util.concurrent.Future;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicReference;

/* loaded from: classes11.dex */
public final class S0B extends S01 {
    public static final S0D A03;
    public static final STV A04;
    public static final S03 A05;
    public static final S03 A06;
    public final ThreadFactory A00 = A06;
    public final AtomicReference A01;
    public static final TimeUnit A07 = TimeUnit.SECONDS;
    public static final long A02 = Long.getLong("rx2.io-keep-alive-time", 60).longValue();

    static {
        STV stv = new STV(new S03("RxCachedThreadSchedulerShutdown", 5, false));
        stv.A00 = 0L;
        A04 = stv;
        stv.dispose();
        int iMax = Math.max(1, S01.A00("rx2.io-priority"));
        S03 s03 = new S03("RxCachedThreadScheduler", iMax, false);
        A06 = s03;
        A05 = new S03("RxCachedWorkerPoolEvictor", iMax, false);
        S0D s0d = new S0D(s03, null, 0L);
        A03 = s0d;
        s0d.A01.dispose();
        Future future = s0d.A03;
        if (future != null) {
            future.cancel(true);
        }
        ScheduledExecutorService scheduledExecutorService = s0d.A04;
        if (scheduledExecutorService != null) {
            scheduledExecutorService.shutdownNow();
        }
    }

    public S0B() throws Throwable {
        S0D s0d = A03;
        this.A01 = new AtomicReference(s0d);
        long j = A02;
        S0D s0d2 = new S0D(this.A00, A07, j);
        if (C1GT.A00(this.A01, s0d, s0d2)) {
            return;
        }
        s0d2.A01.dispose();
        Future future = s0d2.A03;
        if (future != null) {
            future.cancel(true);
        }
        ScheduledExecutorService scheduledExecutorService = s0d2.A04;
        if (scheduledExecutorService != null) {
            scheduledExecutorService.shutdownNow();
        }
    }
}
