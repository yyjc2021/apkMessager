package p000X;

import java.util.concurrent.Future;
import java.util.concurrent.FutureTask;
import java.util.concurrent.atomic.AtomicReference;

/* renamed from: X.Rzq, reason: case insensitive filesystem */
/* loaded from: classes11.dex */
public abstract class AbstractC56298Rzq extends AtomicReference implements InterfaceC60122U8z {
    public static final FutureTask A00;
    public static final FutureTask A01;
    public static final long serialVersionUID = 1811839108042568751L;
    public final Runnable runnable;
    public Thread runner;

    static {
        Runnable runnable = S0I.A02;
        A00 = new FutureTask(runnable, null);
        A01 = new FutureTask(runnable, null);
    }

    public AbstractC56298Rzq(Runnable runnable) {
        this.runnable = runnable;
    }

    public final void A00(Future future) {
        Object obj;
        do {
            obj = get();
            if (obj == A00) {
                return;
            }
            if (obj == A01) {
                future.cancel(AbstractC93744aC.A1X(this.runner, Thread.currentThread()));
                return;
            }
        } while (!compareAndSet(obj, future));
    }

    @Override // p000X.InterfaceC60122U8z
    public final void dispose() {
        FutureTask futureTask;
        Future future = (Future) get();
        if (future == A00 || future == (futureTask = A01) || !compareAndSet(future, futureTask) || future == null) {
            return;
        }
        future.cancel(AbstractC93744aC.A1X(this.runner, Thread.currentThread()));
    }
}
