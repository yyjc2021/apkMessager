package p000X;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;

/* renamed from: X.177 */
/* loaded from: classes.dex */
public abstract class AnonymousClass177 extends AbstractC16250gj {
    public static final int A1Q(Iterable iterable, int i) {
        C24750yX.A0G(iterable, 0);
        return iterable instanceof Collection ? ((Collection) iterable).size() : i;
    }

    public static final ArrayList A1T(Iterable iterable) {
        C24750yX.A0G(iterable, 0);
        ArrayList arrayListA0t = AnonymousClass001.A0t();
        Iterator it = iterable.iterator();
        while (it.hasNext()) {
            AbstractC11850Vz.A05((Iterable) it.next(), arrayListA0t);
        }
        return arrayListA0t;
    }

    public static ArrayList A1R(Iterable iterable) {
        return new ArrayList(A1Q(iterable, 10));
    }

    public static ArrayList A1S(Iterable iterable) {
        return new ArrayList(A1Q(iterable, 10));
    }
}
