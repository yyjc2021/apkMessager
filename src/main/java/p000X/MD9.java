package p000X;

import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.RandomAccess;

/* loaded from: classes9.dex */
public abstract class MD9 extends AbstractC50298OKt implements List, RandomAccess {
    public static final MDF A00 = new MDE(MD8.A02, 0);

    public static MD9 A00() {
        return MD8.A02;
    }

    public static MD9 A01(Collection collection) {
        Object[] array;
        int length;
        if (collection instanceof AbstractC50298OKt) {
            MD9 md9A09 = ((AbstractC50298OKt) collection).A09();
            if (!md9A09.A07()) {
                return md9A09;
            }
            array = md9A09.toArray();
            length = array.length;
        } else {
            array = collection.toArray();
            length = array.length;
            for (int i = 0; i < length; i++) {
                if (array[i] == null) {
                    throw AnonymousClass001.A0R(AbstractC10760Rg.A0V("at index ", i));
                }
            }
        }
        return A02(array, length);
    }

    public static MD9 A02(Object[] objArr, int i) {
        return i == 0 ? MD8.A02 : new MD8(objArr, i);
    }

    public static boolean A03(Object obj, Object obj2) {
        return obj == obj2 || (obj != null && obj.equals(obj2));
    }

    @Override // p000X.AbstractC50298OKt
    public int A08(Object[] objArr) {
        int size = size();
        for (int i = 0; i < size; i++) {
            objArr[i] = get(i);
        }
        return size;
    }

    @Override // p000X.AbstractC50298OKt
    @Deprecated
    public final MD9 A09() {
        return this;
    }

    @Override // java.util.List
    /* renamed from: A0A, reason: merged with bridge method [inline-methods] */
    public MD9 subList(int i, int i2) {
        AbstractC48727NNs.A03(i, i2, size());
        int i3 = i2 - i;
        return i3 == size() ? this : i3 == 0 ? MD8.A02 : new MDC(this, i, i3);
    }

    @Override // java.util.List
    /* renamed from: A0B, reason: merged with bridge method [inline-methods] */
    public final MDF listIterator(int i) {
        AbstractC48727NNs.A02(i, size());
        return isEmpty() ? A00 : new MDE(this, i);
    }

    @Override // java.util.List
    @Deprecated
    public final void add(int i, Object obj) {
        throw AnonymousClass001.A0p();
    }

    @Override // java.util.List
    @Deprecated
    public final boolean addAll(int i, Collection collection) {
        throw AnonymousClass001.A0p();
    }

    @Override // p000X.AbstractC50298OKt, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean contains(Object obj) {
        return indexOf(obj) >= 0;
    }

    @Override // java.util.Collection, java.util.List
    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof List) {
            List list = (List) obj;
            int size = size();
            if (size == list.size()) {
                if (list instanceof RandomAccess) {
                    for (int i = 0; i < size; i++) {
                        if (A03(get(i), list.get(i))) {
                        }
                    }
                    return true;
                }
                Iterator it = iterator();
                Iterator it2 = list.iterator();
                while (true) {
                    boolean zHasNext = it.hasNext();
                    boolean zHasNext2 = it2.hasNext();
                    if (zHasNext) {
                        if (!zHasNext2 || !A03(it.next(), it2.next())) {
                            break;
                        }
                    } else if (!zHasNext2) {
                        return true;
                    }
                }
            }
        }
        return false;
    }

    @Override // java.util.Collection, java.util.List
    public final int hashCode() {
        int size = size();
        int iA07 = 1;
        for (int i = 0; i < size; i++) {
            iA07 = C18N.A07(get(i), iA07 * 31);
        }
        return iA07;
    }

    @Override // java.util.List
    public final int indexOf(Object obj) {
        if (obj != null) {
            int size = size();
            for (int i = 0; i < size; i++) {
                if (AbstractC44814L6t.A1X(obj, this, i)) {
                    return i;
                }
            }
        }
        return -1;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.List
    public final /* synthetic */ Iterator iterator() {
        return listIterator(0);
    }

    @Override // java.util.List
    public final int lastIndexOf(Object obj) {
        if (obj != null) {
            int size = size();
            do {
                size--;
                if (size >= 0) {
                }
            } while (!AbstractC44814L6t.A1X(obj, this, size));
            return size;
        }
        return -1;
    }

    @Override // java.util.List
    @Deprecated
    public final Object remove(int i) {
        throw AnonymousClass001.A0p();
    }

    @Override // java.util.List
    @Deprecated
    public final Object set(int i, Object obj) {
        throw AnonymousClass001.A0p();
    }

    @Override // java.util.List
    public final /* synthetic */ ListIterator listIterator() {
        return listIterator(0);
    }
}
