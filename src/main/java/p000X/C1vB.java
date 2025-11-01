package p000X;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;

/* renamed from: X.1vB, reason: invalid class name */
/* loaded from: classes2.dex */
public final class C1vB implements InterfaceC88844Cg, InterfaceC76783hN {
    public static final /* synthetic */ AtomicReferenceFieldUpdater A05 = AtomicReferenceFieldUpdater.newUpdater(C1vB.class, Object.class, "state$volatile");
    public Object A00;
    public final InterfaceC09530Lf A04;
    public volatile /* synthetic */ Object state$volatile = AbstractC126885yQ.A05;
    public List A02 = new ArrayList(2);
    public int A03 = -1;
    public Object A01 = AbstractC126885yQ.A01;

    public C1vB(InterfaceC09530Lf interfaceC09530Lf) {
        this.A04 = interfaceC09530Lf;
    }

    /* JADX WARN: Code restructure failed: missing block: B:11:0x0028, code lost:
    
        return 2;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final int A00(Object obj, Object obj2, C1vB c1vB) {
        Object objA0f;
        while (true) {
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = A05;
            Object obj3 = atomicReferenceFieldUpdater.get(c1vB);
            if (!(obj3 instanceof InterfaceC89104Dm)) {
                if (!C24750yX.areEqual(obj3, AbstractC126885yQ.A04) && !(obj3 instanceof C126915yT)) {
                    if (C24750yX.areEqual(obj3, AbstractC126885yQ.A03)) {
                        break;
                    }
                    if (C24750yX.areEqual(obj3, AbstractC126885yQ.A05)) {
                        objA0f = C24750yX.A07(obj);
                    } else {
                        if (!(obj3 instanceof List)) {
                            throw C18P.A0d(obj3, "Unexpected state: ", AnonymousClass001.A0k());
                        }
                        objA0f = AbstractC12100Xa.A0f(obj, (Collection) obj3);
                    }
                    if (AbstractC42711uA.A00(c1vB, obj3, objA0f, atomicReferenceFieldUpdater)) {
                        return 1;
                    }
                } else {
                    return 3;
                }
            } else {
                C126915yT c126915yTA04 = c1vB.A04(obj);
                if (c126915yTA04 != null && AbstractC42711uA.A00(c1vB, obj3, c126915yTA04, atomicReferenceFieldUpdater)) {
                    InterfaceC89104Dm interfaceC89104Dm = (InterfaceC89104Dm) obj3;
                    c1vB.A01 = obj2;
                    if (interfaceC89104Dm.DG9(C0Es.A00, null) != null) {
                        interfaceC89104Dm.AHA();
                        return 0;
                    }
                    c1vB.A01 = AbstractC126885yQ.A01;
                }
            }
        }
    }

    private final Object A01(InterfaceC09350Kg interfaceC09350Kg) {
        InterfaceC76093eU interfaceC76093eU;
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = A05;
        Object obj = atomicReferenceFieldUpdater.get(this);
        if (obj == null) {
            C24750yX.A0K(obj, "null cannot be cast to non-null type kotlinx.coroutines.selects.SelectImplementation.ClauseData<R of kotlinx.coroutines.selects.SelectImplementation>");
            throw C0RU.createAndThrow();
        }
        C126915yT c126915yT = (C126915yT) obj;
        Object obj2 = this.A01;
        List<C126915yT> list = this.A02;
        if (list != null) {
            for (C126915yT c126915yT2 : list) {
                if (c126915yT2 != c126915yT) {
                    Object obj3 = c126915yT2.A01;
                    if (obj3 instanceof AbstractC878247c) {
                        ((AbstractC878247c) obj3).A06(c126915yT2.A00);
                    } else if ((obj3 instanceof InterfaceC76093eU) && (interfaceC76093eU = (InterfaceC76093eU) obj3) != null) {
                        interfaceC76093eU.dispose();
                    }
                }
            }
            atomicReferenceFieldUpdater.set(this, AbstractC126885yQ.A04);
            this.A01 = AbstractC126885yQ.A01;
            this.A02 = null;
        }
        Function3 function3 = c126915yT.A05;
        Object obj4 = c126915yT.A03;
        Object obj5 = c126915yT.A04;
        Object objInvoke = function3.invoke(obj4, obj5, obj2);
        Object obj6 = c126915yT.A02;
        return obj5 == AbstractC126885yQ.A02 ? ((Function1) obj6).invoke(interfaceC09350Kg) : ((Function2) obj6).invoke(objInvoke, interfaceC09350Kg);
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0024  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object A02(InterfaceC09350Kg interfaceC09350Kg, C1vB c1vB) {
        C126925yU c126925yU;
        if (interfaceC09350Kg instanceof C126925yU) {
            c126925yU = (C126925yU) interfaceC09350Kg;
            int i = c126925yU.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                c126925yU.label = i - Integer.MIN_VALUE;
            } else {
                c126925yU = new C126925yU(interfaceC09350Kg, c1vB);
            }
        }
        Object obj = c126925yU.result;
        C0AY c0ay = C0AY.A02;
        int i2 = c126925yU.label;
        if (i2 == 0) {
            if (obj instanceof C0AK) {
                C0AX.A01(obj);
            }
            c126925yU.L$0 = c1vB;
            c126925yU.label = 1;
            String str = C42811uK.__redex_internal_original_name;
            C42811uK c42811uK = new C42811uK(1, C0AV.A02(c126925yU));
            c42811uK.A0G();
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = A05;
            while (true) {
                Object obj2 = atomicReferenceFieldUpdater.get(c1vB);
                C0AO c0ao = AbstractC126885yQ.A05;
                if (obj2 == c0ao) {
                    if (AbstractC42711uA.A00(c1vB, obj2, c42811uK, atomicReferenceFieldUpdater)) {
                        AbstractC43171uy.A01(c1vB, c42811uK);
                        break;
                    }
                } else if (obj2 instanceof List) {
                    if (AbstractC42711uA.A00(c1vB, obj2, c0ao, atomicReferenceFieldUpdater)) {
                        Iterator it = ((Iterable) obj2).iterator();
                        while (it.hasNext()) {
                            C126915yT c126915yTA04 = c1vB.A04(it.next());
                            C24750yX.A0F(c126915yTA04);
                            c126915yTA04.A01 = null;
                            c126915yTA04.A00 = -1;
                            A05(c126915yTA04, c1vB, true);
                        }
                    }
                } else {
                    if (!(obj2 instanceof C126915yT)) {
                        throw C18P.A0d(obj2, "unexpected state: ", AnonymousClass001.A0k());
                    }
                    c42811uK.CsY(C0Es.A00, null);
                }
            }
            if (c42811uK.A0F() != c0ay) {
            }
        }
        if (i2 != 1) {
            if (i2 != 2) {
                throw AnonymousClass001.A0N();
            }
            C0AX.A01(obj);
            return obj;
        }
        c1vB = (C1vB) c126925yU.L$0;
        if (obj instanceof C0AK) {
            C0AX.A01(obj);
        }
        c126925yU.L$0 = null;
        c126925yU.label = 2;
        Object objA01 = c1vB.A01(c126925yU);
        return objA01 != c0ay ? objA01 : c0ay;
    }

    public static /* synthetic */ Object A03(InterfaceC09350Kg interfaceC09350Kg, C1vB c1vB) {
        return A05.get(c1vB) instanceof C126915yT ? c1vB.A01(interfaceC09350Kg) : A02(interfaceC09350Kg, c1vB);
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final C126915yT A04(Object obj) {
        List list = this.A02;
        C126915yT c126915yT = null;
        if (list != null) {
            Iterator it = list.iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                Object next = it.next();
                if (((C126915yT) next).A03 == obj) {
                    c126915yT = next;
                    break;
                }
            }
            c126915yT = c126915yT;
            if (c126915yT == null) {
                StringBuilder sbA0k = AnonymousClass001.A0k();
                sbA0k.append("Clause with object ");
                sbA0k.append(obj);
                throw AnonymousClass001.A0Q(" is not found", sbA0k);
            }
        }
        return c126915yT;
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x002b  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0062  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void A05(C126915yT c126915yT, C1vB c1vB, boolean z) {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = A05;
        if (atomicReferenceFieldUpdater.get(c1vB) instanceof C126915yT) {
            return;
        }
        if (z) {
            c126915yT.A06.invoke(c126915yT.A03, c1vB, c126915yT.A04);
            if (c1vB.A01 == AbstractC126885yQ.A01) {
            }
        } else {
            Object obj = c126915yT.A03;
            List list = c1vB.A02;
            if (list != null) {
                if (!(list instanceof Collection) || !list.isEmpty()) {
                    Iterator it = list.iterator();
                    while (it.hasNext()) {
                        if (((C126915yT) it.next()).A03 == obj) {
                            throw C18P.A0d(obj, "Cannot use select clauses on the same object: ", AnonymousClass001.A0k());
                        }
                    }
                }
                c126915yT.A06.invoke(c126915yT.A03, c1vB, c126915yT.A04);
                if (c1vB.A01 == AbstractC126885yQ.A01) {
                    atomicReferenceFieldUpdater.set(c1vB, c126915yT);
                    return;
                }
                if (!z) {
                    List list2 = c1vB.A02;
                    if (list2 != null) {
                        list2.add(c126915yT);
                    }
                }
                c126915yT.A01 = c1vB.A00;
                c126915yT.A00 = c1vB.A03;
                c1vB.A00 = null;
                c1vB.A03 = -1;
                return;
            }
        }
        C24750yX.A08();
        throw C0RU.createAndThrow();
    }

    public Object A06(InterfaceC09350Kg interfaceC09350Kg) {
        return A03(interfaceC09350Kg, this);
    }

    public void A07(Function2 function2, C126905yS c126905yS) {
        A05(new C126915yT(c126905yS.A00, null, function2, c126905yS.A02, c126905yS.A01, this), this, false);
    }

    @Override // p000X.InterfaceC76783hN
    public void BUl(Throwable th) {
        Object obj;
        InterfaceC76093eU interfaceC76093eU;
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = A05;
        do {
            obj = atomicReferenceFieldUpdater.get(this);
            if (obj == AbstractC126885yQ.A04) {
                return;
            }
        } while (!AbstractC42711uA.A00(this, obj, AbstractC126885yQ.A03, atomicReferenceFieldUpdater));
        List<C126915yT> list = this.A02;
        if (list != null) {
            for (C126915yT c126915yT : list) {
                Object obj2 = c126915yT.A01;
                if (obj2 instanceof AbstractC878247c) {
                    ((AbstractC878247c) obj2).A06(c126915yT.A00);
                } else if ((obj2 instanceof InterfaceC76093eU) && (interfaceC76093eU = (InterfaceC76093eU) obj2) != null) {
                    interfaceC76093eU.dispose();
                }
            }
            this.A01 = AbstractC126885yQ.A01;
            this.A02 = null;
        }
    }

    @Override // p000X.InterfaceC88844Cg
    public void BUs(AbstractC878247c abstractC878247c, int i) {
        this.A00 = abstractC878247c;
        this.A03 = i;
    }
}
