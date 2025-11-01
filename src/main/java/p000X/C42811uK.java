package p000X;

import com.facebook.media.attachment.Kaleidoscope;
import dalvik.annotation.optimization.NeverInline;
import java.util.concurrent.CancellationException;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;

/* renamed from: X.1uK */
/* loaded from: classes2.dex */
public class C42811uK extends C4GW implements InterfaceC89104Dm, InterfaceC88844Cg, C0Mb {
    public static final String __redex_internal_original_name = "CancellableContinuationImpl";
    public final InterfaceC09350Kg A00;
    public final InterfaceC09530Lf A01;
    public volatile /* synthetic */ int _decisionAndIndex$volatile;
    public volatile /* synthetic */ Object _parentHandle$volatile;
    public volatile /* synthetic */ Object _state$volatile;
    public static final /* synthetic */ AtomicIntegerFieldUpdater A02 = AtomicIntegerFieldUpdater.newUpdater(C42811uK.class, "_decisionAndIndex$volatile");
    public static final /* synthetic */ AtomicReferenceFieldUpdater A04 = AtomicReferenceFieldUpdater.newUpdater(C42811uK.class, Object.class, "_state$volatile");
    public static final /* synthetic */ AtomicReferenceFieldUpdater A03 = AtomicReferenceFieldUpdater.newUpdater(C42811uK.class, Object.class, "_parentHandle$volatile");

    public C42811uK(int i, InterfaceC09350Kg interfaceC09350Kg) {
        ((C4GW) this).A00 = i;
        this.A00 = interfaceC09350Kg;
        this.A01 = interfaceC09350Kg.getContext();
        this._decisionAndIndex$volatile = 536870911;
        this._state$volatile = C42881uU.A00;
    }

    public static final Object A00(Object obj, Function3 function3, InterfaceC88474Ah interfaceC88474Ah, int i) {
        if ((obj instanceof C42821uL) || (!(i == 1 || i == 2) || (function3 == null && !(interfaceC88474Ah instanceof InterfaceC76783hN)))) {
            return obj;
        }
        return new C43291vI(obj, null, null, function3, interfaceC88474Ah instanceof InterfaceC76783hN ? (InterfaceC76783hN) interfaceC88474Ah : null);
    }

    private final InterfaceC76093eU A01() {
        InterfaceC880948m interfaceC880948m = (InterfaceC880948m) this.A01.get(InterfaceC880948m.A00);
        if (interfaceC880948m == null) {
            return null;
        }
        InterfaceC76093eU interfaceC76093eUA01 = AbstractC42901uW.A01(interfaceC880948m, new C4MX(this) { // from class: X.1uV
            public final C42811uK A00;

            public C42891uV(C42811uK this) {
                this.A00 = this;
            }

            /* JADX WARN: Removed duplicated region for block: B:65:0x0044  */
            @Override // p000X.C4MX
            /*
                Code decompiled incorrectly, please refer to instructions dump.
            */
            public void A06(Throwable th) {
                Throwable thAdu;
                C42811uK c42811uK = this.A00;
                AbstractC879847y abstractC879847yA05 = super.A00;
                if (abstractC879847yA05 == null) {
                    abstractC879847yA05 = A05();
                }
                if (c42811uK instanceof C2C9) {
                    Object obj = AbstractC879847y.A01.get(((C2C9) c42811uK).A00);
                    if (!(obj instanceof C42991ug) || (thAdu = (Throwable) C42991ug.A03.get(obj)) == null) {
                        thAdu = obj instanceof C42821uL ? ((C42821uL) obj).A00 : abstractC879847yA05.Adu();
                    }
                }
                if (C42811uK.A08(c42811uK)) {
                    InterfaceC09350Kg interfaceC09350Kg = c42811uK.A00;
                    if (interfaceC09350Kg == null) {
                        C24750yX.A0K(interfaceC09350Kg, "null cannot be cast to non-null type kotlinx.coroutines.internal.DispatchedContinuation<*>");
                        throw C0RU.createAndThrow();
                    }
                    AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = C42731uC.A04;
                    while (true) {
                        Object obj2 = atomicReferenceFieldUpdater.get(interfaceC09350Kg);
                        C0AO c0ao = AbstractC42741uD.A00;
                        if (C24750yX.areEqual(obj2, c0ao)) {
                            if (AbstractC42711uA.A00(interfaceC09350Kg, c0ao, thAdu, atomicReferenceFieldUpdater)) {
                                return;
                            }
                        } else {
                            if (obj2 instanceof Throwable) {
                                return;
                            }
                            if (AbstractC42711uA.A00(interfaceC09350Kg, obj2, null, atomicReferenceFieldUpdater)) {
                                break;
                            }
                        }
                    }
                }
                c42811uK.ADx(thAdu);
                if (C42811uK.A08(c42811uK)) {
                    return;
                }
                c42811uK.A0H();
            }

            @Override // p000X.C4MX
            public boolean A07() {
                return true;
            }
        }, true);
        AbstractC42711uA.A00(this, null, interfaceC76093eUA01, A03);
        return interfaceC76093eUA01;
    }

