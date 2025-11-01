package p000X;

import com.facebook.common.dextricks.StringTreeSet;
import dalvik.annotation.optimization.NeverInline;
import java.util.ArrayList;
import java.util.Collections;
import java.util.IdentityHashMap;
import java.util.Iterator;
import java.util.Set;
import java.util.concurrent.CancellationException;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import kotlin.Deprecated;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import redex.C$StoreFenceHelper;

@Deprecated(level = EnumC12680ac.A02, message = "This is internal API and may be removed in the future releases")
/* renamed from: X.47y */
/* loaded from: classes3.dex */
public abstract class AbstractC879847y implements InterfaceC880948m {
    public volatile /* synthetic */ Object _parentHandle$volatile;
    public volatile /* synthetic */ Object _state$volatile;
    public static final /* synthetic */ AtomicReferenceFieldUpdater A01 = AtomicReferenceFieldUpdater.newUpdater(AbstractC879847y.class, Object.class, "_state$volatile");
    public static final /* synthetic */ AtomicReferenceFieldUpdater A00 = AtomicReferenceFieldUpdater.newUpdater(AbstractC879847y.class, Object.class, "_parentHandle$volatile");

    /* JADX WARN: Removed duplicated region for block: B:25:0x0018 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:29:0x0025  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final int A00(Object obj, AbstractC879847y abstractC879847y) {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater;
        Object obj2;
        if (!(obj instanceof C42471tl)) {
            if (obj instanceof C42951uc) {
                atomicReferenceFieldUpdater = A01;
                obj2 = ((C42951uc) obj).A00;
                if (AbstractC42711uA.A00(abstractC879847y, obj, obj2, atomicReferenceFieldUpdater)) {
                }
            }
            return 0;
        }
        if (!((C42471tl) obj).A00) {
            atomicReferenceFieldUpdater = A01;
            obj2 = AbstractC42461tk.A00;
            if (AbstractC42711uA.A00(abstractC879847y, obj, obj2, atomicReferenceFieldUpdater)) {
                return -1;
            }
            abstractC879847y.A0K();
            return 1;
        }
        return 0;
    }

    private final Object A01(Object obj, Object obj2) throws Throwable {
        boolean z;
        C0AO c0ao;
        if (!(obj instanceof C4ZK)) {
            return AbstractC42461tk.A02;
        }
        if ((!(obj instanceof C42471tl) && !(obj instanceof C4MX)) || (obj instanceof C42491tn) || (obj2 instanceof C42821uL)) {
            C4ZK c4zk = (C4ZK) obj;
            C42961ud c42961udA07 = A07(c4zk);
            if (c42961udA07 != null) {
                C42991ug c42991ug = c4zk instanceof C42991ug ? (C42991ug) c4zk : null;
                if (c42991ug == null) {
                    c42991ug = new C42991ug(null, c42961udA07);
                }
                synchronized (c42991ug) {
                    AtomicIntegerFieldUpdater atomicIntegerFieldUpdater = C42991ug.A01;
                    if (atomicIntegerFieldUpdater.get(c42991ug) != 0) {
                        c0ao = AbstractC42461tk.A02;
                    } else {
                        atomicIntegerFieldUpdater.set(c42991ug, 1);
                        if (c42991ug == c4zk || AbstractC42711uA.A00(this, c4zk, c42991ug, A01)) {
                            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = C42991ug.A03;
                            boolean z2 = atomicReferenceFieldUpdater.get(c42991ug) != null;
                            C42821uL c42821uL = obj2 instanceof C42821uL ? (C42821uL) obj2 : null;
                            if (c42821uL != null) {
                                c42991ug.A00(c42821uL.A00);
                            }
                            Throwable th = z2 ? null : (Throwable) atomicReferenceFieldUpdater.get(c42991ug);
                            if (th != null) {
                                A09(th, c42961udA07);
                            }
                            C42491tn c42491tnA06 = A06(c42961udA07);
                            if (c42491tnA06 == null || !A0C(obj2, c42491tnA06, c42991ug, this)) {
                                c42961udA07.A04(new C42981uf(2), 2);
                                C42491tn c42491tnA062 = A06(c42961udA07);
                                if (c42491tnA062 == null || !A0C(obj2, c42491tnA062, c42991ug, this)) {
                                    return A02(obj2, c42991ug, this);
                                }
                            }
                            return AbstractC42461tk.A04;
                        }
                        c0ao = AbstractC42461tk.A03;
                    }
                    return c0ao;
                }
            }
        } else {
            C4ZK c4zk2 = (C4ZK) obj;
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater2 = A01;
            Object c55082dC = obj2;
            if (obj2 instanceof C4ZK) {
                c55082dC = new C55082dC((C4ZK) c55082dC);
            }
            if (AbstractC42711uA.A00(this, c4zk2, c55082dC, atomicReferenceFieldUpdater2)) {
                A0M(obj2);
                A08(obj2, c4zk2);
                z = true;
            } else {
                z = false;
            }
            if (z) {
                return obj2;
            }
        }
        return AbstractC42461tk.A03;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:165:0x00a6 A[PHI: r4
      0x00a6: PHI (r4v5 java.lang.Throwable) = (r4v3 java.lang.Throwable), (r4v1 java.lang.Throwable) binds: [B:164:0x00a4, B:142:0x005d] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:169:0x00b0 A[Catch: all -> 0x0146, TryCatch #0 {, blocks: (B:123:0x000d, B:125:0x001a, B:126:0x0020, B:128:0x0028, B:136:0x0044, B:138:0x004a, B:139:0x004d, B:141:0x0059, B:143:0x005f, B:167:0x00a9, B:169:0x00b0, B:170:0x00c1, B:172:0x00c7, B:174:0x00cf, B:176:0x00d3, B:178:0x00d9, B:144:0x0069, B:145:0x006d, B:147:0x0073, B:149:0x007b, B:151:0x007f, B:153:0x008a, B:154:0x008e, B:156:0x0094, B:158:0x009a, B:163:0x00a2, B:129:0x002d, B:131:0x0031, B:132:0x003a, B:134:0x003e, B:206:0x013b, B:207:0x0145), top: B:211:0x000d }] */
    /* JADX WARN: Removed duplicated region for block: B:192:0x0106  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object A02(Object obj, C42991ug c42991ug, AbstractC879847y abstractC879847y) throws Throwable {
        ArrayList arrayListA0u;
        Object next;
        Throwable c76993hn;
        C42821uL c42821uL;
        Throwable th = null;
        if ((obj instanceof C42821uL) && (c42821uL = (C42821uL) obj) != null) {
            th = c42821uL.A00;
        }
        synchronized (c42991ug) {
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = C42991ug.A03;
            atomicReferenceFieldUpdater.get(c42991ug);
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater2 = C42991ug.A02;
            Object obj2 = atomicReferenceFieldUpdater2.get(c42991ug);
            if (obj2 == null) {
                arrayListA0u = new ArrayList(4);
            } else if (obj2 instanceof Throwable) {
                arrayListA0u = AnonymousClass001.A0u(4);
                arrayListA0u.add(obj2);
            } else {
                if (!(obj2 instanceof ArrayList)) {
                    throw C18P.A0d(obj2, "State is ", AnonymousClass001.A0k());
                }
                arrayListA0u = (ArrayList) obj2;
            }
            Throwable th2 = (Throwable) atomicReferenceFieldUpdater.get(c42991ug);
            if (th2 != null) {
                arrayListA0u.add(0, th2);
            }
            if (th != null && !th.equals(th2)) {
                arrayListA0u.add(th);
            }
            atomicReferenceFieldUpdater2.set(c42991ug, AbstractC42461tk.A05);
            Throwable th3 = null;
            if (arrayListA0u.isEmpty()) {
                c76993hn = atomicReferenceFieldUpdater.get(c42991ug) != null ? new C76993hn(abstractC879847y.A0G(), null, abstractC879847y) : th3;
                if (c76993hn != null) {
                    if (arrayListA0u.size() > 1) {
                        Set setNewSetFromMap = Collections.newSetFromMap(new IdentityHashMap(arrayListA0u.size()));
                        Iterator it = arrayListA0u.iterator();
                        while (it.hasNext()) {
                            Throwable th4 = (Throwable) it.next();
                            if (th4 != c76993hn && !(th4 instanceof CancellationException) && setNewSetFromMap.add(th4)) {
                                AbstractC22810u3.A01(c76993hn, th4);
                            }
                        }
                    }
                }
            } else {
                Iterator it2 = arrayListA0u.iterator();
                while (true) {
                    if (!it2.hasNext()) {
                        next = null;
                        break;
                    }
                    next = it2.next();
                    if (!(next instanceof CancellationException)) {
                        break;
                    }
                }
                c76993hn = (Throwable) next;
                if (c76993hn == null) {
                    c76993hn = (Throwable) arrayListA0u.get(0);
                    if (c76993hn instanceof C77013hp) {
                        Iterator it3 = arrayListA0u.iterator();
                        while (true) {
                            if (!it3.hasNext()) {
                                break;
                            }
                            Object next2 = it3.next();
                            if (next2 != c76993hn && (next2 instanceof C77013hp)) {
                                th3 = next2;
                                break;
                            }
                        }
                        th3 = th3;
                        if (th3 != null) {
                        }
                    }
                    if (c76993hn != null) {
                    }
                }
                if (arrayListA0u.size() > 1) {
                }
            }
        }
        if (c76993hn != null) {
            if (c76993hn != th) {
                obj = new C42821uL(c76993hn, false);
            }
            if (!abstractC879847y.A0S()) {
                boolean z = c76993hn instanceof CancellationException;
                InterfaceC88414Aa interfaceC88414Aa = (InterfaceC88414Aa) A00.get(abstractC879847y);
                if (interfaceC88414Aa == null || interfaceC88414Aa == C42481tm.A00 ? z : interfaceC88414Aa.AF0(c76993hn) || z) {
                    if (obj == null) {
                        C24750yX.A0K(obj, "null cannot be cast to non-null type kotlinx.coroutines.CompletedExceptionally");
                        throw C0RU.createAndThrow();
                    }
                    C42821uL.A01.compareAndSet(obj, 0, 1);
                } else if (abstractC879847y.A0W(c76993hn)) {
                }
            }
        }
        abstractC879847y.A0M(obj);
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater3 = A01;
        Object c55082dC = obj;
        if (obj instanceof C4ZK) {
            c55082dC = new C55082dC((C4ZK) c55082dC);
        }
        AbstractC42711uA.A00(abstractC879847y, c42991ug, c55082dC, atomicReferenceFieldUpdater3);
        abstractC879847y.A08(obj, c42991ug);
        return obj;
    }

    public static final String A03(Object obj) {
        boolean z = obj instanceof C42991ug;
        String strA00 = C18M.A00(StringTreeSet.OFFSET_BASE_ENCODING);
        return z ? C42991ug.A03.get(obj) != null ? "Cancelling" : C42991ug.A01.get(obj) != 0 ? "Completing" : strA00 : obj instanceof C4ZK ? !((C4ZK) obj).BV1() ? "New" : strA00 : obj instanceof C42821uL ? AbstractC44809L6o.A00(14) : C18M.A00(131);
    }

    private final Throwable A04(Object obj) {
        Throwable th;
        if (obj instanceof Throwable) {
            th = (Throwable) obj;
            if (th == null) {
                return new C76993hn(A0G(), null, this);
            }
        } else {
            AbstractC879847y abstractC879847y = (AbstractC879847y) obj;
            Object obj2 = A01.get(abstractC879847y);
            th = null;
            if (obj2 instanceof C42991ug) {
                th = (Throwable) C42991ug.A03.get(obj2);
            } else if (obj2 instanceof C42821uL) {
                th = ((C42821uL) obj2).A00;
            } else if (obj2 instanceof C4ZK) {
                throw C18P.A0d(obj2, "Cannot be cancelling child in this state: ", AnonymousClass001.A0k());
            }
            if (!(th instanceof CancellationException) || th == null) {
                return new C76993hn(AbstractC10760Rg.A0Z("Parent job is ", A03(obj2)), th, abstractC879847y);
            }
        }
        return th;
    }

    public static final CancellationException A05(String str, Throwable th, AbstractC879847y abstractC879847y) {
        CancellationException cancellationException;
        if ((th instanceof CancellationException) && (cancellationException = (CancellationException) th) != null) {
            return cancellationException;
        }
        if (str == null) {
            str = abstractC879847y.A0G();
        }
        return new C76993hn(str, th, abstractC879847y);
    }

    public static final C42491tn A06(AnonymousClass483 anonymousClass483) {
        while (anonymousClass483.A03()) {
            AnonymousClass483 anonymousClass483A00 = AnonymousClass483.A00(anonymousClass483);
            if (anonymousClass483A00 == null) {
                AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = AnonymousClass483.A01;
                Object obj = atomicReferenceFieldUpdater.get(anonymousClass483);
                while (true) {
                    anonymousClass483A00 = (AnonymousClass483) obj;
                    if (anonymousClass483A00.A03()) {
                        obj = atomicReferenceFieldUpdater.get(anonymousClass483A00);
                    }
                }
            }
            anonymousClass483 = anonymousClass483A00;
        }
        while (true) {
            anonymousClass483 = anonymousClass483.A02();
            if (!anonymousClass483.A03()) {
                if (anonymousClass483 instanceof C42491tn) {
                    return (C42491tn) anonymousClass483;
                }
                if (anonymousClass483 instanceof C42961ud) {
                    return null;
                }
            }
        }
    }

    private final C42961ud A07(C4ZK c4zk) {
        C42961ud c42961udAwI = c4zk.AwI();
        if (c42961udAwI != null) {
            return c42961udAwI;
        }
        if (c4zk instanceof C42471tl) {
            return new C42961ud();
        }
        if (!(c4zk instanceof C4MX)) {
            throw C18P.A0d(c4zk, "State should have list: ", AnonymousClass001.A0k());
        }
        A0B((C4MX) c4zk);
        return null;
    }

    private final void A08(Object obj, C4ZK c4zk) throws Throwable {
        C42821uL c42821uL;
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = A00;
        InterfaceC76093eU interfaceC76093eU = (InterfaceC76093eU) atomicReferenceFieldUpdater.get(this);
        if (interfaceC76093eU != null) {
            interfaceC76093eU.dispose();
            atomicReferenceFieldUpdater.set(this, C42481tm.A00);
        }
        Throwable th = null;
        if ((obj instanceof C42821uL) && (c42821uL = (C42821uL) obj) != null) {
            th = c42821uL.A00;
        }
        if (c4zk instanceof C4MX) {
            try {
                ((C4MX) c4zk).A06(th);
                return;
            } catch (Throwable th2) {
                StringBuilder sbA0k = AnonymousClass001.A0k();
                sbA0k.append("Exception in completion handler ");
                sbA0k.append(c4zk);
                A0O(new C4YJ(AnonymousClass001.A0Z(this, " for ", sbA0k), th2));
                return;
            }
        }
        C42961ud c42961udAwI = c4zk.AwI();
        if (c42961udAwI != null) {
            c42961udAwI.A04(new C42981uf(1), 1);
            Object obj2 = AnonymousClass483.A00.get(c42961udAwI);
            if (obj2 == null) {
                C24750yX.A0K(obj2, "null cannot be cast to non-null type kotlinx.coroutines.internal.LockFreeLinkedListNode");
                throw C0RU.createAndThrow();
            }
            C4YJ c4yj = null;
            for (AnonymousClass483 anonymousClass483A02 = (AnonymousClass483) obj2; !C24750yX.areEqual(anonymousClass483A02, c42961udAwI); anonymousClass483A02 = anonymousClass483A02.A02()) {
                if (anonymousClass483A02 instanceof C4MX) {
                    try {
                        ((C4MX) anonymousClass483A02).A06(th);
                    } catch (Throwable th3) {
                        if (c4yj != null) {
                            AbstractC22810u3.A01(c4yj, th3);
                        } else {
                            StringBuilder sbA0k2 = AnonymousClass001.A0k();
                            sbA0k2.append("Exception in completion handler ");
                            sbA0k2.append(anonymousClass483A02);
                            c4yj = new C4YJ(AnonymousClass001.A0Z(this, " for ", sbA0k2), th3);
                        }
                    }
                }
            }
            if (c4yj != null) {
                A0O(c4yj);
            }
        }
    }

    private final void A09(Throwable th, C42961ud c42961ud) throws Throwable {
        InterfaceC88414Aa interfaceC88414Aa;
        c42961ud.A04(new C42981uf(4), 4);
        Object obj = AnonymousClass483.A00.get(c42961ud);
        if (obj == null) {
            C24750yX.A0K(obj, "null cannot be cast to non-null type kotlinx.coroutines.internal.LockFreeLinkedListNode");
            throw C0RU.createAndThrow();
        }
        C4YJ c4yj = null;
        for (AnonymousClass483 anonymousClass483A02 = (AnonymousClass483) obj; !C24750yX.areEqual(anonymousClass483A02, c42961ud); anonymousClass483A02 = anonymousClass483A02.A02()) {
            if ((anonymousClass483A02 instanceof C4MX) && ((C4MX) anonymousClass483A02).A07()) {
                try {
                    ((C4MX) anonymousClass483A02).A06(th);
                } catch (Throwable th2) {
                    if (c4yj != null) {
                        AbstractC22810u3.A01(c4yj, th2);
                    } else {
                        StringBuilder sbA0k = AnonymousClass001.A0k();
                        sbA0k.append("Exception in completion handler ");
                        sbA0k.append(anonymousClass483A02);
                        c4yj = new C4YJ(AnonymousClass001.A0Z(this, " for ", sbA0k), th2);
                    }
                }
            }
        }
        if (c4yj != null) {
            A0O(c4yj);
        }
        if (A0S() || (interfaceC88414Aa = (InterfaceC88414Aa) A00.get(this)) == null || interfaceC88414Aa == C42481tm.A00) {
            return;
        }
        interfaceC88414Aa.AF0(th);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @NeverInline
    private final void A0A(C42471tl c42471tl) {
        C42961ud c42961ud = new C42961ud();
        if (!c42471tl.A00) {
            C42951uc c42951uc = new C42951uc();
            c42951uc.A00 = c42961ud;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            c42961ud = c42951uc;
        }
        AbstractC42711uA.A00(this, c42471tl, c42961ud, A01);
    }

    private final void A0B(C4MX c4mx) {
        C42961ud c42961ud = new C42961ud();
        AnonymousClass483.A01.set(c42961ud, c4mx);
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = AnonymousClass483.A00;
        atomicReferenceFieldUpdater.set(c42961ud, c4mx);
        while (true) {
            if (atomicReferenceFieldUpdater.get(c4mx) != c4mx) {
                break;
            } else if (AbstractC42711uA.A00(c4mx, c4mx, c42961ud, atomicReferenceFieldUpdater)) {
                AnonymousClass483.A01(c42961ud, c4mx);
                break;
            }
        }
        AbstractC42711uA.A00(this, c4mx, c4mx.A02(), A01);
    }

    public static final boolean A0C(Object obj, C42491tn c42491tn, C42991ug c42991ug, AbstractC879847y abstractC879847y) {
        while (AbstractC42901uW.A01(c42491tn.A00, new C4MX(obj, c42491tn, c42991ug, abstractC879847y) { // from class: X.1uh
            public final Object A00;
            public final C42491tn A01;
            public final C42991ug A02;
            public final AbstractC879847y A03;

            public C43001uh(Object obj2, C42491tn c42491tn2, C42991ug c42991ug2, AbstractC879847y abstractC879847y2) {
                this.A03 = abstractC879847y2;
                this.A02 = c42991ug2;
                this.A01 = c42491tn2;
                this.A00 = obj2;
            }

            @Override // p000X.C4MX
            public void A06(Throwable th) {
                AbstractC879847y abstractC879847y2 = this.A03;
                C42991ug c42991ug2 = this.A02;
                C42491tn c42491tn2 = this.A01;
                Object obj2 = this.A00;
                C42491tn c42491tnA06 = AbstractC879847y.A06(c42491tn2);
                if (c42491tnA06 == null || !AbstractC879847y.A0C(obj2, c42491tnA06, c42991ug2, abstractC879847y2)) {
                    c42991ug2.A00.A04(new C42981uf(2), 2);
                    C42491tn c42491tnA062 = AbstractC879847y.A06(c42491tn2);
                    if (c42491tnA062 == null || !AbstractC879847y.A0C(obj2, c42491tnA062, c42991ug2, abstractC879847y2)) {
                        abstractC879847y2.A0L(AbstractC879847y.A02(obj2, c42991ug2, abstractC879847y2));
                    }
                }
            }

            @Override // p000X.C4MX
            public boolean A07() {
                return false;
            }
        }, false) == C42481tm.A00) {
            c42491tn2 = A06(c42491tn2);
            if (c42491tn2 == null) {
                return false;
            }
        }
        return true;
    }

    @NeverInline
    public final Object A0D() throws Throwable {
        Object obj = A01.get(this);
        if (obj instanceof C4ZK) {
            throw AnonymousClass001.A0P("This job has not completed yet");
        }
        if (obj instanceof C42821uL) {
            throw ((C42821uL) obj).A00;
        }
        return AbstractC42461tk.A00(obj);
    }

    public final Object A0E(Object obj) throws Throwable {
        Object objA01;
        C42821uL c42821uL;
        do {
            objA01 = A01(A01.get(this), obj);
            if (objA01 == AbstractC42461tk.A02) {
                StringBuilder sbA0k = AnonymousClass001.A0k();
                sbA0k.append("Job ");
                sbA0k.append(this);
                String strA0Z = AnonymousClass001.A0Z(obj, " is already complete or completing, but is being completed with ", sbA0k);
                Throwable th = null;
                if ((obj instanceof C42821uL) && (c42821uL = (C42821uL) obj) != null) {
                    th = c42821uL.A00;
                }
                throw new IllegalStateException(strA0Z, th);
            }
        } while (objA01 == AbstractC42461tk.A03);
        return objA01;
    }

    public final Object A0F(InterfaceC09350Kg interfaceC09350Kg) throws Throwable {
        Object obj;
        do {
            obj = A01.get(this);
            if (!(obj instanceof C4ZK)) {
                if (obj instanceof C42821uL) {
                    throw ((C42821uL) obj).A00;
                }
                return AbstractC42461tk.A00(obj);
            }
        } while (A00(obj, this) < 0);
        String str = C42811uK.__redex_internal_original_name;
        C2C9 c2c9 = new C2C9(C0AV.A02(interfaceC09350Kg), this);
        c2c9.A0G();
        AbstractC43171uy.A02(c2c9, AbstractC42901uW.A01(this, new C4MX(c2c9) { // from class: X.2CB
            public final C42811uK A00;

            public C2CB(C42811uK c2c92) {
                this.A00 = c2c92;
            }

            @Override // p000X.C4MX
            public void A06(Throwable th) {
                Object obj2 = AbstractC879847y.A01.get(A05());
                this.A00.resumeWith(obj2 instanceof C42821uL ? C0AX.A00(((C42821uL) obj2).A00) : AbstractC42461tk.A00(obj2));
            }

            @Override // p000X.C4MX
            public boolean A07() {
                return false;
            }
        }, true));
        return c2c92.A0F();
    }

    public String A0G() {
        return "Job was cancelled";
    }

    public String A0H() {
        return AnonymousClass001.A0X(this);
    }

    /* JADX WARN: Removed duplicated region for block: B:87:0x0019 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:96:0x0002 A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final InterfaceC76093eU A0I(C4MX c4mx, boolean z) {
        boolean zA00;
        Throwable th;
        C42821uL c42821uL;
        int i;
        c4mx.A00 = this;
        while (true) {
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = A01;
            Object obj = atomicReferenceFieldUpdater.get(this);
            if (obj instanceof C42471tl) {
                C42471tl c42471tl = (C42471tl) obj;
                if (c42471tl.A00) {
                    zA00 = AbstractC42711uA.A00(this, obj, c4mx, atomicReferenceFieldUpdater);
                    if (!zA00) {
                        return c4mx;
                    }
                } else {
                    A0A(c42471tl);
                }
            } else {
                th = null;
                if (obj instanceof C4ZK) {
                    C4ZK c4zk = (C4ZK) obj;
                    C42961ud c42961udAwI = c4zk.AwI();
                    if (c42961udAwI == null) {
                        C24750yX.A0K(obj, "null cannot be cast to non-null type kotlinx.coroutines.JobNode");
                        A0B((C4MX) obj);
                    } else {
                        if (!c4mx.A07()) {
                            i = 1;
                        } else if (!(c4zk instanceof C42991ug) || (th = (Throwable) C42991ug.A03.get(c4zk)) == null) {
                            i = 5;
                        } else if (z) {
                        }
                        zA00 = c42961udAwI.A04(c4mx, i);
                        if (!zA00) {
                        }
                    }
                } else if (z) {
                    Object obj2 = atomicReferenceFieldUpdater.get(this);
                    if ((obj2 instanceof C42821uL) && (c42821uL = (C42821uL) obj2) != null) {
                        th = c42821uL.A00;
                    }
                }
            }
        }
        c4mx.A06(th);
        return C42481tm.A00;
    }

    public InterfaceC880948m A0J() {
        InterfaceC88414Aa interfaceC88414Aa = (InterfaceC88414Aa) A00.get(this);
        if (interfaceC88414Aa != null) {
            return interfaceC88414Aa.B4O();
        }
        return null;
    }

    public void A0K() {
    }

    public void A0L(Object obj) {
    }

    public void A0M(Object obj) {
    }

    public void A0N(Throwable th) {
        A0T(th);
    }

    public void A0O(Throwable th) throws Throwable {
        throw th;
    }

    public final void A0P(InterfaceC880948m interfaceC880948m) {
        if (interfaceC880948m != null) {
            interfaceC880948m.start();
            InterfaceC88414Aa interfaceC88414AaAAS = interfaceC880948m.AAS(this);
            A00.set(this, interfaceC88414AaAAS);
            if (!BVw()) {
                return;
            } else {
                interfaceC88414AaAAS.dispose();
            }
        }
        A00.set(this, C42481tm.A00);
    }

    public boolean A0Q() {
        return true;
    }

    public boolean A0R() {
        return false;
    }

    public boolean A0S() {
        return false;
    }

    /* JADX WARN: Code restructure failed: missing block: B:140:0x00b8, code lost:
    
        r1 = r6;
     */
    /* JADX WARN: Removed duplicated region for block: B:104:0x003b A[PHI: r1
      0x003b: PHI (r1v1 java.lang.Object) = (r1v0 java.lang.Object), (r1v14 java.lang.Object) binds: [B:90:0x0008, B:99:0x0023] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean A0T(Object obj) {
        C0AO c0ao = AbstractC42461tk.A02;
        Object objA01 = c0ao;
        if (A0R()) {
            do {
                Object obj2 = A01.get(this);
                if (!(obj2 instanceof C4ZK) || ((obj2 instanceof C42991ug) && C42991ug.A01.get(obj2) != 0)) {
                    objA01 = c0ao;
                    break;
                }
                AtomicIntegerFieldUpdater atomicIntegerFieldUpdater = C42821uL.A01;
                objA01 = A01(obj2, new C42821uL(A04(obj), false));
            } while (objA01 == AbstractC42461tk.A03);
            if (objA01 != AbstractC42461tk.A04) {
                if (objA01 == c0ao) {
                    Throwable thA04 = null;
                    while (true) {
                        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = A01;
                        Object obj3 = atomicReferenceFieldUpdater.get(this);
                        if (!(obj3 instanceof C42991ug)) {
                            if (!(obj3 instanceof C4ZK)) {
                                objA01 = AbstractC42461tk.A06;
                                break;
                            }
                            if (thA04 == null) {
                                thA04 = A04(obj);
                            }
                            C4ZK c4zk = (C4ZK) obj3;
                            if (c4zk.BV1()) {
                                C42961ud c42961udA07 = A07(c4zk);
                                if (c42961udA07 != null && AbstractC42711uA.A00(this, c4zk, new C42991ug(thA04, c42961udA07), atomicReferenceFieldUpdater)) {
                                    A09(thA04, c42961udA07);
                                    break;
                                }
                            } else {
                                objA01 = A01(obj3, new C42821uL(thA04, false));
                                if (objA01 == c0ao) {
                                    throw C18P.A0d(obj3, "Cannot happen in ", AnonymousClass001.A0k());
                                }
                                if (objA01 != AbstractC42461tk.A03) {
                                    break;
                                }
                            }
                        } else {
                            synchronized (obj3) {
                                C42991ug c42991ug = (C42991ug) obj3;
                                if (C42991ug.A02.get(c42991ug) == AbstractC42461tk.A05) {
                                    objA01 = AbstractC42461tk.A06;
                                } else {
                                    AtomicReferenceFieldUpdater atomicReferenceFieldUpdater2 = C42991ug.A03;
                                    boolean z = atomicReferenceFieldUpdater2.get(c42991ug) != null;
                                    if (thA04 == null) {
                                        thA04 = A04(obj);
                                    }
                                    c42991ug.A00(thA04);
                                    Throwable th = z ? null : (Throwable) atomicReferenceFieldUpdater2.get(c42991ug);
                                    if (th != null) {
                                        A09(th, c42991ug.A00);
                                    }
                                }
                            }
                        }
                    }
                }
                if (objA01 != c0ao && objA01 != AbstractC42461tk.A04) {
                    if (objA01 == AbstractC42461tk.A06) {
                        return false;
                    }
                    A0L(objA01);
                    return true;
                }
            }
        }
        return true;
    }

    public final boolean A0U(Object obj) {
        Object objA01;
        do {
            objA01 = A01(A01.get(this), obj);
            if (objA01 == AbstractC42461tk.A02) {
                return false;
            }
            if (objA01 == AbstractC42461tk.A04) {
                return true;
            }
        } while (objA01 == AbstractC42461tk.A03);
        A0L(objA01);
        return true;
    }

    public boolean A0V(Throwable th) {
        return (th instanceof CancellationException) || (A0T(th) && A0Q());
    }

    public boolean A0W(Throwable th) {
        return false;
    }

    /* JADX WARN: Code restructure failed: missing block: B:57:0x001e, code lost:
    
        return r4;
     */
    @Override // p000X.InterfaceC880948m
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final InterfaceC88414Aa AAS(AbstractC879847y abstractC879847y) {
        C42821uL c42821uL;
        C42821uL c42821uL2;
        C42491tn c42491tn = new C42491tn(abstractC879847y);
        ((C4MX) c42491tn).A00 = this;
        while (true) {
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = A01;
            Object obj = atomicReferenceFieldUpdater.get(this);
            if (obj instanceof C42471tl) {
                C42471tl c42471tl = (C42471tl) obj;
                if (!c42471tl.A00) {
                    A0A(c42471tl);
                } else if (AbstractC42711uA.A00(this, obj, c42491tn, atomicReferenceFieldUpdater)) {
                    break;
                }
            } else {
                Throwable th = null;
                if (obj instanceof C4ZK) {
                    C42961ud c42961udAwI = ((C4ZK) obj).AwI();
                    if (c42961udAwI == null) {
                        C24750yX.A0K(obj, "null cannot be cast to non-null type kotlinx.coroutines.JobNode");
                        A0B((C4MX) obj);
                    } else if (!c42961udAwI.A04(c42491tn, 7)) {
                        boolean zA04 = c42961udAwI.A04(c42491tn, 3);
                        Object obj2 = atomicReferenceFieldUpdater.get(this);
                        if (obj2 instanceof C42991ug) {
                            th = (Throwable) C42991ug.A03.get(obj2);
                        } else if ((obj2 instanceof C42821uL) && (c42821uL2 = (C42821uL) obj2) != null) {
                            th = c42821uL2.A00;
                        }
                        c42491tn.A06(th);
                        if (zA04) {
                            return c42491tn;
                        }
                    }
                } else {
                    Object obj3 = atomicReferenceFieldUpdater.get(this);
                    if ((obj3 instanceof C42821uL) && (c42821uL = (C42821uL) obj3) != null) {
                        th = c42821uL.A00;
                    }
                    c42491tn.A06(th);
                }
            }
        }
        return C42481tm.A00;
    }

