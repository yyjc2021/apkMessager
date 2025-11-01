package p000X;

import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.locks.LockSupport;

/* renamed from: X.5ju */
/* loaded from: classes4.dex */
public final class RunnableC119325ju extends AbstractC42791uI implements Runnable {
    public static final RunnableC119325ju A00;
    public static final long A01;
    public static final String __redex_internal_original_name = "DefaultExecutor";
    public static volatile Thread _thread;
    public static volatile int debugStatus;

    static {
        Long l;
        RunnableC119325ju runnableC119325ju = new RunnableC119325ju();
        A00 = runnableC119325ju;
        runnableC119325ju.A00++;
        runnableC119325ju.A02 = true;
        TimeUnit timeUnit = TimeUnit.MILLISECONDS;
        try {
            l = Long.getLong("kotlinx.coroutines.DefaultExecutor.keepAlive", 1000L);
        } catch (SecurityException unused) {
            l = 1000L;
        }
        A01 = timeUnit.toNanos(l.longValue());
    }

    private final synchronized void A00() {
        int i = debugStatus;
        if (i == 2 || i == 3) {
            debugStatus = 3;
            AbstractC42791uI.A02.set(this, null);
            AbstractC42791uI.A01.set(this, null);
            notifyAll();
        }
    }

    @Override // p000X.AbstractC42791uI, p000X.AbstractC42781uH
    public void A06() {
        debugStatus = 4;
        super.A06();
    }

    @Override // p000X.AbstractC88484Ai
    public Thread A07() {
        Thread thread;
        Thread thread2 = _thread;
        if (thread2 != null) {
            return thread2;
        }
        synchronized (this) {
            thread = _thread;
            if (thread == null) {
                thread = new Thread(this, "X.5ju");
                RunnableC119325ju runnableC119325ju = A00;
                _thread = thread;
                thread.setContextClassLoader(runnableC119325ju.getClass().getClassLoader());
                thread.setDaemon(true);
                thread.start();
            }
        }
        return thread;
    }

    @Override // p000X.AbstractC88484Ai
    public void A08(AbstractRunnableC64402vu abstractRunnableC64402vu, long j) {
        throw new RejectedExecutionException("DefaultExecutor was shut down. This error indicates that Dispatchers.shutdown() was invoked prior to completion of exiting coroutines, leaving coroutines in incomplete state. Please refer to Dispatchers.shutdown documentation for more details");
    }

    @Override // p000X.AbstractC42791uI
    public void A09(Runnable runnable) {
        if (debugStatus == 4) {
            throw new RejectedExecutionException("DefaultExecutor was shut down. This error indicates that Dispatchers.shutdown() was invoked prior to completion of exiting coroutines, leaving coroutines in incomplete state. Please refer to Dispatchers.shutdown documentation for more details");
        }
        super.A09(runnable);
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x001c A[PHI: r1
      0x001c: PHI (r1v1 long) = (r1v0 long), (r1v5 long) binds: [B:15:0x0004, B:19:0x001a] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // p000X.AbstractC42791uI, p000X.InterfaceC22154Age
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public InterfaceC76093eU BUw(Runnable runnable, InterfaceC09530Lf interfaceC09530Lf, long j) {
        InterfaceC76093eU interfaceC76093eU;
        long j2 = 0;
        if (j <= 0) {
            long jNanoTime = System.nanoTime();
            C119335jv c119335jv = new AbstractRunnableC64402vu(runnable, j2 + jNanoTime) { // from class: X.5jv
                public static final String __redex_internal_original_name = "EventLoopImplBase$DelayedRunnableTask";
                public final Runnable A00;

                public C119335jv(Runnable runnable2, long j3) {
                    this.A01 = j3;
                    super.A00 = -1;
                    this.A00 = runnable2;
                }

                @Override // java.lang.Runnable
                public void run() {
                    this.A00.run();
                }

                @Override // p000X.AbstractRunnableC64402vu
                public String toString() {
                    StringBuilder sbA0k = AnonymousClass001.A0k();
                    sbA0k.append(super.toString());
                    return AnonymousClass001.A0b(this.A00, sbA0k);
                }
            };
            A0A(c119335jv, jNanoTime);
            interfaceC76093eU = c119335jv;
        } else {
            if (j < 9223372036854L) {
                j2 = 1000000 * j;
                if (j2 < 4611686018427387903L) {
                }
            }
            interfaceC76093eU = C42481tm.A00;
        }
        return interfaceC76093eU;
    }

    @Override // java.lang.Runnable
    public void run() {
        AbstractC42771uG.A00.set(this);
        try {
            synchronized (this) {
                int i = debugStatus;
                if (i != 2 && i != 3) {
                    debugStatus = 1;
                    notifyAll();
                    long j = Long.MAX_VALUE;
                    while (true) {
                        Thread.interrupted();
                        long jA05 = A05();
                        if (jA05 == Long.MAX_VALUE) {
                            long jNanoTime = System.nanoTime();
                            if (j == Long.MAX_VALUE) {
                                j = A01 + jNanoTime;
                            }
                            long j2 = j - jNanoTime;
                            if (j2 <= 0) {
                                break;
                            } else if (jA05 > j2) {
                                jA05 = j2;
                            }
                        } else {
                            j = Long.MAX_VALUE;
                        }
                        if (jA05 > 0) {
                            int i2 = debugStatus;
                            if (i2 == 2 || i2 == 3) {
                                break;
                            } else {
                                LockSupport.parkNanos(this, jA05);
                            }
                        }
                    }
                }
            }
        } finally {
            _thread = null;
            A00();
            if (!A0B()) {
                A07();
            }
        }
    }

    @Override // p000X.AbstractC63382tr
    public String toString() {
        return __redex_internal_original_name;
    }
}
