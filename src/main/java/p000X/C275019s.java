package p000X;

import android.os.Handler;
import android.os.Looper;
import android.os.Process;
import android.os.SystemClock;
import com.facebook.traffic.monitor.impl.SimpleTrafficTransportMonitor;
import com.google.common.base.Preconditions;
import java.util.List;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.locks.ReentrantLock;

/* renamed from: X.19s */
/* loaded from: classes2.dex */
public final class C275019s extends ThreadPoolExecutor implements C4B4 {
    public final int A00;
    public final BlockingQueueC274319i A01;
    public final C77943jj A02;
    public final C77933ji A03;
    public final ThreadLocal A04;
    public final AtomicLong A05;
    public final boolean A06;
    public final boolean A07;
    public final boolean A08;
    public final boolean A09;
    public final boolean A0A;
    public final boolean A0B;

    /* JADX WARN: Illegal instructions before constructor call */
    public C275019s(BlockingQueueC274319i blockingQueueC274319i, C273819b c273819b, C77933ji c77933ji, ThreadFactory threadFactory) {
        int i = c273819b.A05;
        super(i, Integer.MAX_VALUE, c273819b.A04, TimeUnit.SECONDS, blockingQueueC274319i, threadFactory);
        this.A05 = new AtomicLong();
        ThreadLocal threadLocal = new ThreadLocal();
        threadLocal.set(0);
        this.A04 = threadLocal;
        if (i <= 0) {
            Preconditions.checkArgument(false);
            throw C0RU.createAndThrow();
        }
        this.A01 = blockingQueueC274319i;
        this.A03 = c77933ji;
        this.A00 = c273819b.A00;
        this.A06 = c273819b.A08;
        this.A08 = c273819b.A0B;
        this.A07 = c273819b.A0A;
        this.A0B = c273819b.A0F;
        this.A0A = c273819b.A0E;
        this.A09 = c273819b.A0C;
        int i2 = c273819b.A01;
        this.A02 = (i2 > 0 || c273819b.A06 > 0) ? new C77943jj(this, i2 * SimpleTrafficTransportMonitor.INSTANCE_KEY_CACHE_SIZE, (int) c273819b.A06) : null;
    }

    public static void A00(C1AQ c1aq, C275019s c275019s, Boolean bool, Integer num, long j, long j2, long j3) {
        C77933ji c77933ji = c275019s.A03;
        if (c77933ji == null) {
            Preconditions.checkNotNull(c77933ji);
            throw C0RU.createAndThrow();
        }
        C78033js c78033jsAGu = c1aq.AGu();
        if (c78033jsAGu != null) {
            c77933ji.A01(c78033jsAGu.A02, bool, C0RG.A00, c1aq.CtH(), num, c1aq.CtG(), c1aq.ASg().A0A, j, j2, c78033jsAGu.A09, j3, c78033jsAGu.A05, c78033jsAGu.A04, c78033jsAGu.A03, c78033jsAGu.A07, c78033jsAGu.A06);
        }
    }

