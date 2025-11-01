package p000X;

import android.os.SystemClock;
import java.util.Queue;
import java.util.concurrent.BlockingQueue;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.Executor;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import redex.C$StoreFenceHelper;

/* renamed from: X.10z, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class ExecutorC253910z implements Executor {
    public Queue A00;
    public Executor A01;
    public boolean A02;

    public static void A01(ExecutorC253910z executorC253910z) {
        RunnableC253810y runnableC253810y;
        synchronized (executorC253910z) {
            if (executorC253910z.A02 || (runnableC253810y = (RunnableC253810y) executorC253910z.A00.poll()) == null) {
                return;
            }
            executorC253910z.A02 = true;
            executorC253910z.A01.execute(runnableC253810y);
        }
    }

    public static ExecutorC253910z A00() {
        if (C253410u.A03 == null) {
            synchronized (C253410u.class) {
                if (C253410u.A03 == null) {
                    int i = C253410u.A00;
                    int iMax = Math.max(0, Math.min(i, 32));
                    if (iMax != i) {
                        C18960nH.A0O("RtiExecutor", "Core pool size override from %d to %d", Integer.valueOf(i), Integer.valueOf(iMax));
                    }
                    C253410u.A03 = new ThreadPoolExecutor(iMax, 128, 1L, TimeUnit.SECONDS, (BlockingQueue<Runnable>) C253410u.A01, C253410u.A02);
                }
            }
        }
        Executor executor = C253410u.A03;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        ExecutorC253910z executorC253910z = new ExecutorC253910z();
        executorC253910z.A01 = executor;
        executorC253910z.A00 = new ConcurrentLinkedQueue();
        executorC253910z.A02 = false;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return executorC253910z;
    }

    @Override // java.util.concurrent.Executor
    public void execute(final Runnable runnable) {
        this.A00.add(new Runnable(runnable) { // from class: X.10y
            public static final String __redex_internal_original_name = "SerialExecutor$RunnableWrapper";
            public final Runnable A00;

            {
                this.A00 = runnable;
                SystemClock.uptimeMillis();
            }

            @Override // java.lang.Runnable
            public void run() {
                SystemClock.uptimeMillis();
                ExecutorC253910z executorC253910z = this.A01;
                SystemClock.currentThreadTimeMillis();
                this.A00.run();
                SystemClock.currentThreadTimeMillis();
                SystemClock.uptimeMillis();
                synchronized (executorC253910z) {
                    executorC253910z.A02 = false;
                }
                ExecutorC253910z.A01(executorC253910z);
            }
        });
        A01(this);
    }
}
