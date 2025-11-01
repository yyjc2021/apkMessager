package p000X;

import com.facebook.common.dextricks.StringTreeSet;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import java.util.concurrent.atomic.AtomicLongFieldUpdater;
import java.util.concurrent.atomic.AtomicReferenceArray;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import java.util.concurrent.locks.LockSupport;

/* renamed from: X.5Vu, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C113865Vu extends Thread {
    public static final /* synthetic */ AtomicIntegerFieldUpdater A08 = AtomicIntegerFieldUpdater.newUpdater(C113865Vu.class, "workerCtl$volatile");
    public static final String __redex_internal_original_name = "CoroutineScheduler$Worker";
    public int A00;
    public long A01;
    public long A02;
    public Integer A03;
    public boolean A04;
    public final C03G A05;
    public final C113875Vv A06;
    public final /* synthetic */ ExecutorC42581tw A07;
    public volatile int indexInArray;
    public volatile Object nextParkedWorker;
    public volatile /* synthetic */ int workerCtl$volatile;

    public C113865Vu(ExecutorC42581tw executorC42581tw, int i) {
        this.A07 = executorC42581tw;
        setDaemon(true);
        setContextClassLoader(executorC42581tw.getClass().getClassLoader());
        this.A06 = new C113875Vv();
        this.A05 = new C03G();
        this.A03 = C0RG.A0N;
        this.nextParkedWorker = ExecutorC42581tw.A07;
        int iNanoTime = (int) System.nanoTime();
        this.A00 = iNanoTime == 0 ? 42 : iNanoTime;
        A01(i);
    }

    private final AbstractRunnableC89434Fc A00() {
        C42591tx c42591tx;
        int i = this.A00;
        int i2 = i ^ (i << 13);
        int i3 = i2 ^ (i2 >> 17);
        int i4 = i3 ^ (i3 << 5);
        this.A00 = i4;
        int i5 = i4 & 1;
        ExecutorC42581tw executorC42581tw = this.A07;
        if (i5 == 0) {
            AbstractRunnableC89434Fc abstractRunnableC89434Fc = (AbstractRunnableC89434Fc) executorC42581tw.A06.A01();
            if (abstractRunnableC89434Fc != null) {
                return abstractRunnableC89434Fc;
            }
            c42591tx = executorC42581tw.A05;
        } else {
            AbstractRunnableC89434Fc abstractRunnableC89434Fc2 = (AbstractRunnableC89434Fc) executorC42581tw.A05.A01();
            if (abstractRunnableC89434Fc2 != null) {
                return abstractRunnableC89434Fc2;
            }
            c42591tx = executorC42581tw.A06;
        }
        return (AbstractRunnableC89434Fc) c42591tx.A01();
    }

    private final void A01(int i) {
        setName(AbstractC10760Rg.A0k(this.A07.A03, "-worker-", i == 0 ? "TERMINATED" : String.valueOf(i)));
        this.indexInArray = i;
    }

    /* JADX WARN: Removed duplicated region for block: B:34:0x0083  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x00c3  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x00de  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final AbstractRunnableC89434Fc A02(boolean z) {
        char c;
        AbstractRunnableC89434Fc abstractRunnableC89434FcA00;
        int i;
        AbstractRunnableC89434Fc abstractRunnableC89434FcA002;
        AbstractRunnableC89434Fc abstractRunnableC89434Fc;
        long j;
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater;
        Integer num = this.A03;
        Integer num2 = C0RG.A00;
        if (num != num2) {
            ExecutorC42581tw executorC42581tw = this.A07;
            AtomicLongFieldUpdater atomicLongFieldUpdater = ExecutorC42581tw.A09;
            do {
                j = atomicLongFieldUpdater.get(executorC42581tw);
                if (((int) ((9223367638808264704L & j) >> 42)) == 0) {
                    C113875Vv c113875Vv = this.A06;
                    c = 1;
                    do {
                        atomicReferenceFieldUpdater = C113875Vv.A04;
                        abstractRunnableC89434FcA00 = (AbstractRunnableC89434Fc) atomicReferenceFieldUpdater.get(c113875Vv);
                        if (abstractRunnableC89434FcA00 == null || !abstractRunnableC89434FcA00.A01) {
                            int i2 = C113875Vv.A02.get(c113875Vv);
                            int i3 = C113875Vv.A03.get(c113875Vv);
                            while (i2 != i3) {
                                AtomicIntegerFieldUpdater atomicIntegerFieldUpdater = C113875Vv.A01;
                                if (atomicIntegerFieldUpdater.get(c113875Vv) == 0) {
                                    break;
                                }
                                i3--;
                                int i4 = i3 & StringTreeSet.OFFSET_BASE_ENCODING;
                                AtomicReferenceArray atomicReferenceArray = c113875Vv.A00;
                                AbstractRunnableC89434Fc abstractRunnableC89434Fc2 = (AbstractRunnableC89434Fc) atomicReferenceArray.get(i4);
                                if (abstractRunnableC89434Fc2 != null && abstractRunnableC89434Fc2.A01 && C1DV.A00(abstractRunnableC89434Fc2, null, atomicReferenceArray, i4)) {
                                    atomicIntegerFieldUpdater.decrementAndGet(c113875Vv);
                                    return abstractRunnableC89434Fc2;
                                }
                            }
                            abstractRunnableC89434FcA00 = (AbstractRunnableC89434Fc) executorC42581tw.A05.A01();
                            if (abstractRunnableC89434FcA00 == null) {
                                ExecutorC42581tw executorC42581tw2 = this.A07;
                                i = (int) (ExecutorC42581tw.A09.get(executorC42581tw2) & 2097151);
                                abstractRunnableC89434FcA00 = null;
                                if (i >= 2) {
                                    int i5 = this.A00;
                                    int i6 = i5 ^ (i5 << 13);
                                    int i7 = i6 ^ (i6 >> 17);
                                    int i8 = i7 ^ (i7 << 5);
                                    this.A00 = i8;
                                    int i9 = i - 1;
                                    int i10 = (i9 & i) == 0 ? i8 & i9 : (i8 & Integer.MAX_VALUE) % i;
                                    long jMin = Long.MAX_VALUE;
                                    loop3: for (int i11 = 0; i11 < i; i11++) {
                                        i10++;
                                        if (i10 > i) {
                                            i10 = 1;
                                        }
                                        C113865Vu c113865Vu = (C113865Vu) executorC42581tw2.A04.A00(i10);
                                        if (c113865Vu != null && c113865Vu != this) {
                                            C113875Vv c113875Vv2 = c113865Vu.A06;
                                            C03G c03g = this.A05;
                                            if (c == 3) {
                                                abstractRunnableC89434FcA002 = C113875Vv.A00(c113875Vv2);
                                                if (abstractRunnableC89434FcA002 != null) {
                                                    c03g.element = abstractRunnableC89434FcA002;
                                                    AbstractRunnableC89434Fc abstractRunnableC89434Fc3 = (AbstractRunnableC89434Fc) c03g.element;
                                                    c03g.element = null;
                                                    return abstractRunnableC89434Fc3;
                                                }
                                                while (true) {
                                                    AtomicReferenceFieldUpdater atomicReferenceFieldUpdater2 = C113875Vv.A04;
                                                    abstractRunnableC89434Fc = (AbstractRunnableC89434Fc) atomicReferenceFieldUpdater2.get(c113875Vv2);
                                                    if (abstractRunnableC89434Fc == null || (!abstractRunnableC89434Fc.A01 && (c & 2) == 0)) {
                                                        break;
                                                    }
                                                    long j2 = AbstractC42541ts.A04;
                                                    long jNanoTime = System.nanoTime() - abstractRunnableC89434Fc.A00;
                                                    long j3 = AbstractC42541ts.A04;
                                                    if (jNanoTime >= j3) {
                                                        if (AbstractC42711uA.A00(c113875Vv2, abstractRunnableC89434Fc, null, atomicReferenceFieldUpdater2)) {
                                                            c03g.element = abstractRunnableC89434Fc;
                                                            break loop3;
                                                        }
                                                    } else {
                                                        long j4 = j3 - jNanoTime;
                                                        if (j4 != -1) {
                                                            if (j4 > 0) {
                                                                jMin = Math.min(jMin, j4);
                                                            }
                                                        }
                                                    }
                                                }
                                            } else {
                                                int i12 = C113875Vv.A02.get(c113875Vv2);
                                                int i13 = C113875Vv.A03.get(c113875Vv2);
                                                while (i12 != i13) {
                                                    AtomicIntegerFieldUpdater atomicIntegerFieldUpdater2 = C113875Vv.A01;
                                                    if (atomicIntegerFieldUpdater2.get(c113875Vv2) != 0) {
                                                        int i14 = i12 + 1;
                                                        int i15 = i12 & StringTreeSet.OFFSET_BASE_ENCODING;
                                                        AtomicReferenceArray atomicReferenceArray2 = c113875Vv2.A00;
                                                        abstractRunnableC89434FcA002 = (AbstractRunnableC89434Fc) atomicReferenceArray2.get(i15);
                                                        if (abstractRunnableC89434FcA002 != null && abstractRunnableC89434FcA002.A01 && C1DV.A00(abstractRunnableC89434FcA002, null, atomicReferenceArray2, i15)) {
                                                            atomicIntegerFieldUpdater2.decrementAndGet(c113875Vv2);
                                                            c03g.element = abstractRunnableC89434FcA002;
                                                            break loop3;
                                                        }
                                                        i12 = i14;
                                                    }
                                                }
                                                while (true) {
                                                    AtomicReferenceFieldUpdater atomicReferenceFieldUpdater22 = C113875Vv.A04;
                                                    abstractRunnableC89434Fc = (AbstractRunnableC89434Fc) atomicReferenceFieldUpdater22.get(c113875Vv2);
                                                    if (abstractRunnableC89434Fc == null) {
                                                        continue;
                                                    }
                                                }
                                            }
                                        }
                                    }
                                    if (jMin == Long.MAX_VALUE) {
                                        jMin = 0;
                                    }
                                    this.A01 = jMin;
                                    return null;
                                }
                            }
                        }
                    } while (!AbstractC42711uA.A00(c113875Vv, abstractRunnableC89434FcA00, null, atomicReferenceFieldUpdater));
                }
            } while (!atomicLongFieldUpdater.compareAndSet(executorC42581tw, j, j - 4398046511104L));
            this.A03 = num2;
            if (!z) {
                int i16 = this.A07.A00 * 2;
                int i17 = this.A00;
                int i18 = i17 ^ (i17 << 13);
                int i19 = i18 ^ (i18 >> 17);
                int i20 = i19 ^ (i19 << 5);
                this.A00 = i20;
                int i21 = i16 - 1;
                int i22 = (i21 & i16) == 0 ? i20 & i21 : (i20 & Integer.MAX_VALUE) % i16;
                boolean z2 = false;
                if (i22 == 0) {
                    z2 = true;
                    AbstractRunnableC89434Fc abstractRunnableC89434FcA003 = A00();
                    if (abstractRunnableC89434FcA003 != null) {
                        return abstractRunnableC89434FcA003;
                    }
                }
                C113875Vv c113875Vv3 = this.A06;
                abstractRunnableC89434FcA00 = (AbstractRunnableC89434Fc) C113875Vv.A04.getAndSet(c113875Vv3, null);
                if (abstractRunnableC89434FcA00 == null) {
                    abstractRunnableC89434FcA00 = C113875Vv.A00(c113875Vv3);
                }
                if (abstractRunnableC89434FcA00 == null) {
                    if (!z2) {
                        AbstractRunnableC89434Fc abstractRunnableC89434FcA004 = A00();
                        if (abstractRunnableC89434FcA004 != null) {
                            return abstractRunnableC89434FcA004;
                        }
                    }
                    c = 3;
                    ExecutorC42581tw executorC42581tw22 = this.A07;
                    i = (int) (ExecutorC42581tw.A09.get(executorC42581tw22) & 2097151);
                    abstractRunnableC89434FcA00 = null;
                    if (i >= 2) {
                    }
                }
            }
        } else if (!z) {
        }
        return abstractRunnableC89434FcA00;
    }

    public final boolean A03(Integer num) {
        Integer num2 = this.A03;
        boolean z = false;
        if (num2 == C0RG.A00) {
            z = true;
            ExecutorC42581tw.A09.addAndGet(this.A07, 4398046511104L);
        }
        if (num2 != num) {
            this.A03 = num;
        }
        return z;
    }

    @Override // java.lang.Thread, java.lang.Runnable
    public void run() {
        long j;
        int i;
        loop0: while (true) {
            boolean z = false;
            while (true) {
                ExecutorC42581tw executorC42581tw = this.A07;
                AtomicIntegerFieldUpdater atomicIntegerFieldUpdater = ExecutorC42581tw.A08;
                if (atomicIntegerFieldUpdater.get(executorC42581tw) != 0) {
                    break loop0;
                }
                Integer num = this.A03;
                Integer num2 = C0RG.A0Y;
                if (num == num2) {
                    break loop0;
                }
                AbstractRunnableC89434Fc abstractRunnableC89434FcA02 = A02(this.A04);
                if (abstractRunnableC89434FcA02 != null) {
                    this.A01 = 0L;
                    this.A02 = 0L;
                    if (this.A03 == C0RG.A0C) {
                        this.A03 = C0RG.A01;
                    }
                    if (abstractRunnableC89434FcA02.A01) {
                        if (A03(C0RG.A01)) {
                            executorC42581tw.A04();
                        }
                        ExecutorC42581tw.A01(abstractRunnableC89434FcA02);
                        ExecutorC42581tw.A09.addAndGet(executorC42581tw, -2097152L);
                        if (this.A03 != num2) {
                            this.A03 = C0RG.A0N;
                        }
                    } else {
                        ExecutorC42581tw.A01(abstractRunnableC89434FcA02);
                    }
                } else {
                    this.A04 = false;
                    if (this.A01 == 0) {
                        Object obj = this.nextParkedWorker;
                        C0AO c0ao = ExecutorC42581tw.A07;
                        if (obj != c0ao) {
                            AtomicIntegerFieldUpdater atomicIntegerFieldUpdater2 = A08;
                            atomicIntegerFieldUpdater2.set(this, -1);
                            while (this.nextParkedWorker != c0ao && atomicIntegerFieldUpdater2.get(this) == -1 && atomicIntegerFieldUpdater.get(executorC42581tw) == 0 && this.A03 != num2) {
                                A03(C0RG.A0C);
                                Thread.interrupted();
                                if (this.A02 == 0) {
                                    this.A02 = System.nanoTime() + executorC42581tw.A02;
                                }
                                LockSupport.parkNanos(executorC42581tw.A02);
                                if (System.nanoTime() - this.A02 >= 0) {
                                    this.A02 = 0L;
                                    C42611tz c42611tz = executorC42581tw.A04;
                                    synchronized (c42611tz) {
                                        if (atomicIntegerFieldUpdater.get(executorC42581tw) == 0) {
                                            AtomicLongFieldUpdater atomicLongFieldUpdater = ExecutorC42581tw.A09;
                                            if (((int) (atomicLongFieldUpdater.get(executorC42581tw) & 2097151)) > executorC42581tw.A00 && atomicIntegerFieldUpdater2.compareAndSet(this, -1, 1)) {
                                                int i2 = this.indexInArray;
                                                A01(0);
                                                executorC42581tw.A06(this, i2, 0);
                                                int andDecrement = (int) (2097151 & atomicLongFieldUpdater.getAndDecrement(executorC42581tw));
                                                if (andDecrement != i2) {
                                                    Object objA00 = c42611tz.A00(andDecrement);
                                                    C24750yX.A0F(objA00);
                                                    C113865Vu c113865Vu = (C113865Vu) objA00;
                                                    c42611tz.A01(i2, c113865Vu);
                                                    c113865Vu.A01(i2);
                                                    executorC42581tw.A06(c113865Vu, andDecrement, i2);
                                                }
                                                c42611tz.A01(andDecrement, null);
                                                this.A03 = num2;
                                            }
                                        }
                                    }
                                }
                            }
                        } else if (this.nextParkedWorker == c0ao) {
                            AtomicLongFieldUpdater atomicLongFieldUpdater2 = ExecutorC42581tw.A0A;
                            do {
                                j = atomicLongFieldUpdater2.get(executorC42581tw);
                                i = this.indexInArray;
                                this.nextParkedWorker = executorC42581tw.A04.A00((int) (2097151 & j));
                            } while (!atomicLongFieldUpdater2.compareAndSet(executorC42581tw, j, ((2097152 + j) & (-2097152)) | i));
                        }
                    } else {
                        if (z) {
                            A03(C0RG.A0C);
                            Thread.interrupted();
                            LockSupport.parkNanos(this.A01);
                            this.A01 = 0L;
                            break;
                        }
                        z = true;
                    }
                }
            }
        }
        A03(C0RG.A0Y);
    }
}
