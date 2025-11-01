package p000X;

import com.google.common.base.Function;
import com.google.common.base.Preconditions;
import com.google.common.base.Predicate;
import dalvik.annotation.optimization.NeverInline;
import java.lang.reflect.Array;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.RandomAccess;

/* renamed from: X.2Zr */
/* loaded from: classes2.dex */
public abstract class AbstractC53412Zr {
    public static C54702cC A00(final Predicate unfiltered, final Iterable retainIfTrue) {
        if (retainIfTrue == null) {
            Preconditions.checkNotNull(retainIfTrue);
        } else {
            if (unfiltered != null) {
                return new C54702cC(unfiltered, retainIfTrue);
            }
            Preconditions.checkNotNull(unfiltered);
        }
        throw C0RU.createAndThrow();
    }

    public static C82693sX A01(final Function fromIterable, final Iterable function) {
        if (function == null) {
            Preconditions.checkNotNull(function);
        } else {
            if (fromIterable != null) {
                return new C82693sX(fromIterable, function);
            }
            Preconditions.checkNotNull(fromIterable);
        }
        throw C0RU.createAndThrow();
    }

    @NeverInline
    public static AnonymousClass659 A02(final Iterable iterable, final int numberToSkip) {
        boolean z = numberToSkip >= 0;
        if (z) {
            return new AbstractC88604Ay() { // from class: X.659
                public final /* synthetic */ int A00;
                public final /* synthetic */ Iterable A01;

                public AnonymousClass659(final Iterable iterable2, final int numberToSkip2) {
                    val$iterable = iterable2;
                    val$numberToSkip = numberToSkip2;
                }

                @Override // java.lang.Iterable
                public Iterator iterator() {
                    Iterable iterable2 = val$iterable;
                    if (iterable2 instanceof List) {
                        List list = (List) iterable2;
                        return list.subList(Math.min(list.size(), val$numberToSkip), list.size()).iterator();
                    }
                    final Iterator it = iterable2.iterator();
                    AbstractC29311Iu.A01(it, val$numberToSkip);
                    return new Iterator(this) { // from class: X.3aa
                        public boolean A00 = true;
                        public final /* synthetic */ AnonymousClass659 A01;

                        {
                            this.A01 = this;
                        }

                        @Override // java.util.Iterator
                        public boolean hasNext() {
                            return it.hasNext();
                        }

                        @Override // java.util.Iterator
                        public Object next() {
                            Object next = it.next();
                            this.A00 = false;
                            return next;
                        }

                        @Override // java.util.Iterator
                        public void remove() {
                            Preconditions.checkState(!this.A00, AbstractC50862Ofx.A00(0));
                            it.remove();
                        }
                    };
                }
            };
        }
        Preconditions.checkArgument(z, "number to skip cannot be negative");
        throw C0RU.createAndThrow();
    }

    public static C2AK A03(final Iterable iterable, final int limitSize) {
        if (iterable != null) {
            boolean z = limitSize >= 0;
            if (z) {
                return new C2AK(iterable, limitSize);
            }
            Preconditions.checkArgument(z, "limit is negative");
        } else {
            Preconditions.checkNotNull(iterable);
        }
        throw C0RU.createAndThrow();
    }

    public static Object A04(Predicate predicate, Iterable iterable) {
        Iterator it = iterable.iterator();
        if (it == null) {
            Preconditions.checkNotNull(it);
            throw C0RU.createAndThrow();
        }
        while (it.hasNext()) {
            Object next = it.next();
            if (predicate.apply(next)) {
                return next;
            }
        }
        return null;
    }

    public static Object A05(Iterable iterable) {
        Object next;
        if (iterable instanceof List) {
            List list = (List) iterable;
            if (list.isEmpty()) {
                throw AnonymousClass001.A14();
            }
            return list.get(AnonymousClass001.A05(list));
        }
        Iterator it = iterable.iterator();
        do {
            next = it.next();
        } while (it.hasNext());
        return next;
    }

