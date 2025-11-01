package p000X;

import com.facebook.common.dextricks.StringTreeSet;
import java.io.Closeable;
import java.lang.Thread;
import java.util.ArrayList;
import java.util.concurrent.Executor;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import java.util.concurrent.atomic.AtomicLongFieldUpdater;
import java.util.concurrent.atomic.AtomicReferenceArray;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import java.util.concurrent.locks.LockSupport;

/* renamed from: X.1tw */
/* loaded from: classes2.dex */
public final class ExecutorC42581tw implements Executor, Closeable {
    public final int A00;
    public final int A01;
    public final long A02;
    public final String A03;
    public final C42611tz A04;
    public final C42591tx A05;
    public final C42591tx A06;
    public volatile /* synthetic */ int _isTerminated$volatile;
    public volatile /* synthetic */ long controlState$volatile;
    public volatile /* synthetic */ long parkedWorkersStack$volatile;
    public static final /* synthetic */ AtomicLongFieldUpdater A0A = AtomicLongFieldUpdater.newUpdater(ExecutorC42581tw.class, "parkedWorkersStack$volatile");
    public static final /* synthetic */ AtomicLongFieldUpdater A09 = AtomicLongFieldUpdater.newUpdater(ExecutorC42581tw.class, "controlState$volatile");
    public static final /* synthetic */ AtomicIntegerFieldUpdater A08 = AtomicIntegerFieldUpdater.newUpdater(ExecutorC42581tw.class, "_isTerminated$volatile");
    public static final C0AO A07 = new C0AO("NOT_IN_STACK");

    public ExecutorC42581tw(int i, int i2, long j, String str) {
        this.A00 = i;
        this.A01 = i2;
        this.A02 = j;
        this.A03 = str;
        if (i < 1) {
            throw AbstractC10760Rg.A05("Core pool size ", " should be at least 1", i);
        }
        if (i2 < i) {
            throw AnonymousClass001.A0L(AbstractC10760Rg.A0C(i2, i, "Max pool size ", " should be greater than or equals to core pool size "));
        }
        if (i2 > 2097150) {
            throw AbstractC10760Rg.A05("Max pool size ", " should not exceed maximal supported number of threads 2097150", i2);
        }
        if (j <= 0) {
            throw AnonymousClass001.A0L(AbstractC10760Rg.A0X("Idle worker keep alive time ", j, " must be positive"));
        }
        this.A06 = new C63402tt() { // from class: X.1tx
            public C42591tx() {
                this._cur$volatile = new C42601ty(8, false);
            }
        };
        this.A05 = new C63402tt() { // from class: X.1tx
            public C42591tx() {
                this._cur$volatile = new C42601ty(8, false);
            }
        };
        C42611tz c42611tz = new C42611tz();
        c42611tz.array = new AtomicReferenceArray((i + 1) * 2);
        this.A04 = c42611tz;
        this.controlState$volatile = i << 42;
        this._isTerminated$volatile = 0;
    }

    private final int A00() {
        C42611tz c42611tz = this.A04;
        synchronized (c42611tz) {
            if (A08.get(this) != 0) {
                return -1;
            }
            AtomicLongFieldUpdater atomicLongFieldUpdater = A09;
            long j = atomicLongFieldUpdater.get(this);
            int i = (int) (j & 2097151);
            int i2 = i - ((int) ((j & 4398044413952L) >> 21));
            if (i2 < 0) {
                i2 = 0;
            }
            if (i2 >= this.A00 || i >= this.A01) {
                return 0;
            }
            int i3 = ((int) (atomicLongFieldUpdater.get(this) & 2097151)) + 1;
            if (i3 <= 0 || c42611tz.A00(i3) != null) {
                throw AnonymousClass001.A0L("Failed requirement.");
            }
            C113865Vu c113865Vu = new C113865Vu(this, i3);
            c42611tz.A01(i3, c113865Vu);
            if (i3 != ((int) (2097151 & atomicLongFieldUpdater.incrementAndGet(this)))) {
                throw AnonymousClass001.A0L("Failed requirement.");
            }
            int i4 = i2 + 1;
            c113865Vu.start();
            return i4;
        }
    }

