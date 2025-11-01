package p000X;

import java.util.List;
import java.util.concurrent.AbstractExecutorService;
import java.util.concurrent.BlockingQueue;
import java.util.concurrent.Executor;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;

/* renamed from: X.2vX, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public class C64202vX extends AbstractExecutorService {
    public final BlockingQueue A00;
    public final String A03;
    public final Executor A04;
    public volatile int A06 = 1;
    public final C54F A02 = new Runnable() { // from class: X.54F
        public static final String __redex_internal_original_name = "ConstrainedExecutorService$Worker";

        @Override // java.lang.Runnable
        public void run() {
            try {
                C64202vX c64202vX = this.A00;
                BlockingQueue blockingQueue = c64202vX.A00;
                Runnable runnable = (Runnable) blockingQueue.poll();
                if (runnable != null) {
                    runnable.run();
                }
                c64202vX.A01.decrementAndGet();
                if (blockingQueue.isEmpty()) {
                    return;
                }
                C64202vX.A00(c64202vX);
            } catch (Throwable th) {
                C64202vX c64202vX2 = this.A00;
                c64202vX2.A01.decrementAndGet();
                if (!c64202vX2.A00.isEmpty()) {
                    C64202vX.A00(c64202vX2);
                }
                throw th;
            }
        }
    };
    public final AtomicInteger A01 = new AtomicInteger(0);
    public final AtomicInteger A05 = new AtomicInteger(0);

    /* JADX WARN: Type inference failed for: r0v1, types: [X.54F] */
    public C64202vX(String str, BlockingQueue blockingQueue, Executor executor) {
        this.A03 = str;
        this.A04 = executor;
        this.A00 = blockingQueue;
    }

    public static void A00(C64202vX c64202vX) {
        int i;
        AtomicInteger atomicInteger = c64202vX.A01;
        do {
            i = atomicInteger.get();
            if (i >= c64202vX.A06) {
                return;
            }
        } while (!atomicInteger.compareAndSet(i, i + 1));
        c64202vX.A04.execute(c64202vX.A02);
    }

    @Override // java.util.concurrent.ExecutorService
    public boolean awaitTermination(long j, TimeUnit timeUnit) {
        throw AnonymousClass001.A0p();
    }

    @Override // java.util.concurrent.Executor
    public void execute(Runnable runnable) {
        if (runnable == null) {
            throw AnonymousClass001.A0R("runnable parameter is null");
        }
        BlockingQueue blockingQueue = this.A00;
        if (!blockingQueue.offer(runnable)) {
            throw new RejectedExecutionException(AbstractC10760Rg.A0h(this.A03, " queue is full, size=", blockingQueue.size()));
        }
        int size = blockingQueue.size();
        AtomicInteger atomicInteger = this.A05;
        int i = atomicInteger.get();
        if (size > i) {
            atomicInteger.compareAndSet(i, size);
        }
        A00(this);
    }

    @Override // java.util.concurrent.ExecutorService
    public boolean isShutdown() {
        return false;
    }

    @Override // java.util.concurrent.ExecutorService
    public boolean isTerminated() {
        return false;
    }

    @Override // java.util.concurrent.ExecutorService
    public void shutdown() {
        throw AnonymousClass001.A0p();
    }

    @Override // java.util.concurrent.ExecutorService
    public List shutdownNow() {
        throw AnonymousClass001.A0p();
    }
}
