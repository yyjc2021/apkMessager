package p000X;

import java.util.concurrent.BlockingQueue;
import java.util.concurrent.Executor;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.atomic.AtomicInteger;
import redex.C$StoreFenceHelper;

/* renamed from: X.10u, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C253410u {
    public static int A00 = 5;
    public static volatile Executor A03;
    public static final ThreadFactory A02 = new ThreadFactory() { // from class: X.10t
        public final AtomicInteger A00 = new AtomicInteger(1);

        @Override // java.util.concurrent.ThreadFactory
        public Thread newThread(Runnable runnable) {
            C253510v c253510v = new C253510v(runnable, AbstractC10760Rg.A0V("RtiExecutor #", this.A00.getAndIncrement()));
            c253510v.A00 = 9;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            return c253510v;
        }
    };
    public static final BlockingQueue A01 = new LinkedBlockingQueue(10);
}
