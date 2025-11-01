package p000X;

import dalvik.annotation.optimization.NeverInline;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import kotlin.jvm.functions.Function1;
import redex.C$StoreFenceHelper;

/* renamed from: X.09O, reason: invalid class name */
/* loaded from: classes.dex */
public abstract class C09O extends AbstractC09190Ji {
    @NeverInline
    public static final Object A01(C0MR c0mr) {
        Iterator it = c0mr.iterator();
        if (it.hasNext()) {
            return it.next();
        }
        throw new IndexOutOfBoundsException(AbstractC10760Rg.A0R("Sequence doesn't contain element at index ", '.', 0));
    }

    public static final Object A02(C0MR c0mr) {
        C24750yX.A0G(c0mr, 0);
        Iterator it = c0mr.iterator();
        if (it.hasNext()) {
            return it.next();
        }
        return null;
    }

    public static final List A03(C0MR c0mr) {
        C24750yX.A0G(c0mr, 0);
        Iterator it = c0mr.iterator();
        if (!it.hasNext()) {
            return C17700kr.A00;
        }
        Object next = it.next();
        if (!it.hasNext()) {
            return C24750yX.A07(next);
        }
        ArrayList arrayListA0t = AnonymousClass001.A0t();
        while (true) {
            arrayListA0t.add(next);
            if (!it.hasNext()) {
                return arrayListA0t;
            }
            next = it.next();
        }
    }

    public static final C09Q A05(Function1 function1, C0MR c0mr) {
        return new C09Q(function1, c0mr, true);
    }

    public static final C09Q A06(C0MR c0mr) {
        return new C09Q(new C18L(0), c0mr, false);
    }

    public static final C0MR A08(Function1 function1, C0MR c0mr) {
        C24750yX.A0G(c0mr, 0);
        return A06(new C09P(function1, c0mr));
    }

    public static final C09P A0A(Function1 function1, C0MR c0mr) {
        C24750yX.A0G(c0mr, 0);
        return new C09P(function1, c0mr);
    }

    public static final C20840qc A07(Function1 function1, C0MR c0mr) {
        C19660oT c19660oT = C19660oT.A00;
        C24750yX.A0G(c19660oT, 3);
        C20840qc c20840qc = new C20840qc();
        c20840qc.A02 = c0mr;
        c20840qc.A01 = function1;
        c20840qc.A00 = c19660oT;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c20840qc;
    }

    public static final C0MR A09(C0MR c0mr, int i) {
        if (i < 0) {
            throw AbstractC10760Rg.A05("Requested element count ", " is less than zero.", i);
        }
        if (i == 0) {
            return C21100r6.A00;
        }
        if (c0mr instanceof InterfaceC21110r7) {
            return ((InterfaceC21110r7) c0mr).DEa(i);
        }
        C24750yX.A0G(c0mr, 1);
        C19460o6 c19460o6 = new C19460o6();
        c19460o6.A01 = c0mr;
        c19460o6.A00 = i;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c19460o6;
    }

    @NeverInline
    public static final int A00(C0MR c0mr) {
        Iterator it = c0mr.iterator();
        int i = 0;
        while (it.hasNext()) {
            it.next();
            i++;
            if (i < 0) {
                AbstractC16250gj.A1K();
                throw C0RU.createAndThrow();
            }
        }
        return i;
    }

    public static final Set A04(C0MR c0mr) {
        Iterator it = c0mr.iterator();
        if (!it.hasNext()) {
            return C18170lm.A00;
        }
        Object next = it.next();
        if (!it.hasNext()) {
            Set setSingleton = Collections.singleton(next);
            C24750yX.A0C(setSingleton);
            return setSingleton;
        }
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        while (true) {
            linkedHashSet.add(next);
            if (!it.hasNext()) {
                return linkedHashSet;
            }
            next = it.next();
        }
    }

    @NeverInline
    public static final void A0B(Collection collection, C0MR c0mr) {
        Iterator it = c0mr.iterator();
        while (it.hasNext()) {
            collection.add(it.next());
        }
    }
}
