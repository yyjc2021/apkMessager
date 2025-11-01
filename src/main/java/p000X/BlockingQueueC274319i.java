package p000X;

import com.facebook.common.stringformat.StringFormatUtil;
import com.facebook.secure.strictmodedi.StrictModeDI;
import com.google.common.base.Preconditions;
import com.google.common.base.Strings;
import dalvik.annotation.optimization.NeverInline;
import java.util.AbstractQueue;
import java.util.ArrayDeque;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Queue;
import java.util.concurrent.BlockingQueue;
import java.util.concurrent.Executor;
import java.util.concurrent.FutureTask;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.locks.ReentrantLock;

/* renamed from: X.19i */
/* loaded from: classes2.dex */
public final class BlockingQueueC274319i extends AbstractQueue<Runnable> implements BlockingQueue<Runnable> {
    public int A00;
    public int A01;
    public C1AQ A02;
    public C275019s A03;
    public final C19o A05;
    public final C274819n A06;
    public final C19e A07;
    public final C19o A0A;
    public final boolean A0B;
    public volatile Executor A0C;
    public final ThreadLocal A08 = new ThreadLocal();
    public final Queue A09 = new ArrayDeque();
    public int A04 = 0;

    public BlockingQueueC274319i(C273819b c273819b, C19e c19e) {
        this.A07 = c19e;
        this.A0B = c273819b.A07 != null;
        C274819n c274819n = new C274819n(this, c273819b.A09);
        this.A06 = c274819n;
        this.A05 = c274819n.A01;
        this.A0A = new C19o(c274819n);
    }

    private C1AQ A00() {
        while (true) {
            C1AQ c1aqA0D = (C1AQ) this.A09.poll();
            if (c1aqA0D == null) {
                c1aqA0D = this.A07.A0D(C0RG.A01, System.nanoTime());
                if (c1aqA0D == null) {
                    return null;
                }
            }
            if (!(c1aqA0D instanceof C1C8) || !((FutureTask) c1aqA0D).isCancelled()) {
                return c1aqA0D;
            }
            A02(this, c1aqA0D);
        }
    }

