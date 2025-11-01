package p000X;

import java.util.Collection;
import java.util.Collections;
import java.util.Iterator;
import java.util.NoSuchElementException;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* renamed from: X.OoJ, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C51243OoJ {
    public static final Set A09 = AbstractC23750vr.A07(AbstractC165607oQ.A11(), 8, 9);
    public P7c A00;
    public final InterfaceC55555RkO A01;
    public final Set A02;
    public final Set A03;
    public final Function0 A04;
    public final Function0 A05;
    public final Function0 A06;
    public final Function1 A07;
    public final Function1 A08;

    public C51243OoJ(Function0 function0, Function0 function02, Function0 function03, Function1 function1, Function1 function12) {
        this.A04 = function0;
        this.A08 = function1;
        this.A05 = function02;
        this.A06 = function03;
        this.A07 = function12;
        ConcurrentHashMap.KeySetView keySetViewNewKeySet = ConcurrentHashMap.newKeySet();
        C24750yX.A0C(keySetViewNewKeySet);
        this.A02 = keySetViewNewKeySet;
        Set setSingleton = Collections.singleton(7);
        C24750yX.A0C(setSingleton);
        this.A03 = setSingleton;
        this.A01 = new C51244OoK(this);
    }

    public static int A00(Integer num) {
        switch (num.intValue()) {
            case 1:
                return 1;
            case 2:
                return 2;
            default:
                return 0;
        }
    }

    private final void A01(int i, int i2) {
        Iterator it = this.A02.iterator();
        while (it.hasNext()) {
            AbstractC52479Po3 abstractC52479Po3 = (AbstractC52479Po3) it.next();
            if (abstractC52479Po3.A00 == i2 && A00(abstractC52479Po3.A01) > i) {
                it.remove();
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0017  */
    /* JADX WARN: Removed duplicated region for block: B:54:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private final void A02(AbstractC52479Po3 abstractC52479Po3, AbstractC52479Po3 abstractC52479Po32) {
        AbstractC52479Po3 abstractC52479Po33;
        Set set = this.A02;
        Object obj = null;
        if ((set instanceof Collection) && set.isEmpty()) {
            abstractC52479Po33 = this.A00;
            if (abstractC52479Po33 != null) {
                abstractC52479Po33 = abstractC52479Po3;
                this.A08.invoke(abstractC52479Po33);
                if (abstractC52479Po3.A00 == 5) {
                }
            }
        } else {
            Iterator it = set.iterator();
            while (it.hasNext()) {
                if (A00(((AbstractC52479Po3) it.next()).A01) > A00(abstractC52479Po3.A01)) {
                    if (abstractC52479Po32.A00 != abstractC52479Po3.A00) {
                        return;
                    }
                    Iterator it2 = set.iterator();
                    if (!it2.hasNext()) {
                        throw AnonymousClass001.A14();
                    }
                    Object next = it2.next();
                    if (it2.hasNext()) {
                        int iA00 = A00(((AbstractC52479Po3) next).A01);
                        do {
                            Object next2 = it2.next();
                            int iA002 = A00(((AbstractC52479Po3) next2).A01);
                            if (iA00 < iA002) {
                                next = next2;
                                iA00 = iA002;
                            }
                        } while (it2.hasNext());
                    }
                    int iA003 = A00(((AbstractC52479Po3) next).A01);
                    boolean z = false;
                    for (Object obj2 : set) {
                        if (A00(((AbstractC52479Po3) obj2).A01) == iA003) {
                            z = true;
                            obj = obj2;
                        }
                    }
                    if (!z) {
                        throw new NoSuchElementException(AbstractC22351AkC.A00(5));
                    }
                    this.A08.invoke(obj);
                }
            }
            abstractC52479Po33 = this.A00;
            if (abstractC52479Po33 != null || abstractC52479Po3.A01 != C0RG.A00) {
                abstractC52479Po33 = abstractC52479Po3;
            }
            this.A08.invoke(abstractC52479Po33);
            if (abstractC52479Po3.A00 == 5) {
                return;
            }
        }
        this.A06.invoke();
    }

    /* JADX WARN: Removed duplicated region for block: B:47:0x00ad  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void A03(AbstractC52479Po3 abstractC52479Po3) {
        if (abstractC52479Po3.A00 == 1 && (abstractC52479Po3 instanceof P7c)) {
            this.A00 = (P7c) abstractC52479Po3;
        }
        Function0 function0 = this.A05;
        if (AbstractC165627oS.A1a(function0)) {
            P7L p7l = P7L.A00;
            if (abstractC52479Po3.equals(p7l) && C24750yX.areEqual(this.A04.invoke(), p7l)) {
                return;
            }
        }
        AbstractC52479Po3 abstractC52479Po32 = (AbstractC52479Po3) this.A04.invoke();
        if (abstractC52479Po32 != null) {
            Integer num = abstractC52479Po3.A01;
            int iIntValue = num.intValue();
            if (iIntValue == 0) {
                int iA00 = A00(num);
                A01(iA00, 3);
                if (abstractC52479Po32.A01 == C0RG.A00) {
                    Function1 function1 = this.A08;
                    P7c p7c = this.A00;
                    if (p7c != null) {
                        abstractC52479Po3 = p7c;
                    }
                    function1.invoke(abstractC52479Po3);
                    return;
                }
                int i = abstractC52479Po3.A00;
                if (i == 5) {
                    Iterator it = this.A03.iterator();
                    while (it.hasNext()) {
                        A01(iA00, C18P.A08(it));
                    }
                }
                A01(iA00, i);
                A02(abstractC52479Po3, abstractC52479Po32);
                return;
            }
            if (iIntValue == 1) {
                int iIntValue2 = abstractC52479Po32.A01.intValue();
                if (iIntValue2 == 0) {
                    this.A08.invoke(abstractC52479Po3);
                    this.A06.invoke();
                } else if (iIntValue2 == 1) {
                    Set set = this.A02;
                    if (!set.contains(abstractC52479Po3) && !set.contains(P7J.A00)) {
                    }
                } else {
                    if (iIntValue2 != 2) {
                        throw C18N.A16();
                    }
                    A01(A00(num), abstractC52479Po3.A00);
                    A02(abstractC52479Po3, abstractC52479Po32);
                }
                this.A02.add(abstractC52479Po3);
                return;
            }
            if (iIntValue != 2) {
                throw C18N.A16();
            }
            Set set2 = this.A02;
            if (set2.contains(abstractC52479Po3)) {
                return;
            }
            if (AbstractC165627oS.A1a(function0) || !this.A03.contains(Integer.valueOf(abstractC52479Po3.A00))) {
                if ((abstractC52479Po3 instanceof P7K) && abstractC52479Po32.A01 == C0RG.A0C) {
                    return;
                }
                this.A08.invoke(abstractC52479Po3);
                set2.add(abstractC52479Po3);
                this.A06.invoke();
            }
        }
    }
}
