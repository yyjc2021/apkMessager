package p000X;

import com.google.common.base.Preconditions;
import com.google.common.base.Predicate;
import com.google.common.base.Predicates;
import com.google.common.collect.Maps$EntryFunction;
import dalvik.annotation.optimization.NeverInline;
import java.util.Map;
import redex.C$StoreFenceHelper;

/* renamed from: X.272 */
/* loaded from: classes2.dex */
public abstract class AnonymousClass272 {
    public static int A00(int expectedSize) {
        if (expectedSize >= 3) {
            if (expectedSize < 1073741824) {
                return (int) Math.ceil(expectedSize / 0.75d);
            }
            return Integer.MAX_VALUE;
        }
        if (expectedSize >= 0) {
            return expectedSize + 1;
        }
        L76.A00(expectedSize, "expectedSize");
        throw C0RU.createAndThrow();
    }

    public static AnonymousClass279 A01(Predicate unfiltered, final Map keyPredicate) {
        Predicates.CompositionPredicate compositionPredicate = new Predicates.CompositionPredicate(unfiltered, Maps$EntryFunction.A00);
        if (keyPredicate instanceof AnonymousClass279) {
            AnonymousClass279 anonymousClass279 = (AnonymousClass279) keyPredicate;
            return new C27A(Predicates.and(anonymousClass279.A00, compositionPredicate), anonymousClass279.A01);
        }
        Preconditions.checkNotNull(keyPredicate);
        C37l c37l = new C37l(compositionPredicate, keyPredicate);
        c37l.A00 = unfiltered;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c37l;
    }

    public static C27A A02(Predicate unfiltered, final Map valuePredicate) {
        Predicates.CompositionPredicate compositionPredicate = new Predicates.CompositionPredicate(unfiltered, Maps$EntryFunction.A01);
        if (valuePredicate instanceof AnonymousClass279) {
            AnonymousClass279 anonymousClass279 = (AnonymousClass279) valuePredicate;
            return new C27A(Predicates.and(anonymousClass279.A00, compositionPredicate), anonymousClass279.A01);
        }
        if (valuePredicate != null) {
            return new C27A(compositionPredicate, valuePredicate);
        }
        Preconditions.checkNotNull(valuePredicate);
        throw C0RU.createAndThrow();
    }

    @NeverInline
    public static Object A03(Object map, Map key) {
        if (key != null) {
            try {
                return key.get(map);
            } catch (ClassCastException | NullPointerException unused) {
                return null;
            }
        }
        Preconditions.checkNotNull(key);
        throw C0RU.createAndThrow();
    }

    public static boolean A04(Object map, Map value) {
        C123025qk c123025qk = new C123025qk(AnonymousClass001.A12(value));
        if (map == null) {
            while (c123025qk.hasNext()) {
                if (c123025qk.next() == null) {
                    return true;
                }
            }
            return false;
        }
        while (c123025qk.hasNext()) {
            if (map.equals(c123025qk.next())) {
                return true;
            }
        }
        return false;
    }

    public static boolean A05(Object map, Map object) {
        if (object == map) {
            return true;
        }
        if (map instanceof Map) {
            return object.entrySet().equals(((Map) map).entrySet());
        }
        return false;
    }
}
