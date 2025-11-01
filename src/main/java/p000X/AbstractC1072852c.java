package p000X;

import com.google.common.base.Preconditions;
import com.google.common.base.Predicate;
import com.google.common.base.Predicates;
import java.util.Collection;
import java.util.Iterator;

/* renamed from: X.52c */
/* loaded from: classes4.dex */
public abstract class AbstractC1072852c {
    public static C4KM A00(Predicate unfiltered, Collection predicate) {
        if (predicate instanceof C4KM) {
            C4KM c4km = (C4KM) predicate;
            return new C4KM(Predicates.and(c4km.A00, unfiltered), c4km.A01);
        }
        if (predicate == null) {
            Preconditions.checkNotNull(predicate);
        } else {
            if (unfiltered != null) {
                return new C4KM(unfiltered, predicate);
            }
            Preconditions.checkNotNull(unfiltered);
        }
        throw C0RU.createAndThrow();
    }

    public static boolean A01(Collection self, Collection c) {
        Iterator it = c.iterator();
        while (it.hasNext()) {
            if (!self.contains(it.next())) {
                return false;
            }
        }
        return true;
    }
}