    public static final void A01(AbstractRunnableC89434Fc abstractRunnableC89434Fc) {
        try {
            abstractRunnableC89434Fc.run();
        } catch (Throwable th) {
            Thread threadCurrentThread = Thread.currentThread();
            threadCurrentThread.getUncaughtExceptionHandler().uncaughtException(threadCurrentThread, th);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:57:0x0041, code lost:
    
        if (r6.compareAndSet(r12, r8, r0 | r3) == false) goto L74;
     */
    /* JADX WARN: Code restructure failed: missing block: B:58:0x0043, code lost:
    
        r5.nextParkedWorker = r1;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private final boolean A02() {
        C113865Vu c113865Vu;
        int i;
        do {
            AtomicLongFieldUpdater atomicLongFieldUpdater = A0A;
            while (true) {
                long j = atomicLongFieldUpdater.get(this);
                c113865Vu = (C113865Vu) this.A04.A00((int) (2097151 & j));
                if (c113865Vu == null) {
                    c113865Vu = null;
                    break;
                }
                long j2 = (2097152 + j) & (-2097152);
                C113865Vu c113865Vu2 = c113865Vu;
                while (true) {
                    Object obj = c113865Vu2.nextParkedWorker;
                    C0AO c0ao = A07;
                    if (obj == c0ao) {
                        break;
                    }
                    if (obj == null) {
                        i = 0;
                        break;
                    }
                    c113865Vu2 = (C113865Vu) obj;
                    i = c113865Vu2.indexInArray;
                    if (i != 0) {
                        if (i < 0) {
                            continue;
                        }
                    }
                }
            }
            if (c113865Vu == null) {
                return false;
            }
        } while (!C113865Vu.A08.compareAndSet(c113865Vu, -1, 0));
        LockSupport.unpark(c113865Vu);
        return true;
    }

    private final boolean A03(long j) {
        int i = ((int) (2097151 & j)) - ((int) ((j & 4398044413952L) >> 21));
        if (i < 0) {
            i = 0;
        }
        int i2 = this.A00;
        if (i < i2) {
            int iA00 = A00();
            if (iA00 == 1) {
                if (i2 > 1) {
                    A00();
                }
                return true;
            }
            if (iA00 > 0) {
                return true;
            }
        }
        return false;
    }

    public final void A04() {
        if (A02() || A03(A09.get(this))) {
            return;
        }
        A02();
    }

    /* JADX WARN: Removed duplicated region for block: B:120:0x00c0  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x0043 A[PHI: r8 r10
      0x0043: PHI (r8v1 X.5Vu) = (r8v0 X.5Vu), (r8v0 X.5Vu), (r8v0 X.5Vu), (r8v3 X.5Vu), (r8v3 X.5Vu), (r8v3 X.5Vu) binds: [B:74:0x0024, B:76:0x0028, B:78:0x0032, B:80:0x0039, B:110:0x009b, B:84:0x0041] A[DONT_GENERATE, DONT_INLINE]
      0x0043: PHI (r10v3 X.4Fc) = (r10v2 X.4Fc), (r10v2 X.4Fc), (r10v2 X.4Fc), (r10v2 X.4Fc), (r10v4 X.4Fc), (r10v2 X.4Fc) binds: [B:74:0x0024, B:76:0x0028, B:78:0x0032, B:80:0x0039, B:110:0x009b, B:84:0x0041] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:97:0x0071  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void A05(final Runnable runnable, final boolean z, boolean z2) {
        AbstractRunnableC89434Fc abstractRunnableC89434Fc;
        boolean z3;
        C113865Vu c113865Vu;
        AtomicReferenceArray atomicReferenceArray;
        int i = AbstractC42541ts.A01;
        final long jNanoTime = System.nanoTime();
        if (runnable instanceof AbstractRunnableC89434Fc) {
            abstractRunnableC89434Fc = (AbstractRunnableC89434Fc) runnable;
            abstractRunnableC89434Fc.A00 = jNanoTime;
            abstractRunnableC89434Fc.A01 = z;
        } else {
            abstractRunnableC89434Fc = new AbstractRunnableC89434Fc(runnable, jNanoTime, z) { // from class: X.8RX
                public static final String __redex_internal_original_name = "TaskImpl";
                public final Runnable A00;

                {
                    super.A00 = jNanoTime;
                    this.A01 = z;
                    this.A00 = runnable;
                }

                @Override // java.lang.Runnable
                public void run() {
                    this.A00.run();
                }

                public String toString() {
                    StringBuilder sbA0k = AnonymousClass001.A0k();
                    sbA0k.append("Task[");
                    Runnable runnable2 = this.A00;
                    sbA0k.append(AnonymousClass001.A0X(runnable2));
                    sbA0k.append('@');
                    sbA0k.append(Integer.toHexString(System.identityHashCode(runnable2)));
                    sbA0k.append(", ");
                    sbA0k.append(super.A00);
                    sbA0k.append(", ");
                    boolean z4 = this.A01;
                    int i2 = AbstractC42541ts.A02;
                    sbA0k.append(z4 ? "Blocking" : "Non-blocking");
                    return C18P.A0p(sbA0k);
                }
            };
        }
        boolean z4 = abstractRunnableC89434Fc.A01;
        long jAddAndGet = z4 ? A09.addAndGet(this, 2097152L) : 0L;
        Thread threadCurrentThread = Thread.currentThread();
        C113865Vu c113865Vu2 = null;
        if (!(threadCurrentThread instanceof C113865Vu) || (c113865Vu = (C113865Vu) threadCurrentThread) == null) {
            if (!(abstractRunnableC89434Fc.A01 ? this.A05 : this.A06).A02(abstractRunnableC89434Fc)) {
                throw new RejectedExecutionException(AbstractC10760Rg.A0Z(this.A03, " was terminated"));
            }
            if (!z2) {
                z3 = c113865Vu2 != null;
            }
        } else {
            AtomicIntegerFieldUpdater atomicIntegerFieldUpdater = C113865Vu.A08;
            if (C24750yX.areEqual(c113865Vu.A07, this)) {
                c113865Vu2 = c113865Vu;
                Integer num = c113865Vu.A03;
                if (num != C0RG.A0Y && (abstractRunnableC89434Fc.A01 || num != C0RG.A01)) {
                    c113865Vu.A04 = true;
                    C113875Vv c113875Vv = c113865Vu.A06;
                    if (z2 || (abstractRunnableC89434Fc = (AbstractRunnableC89434Fc) C113875Vv.A04.getAndSet(c113875Vv, abstractRunnableC89434Fc)) != null) {
                        AtomicIntegerFieldUpdater atomicIntegerFieldUpdater2 = C113875Vv.A03;
                        if (atomicIntegerFieldUpdater2.get(c113875Vv) - C113875Vv.A02.get(c113875Vv) != 127) {
                            if (abstractRunnableC89434Fc.A01) {
                                C113875Vv.A01.incrementAndGet(c113875Vv);
                            }
                            int i2 = atomicIntegerFieldUpdater2.get(c113875Vv) & StringTreeSet.OFFSET_BASE_ENCODING;
                            while (true) {
                                atomicReferenceArray = c113875Vv.A00;
                                if (atomicReferenceArray.get(i2) == null) {
                                    break;
                                } else {
                                    Thread.yield();
                                }
                            }
                            atomicReferenceArray.lazySet(i2, abstractRunnableC89434Fc);
                            atomicIntegerFieldUpdater2.incrementAndGet(c113875Vv);
                        }
                        if (!z2) {
                        }
                    }
                }
            }
        }
        if (!z4) {
            if (z3) {
                return;
            }
            A04();
        } else {
            if (z3 || A02() || A03(jAddAndGet)) {
                return;
            }
            A02();
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:58:0x0002, code lost:
    
        continue;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void A06(C113865Vu c113865Vu, int i, int i2) {
        AtomicLongFieldUpdater atomicLongFieldUpdater = A0A;
        while (true) {
            long j = atomicLongFieldUpdater.get(this);
            int i3 = (int) (2097151 & j);
            long j2 = (2097152 + j) & (-2097152);
            if (i3 == i) {
                if (i2 == 0) {
                    C113865Vu c113865Vu2 = c113865Vu;
                    do {
                        Object obj = c113865Vu2.nextParkedWorker;
                        if (obj == A07) {
                            break;
                        }
                        if (obj == null) {
                            i3 = 0;
                            break;
                        } else {
                            c113865Vu2 = (C113865Vu) obj;
                            i3 = c113865Vu2.indexInArray;
                        }
                    } while (i3 == 0);
                } else {
                    i3 = i2;
                }
            }
            if (i3 < 0) {
                continue;
            } else if (atomicLongFieldUpdater.compareAndSet(this, j, j2 | i3)) {
                return;
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:108:0x00a9  */
    @Override // java.io.Closeable, java.lang.AutoCloseable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void close() throws InterruptedException {
        AtomicLongFieldUpdater atomicLongFieldUpdater;
        int i;
        AbstractRunnableC89434Fc abstractRunnableC89434FcA02;
        C113865Vu c113865Vu;
        if (A08.compareAndSet(this, 0, 1)) {
            Thread threadCurrentThread = Thread.currentThread();
            C113865Vu c113865Vu2 = null;
            if ((threadCurrentThread instanceof C113865Vu) && (c113865Vu = (C113865Vu) threadCurrentThread) != null) {
                AtomicIntegerFieldUpdater atomicIntegerFieldUpdater = C113865Vu.A08;
                if (C24750yX.areEqual(c113865Vu.A07, this)) {
                    c113865Vu2 = c113865Vu;
                }
            }
            C42611tz c42611tz = this.A04;
            synchronized (c42611tz) {
                atomicLongFieldUpdater = A09;
                i = (int) (atomicLongFieldUpdater.get(this) & 2097151);
            }
            if (1 <= i) {
                int i2 = 1;
                while (true) {
                    Object objA00 = c42611tz.A00(i2);
                    C24750yX.A0F(objA00);
                    C113865Vu c113865Vu3 = (C113865Vu) objA00;
                    if (c113865Vu3 != c113865Vu2) {
                        while (c113865Vu3.getState() != Thread.State.TERMINATED) {
                            LockSupport.unpark(c113865Vu3);
                            c113865Vu3.join(10000L);
                        }
                        C113875Vv c113875Vv = c113865Vu3.A06;
                        C42591tx c42591tx = this.A05;
                        Object andSet = C113875Vv.A04.getAndSet(c113875Vv, null);
                        if (andSet != null) {
                            c42591tx.A02(andSet);
                        }
                        while (true) {
                            AbstractRunnableC89434Fc abstractRunnableC89434FcA00 = C113875Vv.A00(c113875Vv);
                            if (abstractRunnableC89434FcA00 == null) {
                                break;
                            } else {
                                c42591tx.A02(abstractRunnableC89434FcA00);
                            }
                        }
                    }
                    if (i2 == i) {
                        break;
                    } else {
                        i2++;
                    }
                }
            }
            C42591tx c42591tx2 = this.A05;
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = C63402tt.A00;
            while (true) {
                C42601ty c42601ty = (C42601ty) atomicReferenceFieldUpdater.get(c42591tx2);
                if (c42601ty.A04()) {
                    break;
                } else {
                    AbstractC42711uA.A00(c42591tx2, c42601ty, C42601ty.A01(c42601ty, C42601ty.A00(c42601ty)), atomicReferenceFieldUpdater);
                }
            }
            C42591tx c42591tx3 = this.A06;
            while (true) {
                C42601ty c42601ty2 = (C42601ty) atomicReferenceFieldUpdater.get(c42591tx3);
                if (c42601ty2.A04()) {
                    break;
                } else {
                    AbstractC42711uA.A00(c42591tx3, c42601ty2, C42601ty.A01(c42601ty2, C42601ty.A00(c42601ty2)), atomicReferenceFieldUpdater);
                }
            }
            while (true) {
                if (c113865Vu2 == null) {
                    abstractRunnableC89434FcA02 = (AbstractRunnableC89434Fc) c42591tx3.A01();
                    if (abstractRunnableC89434FcA02 == null && (abstractRunnableC89434FcA02 = (AbstractRunnableC89434Fc) c42591tx2.A01()) == null) {
                        break;
                    }
                } else {
                    abstractRunnableC89434FcA02 = c113865Vu2.A02(true);
                    if (abstractRunnableC89434FcA02 != null) {
                        continue;
                    }
                }
                A01(abstractRunnableC89434FcA02);
            }
            if (c113865Vu2 != null) {
                c113865Vu2.A03(C0RG.A0Y);
            }
            A0A.set(this, 0L);
            atomicLongFieldUpdater.set(this, 0L);
        }
    }

    @Override // java.util.concurrent.Executor
    public void execute(Runnable runnable) {
        A05(runnable, false, false);
    }

    public String toString() {
        StringBuilder sbA0k;
        char c;
        ArrayList arrayListA0t = AnonymousClass001.A0t();
        C42611tz c42611tz = this.A04;
        int length = c42611tz.array.length();
        int i = 0;
        int i2 = 0;
        int i3 = 0;
        int i4 = 0;
        int i5 = 0;
        for (int i6 = 1; i6 < length; i6++) {
            C113865Vu c113865Vu = (C113865Vu) c42611tz.A00(i6);
            if (c113865Vu != null) {
                C113875Vv c113875Vv = c113865Vu.A06;
                Object obj = C113875Vv.A04.get(c113875Vv);
                int i7 = C113875Vv.A03.get(c113875Vv) - C113875Vv.A02.get(c113875Vv);
                if (obj != null) {
                    i7++;
                }
                int iIntValue = c113865Vu.A03.intValue();
                if (iIntValue != 2) {
                    if (iIntValue == 1) {
                        i2++;
                        sbA0k = AnonymousClass001.A0k();
                        sbA0k.append(i7);
                        c = 'b';
                    } else if (iIntValue == 0) {
                        i++;
                        sbA0k = AnonymousClass001.A0k();
                        sbA0k.append(i7);
                        c = 'c';
                    } else if (iIntValue == 3) {
                        i4++;
                        if (i7 > 0) {
                            sbA0k = AnonymousClass001.A0k();
                            sbA0k.append(i7);
                            c = 'd';
                        }
                    } else {
                        if (iIntValue != 4) {
                            throw C18N.A16();
                        }
                        i5++;
                    }
                    arrayListA0t.add(AnonymousClass001.A0g(sbA0k, c));
                } else {
                    i3++;
                }
            }
        }
        long j = A09.get(this);
        StringBuilder sbA0k2 = AnonymousClass001.A0k();
        sbA0k2.append(this.A03);
        sbA0k2.append('@');
        C18N.A1Q(sbA0k2, System.identityHashCode(this));
        sbA0k2.append("[Pool Size {core = ");
        int i8 = this.A00;
        sbA0k2.append(i8);
        sbA0k2.append(", max = ");
        sbA0k2.append(this.A01);
        sbA0k2.append("}, Worker States {CPU = ");
        sbA0k2.append(i);
        sbA0k2.append(", blocking = ");
        sbA0k2.append(i2);
        sbA0k2.append(", parked = ");
        sbA0k2.append(i3);
        sbA0k2.append(", dormant = ");
        sbA0k2.append(i4);
        sbA0k2.append(", terminated = ");
        sbA0k2.append(i5);
        sbA0k2.append("}, running workers queues = ");
        sbA0k2.append(arrayListA0t);
        sbA0k2.append(", global CPU queue size = ");
        sbA0k2.append(this.A06.A00());
        sbA0k2.append(", global blocking queue size = ");
        sbA0k2.append(this.A05.A00());
        sbA0k2.append(", Control State {created workers= ");
        sbA0k2.append((int) (2097151 & j));
        sbA0k2.append(", blocking tasks = ");
        sbA0k2.append((int) ((4398044413952L & j) >> 21));
        sbA0k2.append(", CPUs acquired = ");
        sbA0k2.append(i8 - ((int) ((9223367638808264704L & j) >> 42)));
        return AnonymousClass001.A0e("}]", sbA0k2);
    }
}
