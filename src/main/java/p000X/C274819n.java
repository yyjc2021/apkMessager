package p000X;

import com.google.common.base.Preconditions;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.locks.ReentrantLock;

/* renamed from: X.19n, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C274819n {
    public int A00;
    public final boolean A06;
    public final BlockingQueueC274319i A07;
    public final ReentrantLock A05 = new ReentrantLock();
    public final ConcurrentLinkedQueue A02 = new ConcurrentLinkedQueue();
    public final AtomicInteger A04 = new AtomicInteger();
    public final AtomicInteger A03 = new AtomicInteger();
    public final C19o A01 = new C19o(this);

    public C274819n(BlockingQueueC274319i blockingQueueC274319i, boolean z) {
        this.A07 = blockingQueueC274319i;
        this.A06 = z;
    }

    public void A00() {
        this.A05.lock();
        int i = this.A00;
        if (i > 0) {
            this.A00 = i + 1;
        }
    }

    public void A01() {
        while (true) {
            final C1AQ c1aq = (C1AQ) this.A02.poll();
            if (c1aq == null) {
                return;
            }
            final BlockingQueueC274319i blockingQueueC274319i = this.A07;
            try {
                BlockingQueueC274319i.A03(blockingQueueC274319i, c1aq);
            } catch (RejectedExecutionException e) {
                final C275019s c275019s = blockingQueueC274319i.A03;
                Preconditions.checkNotNull(c275019s);
                blockingQueueC274319i.A0C.execute(new Runnable() { // from class: X.3ZV
                    public static final String __redex_internal_original_name = "CombinedQueue$1";

                    @Override // java.lang.Runnable
                    public void run() {
                        C1AQ c1aq2 = c1aq;
                        c1aq2.contextCleanup();
                        C275019s c275019s2 = c275019s;
                        if (c275019s2.A03 != null) {
                            C275019s.A00(c1aq2, c275019s2, null, C0RG.A0C, 0L, 0L, 0L);
                        }
                        C117015ee.A00("Combined Async RejectedExecutionException", null, e);
                    }
                });
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x0031 A[Catch: Exception -> 0x0035, all -> 0x0037, TRY_LEAVE, TryCatch #2 {Exception -> 0x0035, blocks: (B:8:0x0011, B:10:0x0015, B:12:0x001d, B:14:0x0025, B:16:0x002b, B:17:0x0031), top: B:39:0x0011, outer: #0 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void A02() {
        ReentrantLock reentrantLock = this.A05;
        int holdCount = reentrantLock.getHoldCount();
        if (holdCount == 1) {
            try {
                try {
                    if (this.A00 <= 0) {
                        AtomicInteger atomicInteger = this.A04;
                        if (atomicInteger.get() <= 0 && this.A03.get() <= 0) {
                            A01();
                        } else if (atomicInteger.get() == 0) {
                            this.A01.A01();
                        }
                    }
                } catch (Exception e) {
                    throw e;
                }
            } catch (Throwable th) {
                try {
                    int i = this.A00;
                    if (i > 0) {
                        this.A00 = i - 1;
                    }
                    reentrantLock.unlock();
                    throw th;
                } catch (IllegalMonitorStateException e2) {
                    IllegalMonitorStateException illegalMonitorStateException = new IllegalMonitorStateException(AbstractC10760Rg.A0r(e2.getMessage(), " holdCount=", " getHoldCount()=", holdCount, reentrantLock.getHoldCount()));
                    illegalMonitorStateException.initCause(e2);
                    if (0 == 0) {
                        throw illegalMonitorStateException;
                    }
                    Throwable.class.getDeclaredMethod("addSuppressed", Throwable.class).invoke(illegalMonitorStateException, null);
                    throw illegalMonitorStateException;
                }
            }
        }
        try {
            int i2 = this.A00;
            if (i2 > 0) {
                this.A00 = i2 - 1;
            }
            reentrantLock.unlock();
        } catch (IllegalMonitorStateException e3) {
            IllegalMonitorStateException illegalMonitorStateException2 = new IllegalMonitorStateException(AbstractC10760Rg.A0r(e3.getMessage(), " holdCount=", " getHoldCount()=", holdCount, reentrantLock.getHoldCount()));
            illegalMonitorStateException2.initCause(e3);
            throw illegalMonitorStateException2;
        }
    }

    public void A03() {
        AtomicInteger atomicInteger = this.A04;
        atomicInteger.incrementAndGet();
        try {
            this.A05.lock();
            this.A00++;
        } finally {
            atomicInteger.decrementAndGet();
        }
    }
}
