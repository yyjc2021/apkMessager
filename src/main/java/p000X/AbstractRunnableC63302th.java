package p000X;

import java.util.concurrent.CancellationException;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.atomic.AtomicReference;
import java.util.concurrent.locks.LockSupport;

/* renamed from: X.2th, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public abstract class AbstractRunnableC63302th extends AtomicReference implements Runnable {
    public static final Runnable A00 = new C1RG();
    public static final Runnable A01 = new C1RG();
    public static final String __redex_internal_original_name = "InterruptibleTask";

    /* JADX WARN: Removed duplicated region for block: B:23:0x0034  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private void A00(Thread currentThread) {
        Object obj = get();
        Object obj2 = null;
        boolean z = false;
        int i = 0;
        while (true) {
            if (!(obj instanceof RunnableC74773bl) && obj != A01) {
                break;
            }
            if (obj instanceof RunnableC74773bl) {
                obj2 = obj;
            }
            i++;
            if (i > 1000) {
                Runnable runnable = A01;
                if (obj == runnable || compareAndSet(obj, runnable)) {
                    if (!Thread.interrupted()) {
                        z = z;
                        LockSupport.park(obj2);
                    }
                }
            } else {
                Thread.yield();
            }
            obj = get();
        }
        if (z) {
            currentThread.interrupt();
        }
    }

    public abstract Object A01();

    public String A02() {
        return (this instanceof C1RE ? ((C1RE) this).callable : ((C475427f) this).callable).toString();
    }

    public final void A03() {
        Runnable runnable = (Runnable) get();
        if (runnable instanceof Thread) {
            RunnableC74773bl runnableC74773bl = new RunnableC74773bl(this);
            RunnableC74773bl.A00(runnableC74773bl, Thread.currentThread());
            if (compareAndSet(runnable, runnableC74773bl)) {
                try {
                    Thread thread = (Thread) runnable;
                    thread.interrupt();
                    if (getAndSet(A00) == A01) {
                        LockSupport.unpark(thread);
                    }
                } catch (Throwable th) {
                    if (getAndSet(A00) == A01) {
                        LockSupport.unpark((Thread) runnable);
                    }
                    throw th;
                }
            }
        }
    }

    public abstract void A04(Object result);

    public void A05(Throwable error) {
        if (!(this instanceof AbstractC63312ti)) {
            ((C475427f) this).this$0.setException(error);
            return;
        }
        C1RC c1rc = ((AbstractC63312ti) this).this$0;
        C28161Cw c28161Cw = AbstractC63222tY.A03;
        c1rc.A00 = null;
        if (error instanceof ExecutionException) {
            error = error.getCause();
        } else if (error instanceof CancellationException) {
            c1rc.cancel(false);
            return;
        }
        c1rc.setException(error);
    }

    public abstract boolean A06();

    @Override // java.lang.Runnable
    public final void run() {
        Thread threadCurrentThread = Thread.currentThread();
        Object objA01 = null;
        if (compareAndSet(null, threadCurrentThread)) {
            boolean zA06 = A06();
            if (!zA06) {
                try {
                    objA01 = A01();
                } catch (Throwable th) {
                    try {
                        if (th instanceof InterruptedException) {
                            threadCurrentThread.interrupt();
                        }
                        if (!compareAndSet(threadCurrentThread, A00)) {
                            A00(threadCurrentThread);
                        }
                        A05(th);
                        return;
                    } catch (Throwable th2) {
                        if (!compareAndSet(threadCurrentThread, A00)) {
                            A00(threadCurrentThread);
                        }
                        A04(objA01);
                        throw th2;
                    }
                }
            }
            if (!compareAndSet(threadCurrentThread, A00)) {
                A00(threadCurrentThread);
            }
            if (zA06) {
                return;
            }
            A04(objA01);
        }
    }

    @Override // java.util.concurrent.atomic.AtomicReference
    public final String toString() {
        Runnable runnable = (Runnable) get();
        return AbstractC10760Rg.A0k(runnable == A00 ? "running=[DONE]" : runnable instanceof RunnableC74773bl ? "running=[INTERRUPTED]" : runnable instanceof Thread ? AbstractC10760Rg.A0k("running=[RUNNING ON ", ((Thread) runnable).getName(), "]") : "running=[NOT STARTED YET]", ", ", A02());
    }
}