    public static final C0AO A02(Object obj, Function3 function3, C42811uK c42811uK) {
        Object obj2;
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = A04;
        do {
            obj2 = atomicReferenceFieldUpdater.get(c42811uK);
            if (!(obj2 instanceof InterfaceC88474Ah)) {
                return null;
            }
        } while (!AbstractC42711uA.A00(c42811uK, obj2, A00(obj, function3, (InterfaceC88474Ah) obj2, ((C4GW) c42811uK).A00), atomicReferenceFieldUpdater));
        if (!A08(c42811uK)) {
            c42811uK.A0H();
        }
        return C1vE.A00;
    }

    private final void A03(Object obj, Function3 function3, int i) {
        Object obj2;
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = A04;
        do {
            obj2 = atomicReferenceFieldUpdater.get(this);
            if (!(obj2 instanceof InterfaceC88474Ah)) {
                if (obj2 instanceof C77003ho) {
                    C42821uL c42821uL = (C42821uL) obj2;
                    if (C77003ho.A00.compareAndSet(c42821uL, 0, 1)) {
                        if (function3 != null) {
                            A0J(obj, c42821uL.A00, function3);
                            return;
                        }
                        return;
                    }
                }
                throw C18P.A0d(obj, "Already resumed, but proposed with update ", AnonymousClass001.A0k());
            }
        } while (!AbstractC42711uA.A00(this, obj2, A00(obj, function3, (InterfaceC88474Ah) obj2, i), atomicReferenceFieldUpdater));
        if (!A08(this)) {
            A0H();
        }
        A06(this, i);
    }

    public static final void A04(Object obj, C42811uK c42811uK) {
        C43291vI c43291vI;
        boolean zA00;
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = A04;
        do {
            Object obj2 = atomicReferenceFieldUpdater.get(c42811uK);
            if (!(obj2 instanceof C42881uU)) {
                if (!(obj2 instanceof InterfaceC76783hN) && !(obj2 instanceof AbstractC878247c)) {
                    if (obj2 instanceof C42821uL) {
                        C42821uL c42821uL = (C42821uL) obj2;
                        if (C42821uL.A01.compareAndSet(c42821uL, 0, 1)) {
                            if (obj2 instanceof C77003ho) {
                                Throwable th = c42821uL != null ? c42821uL.A00 : null;
                                if (obj instanceof InterfaceC76783hN) {
                                    c42811uK.A0K(th, (InterfaceC76783hN) obj);
                                    return;
                                } else {
                                    C24750yX.A0K(obj, "null cannot be cast to non-null type kotlinx.coroutines.internal.Segment<*>");
                                    c42811uK.A07((AbstractC878247c) obj);
                                    return;
                                }
                            }
                            return;
                        }
                    } else {
                        if (obj2 instanceof C43291vI) {
                            C43291vI c43291vI2 = (C43291vI) obj2;
                            if (c43291vI2.A04 == null) {
                                if (obj instanceof AbstractC878247c) {
                                    return;
                                }
                                C24750yX.A0K(obj, "null cannot be cast to non-null type kotlinx.coroutines.CancelHandler");
                                Throwable th2 = c43291vI2.A02;
                                if (th2 != null) {
                                    c42811uK.A0K(th2, (InterfaceC76783hN) obj);
                                    return;
                                } else {
                                    c43291vI = new C43291vI(c43291vI2.A01, c43291vI2.A00, th2, c43291vI2.A03, (InterfaceC76783hN) obj);
                                }
                            }
                        } else {
                            if (obj instanceof AbstractC878247c) {
                                return;
                            }
                            C24750yX.A0K(obj, "null cannot be cast to non-null type kotlinx.coroutines.CancelHandler");
                            c43291vI = new C43291vI(obj2, null, null, null, (InterfaceC76783hN) obj);
                        }
                        zA00 = AbstractC42711uA.A00(c42811uK, obj2, c43291vI, atomicReferenceFieldUpdater);
                    }
                }
                StringBuilder sbA0k = AnonymousClass001.A0k();
                sbA0k.append("It's prohibited to register multiple handlers, tried to register ");
                sbA0k.append(obj);
                throw C18P.A0d(obj2, ", already has ", sbA0k);
            }
            zA00 = AbstractC42711uA.A00(c42811uK, obj2, obj, atomicReferenceFieldUpdater);
        } while (!zA00);
    }

