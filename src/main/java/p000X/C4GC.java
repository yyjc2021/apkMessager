package p000X;

import dalvik.annotation.optimization.NeverInline;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import java.util.concurrent.atomic.AtomicLongFieldUpdater;
import java.util.concurrent.atomic.AtomicReferenceArray;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import kotlin.jvm.functions.Function3;

/* renamed from: X.4GC */
/* loaded from: classes3.dex */
public class C4GC {
    public final int A00;
    public final Function3 A01;
    public volatile /* synthetic */ int _availablePermits$volatile;
    public volatile /* synthetic */ long deqIdx$volatile;
    public volatile /* synthetic */ long enqIdx$volatile;
    public volatile /* synthetic */ Object head$volatile;
    public volatile /* synthetic */ Object tail$volatile;
    public static final /* synthetic */ AtomicReferenceFieldUpdater A05 = AtomicReferenceFieldUpdater.newUpdater(C4GC.class, Object.class, "head$volatile");
    public static final /* synthetic */ AtomicLongFieldUpdater A03 = AtomicLongFieldUpdater.newUpdater(C4GC.class, "deqIdx$volatile");
    public static final /* synthetic */ AtomicReferenceFieldUpdater A06 = AtomicReferenceFieldUpdater.newUpdater(C4GC.class, Object.class, "tail$volatile");
    public static final /* synthetic */ AtomicLongFieldUpdater A04 = AtomicLongFieldUpdater.newUpdater(C4GC.class, "enqIdx$volatile");
    public static final /* synthetic */ AtomicIntegerFieldUpdater A02 = AtomicIntegerFieldUpdater.newUpdater(C4GC.class, "_availablePermits$volatile");

    public C4GC(int i) {
        this.A00 = i;
        if (i <= 0) {
            throw AbstractC10760Rg.A03("Semaphore should have at least 1 permit, but had ", i);
        }
        C42921uY c42921uY = new C42921uY(null, 2, 0L);
        this.head$volatile = c42921uY;
        this.tail$volatile = c42921uY;
        this._availablePermits$volatile = i;
        this.A01 = new Function3() { // from class: X.4MY
            @Override // kotlin.jvm.functions.Function3
            public final Object invoke(Object obj, Object obj2, Object obj3) {
                C4GC c4gc = this.A00;
                AtomicIntegerFieldUpdater atomicIntegerFieldUpdater = C4GC.A02;
                c4gc.release();
                return C0Es.A00;
            }
        };
    }

    private final boolean A00(InterfaceC88844Cg interfaceC88844Cg) {
        Object objA00;
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = A06;
        AbstractC878247c abstractC878247c = (AbstractC878247c) atomicReferenceFieldUpdater.get(this);
        long andIncrement = A04.getAndIncrement(this);
        AnonymousClass940 anonymousClass940 = AnonymousClass940.A00;
        long j = AbstractC42931uZ.A01;
        long j2 = andIncrement / j;
        loop0: while (true) {
            objA00 = AbstractC43181uz.A00(anonymousClass940, abstractC878247c, j2);
            if (objA00 == AbstractC43181uz.A00) {
                break;
            }
            AbstractC878247c abstractC878247cA00 = AbstractC126795y8.A00(objA00);
            while (true) {
                AbstractC878247c abstractC878247c2 = (AbstractC878247c) atomicReferenceFieldUpdater.get(this);
                if (abstractC878247c2.A00 >= abstractC878247cA00.A00) {
                    break loop0;
                }
                if (abstractC878247cA00.A08()) {
                    if (AbstractC42711uA.A00(this, abstractC878247c2, abstractC878247cA00, atomicReferenceFieldUpdater)) {
                        if (abstractC878247c2.A07()) {
                            abstractC878247c2.A02();
                        }
                    } else if (abstractC878247cA00.A07()) {
                        abstractC878247cA00.A02();
                    }
                }
            }
        }
        C42921uY c42921uY = (C42921uY) AbstractC126795y8.A00(objA00);
        int i = (int) (andIncrement % j);
        AtomicReferenceArray atomicReferenceArray = c42921uY.A00;
        if (C1DV.A00(null, interfaceC88844Cg, atomicReferenceArray, i)) {
            interfaceC88844Cg.BUs(c42921uY, i);
            return true;
        }
        if (!C1DV.A00(AbstractC42931uZ.A04, AbstractC42931uZ.A05, atomicReferenceArray, i)) {
            return false;
        }
        if (interfaceC88844Cg instanceof InterfaceC89104Dm) {
            C24750yX.A0K(interfaceC88844Cg, "null cannot be cast to non-null type kotlinx.coroutines.CancellableContinuation<kotlin.Unit>");
            ((InterfaceC89104Dm) interfaceC88844Cg).CsY(C0Es.A00, this.A01);
            return true;
        }
        if (!(interfaceC88844Cg instanceof C1vB)) {
            throw C18P.A0d(interfaceC88844Cg, "unexpected: ", AnonymousClass001.A0k());
        }
        ((C1vB) interfaceC88844Cg).A01 = C0Es.A00;
        return true;
    }

