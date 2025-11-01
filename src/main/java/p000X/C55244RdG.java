package p000X;

import java.util.Map;
import java.util.concurrent.BlockingQueue;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;

/* renamed from: X.RdG */
/* loaded from: classes10.dex */
public final class C55244RdG extends ThreadPoolExecutor {
    public boolean A00;
    public final Map A01;
    public final C0K4 A02;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C55244RdG(BlockingQueue blockingQueue, ThreadFactory threadFactory, TimeUnit timeUnit) {
        super(5, 128, 1L, timeUnit, blockingQueue, threadFactory, RYG.A00);
        C24750yX.A0G(blockingQueue, 5);
        this.A02 = AnonymousClass016.A01(new AXI(false, 3));
        Map mapA1D = AbstractC44812L6r.A1D();
        C24750yX.A0C(mapA1D);
        this.A01 = mapA1D;
        this.A00 = true;
    }

    private final synchronized AtomicInteger A00(int i) {
        AtomicInteger atomicIntegerA18;
        Map map = this.A01;
        Integer numValueOf = Integer.valueOf(i);
        atomicIntegerA18 = (AtomicInteger) map.get(numValueOf);
        if (atomicIntegerA18 == null) {
            atomicIntegerA18 = AbstractC50863Ofy.A18(0);
            map.put(numValueOf, atomicIntegerA18);
        }
        return atomicIntegerA18;
    }

    @Override // java.util.concurrent.ThreadPoolExecutor
    public void afterExecute(Runnable runnable, Throwable th) {
        C24750yX.A0G(runnable, 0);
        C55197RcJ c55197RcJ = (C55197RcJ) this.A02.getValue();
        if (c55197RcJ != null) {
            String name = Thread.currentThread().getName();
            c55197RcJ.A01.remove(name);
            c55197RcJ.A00.remove(name);
        }
        if (this.A00 && (runnable instanceof OGO)) {
            A00(((OGO) runnable).A01).decrementAndGet();
        }
    }

    @Override // java.util.concurrent.ThreadPoolExecutor
    public void beforeExecute(Thread thread, Runnable runnable) {
        C24750yX.A0I(thread, runnable);
        C55197RcJ c55197RcJ = (C55197RcJ) this.A02.getValue();
        if (c55197RcJ != null) {
            c55197RcJ.A00.put(thread.getName(), runnable);
            AnonymousClass001.A1B(thread.getName(), System.currentTimeMillis(), c55197RcJ.A01);
        }
        if (this.A00 && (runnable instanceof OGO)) {
            A00(((OGO) runnable).A01).incrementAndGet();
        }
    }
}