    public static final void A05(InterfaceC09350Kg interfaceC09350Kg, C4GW c4gw, boolean z) {
        Object objA0A = c4gw.A0A();
        Throwable thA0C = c4gw.A0C(objA0A);
        Object c0ak = thA0C != null ? new C0AK(thA0C) : c4gw.A0B(objA0A);
        if (!z) {
            interfaceC09350Kg.resumeWith(c0ak);
            return;
        }
        if (interfaceC09350Kg == null) {
            C24750yX.A0K(interfaceC09350Kg, "null cannot be cast to non-null type kotlinx.coroutines.internal.DispatchedContinuation<T of kotlinx.coroutines.DispatchedTaskKt.resume>");
            throw C0RU.createAndThrow();
        }
        C42731uC c42731uC = (C42731uC) interfaceC09350Kg;
        InterfaceC09350Kg interfaceC09350Kg2 = c42731uC.A02;
        Object obj = c42731uC.A01;
        InterfaceC09530Lf context = interfaceC09350Kg2.getContext();
        Object objA00 = AbstractC42751uE.A00(obj, context);
        C0AO c0ao = AbstractC42751uE.A00;
        C42871uS c42871uSA03 = objA00 != c0ao ? AbstractC42691u8.A03(objA00, interfaceC09350Kg2, context) : null;
        try {
            interfaceC09350Kg2.resumeWith(c0ak);
            if ((c42871uSA03 == null || c42871uSA03.A0b()) && objA00 != c0ao) {
                AbstractC42751uE.A02(objA00, context);
            }
        } finally {
        }
    }

    public static final void A06(C42811uK c42811uK, int i) {
        int i2;
        AtomicIntegerFieldUpdater atomicIntegerFieldUpdater = A02;
        do {
            i2 = atomicIntegerFieldUpdater.get(c42811uK);
            int i3 = i2 >> 29;
            if (i3 != 0) {
                if (i3 != 1) {
                    throw AnonymousClass001.A0P(AnonymousClass000.A00(167));
                }
                InterfaceC09350Kg interfaceC09350KgA0D = c42811uK.A0D();
                boolean z = true;
                if (i != 4) {
                    z = false;
                    if (interfaceC09350KgA0D instanceof C42731uC) {
                        boolean z2 = true;
                        if (i != 1 && i != 2) {
                            z2 = false;
                        }
                        int i4 = ((C4GW) c42811uK).A00;
                        boolean z3 = true;
                        if (i4 != 1 && i4 != 2) {
                            z3 = false;
                        }
                        if (z2 == z3) {
                            C42731uC c42731uC = (C42731uC) interfaceC09350KgA0D;
                            AbstractC63382tr abstractC63382tr = c42731uC.A03;
                            InterfaceC09530Lf context = c42731uC.A02.getContext();
                            if (abstractC63382tr.isDispatchNeeded(context)) {
                                abstractC63382tr.dispatch(context, c42811uK);
                                return;
                            }
                            AbstractC42781uH abstractC42781uHA00 = AbstractC42771uG.A00();
                            long j = abstractC42781uHA00.A00;
                            if (j >= 4294967296L) {
                                abstractC42781uHA00.A02(c42811uK);
                                return;
                            }
                            abstractC42781uHA00.A00 = j + 4294967296L;
                            try {
                                A05(interfaceC09350KgA0D, c42811uK, true);
                                do {
                                } while (abstractC42781uHA00.A04());
                            } finally {
                                try {
                                    return;
                                } finally {
                                }
                            }
                            return;
                        }
                    }
                }
                A05(interfaceC09350KgA0D, c42811uK, z);
                return;
            }
        } while (!atomicIntegerFieldUpdater.compareAndSet(c42811uK, i2, Kaleidoscope.KS_CLASSIFY_ALLOW_STREAMING + (536870911 & i2)));
    }