    @NeverInline
    public final void A01(InterfaceC89104Dm interfaceC89104Dm) {
        while (true) {
            int andDecrement = A02.getAndDecrement(this);
            if (andDecrement <= this.A00) {
                if (andDecrement > 0) {
                    interfaceC89104Dm.CsY(C0Es.A00, this.A01);
                    return;
                } else if (A00((InterfaceC88844Cg) interfaceC89104Dm)) {
                    return;
                }
            }
        }
    }

    public final Object A3m(InterfaceC09350Kg interfaceC09350Kg) {
        int andDecrement;
        do {
            andDecrement = A02.getAndDecrement(this);
        } while (andDecrement > this.A00);
        if (andDecrement <= 0) {
            C42811uK c42811uKA00 = AbstractC43171uy.A00(C0AV.A02(interfaceC09350Kg));
            try {
                if (!A00(c42811uKA00)) {
                    A01(c42811uKA00);
                }
                Object objA0F = c42811uKA00.A0F();
                C0AY c0ay = C0AY.A02;
                if (objA0F != c0ay) {
                    objA0F = C0Es.A00;
                }
                if (objA0F == c0ay) {
                    return objA0F;
                }
            } catch (Throwable th) {
                c42811uKA00.A0I();
                throw th;
            }
        }
        return C0Es.A00;
    }

    public final void release() {
        int i;
        Object objA00;
        while (true) {
            AtomicIntegerFieldUpdater atomicIntegerFieldUpdater = A02;
            int andIncrement = atomicIntegerFieldUpdater.getAndIncrement(this);
            int i2 = this.A00;
            if (andIncrement >= i2) {
                do {
                    i = atomicIntegerFieldUpdater.get(this);
                    if (i <= i2) {
                        break;
                    }
                } while (!atomicIntegerFieldUpdater.compareAndSet(this, i, i2));
                throw C18O.A0V("The number of released permits cannot be greater than ", i2);
            }
            if (andIncrement >= 0) {
                return;
            }
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = A05;
            AbstractC878247c abstractC878247c = (AbstractC878247c) atomicReferenceFieldUpdater.get(this);
            long andIncrement2 = A03.getAndIncrement(this);
            long j = AbstractC42931uZ.A01;
            long j2 = andIncrement2 / j;
            AnonymousClass941 anonymousClass941 = AnonymousClass941.A00;
            while (true) {
                objA00 = AbstractC43181uz.A00(anonymousClass941, abstractC878247c, j2);
                if (objA00 == AbstractC43181uz.A00) {
                    break;
                }
                AbstractC878247c abstractC878247cA00 = AbstractC126795y8.A00(objA00);
                while (true) {
                    AbstractC878247c abstractC878247c2 = (AbstractC878247c) atomicReferenceFieldUpdater.get(this);
                    if (abstractC878247c2.A00 >= abstractC878247cA00.A00) {
                        break;
                    }
                    if (abstractC878247cA00.A08()) {
                        if (AbstractC42711uA.A00(this, abstractC878247c2, abstractC878247cA00, atomicReferenceFieldUpdater)) {
                            if (abstractC878247c2.A07()) {
                                abstractC878247c2.A02();
                            }
                        } else if (abstractC878247cA00.A07()) {
                            abstractC878247cA00.A02();
                        }
                    }
                }
            }
            C42921uY c42921uY = (C42921uY) AbstractC126795y8.A00(objA00);
            c42921uY.A01();
            if (((AbstractC878247c) c42921uY).A00 <= j2) {
                int i3 = (int) (andIncrement2 % j);
                C0AO c0ao = AbstractC42931uZ.A04;
                AtomicReferenceArray atomicReferenceArray = c42921uY.A00;
                Object andSet = atomicReferenceArray.getAndSet(i3, c0ao);
                if (andSet == null) {
                    int i4 = AbstractC42931uZ.A00;
                    for (int i5 = 0; i5 < i4; i5++) {
                        if (atomicReferenceArray.get(i3) == AbstractC42931uZ.A05) {
                            return;
                        }
                    }
                    if (!C1DV.A00(c0ao, AbstractC42931uZ.A02, atomicReferenceArray, i3)) {
                        return;
                    }
                } else if (andSet == AbstractC42931uZ.A03) {
                    continue;
                } else if (andSet instanceof InterfaceC89104Dm) {
                    InterfaceC89104Dm interfaceC89104Dm = (InterfaceC89104Dm) andSet;
                    if (interfaceC89104Dm.DG9(C0Es.A00, this.A01) != null) {
                        interfaceC89104Dm.AHA();
                        return;
                    }
                } else {
                    if (!(andSet instanceof C1vB)) {
                        throw C18P.A0d(andSet, "unexpected: ", AnonymousClass001.A0k());
                    }
                    if (C1vB.A00(this, C0Es.A00, (C1vB) andSet) == 0) {
                        return;
                    }
                }
            }
        }
    }
}
