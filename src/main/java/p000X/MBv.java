package p000X;

import java.util.Collection;
import java.util.Collections;
import java.util.Comparator;
import java.util.Iterator;
import java.util.NavigableSet;
import java.util.NoSuchElementException;
import java.util.Set;
import java.util.SortedSet;

/* loaded from: classes9.dex */
public final class MBv extends AbstractC46505MBw implements NavigableSet, InterfaceC50859OfV {
    public static final MBv A03;
    public transient MBv A00;
    public final transient MBq A01;
    public final transient Comparator A02;

    static {
        MC3 mc3 = MBq.A00;
        A03 = new MBv(MBp.A02, MBz.A00);
    }

    public MBv(MBq mBq, Comparator comparator) {
        this.A02 = comparator;
        this.A01 = mBq;
    }

    public static MBv A00(Comparator comparator) {
        if (MBz.A00.equals(comparator)) {
            return A03;
        }
        MC3 mc3 = MBq.A00;
        return new MBv(MBp.A02, comparator);
    }

    public static boolean A01(Iterable iterable, Comparator comparator) {
        Object objComparator;
        if (comparator == null || iterable == null) {
            throw null;
        }
        if (iterable instanceof SortedSet) {
            objComparator = ((SortedSet) iterable).comparator();
            if (objComparator == null) {
                objComparator = MBz.A00;
            }
        } else {
            if (!(iterable instanceof InterfaceC50859OfV)) {
                return false;
            }
            objComparator = ((MBv) ((InterfaceC50859OfV) iterable)).A02;
        }
        return comparator.equals(objComparator);
    }

    private final MBv A0C(Object obj, boolean z) {
        MBq mBq = this.A01;
        int iBinarySearch = Collections.binarySearch(mBq, obj, this.A02);
        if (iBinarySearch < 0) {
            iBinarySearch ^= -1;
        } else if (!z) {
            iBinarySearch++;
        }
        return A0B(iBinarySearch, mBq.size());
    }

    @Override // java.util.NavigableSet
    /* renamed from: A0A */
    public final MBv descendingSet() {
        MBv mBvA00 = this.A00;
        if (mBvA00 == null) {
            Comparator comparatorReverseOrder = Collections.reverseOrder(this.A02);
            mBvA00 = isEmpty() ? A00(comparatorReverseOrder) : new MBv(this.A01.A09(), comparatorReverseOrder);
            this.A00 = mBvA00;
            mBvA00.A00 = this;
        }
        return mBvA00;
    }

    public final MBv A0B(int i, int i2) {
        if (i == 0) {
            if (i2 == this.A01.size()) {
                return this;
            }
            i = 0;
        }
        if (i >= i2) {
            return A00(this.A02);
        }
        MBq mBq = this.A01;
        return new MBv(mBq.subList(i, i2), this.A02);
    }

    @Deprecated
    public final void addFirst(Object obj) {
        throw AnonymousClass001.A0p();
    }

    @Deprecated
    public final void addLast(Object obj) {
        throw AnonymousClass001.A0p();
    }

    @Override // java.util.NavigableSet
    public final Object ceiling(Object obj) {
        MBq mBq = this.A01;
        if (obj == null) {
            throw null;
        }
        int iBinarySearch = Collections.binarySearch(mBq, obj, this.A02);
        if (iBinarySearch < 0) {
            iBinarySearch ^= -1;
        }
        if (iBinarySearch == mBq.size()) {
            return null;
        }
        return mBq.get(iBinarySearch);
    }

    @Override // java.util.SortedSet
    public final Comparator comparator() {
        return this.A02;
    }

    @Override // p000X.AbstractC50297OKs, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean contains(Object obj) {
        if (obj != null) {
            try {
                if (Collections.binarySearch(this.A01, obj, this.A02) >= 0) {
                    return true;
                }
            } catch (ClassCastException unused) {
            }
        }
        return false;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean containsAll(Collection collection) {
        Comparator comparator = this.A02;
        if (!A01(collection, comparator) || collection.size() <= 1) {
            return super.containsAll(collection);
        }
        MC3 mc3ListIterator = this.A01.listIterator(0);
        Iterator it = collection.iterator();
        if (!mc3ListIterator.hasNext()) {
            return false;
        }
        Object next = it.next();
        Object next2 = mc3ListIterator.next();
        while (true) {
            try {
                int iCompare = comparator.compare(next2, next);
                if (iCompare >= 0) {
                    if (iCompare != 0) {
                        break;
                    }
                    if (!it.hasNext()) {
                        return true;
                    }
                    next = it.next();
                } else {
                    if (!mc3ListIterator.hasNext()) {
                        return false;
                    }
                    next2 = mc3ListIterator.next();
                }
            } catch (ClassCastException | NullPointerException unused) {
            }
        }
        return false;
    }

    @Override // java.util.NavigableSet
    public final /* bridge */ /* synthetic */ Iterator descendingIterator() {
        return this.A01.A09().listIterator(0);
    }

    @Override // p000X.AbstractC46505MBw, java.util.Collection, java.util.Set
    public final boolean equals(Object obj) {
        if (obj != this) {
            if (!(obj instanceof Set)) {
                return false;
            }
            Set set = (Set) obj;
            MBq mBq = this.A01;
            if (mBq.size() != set.size()) {
                return false;
            }
            if (!isEmpty()) {
                Comparator comparator = this.A02;
                if (!A01(set, comparator)) {
                    return containsAll(set);
                }
                Iterator it = set.iterator();
                try {
                    MC3 mc3ListIterator = mBq.listIterator(0);
                    while (mc3ListIterator.hasNext()) {
                        Object next = mc3ListIterator.next();
                        Object next2 = it.next();
                        if (next2 == null || comparator.compare(next, next2) != 0) {
                            return false;
                        }
                    }
                } catch (ClassCastException | NoSuchElementException unused) {
                    return false;
                }
            }
        }
        return true;
    }