    private C1AQ A01(long j, boolean z) throws Exception {
        Throwable th;
        int i;
        long jBBs;
        long j2 = j;
        C274819n c274819n = this.A06;
        c274819n.A03();
        ReentrantLock reentrantLock = c274819n.A05;
        int holdCount = reentrantLock.getHoldCount();
        try {
            boolean zIsHeldByCurrentThread = reentrantLock.isHeldByCurrentThread();
            if (!zIsHeldByCurrentThread) {
                Preconditions.checkState(zIsHeldByCurrentThread, "Lock not held before end. holdcount=%s", holdCount);
                throw C0RU.createAndThrow();
            }
            C1AQ c1aq = (C1AQ) this.A08.get();
            if (c1aq != null) {
                A02(this, c1aq);
            }
            i = 0;
            while (reentrantLock.isHeldByCurrentThread()) {
                try {
                    try {
                        i++;
                        C1AQ c1aqA00 = A00();
                        if (c1aqA00 != null) {
                            try {
                                c274819n.A02();
                                return c1aqA00;
                            } catch (IllegalMonitorStateException e) {
                                IllegalMonitorStateException illegalMonitorStateException = new IllegalMonitorStateException(StringFormatUtil.formatStrLocaleSafe("%s returnValue=%s loopcount=%d holdcount=%d error=%s", e.getMessage(), "nonnull", Integer.valueOf(i), Integer.valueOf(holdCount), "<none>"));
                                illegalMonitorStateException.initCause(e);
                                throw illegalMonitorStateException;
                            }
                        }
                        if (z && j2 <= 0) {
                            try {
                                c274819n.A02();
                                return null;
                            } catch (IllegalMonitorStateException e2) {
                                IllegalMonitorStateException illegalMonitorStateException2 = new IllegalMonitorStateException(StringFormatUtil.formatStrLocaleSafe("%s returnValue=%s loopcount=%d holdcount=%d error=%s", e2.getMessage(), StrictModeDI.empty, Integer.valueOf(i), Integer.valueOf(holdCount), "<none>"));
                                illegalMonitorStateException2.initCause(e2);
                                throw illegalMonitorStateException2;
                            }
                        }
                        th = null;
                        try {
                            C19e c19e = this.A07;
                            long jNanoTime = System.nanoTime();
                            C1C8 c1c8 = (C1C8) c19e.A05.peek();
                            if (c1c8 == null) {
                                jBBs = Long.MAX_VALUE;
                            } else {
                                jBBs = c1c8.BBs() - jNanoTime;
                                if (jBBs <= 0) {
                                }
                            }
                            this.A00++;
                            if (z) {
                                try {
                                    long jMin = Math.min(jBBs, j2);
                                    C19o c19o = this.A05;
                                    long jNanoTime2 = System.nanoTime() + jMin;
                                    C19o.A00(c19o, jMin, jNanoTime2, true);
                                    long jNanoTime3 = jNanoTime2 - System.nanoTime();
                                    if (jNanoTime3 > jMin) {
                                        jNanoTime3 = Long.MIN_VALUE;
                                    }
                                    j2 -= jMin - jNanoTime3;
                                } catch (Throwable th2) {
                                    int i2 = this.A00 - 1;
                                    this.A00 = i2;
                                    Preconditions.checkState(C18O.A1S(i2));
                                    int i3 = this.A01;
                                    if (i3 <= 0) {
                                        throw th2;
                                    }
                                    this.A01 = i3 - 1;
                                    throw th2;
                                }
                            } else if (jBBs == Long.MAX_VALUE) {
                                C19o.A00(this.A05, 0L, 0L, false);
                            } else {
                                C19o.A00(this.A05, jBBs, System.nanoTime() + jBBs, true);
                                System.nanoTime();
                            }
                            int i4 = this.A00 - 1;
                            this.A00 = i4;
                            if (i4 < 0) {
                                Preconditions.checkState(false);
                                throw C0RU.createAndThrow();
                            }
                            int i5 = this.A01;
                            if (i5 > 0) {
                                this.A01 = i5 - 1;
                            }
                        } catch (Throwable th3) {
                            th = th3;
                            try {
                                c274819n.A02();
                                throw th;
                            } catch (IllegalMonitorStateException e3) {
                                if (th != null) {
                                    Throwable.class.getDeclaredMethod("addSuppressed", Throwable.class).invoke(e3, th);
                                }
                                IllegalMonitorStateException illegalMonitorStateException3 = new IllegalMonitorStateException(StringFormatUtil.formatStrLocaleSafe("%s returnValue=%s loopcount=%d holdcount=%d error=%s", e3.getMessage(), StrictModeDI.empty, Integer.valueOf(i), Integer.valueOf(holdCount), th != null ? th.getMessage() : "<none>"));
                                illegalMonitorStateException3.initCause(e3);
                                throw illegalMonitorStateException3;
                            }
                        }
                    } catch (Throwable th4) {
                        th = th4;
                        th = null;
                    }
                } catch (Exception e4) {
                    throw e4;
                }
            }
            throw AnonymousClass001.A0P(Strings.lenientFormat("Lock not held. loopCount=%s holdcount=%s", Integer.valueOf(i), Integer.valueOf(holdCount)));
        } catch (Exception e5) {
            throw e5;
        } catch (Throwable th5) {
            th = th5;
            th = null;
            i = 0;
        }
    }