    public static Object A06(Iterable iterable) {
        Iterator it = iterable.iterator();
        Object next = it.next();
        if (!it.hasNext()) {
            return next;
        }
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("expected one element but was: <");
        sbA0k.append(next);
        int i = 0;
        while (it.hasNext()) {
            AnonymousClass001.A1G(sbA0k);
            sbA0k.append(it.next());
            i++;
            if (i >= 4) {
                break;
            }
        }
        if (it.hasNext()) {
            sbA0k.append(", ...");
        }
        sbA0k.append('>');
        throw C18O.A0R(sbA0k);
    }

    public static Object A07(Iterable iterable, int position) {
        Preconditions.checkNotNull(iterable);
        if (iterable instanceof List) {
            return ((List) iterable).get(position);
        }
        Iterator it = iterable.iterator();
        int iA01 = AbstractC29311Iu.A01(it, position);
        if (it.hasNext()) {
            return it.next();
        }
        throw new IndexOutOfBoundsException(AbstractC10760Rg.A0q("position (", ") must be less than the number of elements that remained (", ")", position, iA01));
    }

    public static Object A08(Iterable iterable, int i) {
        if (iterable == null) {
            Preconditions.checkNotNull(iterable);
            throw C0RU.createAndThrow();
        }
        if (iterable instanceof List) {
            List list = (List) iterable;
            if (i < list.size()) {
                return list.get(i);
            }
        } else {
            Iterator it = iterable.iterator();
            AbstractC29311Iu.A01(it, i);
            if (it.hasNext()) {
                return it.next();
            }
        }
        return null;
    }

    public static Object A09(Iterable iterable, Object defaultValue) {
        Iterator it = iterable.iterator();
        return it.hasNext() ? it.next() : defaultValue;
    }

    public static String A0A(Iterable iterable) {
        Iterator it = iterable.iterator();
        StringBuilder sb = new StringBuilder();
        sb.append('[');
        boolean z = true;
        while (it.hasNext()) {
            if (!z) {
                AnonymousClass001.A1G(sb);
            }
            sb.append(it.next());
            z = false;
        }
        sb.append(']');
        return sb.toString();
    }

    public static void A0B(Predicate removeFrom, Iterable predicate) {
        if (!(predicate instanceof RandomAccess) || !(predicate instanceof List)) {
            Iterator it = predicate.iterator();
            Preconditions.checkNotNull(removeFrom);
            while (it.hasNext()) {
                if (removeFrom.apply(it.next())) {
                    it.remove();
                }
            }
            return;
        }
        List list = (List) predicate;
        Preconditions.checkNotNull(removeFrom);
        int i = 0;
        int i2 = 0;
        while (i < list.size()) {
            Object obj = list.get(i);
            if (!removeFrom.apply(obj)) {
                if (i > i2) {
                    try {
                        list.set(i2, obj);
                    } catch (IllegalArgumentException | UnsupportedOperationException unused) {
                        int size = list.size();
                        while (true) {
                            size--;
                            if (size <= i) {
                                break;
                            } else if (removeFrom.apply(list.get(size))) {
                                list.remove(size);
                            }
                        }
                        while (true) {
                            i--;
                            if (i < i2) {
                                return;
                            } else {
                                list.remove(i);
                            }
                        }
                    }
                }
                i2++;
            }
            i++;
        }
        list.subList(i2, list.size()).clear();
    }

    public static boolean A0C(Iterable addTo, Collection elementsToAdd) {
        if (addTo instanceof Collection) {
            return elementsToAdd.addAll((Collection) addTo);
        }
        Preconditions.checkNotNull(addTo);
        return AbstractC29311Iu.A04(elementsToAdd, addTo.iterator());
    }

    @NeverInline
    public static Object[] A0D(Iterable iterable) {
        Collection arrayList;
        if (iterable instanceof Collection) {
            arrayList = (Collection) iterable;
        } else {
            Iterator it = iterable.iterator();
            arrayList = new ArrayList();
            AbstractC29311Iu.A04(arrayList, it);
        }
        return arrayList.toArray();
    }

    public static Object[] A0E(Iterable iterable) {
        Collection arrayList;
        Object[] objArr = (Object[]) Array.newInstance((Class<?>) String.class, 0);
        if (iterable instanceof Collection) {
            arrayList = (Collection) iterable;
        } else {
            Iterator it = iterable.iterator();
            arrayList = new ArrayList();
            AbstractC29311Iu.A04(arrayList, it);
        }
        return arrayList.toArray(objArr);
    }
}