    @Override // java.util.SortedSet
    public final Object first() {
        if (isEmpty()) {
            throw AnonymousClass001.A14();
        }
        return C18N.A0p(this.A01);
    }

    @Override // java.util.NavigableSet
    public final Object floor(Object obj) {
        if (obj == null) {
            throw null;
        }
        MBq mBq = this.A01;
        int iBinarySearch = Collections.binarySearch(mBq, obj, this.A02);
        int i = iBinarySearch ^ (-1);
        if (iBinarySearch >= 0) {
            i = iBinarySearch + 1;
        }
        int i2 = i - 1;
        if (i2 == -1) {
            return null;
        }
        return mBq.get(i2);
    }

    public final Object getFirst() {
        return first();
    }

    public final Object getLast() {
        return last();
    }

    @Override // java.util.NavigableSet, java.util.SortedSet
    public final /* synthetic */ SortedSet headSet(Object obj) {
        if (obj == null) {
            throw null;
        }
        int iBinarySearch = Collections.binarySearch(this.A01, obj, this.A02);
        if (iBinarySearch < 0) {
            iBinarySearch ^= -1;
        }
        return A0B(0, iBinarySearch);
    }

    @Override // java.util.NavigableSet
    public final Object higher(Object obj) {
        MBq mBq = this.A01;
        if (obj == null) {
            throw null;
        }
        int iBinarySearch = Collections.binarySearch(mBq, obj, this.A02);
        int i = iBinarySearch ^ (-1);
        if (iBinarySearch >= 0) {
            i = iBinarySearch + 1;
        }
        if (i == mBq.size()) {
            return null;
        }
        return mBq.get(i);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set, java.util.NavigableSet
    public final /* synthetic */ Iterator iterator() {
        return this.A01.listIterator(0);
    }

    @Override // java.util.SortedSet
    public final Object last() {
        if (isEmpty()) {
            throw AnonymousClass001.A14();
        }
        MBq mBq = this.A01;
        return mBq.get(ECF.A06(mBq));
    }

    @Override // java.util.NavigableSet
    public final Object lower(Object obj) {
        if (obj == null) {
            throw null;
        }
        MBq mBq = this.A01;
        int iBinarySearch = Collections.binarySearch(mBq, obj, this.A02);
        if (iBinarySearch < 0) {
            iBinarySearch ^= -1;
        }
        int i = iBinarySearch - 1;
        if (i == -1) {
            return null;
        }
        return mBq.get(i);
    }

    @Override // java.util.NavigableSet
    @Deprecated
    public final Object pollFirst() {
        throw AnonymousClass001.A0p();
    }

    @Override // java.util.NavigableSet
    @Deprecated
    public final Object pollLast() {
        throw AnonymousClass001.A0p();
    }

    @Deprecated
    public final Object removeFirst() {
        throw AnonymousClass001.A0p();
    }

    @Deprecated
    public final Object removeLast() {
        throw AnonymousClass001.A0p();
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final int size() {
        return this.A01.size();
    }

    @Override // java.util.NavigableSet, java.util.SortedSet
    public final /* bridge */ /* synthetic */ SortedSet subSet(Object obj, Object obj2) {
        if (obj == null || obj2 == null) {
            throw null;
        }
        if (this.A02.compare(obj, obj2) > 0) {
            throw new IllegalArgumentException();
        }
        MBv mBvA0C = A0C(obj, true);
        int iBinarySearch = Collections.binarySearch(mBvA0C.A01, obj2, mBvA0C.A02);
        if (iBinarySearch < 0) {
            iBinarySearch ^= -1;
        }
        return mBvA0C.A0B(0, iBinarySearch);
    }

    @Override // java.util.NavigableSet, java.util.SortedSet
    public final /* synthetic */ SortedSet tailSet(Object obj) {
        if (obj != null) {
            return A0C(obj, true);
        }
        throw null;
    }

    @Override // java.util.NavigableSet
    public final /* synthetic */ NavigableSet headSet(Object obj, boolean z) {
        if (obj != null) {
            int iBinarySearch = Collections.binarySearch(this.A01, obj, this.A02);
            if (iBinarySearch >= 0) {
                if (z) {
                    iBinarySearch++;
                }
            } else {
                iBinarySearch ^= -1;
            }
            return A0B(0, iBinarySearch);
        }
        throw null;
    }

    @Override // java.util.NavigableSet
    public final /* bridge */ /* synthetic */ NavigableSet subSet(Object obj, boolean z, Object obj2, boolean z2) {
        if (obj != null && obj2 != null) {
            if (this.A02.compare(obj, obj2) <= 0) {
                MBv mBvA0C = A0C(obj, z);
                int iBinarySearch = Collections.binarySearch(mBvA0C.A01, obj2, mBvA0C.A02);
                if (iBinarySearch >= 0) {
                    if (z2) {
                        iBinarySearch++;
                    }
                } else {
                    iBinarySearch ^= -1;
                }
                return mBvA0C.A0B(0, iBinarySearch);
            }
            throw new IllegalArgumentException();
        }
        throw null;
    }

    @Override // java.util.NavigableSet
    public final /* synthetic */ NavigableSet tailSet(Object obj, boolean z) {
        if (obj != null) {
            return A0C(obj, z);
        }
        throw null;
    }
}
