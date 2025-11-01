package p000X;

import com.google.common.base.Preconditions;
import com.google.common.base.Predicate;
import dalvik.annotation.optimization.NeverInline;
import java.util.Collection;
import java.util.Iterator;
import redex.C$StoreFenceHelper;

/* renamed from: X.1Iu */
/* loaded from: classes2.dex */
public abstract class AbstractC29311Iu {
    @NeverInline
    public static int A00(Predicate iterator, Iterator predicate) {
        if (iterator == null) {
            Preconditions.checkNotNull(iterator, "predicate");
            throw C0RU.createAndThrow();
        }
        int i = 0;
        while (predicate.hasNext()) {
            if (iterator.apply(predicate.next())) {
                return i;
            }
            i++;
        }
        return -1;
    }

    @NeverInline
    public static int A01(Iterator iterator, int numberToAdvance) {
        Preconditions.checkNotNull(iterator);
        int i = 0;
        Preconditions.checkArgument(C18O.A1S(numberToAdvance), "numberToAdvance must be nonnegative");
        while (i < numberToAdvance && iterator.hasNext()) {
            iterator.next();
            i++;
        }
        return i;
    }

    public static C74073aW A02(Iterator iterator) {
        if (iterator instanceof C74073aW) {
            return (C74073aW) iterator;
        }
        C74073aW c74073aW = new C74073aW();
        Preconditions.checkNotNull(iterator);
        c74073aW.A00 = iterator;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c74073aW;
    }

    public static void A03(Iterator iterator) {
        Preconditions.checkNotNull(iterator);
        while (iterator.hasNext()) {
            iterator.next();
            iterator.remove();
        }
    }

    public static boolean A04(Collection addTo, Iterator iterator) {
        if (addTo == null) {
            Preconditions.checkNotNull(addTo);
        } else {
            if (iterator != null) {
                boolean zAdd = false;
                while (iterator.hasNext()) {
                    zAdd |= addTo.add(iterator.next());
                }
                return zAdd;
            }
            Preconditions.checkNotNull(iterator);
        }
        throw C0RU.createAndThrow();
    }
}