    public static void A02(BlockingQueueC274319i blockingQueueC274319i, C1AQ c1aq) {
        C274819n c274819n = blockingQueueC274319i.A06;
        blockingQueueC274319i.A08.set(null);
        C275519z c275519zASg = c1aq.ASg();
        c275519zASg.A08(c1aq);
        c275519zASg.A05();
        C19e c19e = blockingQueueC274319i.A07;
        if (c19e.A02.A00 == 0 && c19e.A00 == 0 && c19e.A05.size() == 0 && c274819n.A02.peek() == null) {
            blockingQueueC274319i.A0A.A02();
            boolean zIsHeldByCurrentThread = c274819n.A05.isHeldByCurrentThread();
            if (zIsHeldByCurrentThread) {
                return;
            }
            Preconditions.checkState(zIsHeldByCurrentThread, "Lock not held");
            throw C0RU.createAndThrow();
        }
    }

    public static void A03(BlockingQueueC274319i blockingQueueC274319i, C1AQ c1aq) {
        if (blockingQueueC274319i.A04 < 1) {
            if (c1aq instanceof C1C8) {
                C1C8 c1c8 = (C1C8) c1aq;
                TimeUnit timeUnit = TimeUnit.NANOSECONDS;
                if (c1c8.getDelay(timeUnit) > 0) {
                    blockingQueueC274319i.A04(c1c8, c1c8.getDelay(timeUnit));
                    C275519z c275519z = c1c8.A06;
                    c275519z.A04();
                    c275519z.A06(c1c8);
                    C19e c19e = blockingQueueC274319i.A07;
                    c19e.A05.offer(c1c8);
                    C274219h c274219h = c19e.A02;
                    if (c274219h.A00 < c274219h.A01) {
                        blockingQueueC274319i.A03.prestartCoreThread();
                    }
                    blockingQueueC274319i.A05.A01();
                    return;
                }
            }
            blockingQueueC274319i.A04(c1aq, 0L);
            C275519z c275519zASg = c1aq.ASg();
            c275519zASg.A04();
            c275519zASg.A06(c1aq);
            long jNanoTime = System.nanoTime();
            C19e c19e2 = blockingQueueC274319i.A07;
            c19e2.A00++;
            boolean zOffer = c275519zASg instanceof C275519z;
            if (zOffer) {
                c275519zASg.A07(c1aq);
                while (true) {
                    C1AQ c1aqA0D = c19e2.A0D(C0RG.A00, jNanoTime);
                    if (c1aqA0D == null) {
                        return;
                    }
                    C274219h c274219h2 = c19e2.A02;
                    if (c274219h2.A00 >= c274219h2.A01) {
                        return;
                    }
                    if (c19e2.A0D(C0RG.A01, jNanoTime) != c1aqA0D) {
                        break;
                    }
                    int i = blockingQueueC274319i.A00;
                    int i2 = blockingQueueC274319i.A01;
                    if (i <= i2) {
                        if (blockingQueueC274319i.A02 != null) {
                            break;
                        }
                        try {
                            blockingQueueC274319i.A02 = c1aqA0D;
                            blockingQueueC274319i.A03.execute(c1aqA0D);
                        } finally {
                            blockingQueueC274319i.A02 = null;
                        }
                    } else {
                        blockingQueueC274319i.A01 = i2 + 1;
                        zOffer = blockingQueueC274319i.A09.offer(c1aqA0D);
                        if (!zOffer) {
                            break;
                        } else {
                            blockingQueueC274319i.A05.A01();
                        }
                    }
                }
                zOffer = false;
            }
            Preconditions.checkState(zOffer);
            throw C0RU.createAndThrow();
        }
    }

    private void A04(C1AQ c1aq, long j) {
        if (this.A0B) {
            C19e c19e = this.A07;
            c1aq.CxT(new C78033js(j, c19e.A02.A00, c19e.A04.size(), c19e.A00, c19e.A05.size(), this.A03.getPoolSize()));
        }
    }

    public static void A05(List list) {
        Iterator it = list.iterator();
        while (it.hasNext()) {
            C1AQ c1aq = (C1AQ) it.next();
            c1aq.contextCleanup();
            if (c1aq instanceof C1C8) {
                ((C1C8) c1aq).A00();
            }
        }
    }

