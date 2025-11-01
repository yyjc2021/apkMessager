package p000X;

import java.util.Arrays;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import java.util.concurrent.locks.LockSupport;

/* renamed from: X.1uI, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public abstract class AbstractC42791uI extends AbstractC88484Ai implements InterfaceC22154Age {
    public volatile /* synthetic */ Object _delayed$volatile;
    public volatile /* synthetic */ int _isCompleted$volatile = 0;
    public volatile /* synthetic */ Object _queue$volatile;
    public static final /* synthetic */ AtomicReferenceFieldUpdater A02 = AtomicReferenceFieldUpdater.newUpdater(AbstractC42791uI.class, Object.class, "_queue$volatile");
    public static final /* synthetic */ AtomicReferenceFieldUpdater A01 = AtomicReferenceFieldUpdater.newUpdater(AbstractC42791uI.class, Object.class, "_delayed$volatile");
    public static final /* synthetic */ AtomicIntegerFieldUpdater A00 = AtomicIntegerFieldUpdater.newUpdater(AbstractC42791uI.class, "_isCompleted$volatile");

    private final void A00() {
        InterfaceC75503dA interfaceC75503dAA03;
        C102954rN c102954rN = (C102954rN) A01.get(this);
        if (c102954rN == null || C102954rN.A01.get(c102954rN) == 0) {
            return;
        }
        long jNanoTime = System.nanoTime();
        do {
            synchronized (c102954rN) {
                InterfaceC75503dA[] interfaceC75503dAArr = c102954rN.A00;
                InterfaceC75503dA interfaceC75503dA = interfaceC75503dAArr != null ? interfaceC75503dAArr[0] : null;
                interfaceC75503dAA03 = null;
                if (interfaceC75503dA != null) {
                    AbstractRunnableC64402vu abstractRunnableC64402vu = (AbstractRunnableC64402vu) interfaceC75503dA;
                    if (jNanoTime - abstractRunnableC64402vu.A01 >= 0 && A01(abstractRunnableC64402vu)) {
                        interfaceC75503dAA03 = c102954rN.A03(0);
                    }
                }
            }
        } while (interfaceC75503dAA03 != null);
    }

    /* JADX WARN: Code restructure failed: missing block: B:12:0x001d, code lost:
    
        return true;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private final boolean A01(Runnable runnable) {
        boolean zA00;
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = A02;
        while (true) {
            Object obj = atomicReferenceFieldUpdater.get(this);
            if (A00.get(this) != 0) {
                break;
            }
            if (obj != null) {
                if (!(obj instanceof C42601ty)) {
                    if (obj == C4rO.A00) {
                        break;
                    }
                    C42601ty c42601ty = new C42601ty(8, true);
                    c42601ty.A02(obj);
                    c42601ty.A02(runnable);
                    zA00 = AbstractC42711uA.A00(this, obj, c42601ty, atomicReferenceFieldUpdater);
                } else {
                    C42601ty c42601ty2 = (C42601ty) obj;
                    int iA02 = c42601ty2.A02(runnable);
                    if (iA02 == 0) {
                        break;
                    }
                    if (iA02 != 1) {
                        break;
                    }
                    AbstractC42711uA.A00(this, obj, C42601ty.A01(c42601ty2, C42601ty.A00(c42601ty2)), atomicReferenceFieldUpdater);
                }
            } else {
                zA00 = AbstractC42711uA.A00(this, null, runnable, atomicReferenceFieldUpdater);
            }
            if (zA00) {
                break;
            }
        }
        return false;
    }

    /* JADX WARN: Code restructure failed: missing block: B:30:0x0075, code lost:
    
        if (((int) ((1073741823 & r4) >> 0)) == ((int) ((r4 & 1152921503533105152L) >> 30))) goto L31;
     */
    @Override // p000X.AbstractC42781uH
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public long A05() {
        InterfaceC75503dA interfaceC75503dA;
        Runnable runnable;
        if (!A04()) {
            A00();
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = A02;
            while (true) {
                Object obj = atomicReferenceFieldUpdater.get(this);
                if (obj == null) {
                    break;
                }
                if (obj instanceof C42601ty) {
                    C42601ty c42601ty = (C42601ty) obj;
                    Object objA03 = c42601ty.A03();
                    if (objA03 != C42601ty.A04) {
                        runnable = (Runnable) objA03;
                        break;
                    }
                    AbstractC42711uA.A00(this, obj, C42601ty.A01(c42601ty, C42601ty.A00(c42601ty)), atomicReferenceFieldUpdater);
                } else {
                    if (obj == C4rO.A00) {
                        break;
                    }
                    if (AbstractC42711uA.A00(this, obj, null, atomicReferenceFieldUpdater)) {
                        runnable = (Runnable) obj;
                        break;
                    }
                }
            }
            if (runnable != null) {
                runnable.run();
            } else {
                C06E c06e = this.A01;
                long jNanoTime = Long.MAX_VALUE;
                if (c06e == null || c06e.isEmpty()) {
                    Object obj2 = atomicReferenceFieldUpdater.get(this);
                    if (obj2 == null) {
                        C102954rN c102954rN = (C102954rN) A01.get(this);
                        if (c102954rN != null) {
                            synchronized (c102954rN) {
                                InterfaceC75503dA[] interfaceC75503dAArr = c102954rN.A00;
                                interfaceC75503dA = interfaceC75503dAArr != null ? interfaceC75503dAArr[0] : null;
                            }
                            AbstractRunnableC64402vu abstractRunnableC64402vu = (AbstractRunnableC64402vu) interfaceC75503dA;
                            if (abstractRunnableC64402vu != null) {
                                jNanoTime = abstractRunnableC64402vu.A01 - System.nanoTime();
                                if (jNanoTime < 0) {
                                    return 0L;
                                }
                            }
                        }
                    } else if (obj2 instanceof C42601ty) {
                        long j = C42601ty.A05.get(obj2);
                    } else if (obj2 == C4rO.A00) {
                    }
                    return jNanoTime;
                }
            }
        }
        return 0L;
    }

    @Override // p000X.AbstractC42781uH
    public void A06() {
        boolean zA00;
        InterfaceC75503dA interfaceC75503dAA03;
        AbstractC42771uG.A00.set(null);
        A00.set(this, 1);
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = A02;
        while (true) {
            Object obj = atomicReferenceFieldUpdater.get(this);
            if (obj != null) {
                if (!(obj instanceof C42601ty)) {
                    if (obj == C4rO.A00) {
                        break;
                    }
                    C42601ty c42601ty = new C42601ty(8, true);
                    c42601ty.A02(obj);
                    zA00 = AbstractC42711uA.A00(this, obj, c42601ty, atomicReferenceFieldUpdater);
                } else {
                    ((C42601ty) obj).A04();
                    break;
                }
            } else {
                zA00 = AbstractC42711uA.A00(this, null, C4rO.A00, atomicReferenceFieldUpdater);
            }
            if (zA00) {
                break;
            }
        }
        while (A05() <= 0) {
        }
        long jNanoTime = System.nanoTime();
        while (true) {
            C102954rN c102954rN = (C102954rN) A01.get(this);
            if (c102954rN == null) {
                return;
            }
            synchronized (c102954rN) {
                interfaceC75503dAA03 = C102954rN.A01.get(c102954rN) > 0 ? c102954rN.A03(0) : null;
            }
            AbstractRunnableC64402vu abstractRunnableC64402vu = (AbstractRunnableC64402vu) interfaceC75503dAA03;
            if (abstractRunnableC64402vu == null) {
                return;
            } else {
                A08(abstractRunnableC64402vu, jNanoTime);
            }
        }
    }

    public void A09(Runnable runnable) {
        A00();
        if (!A01(runnable)) {
            RunnableC119325ju.A00.A09(runnable);
            return;
        }
        Thread threadA07 = A07();
        if (Thread.currentThread() != threadA07) {
            LockSupport.unpark(threadA07);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:33:0x0061 A[Catch: all -> 0x00d9, PHI: r14
      0x0061: PHI (r14v1 long) = (r14v0 long), (r14v2 long) binds: [B:27:0x004e, B:32:0x005f] A[DONT_GENERATE, DONT_INLINE], TryCatch #0 {, blocks: (B:17:0x0037, B:19:0x003b, B:20:0x003e, B:28:0x0050, B:31:0x0059, B:34:0x0064, B:36:0x006b, B:37:0x006d, B:39:0x0071, B:41:0x0077, B:42:0x007c, B:43:0x008f, B:45:0x0098, B:64:0x00d2, B:65:0x00d8, B:33:0x0061), top: B:75:0x0037, outer: #1 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void A0A(AbstractRunnableC64402vu abstractRunnableC64402vu, long j) {
        long j2;
        InterfaceC75503dA interfaceC75503dA;
        Thread threadA07;
        AtomicIntegerFieldUpdater atomicIntegerFieldUpdater = A00;
        if (atomicIntegerFieldUpdater.get(this) == 0) {
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = A01;
            C119345jw c119345jw = (C119345jw) atomicReferenceFieldUpdater.get(this);
            if (c119345jw == null) {
                C119345jw c119345jw2 = new C119345jw();
                c119345jw2.A00 = j;
                AbstractC42711uA.A00(this, null, c119345jw2, atomicReferenceFieldUpdater);
                Object obj = atomicReferenceFieldUpdater.get(this);
                if (obj == null) {
                    C24750yX.A08();
                    throw C0RU.createAndThrow();
                }
                c119345jw = (C119345jw) obj;
            }
            synchronized (abstractRunnableC64402vu) {
                Object obj2 = abstractRunnableC64402vu._heap;
                C0AO c0ao = C4rO.A01;
                if (obj2 == c0ao) {
                    return;
                }
                synchronized (c119345jw) {
                    InterfaceC75503dA[] interfaceC75503dAArr = ((C102954rN) c119345jw).A00;
                    AbstractRunnableC64402vu abstractRunnableC64402vu2 = (AbstractRunnableC64402vu) (interfaceC75503dAArr != null ? interfaceC75503dAArr[0] : null);
                    if (atomicIntegerFieldUpdater.get(this) == 0) {
                        if (abstractRunnableC64402vu2 != null) {
                            long j3 = abstractRunnableC64402vu2.A01;
                            if (j3 - j < 0) {
                                j = j3;
                            }
                            j2 = c119345jw.A00;
                            if (j - j2 > 0) {
                                c119345jw.A00 = j;
                                j2 = j;
                            }
                        }
                        if (abstractRunnableC64402vu.A01 - j2 < 0) {
                            abstractRunnableC64402vu.A01 = j2;
                        }
                        if (abstractRunnableC64402vu._heap == c0ao) {
                            throw AnonymousClass001.A0L("Failed requirement.");
                        }
                        abstractRunnableC64402vu._heap = c119345jw;
                        InterfaceC75503dA[] interfaceC75503dAArr2 = ((C102954rN) c119345jw).A00;
                        if (interfaceC75503dAArr2 == null) {
                            interfaceC75503dAArr2 = new InterfaceC75503dA[4];
                            ((C102954rN) c119345jw).A00 = interfaceC75503dAArr2;
                        } else {
                            AtomicIntegerFieldUpdater atomicIntegerFieldUpdater2 = C102954rN.A01;
                            if (atomicIntegerFieldUpdater2.get(c119345jw) >= interfaceC75503dAArr2.length) {
                                Object[] objArrCopyOf = Arrays.copyOf(interfaceC75503dAArr2, atomicIntegerFieldUpdater2.get(c119345jw) * 2);
                                C24750yX.A0C(objArrCopyOf);
                                interfaceC75503dAArr2 = (InterfaceC75503dA[]) objArrCopyOf;
                                ((C102954rN) c119345jw).A00 = interfaceC75503dAArr2;
                            }
                        }
                        AtomicIntegerFieldUpdater atomicIntegerFieldUpdater3 = C102954rN.A01;
                        int i = atomicIntegerFieldUpdater3.get(c119345jw);
                        atomicIntegerFieldUpdater3.set(c119345jw, i + 1);
                        interfaceC75503dAArr2[i] = abstractRunnableC64402vu;
                        abstractRunnableC64402vu.A00 = i;
                        C102954rN.A02(c119345jw, i);
                        C102954rN c102954rN = (C102954rN) atomicReferenceFieldUpdater.get(this);
                        if (c102954rN != null) {
                            synchronized (c102954rN) {
                                InterfaceC75503dA[] interfaceC75503dAArr3 = c102954rN.A00;
                                interfaceC75503dA = interfaceC75503dAArr3 != null ? interfaceC75503dAArr3[0] : null;
                            }
                            if (interfaceC75503dA != abstractRunnableC64402vu || Thread.currentThread() == (threadA07 = A07())) {
                                return;
                            }
                            LockSupport.unpark(threadA07);
                            return;
                        }
                        return;
                    }
                }
            }
        }
        A08(abstractRunnableC64402vu, j);
    }

    public boolean A0B() {
        Object obj;
        C06E c06e = this.A01;
        if ((c06e != null ? c06e.isEmpty() : true) && ((obj = A01.get(this)) == null || C102954rN.A01.get(obj) == 0)) {
            Object obj2 = A02.get(this);
            if (obj2 != null) {
                if (obj2 instanceof C42601ty) {
                    long j = C42601ty.A05.get(obj2);
                    if (((int) ((1073741823 & j) >> 0)) != ((int) ((j & 1152921503533105152L) >> 30))) {
                        return false;
                    }
                } else if (obj2 == C4rO.A00) {
                }
            }
            return true;
        }
        return false;
    }

    @Override // p000X.InterfaceC22154Age
    public InterfaceC76093eU BUw(Runnable runnable, InterfaceC09530Lf interfaceC09530Lf, long j) {
        return AbstractC119315jt.A00.BUw(runnable, interfaceC09530Lf, j);
    }

    @Override // p000X.InterfaceC22154Age
    public void Cu4(final InterfaceC89104Dm interfaceC89104Dm, long j) {
        long j2 = 0;
        if (j > 0) {
            if (j >= 9223372036854L) {
                return;
            }
            j2 = 1000000 * j;
            if (j2 >= 4611686018427387903L) {
                return;
            }
        }
        long jNanoTime = System.nanoTime();
        final long j3 = j2 + jNanoTime;
        AbstractRunnableC64402vu abstractRunnableC64402vu = new AbstractRunnableC64402vu(interfaceC89104Dm, this, j3) { // from class: X.8ml
            public static final String __redex_internal_original_name = "EventLoopImplBase$DelayedResumeTask";
            public final InterfaceC89104Dm A00;
            public final /* synthetic */ AbstractC42791uI A01;

            {
                this.A01 = this;
                super.A01 = j3;
                super.A00 = -1;
                this.A00 = interfaceC89104Dm;
            }

            @Override // java.lang.Runnable
            public void run() {
                this.A00.Csd(C0Es.A00, this.A01);
            }

            @Override // p000X.AbstractRunnableC64402vu
            public String toString() {
                StringBuilder sbA0k = AnonymousClass001.A0k();
                sbA0k.append(super.toString());
                return AnonymousClass001.A0b(this.A00, sbA0k);
            }
        };
        A0A(abstractRunnableC64402vu, jNanoTime);
        AbstractC43171uy.A02(interfaceC89104Dm, abstractRunnableC64402vu);
    }

    @Override // p000X.AbstractC63382tr
    public final void dispatch(InterfaceC09530Lf interfaceC09530Lf, Runnable runnable) {
        A09(runnable);
    }
}