    @Override // p000X.C4B4
    public void ARh(C1AQ c1aq) {
        try {
            BlockingQueueC274319i blockingQueueC274319i = this.A01;
            boolean zA0B = c1aq.ASg().A0B();
            C274819n c274819n = blockingQueueC274319i.A06;
            try {
                if (zA0B) {
                    c274819n.A00();
                    BlockingQueueC274319i.A03(blockingQueueC274319i, c1aq);
                } else {
                    c274819n.A02.add(c1aq);
                    ReentrantLock reentrantLock = c274819n.A05;
                    if (!reentrantLock.tryLock()) {
                        return;
                    }
                    if (reentrantLock.getHoldCount() > 1) {
                        c274819n.A01();
                    }
                }
            } finally {
            }
        } catch (RejectedExecutionException e) {
            c1aq.contextCleanup();
            if (this.A03 != null) {
                A00(c1aq, this, null, C0RG.A0C, 0L, 0L, 0L);
            }
            throw e;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:164:0x00ea  */
    /* JADX WARN: Removed duplicated region for block: B:192:0x014e A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:193:0x014f  */
    @Override // java.util.concurrent.ThreadPoolExecutor
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void afterExecute(Runnable runnable, Throwable th) {
        boolean z;
        int i;
        int i2;
        long jNanoTime;
        if (th instanceof C1DJ) {
            throw new C1DJ();
        }
        if (th instanceof Error) {
            C117015ee.A00("Combined Thread Pool Task threw Error", null, th);
        }
        ThreadLocal threadLocal = this.A04;
        Number number = (Number) threadLocal.get();
        threadLocal.set(Integer.valueOf((number == null ? 0 : number.intValue()) - 1));
        C1AQ c1aq = (C1AQ) runnable;
        c1aq.contextCleanup();
        C1C8 c1c8 = runnable instanceof C1C8 ? (C1C8) runnable : null;
        C77943jj c77943jj = this.A02;
        if (c77943jj != null) {
            c77943jj.A04.remove(c1aq);
        }
        BlockingQueueC274319i blockingQueueC274319i = this.A01;
        boolean z2 = th != null;
        ThreadLocal threadLocal2 = blockingQueueC274319i.A08;
        if (threadLocal2.get() == null) {
            if (z2) {
                C274819n c274819n = blockingQueueC274319i.A06;
                c274819n.A00();
                try {
                    C275519z c275519zASg = c1aq.ASg();
                    if (c275519zASg.A07.A01 == 1) {
                        c275519zASg.A02 = true;
                    }
                    BlockingQueueC274319i.A02(blockingQueueC274319i, c1aq);
                    blockingQueueC274319i.A05.A01();
                } finally {
                    c274819n.A02();
                }
            } else {
                threadLocal2.set(c1aq);
            }
            if (!this.A06 || Looper.myLooper() == null) {
                z = false;
            } else {
                z = true;
                String str = c1aq.ASg().A0A;
                String strCtG = c1aq.CtG();
                if (C18960nH.A01.BYv(6)) {
                    C18960nH.A0N("ComTP", "Do not create a Looper on a threadpool thread. executor: %s task: %s.", str, strCtG);
                }
            }
            C78033js c78033jsAGu = c1aq.AGu();
            if (c78033jsAGu != null) {
                long j = c78033jsAGu.A01;
                if (j != 0) {
                    A00(c1aq, this, Boolean.valueOf(z), th == null ? C0RG.A00 : C0RG.A01, j - c78033jsAGu.A08, System.nanoTime() - j, SystemClock.currentThreadTimeMillis() - c78033jsAGu.A00);
                }
            }
            if (c1c8 != null) {
                synchronized (c1c8) {
                    if (c1c8.A02) {
                        Integer num = c1c8.A07;
                        if (num != C0RG.A0C) {
                            boolean z3 = num == C0RG.A01;
                            Preconditions.checkState(z3);
                            c1c8.A02 = false;
                            c1c8.A01 = null;
                            C4B4 c4b4 = c1c8.A05;
                            c1c8.A0C = ((C275019s) c4b4).A05.getAndIncrement();
                            int iIntValue = num.intValue();
                            if (iIntValue == 0) {
                                Preconditions.checkState(false);
                                throw C0RU.createAndThrow();
                            }
                            if (iIntValue != 1) {
                                if (iIntValue == 2) {
                                    jNanoTime = System.nanoTime();
                                }
                                c4b4.ARh(c1c8);
                            } else {
                                jNanoTime = c1c8.A00;
                            }
                            c1c8.A00 = jNanoTime + c1c8.A04;
                            c4b4.ARh(c1c8);
                        }
                    }
                }
            }
            try {
                i = this.A00;
            } catch (RuntimeException e) {
                C3DA.A00(e, "Unable to reset thread priority");
            }
            if (this.A07 || this.A0A) {
                i2 = Process.getThreadPriority(Process.myTid()) != i ? -1965206494 : -576533560;
                if (!z) {
                    throw new C1DJ();
                }
                return;
            }
            AbstractC13400bm.A00(i, i2);
            if (!z) {
            }
        }
        Preconditions.checkState(false);
        throw C0RU.createAndThrow();
    }

    @Override // java.util.concurrent.ThreadPoolExecutor
    public void beforeExecute(Thread thread, Runnable runnable) {
        int i;
        C1AQ c1aq = (C1AQ) runnable;
        c1aq.contextPrepare();
        if (this.A01.A08.get() == null) {
            EnumC275319x enumC275319xCiw = c1aq.Ciw();
            boolean z = this.A0B;
            boolean z2 = this.A07;
            boolean z3 = this.A0A;
            if (!z2 && !z3) {
                try {
                    int iA02 = enumC275319xCiw.A02();
                    if (!z || Process.getThreadPriority(Process.myTid()) != iA02) {
                        AbstractC13400bm.A00(iA02, 1895333904);
                    }
                } catch (RuntimeException e) {
                    C3DA.A00(e, "Unable to set thread priority");
                }
            }
            ThreadLocal threadLocal = this.A04;
            Number number = (Number) threadLocal.get();
            threadLocal.set(Integer.valueOf((number == null ? 0 : number.intValue()) + 1));
            C77943jj c77943jj = this.A02;
            if (c77943jj != null && (i = c77943jj.A01) > 0) {
                c77943jj.A04.put(c1aq, Long.valueOf(SystemClock.uptimeMillis()));
                if (c77943jj.A05.compareAndSet(false, true)) {
                    Handler handler = c77943jj.A06;
                    if (handler != null) {
                        handler.sendEmptyMessageDelayed(1, i);
                    } else {
                        Preconditions.checkNotNull(handler);
                    }
                }
            }
            C78033js c78033jsAGu = c1aq.AGu();
            if (c78033jsAGu != null) {
                c78033jsAGu.A01 = System.nanoTime();
                c78033jsAGu.A00 = SystemClock.currentThreadTimeMillis();
                c78033jsAGu.A02 = enumC275319xCiw;
                return;
            }
            return;
        }
        Preconditions.checkState(false);
        throw C0RU.createAndThrow();
    }

    @Override // java.util.concurrent.ThreadPoolExecutor, java.util.concurrent.ExecutorService
    public void shutdown() {
        if (this.A08) {
            C18960nH.A0F("CombinedThreadPoolExecutor", "Ignoring shutdown call to CombinedThreadPoolExecutor");
            throw C18O.A0X("CombinedTreadPoolExecutive.", "shutdown", " called directly.");
        }
        super.shutdown();
    }

    @Override // java.util.concurrent.ThreadPoolExecutor, java.util.concurrent.ExecutorService
    public List shutdownNow() {
        if (this.A08) {
            throw C18O.A0X("CombinedTreadPoolExecutive.", "shutdownNow", " called directly.");
        }
        return super.shutdownNow();
    }
}
