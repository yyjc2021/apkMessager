package p000X;

import java.util.Locale;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;

/* loaded from: classes10.dex */
public final class RYT implements ThreadFactory {

    /* renamed from: $t */
    public final int f3227$t;
    public final Object A00;
    public final Object A01;

    public RYT(C48995Neg c48995Neg) {
        this.f3227$t = 0;
        this.A01 = c48995Neg;
        this.A00 = AbstractC50863Ofy.A18(1);
    }

    @Override // java.util.concurrent.ThreadFactory
    public Thread newThread(Runnable runnable) {
        if (this.f3227$t == 0) {
            return new Thread(runnable, AbstractC10760Rg.A0V(AbstractC44809L6o.A00(232), ((AtomicInteger) this.A00).getAndIncrement()));
        }
        Thread threadNewThread = ((ThreadFactory) this.A00).newThread(runnable);
        threadNewThread.getClass();
        AtomicLong atomicLong = (AtomicLong) this.A01;
        atomicLong.getClass();
        threadNewThread.setName(String.format(Locale.ROOT, "ListenableFutureAdapter-thread-%d", C18N.A1a(atomicLong.getAndIncrement())));
        threadNewThread.setDaemon(true);
        return threadNewThread;
    }

    public RYT(ThreadFactory threadFactory, AtomicLong atomicLong) {
        this.f3227$t = 1;
        this.A00 = threadFactory;
        this.A01 = atomicLong;
    }
}