    private final void A07(AbstractC878247c abstractC878247c) {
        int i = A02.get(this) & 536870911;
        if (i == 536870911) {
            throw AnonymousClass001.A0P("The index for Segment.onCancellation(..) is broken");
        }
        try {
            abstractC878247c.A06(i);
        } catch (Throwable th) {
            AbstractC47458MiS.A00(this.A01, new C4YJ(AnonymousClass001.A0Z(this, "Exception in invokeOnCancellation handler for ", AnonymousClass001.A0k()), th));
        }
    }

    public static final boolean A08(C42811uK c42811uK) {
        if (((C4GW) c42811uK).A00 != 2) {
            return false;
        }
        InterfaceC09350Kg interfaceC09350Kg = c42811uK.A00;
        if (interfaceC09350Kg != null) {
            return C42731uC.A04.get(interfaceC09350Kg) != null;
        }
        C24750yX.A0K(interfaceC09350Kg, "null cannot be cast to non-null type kotlinx.coroutines.internal.DispatchedContinuation<*>");
        throw C0RU.createAndThrow();
    }

    @NeverInline
    private final void A0J(Object obj, Throwable th, Function3 function3) {
        try {
            function3.invoke(th, obj, this.A01);
        } catch (Throwable th2) {
            AbstractC47458MiS.A00(this.A01, new C4YJ(AnonymousClass001.A0Z(this, "Exception in resume onCancellation handler for ", AnonymousClass001.A0k()), th2));
        }
    }

    @NeverInline
    private final void A0K(Throwable th, InterfaceC76783hN interfaceC76783hN) {
        try {
            interfaceC76783hN.BUl(th);
        } catch (Throwable th2) {
            AbstractC47458MiS.A00(this.A01, new C4YJ(AnonymousClass001.A0Z(this, "Exception in invokeOnCancellation handler for ", AnonymousClass001.A0k()), th2));
        }
    }

    @Override // p000X.C4GW
    public Object A0A() {
        return A04.get(this);
    }

    @Override // p000X.C4GW
    public Object A0B(Object obj) {
        return obj instanceof C43291vI ? ((C43291vI) obj).A01 : obj;
    }

    @Override // p000X.C4GW
    public Throwable A0C(Object obj) {
        Throwable thA0C = super.A0C(obj);
        if (thA0C == null) {
            return null;
        }
        return thA0C;
    }

    @Override // p000X.C4GW
    public final InterfaceC09350Kg A0D() {
        return this.A00;
    }

    @Override // p000X.C4GW
    public void A0E(Throwable th) {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = A04;
        while (true) {
            Object obj = atomicReferenceFieldUpdater.get(this);
            if (obj instanceof InterfaceC88474Ah) {
                throw AnonymousClass001.A0P("Not completed");
            }
            if (obj instanceof C42821uL) {
                return;
            }
            if (obj instanceof C43291vI) {
                C43291vI c43291vI = (C43291vI) obj;
                if (c43291vI.A02 != null) {
                    throw AnonymousClass001.A0P("Must be called at most once");
                }
                Object obj2 = c43291vI.A01;
                InterfaceC76783hN interfaceC76783hN = c43291vI.A04;
                Function3 function3 = c43291vI.A03;
                if (AbstractC42711uA.A00(this, obj, new C43291vI(obj2, c43291vI.A00, th, function3, interfaceC76783hN), atomicReferenceFieldUpdater)) {
                    if (interfaceC76783hN != null) {
                        A0K(th, interfaceC76783hN);
                    }
                    if (function3 != null) {
                        A0J(obj2, th, function3);
                        return;
                    }
                    return;
                }
            } else if (AbstractC42711uA.A00(this, obj, new C43291vI(obj, null, th, null, null), atomicReferenceFieldUpdater)) {
                return;
            }
        }
    }

