package p000X;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.WeakHashMap;
import java.util.concurrent.AbstractExecutorService;
import java.util.concurrent.BlockingQueue;
import java.util.concurrent.Callable;
import java.util.concurrent.Executor;
import java.util.concurrent.Future;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;
import redex.C$StoreFenceHelper;

/* loaded from: classes9.dex */
public class LWR extends AbstractC89874Hd implements C4GA, C4K3 {
    public final Map A00;
    public final WeakHashMap A01;
    public final BlockingQueue A02;
    public final AtomicInteger A03;
    public final int A04;
    public final RunnableC49983O7d A05;
    public final String A06;
    public final Executor A07;
    public final Executor A08;
    public final AtomicInteger A09;
    public volatile int A0A;

    public LWR(String str, BlockingQueue blockingQueue, Executor executor, int i) {
        if (i <= 0) {
            throw AnonymousClass001.A0L("max concurrency must be > 0");
        }
        this.A06 = str;
        this.A07 = executor;
        this.A0A = i;
        this.A02 = blockingQueue;
        this.A00 = AnonymousClass001.A0w();
        this.A04 = blockingQueue.remainingCapacity();
        this.A08 = C1E5.A01;
        this.A05 = new RunnableC49983O7d(this);
        this.A03 = new AtomicInteger(0);
        this.A09 = new AtomicInteger(0);
        this.A01 = new WeakHashMap();
    }

    private void A00() {
        int size = this.A02.size();
        AtomicInteger atomicInteger = this.A09;
        int i = atomicInteger.get();
        if (size > i) {
            atomicInteger.compareAndSet(i, size);
        }
    }

    public static void A02(LWR lwr) {
        int i;
        AtomicInteger atomicInteger = lwr.A03;
        do {
            i = atomicInteger.get();
            if (i >= lwr.A0A) {
                return;
            }
        } while (!atomicInteger.compareAndSet(i, i + 1));
        lwr.A07.execute(lwr.A05);
    }

    private void A03(C1E4 c1e4) {
        if (this.A04 != Integer.MAX_VALUE) {
            c1e4.addListener(new RunnableC50060OAy(this, c1e4), this.A08);
        }
    }

    private void A04(Runnable runnable) {
        BlockingQueue blockingQueue = this.A02;
        if (blockingQueue.offer(runnable)) {
            return;
        }
        ArrayList arrayListA0t = AnonymousClass001.A0t();
        synchronized (this) {
            arrayListA0t.addAll(this.A01.entrySet());
        }
        throw AbstractC125115ug.A01(this.A06, blockingQueue, arrayListA0t, null, this.A0A);
    }

    @Override // p000X.AbstractC89874Hd
    public C25J A05(Object obj, Runnable runnable) {
        C25J c25j = new C25J(runnable, obj);
        A03(c25j);
        return c25j;
    }

    @Override // p000X.AbstractC89874Hd
    public C25J A06(Callable callable) {
        C25J c25j = new C25J(callable);
        A03(c25j);
        return c25j;
    }

    @Override // p000X.C4K3
    public void AEE() {
        BlockingQueue blockingQueue = this.A02;
        ArrayList arrayListA00 = AbstractC29301Ir.A00(blockingQueue.size());
        synchronized (this) {
            blockingQueue.drainTo(arrayListA00);
            this.A00.clear();
        }
        int size = arrayListA00.size();
        for (int i = 0; i < size; i++) {
            Runnable runnable = (Runnable) arrayListA00.get(i);
            if (runnable instanceof Future) {
                ((Future) runnable).cancel(false);
            }
        }
    }

    @Override // p000X.C4GA
    public InterfaceC50852OfO DCo(String str, Callable callable) {
        synchronized (this) {
            Map map = this.A00;
            LWW lww = (LWW) map.get(str);
            if (lww != null) {
                return lww;
            }
            AnonymousClass066.A00(str);
            LWW lww2 = new LWW(callable);
            lww2.A00 = str;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            A03(lww2);
            A04(lww2);
            map.put(lww2.A00, lww2);
            A00();
            A02(this);
            return lww2;
        }
    }

    @Override // p000X.C4GA
    public InterfaceC50852OfO DDr(String str, Callable callable) {
        AnonymousClass066.A00(str);
        LWW lww = new LWW(callable);
        lww.A00 = str;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        A03(lww);
        synchronized (this) {
            Map map = this.A00;
            LWW lww2 = (LWW) map.get(str);
            if (lww2 != null) {
                this.A02.remove(lww2);
                map.remove(str);
                lww2.cancel(false);
            }
            A04(lww);
            map.put(str, lww);
        }
        A00();
        A02(this);
        return lww;
    }

    @Override // p000X.AbstractC89874Hd, java.util.concurrent.ExecutorService
    public boolean awaitTermination(long j, TimeUnit timeUnit) {
        Executor executor = this.A07;
        if (executor instanceof AbstractExecutorService) {
            return ((AbstractExecutorService) executor).awaitTermination(j, timeUnit);
        }
        super.awaitTermination(j, timeUnit);
        throw null;
    }

    @Override // p000X.AbstractC89874Hd, java.util.concurrent.Executor
    public void execute(Runnable runnable) {
        if (runnable == null) {
            throw AnonymousClass001.A0R(C18M.A00(2092));
        }
        A04(runnable);
        A00();
        A02(this);
    }

    @Override // p000X.AbstractC89874Hd, java.util.concurrent.ExecutorService
    public boolean isShutdown() {
        Executor executor = this.A07;
        return executor instanceof AbstractExecutorService ? ((AbstractExecutorService) executor).isShutdown() : super.isShutdown();
    }

    @Override // p000X.AbstractC89874Hd, java.util.concurrent.ExecutorService
    public boolean isTerminated() {
        Executor executor = this.A07;
        return executor instanceof AbstractExecutorService ? ((AbstractExecutorService) executor).isTerminated() : super.isTerminated();
    }

    @Override // p000X.AbstractC89874Hd, java.util.concurrent.ExecutorService
    public void shutdown() {
        Executor executor = this.A07;
        if (executor instanceof AbstractExecutorService) {
            ((AbstractExecutorService) executor).shutdown();
        } else {
            super.shutdown();
            throw null;
        }
    }

    @Override // p000X.AbstractC89874Hd, java.util.concurrent.ExecutorService
    public List shutdownNow() {
        Executor executor = this.A07;
        if (executor instanceof AbstractExecutorService) {
            return ((AbstractExecutorService) executor).shutdownNow();
        }
        super.shutdownNow();
        throw null;
    }
}
