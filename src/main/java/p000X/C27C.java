package p000X;

import com.google.common.base.Preconditions;
import com.google.common.base.Predicate;
import com.google.common.base.Predicates;
import com.google.common.collect.ImmutableCollection;
import com.google.common.collect.ImmutableEnumSet;
import com.google.common.collect.ImmutableSet;
import com.google.common.collect.RegularImmutableSet;
import com.google.common.collect.Sets$UnmodifiableNavigableSet;
import com.google.common.collect.SingletonImmutableSet;
import java.util.Collection;
import java.util.Collections;
import java.util.EnumSet;
import java.util.HashSet;
import java.util.Iterator;
import java.util.NavigableSet;
import java.util.Set;
import java.util.SortedSet;
import redex.C$StoreFenceHelper;

/* renamed from: X.27C */
/* loaded from: classes2.dex */
public abstract class C27C {
    public static int A00(Set s) {
        Iterator it = s.iterator();
        int iHashCode = 0;
        while (it.hasNext()) {
            Object next = it.next();
            iHashCode = ((iHashCode + (next != null ? next.hashCode() : 0)) ^ (-1)) ^ (-1);
        }
        return iHashCode;
    }

    /* JADX WARN: Removed duplicated region for block: B:37:0x001d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static ImmutableSet A01(Iterable elements) {
        EnumSet enumSetOf;
        int size;
        if (elements instanceof ImmutableEnumSet) {
            return (ImmutableSet) elements;
        }
        if (elements instanceof Collection) {
            Collection collection = (Collection) elements;
            if (!collection.isEmpty()) {
                enumSetOf = EnumSet.copyOf(collection);
                size = enumSetOf.size();
                if (size != 0) {
                    if (size == 1) {
                        return new SingletonImmutableSet(AbstractC53412Zr.A06(enumSetOf));
                    }
                    ImmutableEnumSet immutableEnumSet = new ImmutableEnumSet();
                    immutableEnumSet.A00 = enumSetOf;
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    return immutableEnumSet;
                }
            }
        } else {
            Iterator it = elements.iterator();
            if (it.hasNext()) {
                enumSetOf = EnumSet.of((Enum) it.next());
                AbstractC29311Iu.A04(enumSetOf, it);
                size = enumSetOf.size();
                if (size != 0) {
                }
            }
        }
        return RegularImmutableSet.A05;
    }

    public static C678737o A02(final Set set1, final Set set2) {
        Preconditions.checkNotNull(set1, "set1");
        Preconditions.checkNotNull(set2, "set2");
        return new C678737o(set1, set2);
    }

    public static C27N A03(final Set set1, final Set set2) {
        if (set1 == null) {
            Preconditions.checkNotNull(set1, "set1");
        } else {
            if (set2 != null) {
                return new C27N(set1, set2);
            }
            Preconditions.checkNotNull(set2, "set2");
        }
        throw C0RU.createAndThrow();
    }

    public static HashSet A04(Iterable elements) {
        if (elements instanceof Collection) {
            return new HashSet((Collection) elements);
        }
        Iterator it = elements.iterator();
        HashSet hashSetA0x = AnonymousClass001.A0x();
        AbstractC29311Iu.A04(hashSetA0x, it);
        return hashSetA0x;
    }

    public static HashSet A05(Object... elements) {
        HashSet hashSet = new HashSet(AnonymousClass272.A00(elements.length));
        Collections.addAll(hashSet, elements);
        return hashSet;
    }

    public static NavigableSet A06(NavigableSet set) {
        if ((set instanceof ImmutableCollection) || (set instanceof Sets$UnmodifiableNavigableSet)) {
            return set;
        }
        Sets$UnmodifiableNavigableSet sets$UnmodifiableNavigableSet = new Sets$UnmodifiableNavigableSet();
        Preconditions.checkNotNull(set);
        sets$UnmodifiableNavigableSet.delegate = set;
        sets$UnmodifiableNavigableSet.unmodifiableDelegate = Collections.unmodifiableSortedSet(set);
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return sets$UnmodifiableNavigableSet;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static Set A07(Predicate predicate, Set set) {
        if (set instanceof SortedSet) {
            Collection collection = (SortedSet) set;
            if (collection instanceof C27D) {
                C4KM c4km = (C4KM) collection;
                predicate = Predicates.and(c4km.A00, predicate);
                collection = c4km.A01;
            } else {
                Preconditions.checkNotNull(collection);
                Preconditions.checkNotNull(predicate);
            }
            return new POd(predicate, collection);
        }
        boolean z = set instanceof C27D;
        Collection collection2 = set;
        if (!z) {
            if (set == 0) {
                Preconditions.checkNotNull(set);
            } else if (predicate == null) {
                Preconditions.checkNotNull(predicate);
            }
            throw C0RU.createAndThrow();
        }
        C4KM c4km2 = (C4KM) set;
        predicate = Predicates.and(c4km2.A00, predicate);
        collection2 = c4km2.A01;
        return new C27D(predicate, collection2);
    }

    public static boolean A08(Object s, Set object) {
        if (object == s) {
            return true;
        }
        if (s instanceof Set) {
            Set set = (Set) s;
            try {
                if (object.size() == set.size()) {
                    if (object.containsAll(set)) {
                        return true;
                    }
                }
                return false;
            } catch (ClassCastException | NullPointerException unused) {
            }
        }
        return false;
    }

    public static boolean A09(Collection set, Set collection) {
        boolean zRemove;
        Preconditions.checkNotNull(set);
        if (set instanceof InterfaceC83833ut) {
            set = ((InterfaceC83833ut) set).AQI();
        }
        if (!(set instanceof Set) || set.size() <= collection.size()) {
            Iterator it = set.iterator();
            zRemove = false;
            while (it.hasNext()) {
                zRemove |= collection.remove(it.next());
            }
        } else {
            Iterator it2 = collection.iterator();
            zRemove = false;
            while (it2.hasNext()) {
                if (set.contains(it2.next())) {
                    it2.remove();
                    zRemove = true;
                }
            }
        }
        return zRemove;
    }
}
