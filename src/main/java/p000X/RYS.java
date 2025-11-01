package p000X;

import java.util.concurrent.ThreadFactory;
import java.util.concurrent.atomic.AtomicInteger;
import redex.C$StoreFenceHelper;

/* loaded from: classes10.dex */
public final class RYS implements ThreadFactory {

    /* renamed from: $t */
    public final int f3226$t;
    public final Object A00;

    public RYS(QK8 qk8) {
        this.f3226$t = 0;
        this.A00 = qk8;
    }

    @Override // java.util.concurrent.ThreadFactory
    public final Thread newThread(Runnable runnable) {
        if (this.f3226$t == 0) {
            Thread thread = new Thread(runnable);
            thread.setUncaughtExceptionHandler(new C54995RWd(this.A00, 2));
            return thread;
        }
        C24750yX.A0G(runnable, 0);
        RunnableC54817ROj runnableC54817ROj = new RunnableC54817ROj(runnable);
        String strA0V = AbstractC10760Rg.A0V("IgExecutorV2 #", ((AtomicInteger) this.A00).getAndIncrement());
        C24750yX.A0G(strA0V, 2);
        C55188RcA c55188RcA = new C55188RcA(QCO.A00, runnableC54817ROj, strA0V);
        c55188RcA.A00 = 9;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c55188RcA;
    }

    public RYS() {
        this.f3226$t = 1;
        this.A00 = AbstractC50863Ofy.A18(1);
    }
}