    @Override // p000X.InterfaceC880948m, p000X.C4CZ
    public void ADv(CancellationException cancellationException) {
        if (cancellationException == null) {
            cancellationException = new C76993hn(A0G(), null, this);
        }
        A0N(cancellationException);
    }

    @Override // p000X.InterfaceC880948m
    public final CancellationException Adu() {
        CancellationException cancellationException;
        Object obj = A01.get(this);
        if (!(obj instanceof C42991ug)) {
            if (obj instanceof C4ZK) {
                throw C18P.A0d(this, "Job is still new or active: ", AnonymousClass001.A0k());
            }
            return obj instanceof C42821uL ? A05(null, ((C42821uL) obj).A00, this) : new C76993hn(AbstractC10760Rg.A0Z(AnonymousClass001.A0X(this), " has completed normally"), null, this);
        }
        Throwable th = (Throwable) C42991ug.A03.get(obj);
        if (th != null) {
            return (!(th instanceof CancellationException) || (cancellationException = (CancellationException) th) == null) ? A05(AbstractC10760Rg.A0Z(getClass().getSimpleName(), " is cancelling"), th, this) : cancellationException;
        }
        throw C18P.A0d(this, "Job is still new or active: ", AnonymousClass001.A0k());
    }

    @Override // p000X.InterfaceC880948m
    public final InterfaceC76093eU BUu(Function1 function1) {
        return A0I(new C2C5(function1), true);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p000X.InterfaceC880948m
    public final InterfaceC76093eU BUv(Function1 function1, boolean z, boolean z2) {
        C2C5 c2c5;
        if (z) {
            C4YV c4yv = new C4YV();
            c4yv.A00 = function1;
            c4yv._invoked$volatile = 0;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            c2c5 = c4yv;
        } else {
            c2c5 = new C2C5(function1);
        }
        return A0I(c2c5, z2);
    }

    @Override // p000X.InterfaceC880948m
    public boolean BV1() {
        Object obj = A01.get(this);
        return (obj instanceof C4ZK) && ((C4ZK) obj).BV1();
    }

    @Override // p000X.InterfaceC880948m
    public final boolean BVw() {
        return !(A01.get(this) instanceof C4ZK);
    }

    /* JADX WARN: Code restructure failed: missing block: B:21:0x0013, code lost:
    
        return p000X.C0Es.A00;
     */
    @Override // p000X.InterfaceC880948m
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object Bcs(InterfaceC09350Kg interfaceC09350Kg) {
        while (true) {
            Object obj = A01.get(this);
            if (!(obj instanceof C4ZK)) {
                AbstractC42861uR.A00(interfaceC09350Kg.getContext());
                break;
            }
            if (A00(obj, this) >= 0) {
                String str = C42811uK.__redex_internal_original_name;
                final C42811uK c42811uK = new C42811uK(1, C0AV.A02(interfaceC09350Kg));
                c42811uK.A0G();
                AbstractC43171uy.A02(c42811uK, AbstractC42901uW.A01(this, new C4MX(c42811uK) { // from class: X.5Vt
                    public final InterfaceC09350Kg A00;

                    {
                        this.A00 = c42811uK;
                    }

                    @Override // p000X.C4MX
                    public void A06(Throwable th) {
                        this.A00.resumeWith(C0Es.A00);
                    }

                    @Override // p000X.C4MX
                    public boolean A07() {
                        return false;
                    }
                }, true));
                Object objA0F = c42811uK.A0F();
                if (objA0F == C0AY.A02) {
                    return objA0F;
                }
            }
        }
    }

    @Override // p000X.C0LZ, p000X.InterfaceC09530Lf
    public Object fold(Object obj, Function2 function2) {
        C24750yX.A0G(function2, 2);
        return function2.invoke(obj, this);
    }

    @Override // p000X.C0LZ, p000X.InterfaceC09530Lf
    public C0LZ get(C0LO c0lo) {
        return C0AQ.A00(this, c0lo);
    }

    @Override // p000X.C0LZ
    public final C0LO getKey() {
        return InterfaceC880948m.A00;
    }

    @Override // p000X.InterfaceC880948m
    public final boolean isCancelled() {
        Object obj = A01.get(this);
        if (obj instanceof C42821uL) {
            return true;
        }
        return (obj instanceof C42991ug) && C42991ug.A03.get(obj) != null;
    }

    @Override // p000X.C0LZ, p000X.InterfaceC09530Lf
    public InterfaceC09530Lf minusKey(C0LO c0lo) {
        return C0AQ.A01(this, c0lo);
    }

    @Override // p000X.InterfaceC09530Lf
    public InterfaceC09530Lf plus(InterfaceC09530Lf interfaceC09530Lf) {
        return C0AQ.A02(this, interfaceC09530Lf);
    }

    @Override // p000X.InterfaceC880948m
    public final boolean start() {
        int iA00;
        do {
            iA00 = A00(A01.get(this), this);
            if (iA00 == 0) {
                return false;
            }
        } while (iA00 != 1);
        return true;
    }

    public String toString() {
        return AbstractC10760Rg.A0b(AbstractC10760Rg.A0c(A0H(), A03(A01.get(this)), '{', '}'), Integer.toHexString(System.identityHashCode(this)), '@');
    }
}