    public final Object A0F() {
        int i;
        InterfaceC880948m interfaceC880948m;
        boolean zA08 = A08(this);
        AtomicIntegerFieldUpdater atomicIntegerFieldUpdater = A02;
        do {
            i = atomicIntegerFieldUpdater.get(this);
            int i2 = i >> 29;
            if (i2 != 0) {
                if (i2 != 2) {
                    throw AnonymousClass001.A0P("Already suspended");
                }
                if (zA08) {
                    A0I();
                }
                Object obj = A04.get(this);
                if (obj instanceof C42821uL) {
                    throw ((C42821uL) obj).A00;
                }
                int i3 = ((C4GW) this).A00;
                if ((i3 != 1 && i3 != 2) || (interfaceC880948m = (InterfaceC880948m) this.A01.get(InterfaceC880948m.A00)) == null || interfaceC880948m.BV1()) {
                    return A0B(obj);
                }
                CancellationException cancellationExceptionAdu = interfaceC880948m.Adu();
                A0E(cancellationExceptionAdu);
                throw cancellationExceptionAdu;
            }
        } while (!atomicIntegerFieldUpdater.compareAndSet(this, i, Kaleidoscope.KS_CLASSIFY_SKIP_FORMAT_IDENTIFICATION + (536870911 & i)));
        if (A03.get(this) == null) {
            A01();
        }
        if (zA08) {
            A0I();
        }
        return C0AY.A02;
    }

    public void A0G() {
        InterfaceC76093eU interfaceC76093eUA01 = A01();
        if (interfaceC76093eUA01 == null || !BVw()) {
            return;
        }
        interfaceC76093eUA01.dispose();
        A03.set(this, C42481tm.A00);
    }

    public final void A0H() {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = A03;
        InterfaceC76093eU interfaceC76093eU = (InterfaceC76093eU) atomicReferenceFieldUpdater.get(this);
        if (interfaceC76093eU != null) {
            interfaceC76093eU.dispose();
            atomicReferenceFieldUpdater.set(this, C42481tm.A00);
        }
    }

    public final void A0I() {
        C0AO c0ao;
        InterfaceC09350Kg interfaceC09350Kg = this.A00;
        if (!(interfaceC09350Kg instanceof C42731uC) || interfaceC09350Kg == null) {
            return;
        }
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = C42731uC.A04;
        do {
            Object obj = atomicReferenceFieldUpdater.get(interfaceC09350Kg);
            c0ao = AbstractC42741uD.A00;
            if (obj != c0ao) {
                if (!(obj instanceof Throwable)) {
                    throw C18P.A0d(obj, "Inconsistent state ", AnonymousClass001.A0k());
                }
                if (!AbstractC42711uA.A00(interfaceC09350Kg, obj, null, atomicReferenceFieldUpdater)) {
                    throw AnonymousClass001.A0L("Failed requirement.");
                }
                Throwable th = (Throwable) obj;
                if (th != null) {
                    A0H();
                    ADx(th);
                    return;
                }
                return;
            }
        } while (!AbstractC42711uA.A00(interfaceC09350Kg, c0ao, this, atomicReferenceFieldUpdater));
    }

    @Override // p000X.InterfaceC89104Dm
    public boolean ADx(Throwable th) {
        Object obj;
        boolean z;
        C77003ho c77003ho;
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = A04;
        do {
            obj = atomicReferenceFieldUpdater.get(this);
            if (!(obj instanceof InterfaceC88474Ah)) {
                return false;
            }
            z = obj instanceof InterfaceC76783hN;
            boolean z2 = z || (obj instanceof AbstractC878247c);
            AtomicIntegerFieldUpdater atomicIntegerFieldUpdater = C77003ho.A00;
            Throwable cancellationException = th;
            if (th == null) {
                StringBuilder sbA0k = AnonymousClass001.A0k();
                sbA0k.append("Continuation ");
                sbA0k.append(this);
                cancellationException = new CancellationException(AnonymousClass001.A0e(" was cancelled normally", sbA0k));
            }
            c77003ho = new C77003ho(cancellationException, z2);
            c77003ho._resumed$volatile = 0;
        } while (!AbstractC42711uA.A00(this, obj, c77003ho, atomicReferenceFieldUpdater));
        if (z) {
            A0K(th, (InterfaceC76783hN) obj);
        } else if (obj instanceof AbstractC878247c) {
            A07((AbstractC878247c) obj);
        }
        if (!A08(this)) {
            A0H();
        }
        A06(this, ((C4GW) this).A00);
        return true;
    }

