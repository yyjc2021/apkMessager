package p000X;

import java.util.Iterator;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.TimeUnit;

/* loaded from: classes11.dex */
public final class S0D implements Runnable {
    public static final String __redex_internal_original_name = "IoScheduler$CachedWorkerPool";
    public final long A00;
    public final S0C A01;
    public final ConcurrentLinkedQueue A02;
    public final Future A03;
    public final ScheduledExecutorService A04;
    public final ThreadFactory A05;

    public S0D(ThreadFactory threadFactory, TimeUnit timeUnit, long j) {
        ScheduledExecutorService scheduledExecutorServiceNewScheduledThreadPool;
        ScheduledFuture<?> scheduledFutureScheduleWithFixedDelay;
        long nanos = timeUnit != null ? timeUnit.toNanos(j) : 0L;
        this.A00 = nanos;
        this.A02 = new ConcurrentLinkedQueue();
        this.A01 = new S0C();
        this.A05 = threadFactory;
        if (timeUnit != null) {
            scheduledExecutorServiceNewScheduledThreadPool = Executors.newScheduledThreadPool(1, S0B.A05);
            scheduledFutureScheduleWithFixedDelay = scheduledExecutorServiceNewScheduledThreadPool.scheduleWithFixedDelay(this, nanos, nanos, TimeUnit.NANOSECONDS);
        } else {
            scheduledExecutorServiceNewScheduledThreadPool = null;
            scheduledFutureScheduleWithFixedDelay = null;
        }
        this.A04 = scheduledExecutorServiceNewScheduledThreadPool;
        this.A03 = scheduledFutureScheduleWithFixedDelay;
    }

    @Override // java.lang.Runnable
    public void run() {
        ConcurrentLinkedQueue concurrentLinkedQueue = this.A02;
        if (concurrentLinkedQueue.isEmpty()) {
            return;
        }
        long jNanoTime = System.nanoTime();
        Iterator it = concurrentLinkedQueue.iterator();
        while (it.hasNext()) {
            STV stv = (STV) it.next();
            if (stv.A00 > jNanoTime) {
                return;
            }
            if (concurrentLinkedQueue.remove(stv) && this.A01.ANW(stv)) {
                stv.dispose();
            }
        }
    }
}