    @Override // java.util.concurrent.BlockingQueue
    /* renamed from: A06, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
    public boolean put(Runnable runnable) {
        C274819n c274819n = this.A06;
        c274819n.A00();
        try {
            C1AQ c1aq = this.A02;
            if (c1aq != null) {
                Boolean boolValueOf = Boolean.valueOf(c1aq == runnable);
                if (boolValueOf != null) {
                    return false;
                }
                Preconditions.checkNotNull(boolValueOf);
            } else {
                Preconditions.checkNotNull(c1aq);
            }
            throw C0RU.createAndThrow();
        } finally {
            c274819n.A02();
        }
    }

    @NeverInline
    public void A07() {
        C274819n c274819n = this.A06;
        c274819n.A00();
        try {
            C1AQ c1aq = (C1AQ) this.A08.get();
            if (c1aq != null) {
                A02(this, c1aq);
                this.A05.A01();
            }
        } finally {
            c274819n.A02();
        }
    }

    @Override // java.util.concurrent.BlockingQueue
    public int drainTo(Collection<? super Runnable> collection) {
        C274819n c274819n = this.A06;
        c274819n.A00();
        try {
            int i = this.A04;
            Preconditions.checkState(i >= 1);
            this.A04 = Math.max(i, 2);
            return 0;
        } finally {
            c274819n.A02();
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable
    public Iterator iterator() {
        throw AnonymousClass001.A0q("iterator not implamented");
    }

    @Override // java.util.Queue
    public /* bridge */ /* synthetic */ Object peek() {
        C274819n c274819n = this.A06;
        c274819n.A00();
        try {
            return this.A07.A0D(C0RG.A00, System.nanoTime());
        } finally {
            c274819n.A02();
        }
    }

    @Override // java.util.concurrent.BlockingQueue
    public /* bridge */ /* synthetic */ Runnable poll(long j, TimeUnit timeUnit) {
        return A01(timeUnit.toNanos(j), true);
    }

    @Override // java.util.concurrent.BlockingQueue
    public int remainingCapacity() {
        throw AnonymousClass001.A0q("remainingCapacity not implamented");
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.concurrent.BlockingQueue
    public boolean remove(Object obj) {
        throw AnonymousClass001.A0q("remove not implamented");
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public int size() {
        C274819n c274819n = this.A06;
        c274819n.A00();
        try {
            if (this.A04 >= 2) {
                c274819n.A02();
                return 0;
            }
            C19e c19e = this.A07;
            return c19e.A00 + c19e.A05.size() + (!AnonymousClass001.A1T(c274819n.A02.peek()) ? 1 : 0);
        } finally {
            c274819n.A02();
        }
    }

    @Override // java.util.concurrent.BlockingQueue
    public /* bridge */ /* synthetic */ Runnable take() throws Exception {
        C1AQ c1aqA01 = A01(0L, false);
        if (c1aqA01 != null) {
            return c1aqA01;
        }
        Preconditions.checkNotNull(c1aqA01);
        throw C0RU.createAndThrow();
    }

    @Override // java.util.concurrent.BlockingQueue
    public int drainTo(Collection<? super Runnable> collection, int i) {
        throw AnonymousClass001.A0q("drainTo not implamented");
    }

    @Override // java.util.concurrent.BlockingQueue
    public /* bridge */ /* synthetic */ boolean offer(Runnable runnable, long j, TimeUnit timeUnit) {
        return offer(runnable);
    }

    @Override // java.util.Queue
    public /* bridge */ /* synthetic */ Object poll() {
        C274819n c274819n = this.A06;
        c274819n.A00();
        try {
            C1AQ c1aq = (C1AQ) this.A08.get();
            if (c1aq != null) {
                A02(this, c1aq);
            }
            return A00();
        } finally {
            c274819n.A02();
        }
    }
}