    @Override // p000X.InterfaceC89104Dm
    public void AHA() {
        A06(this, ((C4GW) this).A00);
    }

    @Override // p000X.InterfaceC89104Dm
    public void BUr(Function1 function1) {
        AbstractC43171uy.A01(new InterfaceC76783hN(function1) { // from class: X.1wj
            public final Function1 A00;

            public C44091wj(Function1 function12) {
                this.A00 = function12;
            }

            @Override // p000X.InterfaceC76783hN
            public void BUl(Throwable th) {
                this.A00.invoke(th);
            }

            public String toString() {
                StringBuilder sbA0k = AnonymousClass001.A0k();
                sbA0k.append("CancelHandler.UserSupplied[");
                sbA0k.append(AnonymousClass001.A0X(this.A00));
                sbA0k.append('@');
                C18N.A1Q(sbA0k, System.identityHashCode(this));
                return C18P.A0p(sbA0k);
            }
        }, this);
    }

    @Override // p000X.InterfaceC88844Cg
    public void BUs(AbstractC878247c abstractC878247c, int i) {
        int i2;
        AtomicIntegerFieldUpdater atomicIntegerFieldUpdater = A02;
        do {
            i2 = atomicIntegerFieldUpdater.get(this);
            if ((i2 & 536870911) != 536870911) {
                throw AnonymousClass001.A0P("invokeOnCancellation should be called at most once");
            }
        } while (!atomicIntegerFieldUpdater.compareAndSet(this, i2, ((i2 >> 29) << 29) + i));
        A04(abstractC878247c, this);
    }

    @Override // p000X.InterfaceC89104Dm
    public boolean BV1() {
        return A04.get(this) instanceof InterfaceC88474Ah;
    }

    @Override // p000X.InterfaceC89104Dm
    public boolean BVw() {
        return !(A04.get(this) instanceof InterfaceC88474Ah);
    }

    @Override // p000X.InterfaceC89104Dm
    public void CsY(Object obj, Function3 function3) {
        A03(obj, function3, ((C4GW) this).A00);
    }

    @Override // p000X.InterfaceC89104Dm
    public void CsZ(Function1 function1, Object obj) {
        A03(obj, function1 != null ? new C74293as(function1, 0) : null, ((C4GW) this).A00);
    }

    @Override // p000X.InterfaceC89104Dm
    public void Csd(Object obj, AbstractC63382tr abstractC63382tr) {
        C42731uC c42731uC;
        InterfaceC09350Kg interfaceC09350Kg = this.A00;
        AbstractC63382tr abstractC63382tr2 = null;
        if ((interfaceC09350Kg instanceof C42731uC) && (c42731uC = (C42731uC) interfaceC09350Kg) != null) {
            abstractC63382tr2 = c42731uC.A03;
        }
        A03(obj, null, abstractC63382tr2 == abstractC63382tr ? 4 : ((C4GW) this).A00);
    }

    @Override // p000X.InterfaceC89104Dm
    public Object DG9(Object obj, Function3 function3) {
        return A02(obj, function3, this);
    }

    @Override // p000X.C0Mb
    public C0Mb getCallerFrame() {
        InterfaceC09350Kg interfaceC09350Kg = this.A00;
        if (interfaceC09350Kg instanceof C0Mb) {
            return (C0Mb) interfaceC09350Kg;
        }
        return null;
    }

    @Override // p000X.InterfaceC09350Kg
    public InterfaceC09530Lf getContext() {
        return this.A01;
    }

    @Override // p000X.InterfaceC09350Kg
    public void resumeWith(Object obj) {
        Throwable thA00 = C0AW.A00(obj);
        if (thA00 != null) {
            obj = new C42821uL(thA00, false);
        }
        A03(obj, null, ((C4GW) this).A00);
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append(this instanceof C2C9 ? "AwaitContinuation" : "CancellableContinuation");
        sbA0k.append('(');
        sbA0k.append(AbstractC69183Er.A00(this.A00));
        sbA0k.append("){");
        Object obj = A04.get(this);
        sbA0k.append(obj instanceof InterfaceC88474Ah ? "Active" : obj instanceof C77003ho ? AbstractC44809L6o.A00(14) : "Completed");
        AnonymousClass001.A1C(this, "}@", sbA0k);
        return sbA0k.toString();
    }
}
