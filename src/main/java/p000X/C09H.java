package p000X;

import java.io.NotSerializableException;
import java.io.Serializable;
import java.util.AbstractList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.RandomAccess;
import redex.C$StoreFenceHelper;

/* renamed from: X.09H */
/* loaded from: classes.dex */
public final class C09H<E> extends C0NM<E> implements List<E>, RandomAccess, Serializable, C0KQ {
    public static final C09H A00;
    public Object[] backing;
    public boolean isReadOnly;
    public int length;

    static {
        C09H c09h = new C09H(0);
        c09h.isReadOnly = true;
        A00 = c09h;
    }

    public static final int A00(Collection collection, C09H c09h, int i, int i2, boolean z) {
        int i3 = 0;
        int i4 = 0;
        while (i3 < i2) {
            if (collection.contains(c09h.backing[i + i3]) == z) {
                Object[] objArr = c09h.backing;
                objArr[i4 + i] = objArr[i3 + i];
                i4++;
                i3++;
            } else {
                i3++;
            }
        }
        int i5 = i2 - i4;
        Object[] objArr2 = c09h.backing;
        C14O.A0P(objArr2, objArr2, i + i4, i2 + i, c09h.length);
        Object[] objArr3 = c09h.backing;
        int i6 = c09h.length;
        AbstractC265815s.A01(objArr3, i6 - i5, i6);
        if (i5 > 0) {
            ((AbstractList) c09h).modCount++;
        }
        c09h.length -= i5;
        return i5;
    }

    @Override // java.util.AbstractList, java.util.List
    public boolean addAll(int i, Collection collection) {
        C24750yX.A0G(collection, 1);
        A06(this);
        AbstractC18550mR.A01(i, this.length);
        int size = collection.size();
        A05(collection, this, i, size);
        return size > 0;
    }

    @Override // java.util.AbstractList, java.util.List
    public int indexOf(Object obj) {
        for (int i = 0; i < this.length; i++) {
            if (C24750yX.areEqual(this.backing[i], obj)) {
                return i;
            }
        }
        return -1;
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.List
    public Iterator iterator() {
        return listIterator(0);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean removeAll(Collection collection) {
        C24750yX.A0G(collection, 0);
        A06(this);
        return A00(collection, this, 0, this.length, false) > 0;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean retainAll(Collection collection) {
        C24750yX.A0G(collection, 0);
        A06(this);
        return A00(collection, this, 0, this.length, true) > 0;
    }

    @Override // java.util.AbstractList, java.util.List
    public List subList(int i, int i2) {
        AbstractC18550mR.A03(i, i2, this.length);
        return new C10J(null, this, this.backing, i, i2 - i);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public Object[] toArray(Object[] objArr) {
        C24750yX.A0G(objArr, 0);
        int length = objArr.length;
        int i = this.length;
        Object[] objArr2 = this.backing;
        if (length < i) {
            Object[] objArrCopyOfRange = Arrays.copyOfRange(objArr2, 0, i, objArr.getClass());
            C24750yX.A0C(objArrCopyOfRange);
            return objArrCopyOfRange;
        }
        C14O.A0P(objArr2, objArr, 0, 0, i);
        int i2 = this.length;
        if (i2 < length) {
            objArr[i2] = null;
        }
        return objArr;
    }

    public static final Object A02(C09H c09h, int i) {
        ((AbstractList) c09h).modCount++;
        Object[] objArr = c09h.backing;
        Object obj = objArr[i];
        int i2 = i + 1;
        System.arraycopy(objArr, i2, objArr, i, c09h.length - i2);
        Object[] objArr2 = c09h.backing;
        int i3 = c09h.length - 1;
        C24750yX.A0G(objArr2, 0);
        objArr2[i3] = null;
        c09h.length--;
        return obj;
    }

    private final void A03(int i, int i2) {
        int i3 = this.length + i2;
        if (i3 < 0) {
            throw new OutOfMemoryError();
        }
        Object[] objArrCopyOf = this.backing;
        int length = objArrCopyOf.length;
        if (i3 > length) {
            int i4 = length + (length >> 1);
            if (i4 - i3 < 0) {
                i4 = i3;
            }
            int i5 = 2147483639;
            if (i4 - 2147483639 <= 0) {
                i5 = i4;
            } else if (i3 > 2147483639) {
                i5 = Integer.MAX_VALUE;
            }
            objArrCopyOf = Arrays.copyOf(objArrCopyOf, i5);
            C24750yX.A0C(objArrCopyOf);
            this.backing = objArrCopyOf;
        }
        C14O.A0P(objArrCopyOf, objArrCopyOf, i + i2, i, this.length);
        this.length += i2;
    }

    public static final void A04(Object obj, C09H c09h, int i) {
        ((AbstractList) c09h).modCount++;
        c09h.A03(i, 1);
        c09h.backing[i] = obj;
    }

    public static final void A05(Collection collection, C09H c09h, int i, int i2) {
        ((AbstractList) c09h).modCount++;
        c09h.A03(i, i2);
        Iterator<E> it = collection.iterator();
        for (int i3 = 0; i3 < i2; i3++) {
            c09h.backing[i + i3] = it.next();
        }
    }

    public static final void A06(C09H c09h) {
        if (c09h.isReadOnly) {
            throw AnonymousClass001.A0p();
        }
    }

    public static final void A07(C09H c09h, int i, int i2) {
        if (i2 > 0) {
            ((AbstractList) c09h).modCount++;
        }
        Object[] objArr = c09h.backing;
        C14O.A0P(objArr, objArr, i, i + i2, c09h.length);
        Object[] objArr2 = c09h.backing;
        int i3 = c09h.length;
        AbstractC265815s.A01(objArr2, i3 - i2, i3);
        c09h.length -= i2;
    }

    private final Object writeReplace() throws NotSerializableException {
        if (!this.isReadOnly) {
            throw new NotSerializableException("The list cannot be serialized while it is being built.");
        }
        C21240rK c21240rK = new C21240rK();
        c21240rK.collection = this;
        c21240rK.tag = 0;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c21240rK;
    }

    @Override // p000X.C0NM
    public int A0N() {
        return this.length;
    }

    @Override // java.util.AbstractList, java.util.Collection, java.util.List
    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof List)) {
            return false;
        }
        List list = (List) obj;
        Object[] objArr = this.backing;
        int i = this.length;
        if (i != list.size()) {
            return false;
        }
        for (int i2 = 0; i2 < i; i2++) {
            if (!C24750yX.areEqual(objArr[i2], list.get(i2))) {
                return false;
            }
        }
        return true;
    }

    @Override // java.util.AbstractList, java.util.List
    public Object get(int i) {
        int i2 = this.length;
        if (i < 0 || i >= i2) {
            AbstractC18550mR.A00(i, i2);
        }
        return this.backing[i];
    }

    @Override // java.util.AbstractList, java.util.Collection, java.util.List
    public int hashCode() {
        Object[] objArr = this.backing;
        int i = this.length;
        int iA03 = 1;
        for (int i2 = 0; i2 < i; i2++) {
            iA03 = (iA03 * 31) + AnonymousClass001.A03(objArr[i2]);
        }
        return iA03;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean isEmpty() {
        return this.length == 0;
    }

    @Override // java.util.AbstractList, java.util.List
    public int lastIndexOf(Object obj) {
        int i = this.length;
        do {
            i--;
            if (i < 0) {
                return -1;
            }
        } while (!C24750yX.areEqual(this.backing[i], obj));
        return i;
    }

    @Override // java.util.AbstractList, java.util.List
    public ListIterator listIterator(int i) {
        int i2 = this.length;
        if (i < 0 || i > i2) {
            AbstractC18550mR.A01(i, i2);
        }
        return new C09N(this, i);
    }

    @Override // java.util.AbstractCollection
    public String toString() {
        return AbstractC265815s.A00(this, this.backing, 0, this.length);
    }

    public C09H(int i) {
        if (i < 0) {
            throw AnonymousClass001.A0L("capacity must be non-negative.");
        }
        this.backing = new Object[i];
    }

    @Override // p000X.C0NM
    public Object A0O(int i) {
        A06(this);
        AbstractC18550mR.A00(i, this.length);
        return A02(this, i);
    }

    @Override // p000X.C0NM, java.util.AbstractList, java.util.List
    public void add(int i, Object obj) {
        A06(this);
        AbstractC18550mR.A01(i, this.length);
        A04(obj, this, i);
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public void clear() {
        A06(this);
        A07(this, 0, this.length);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean remove(Object obj) {
        A06(this);
        int iIndexOf = indexOf(obj);
        if (iIndexOf < 0) {
            return false;
        }
        remove(iIndexOf);
        return true;
    }

    @Override // p000X.C0NM, java.util.AbstractList, java.util.List
    public Object set(int i, Object obj) {
        A06(this);
        AbstractC18550mR.A00(i, this.length);
        Object[] objArr = this.backing;
        Object obj2 = objArr[i];
        objArr[i] = obj;
        return obj2;
    }

    public C09H() {
        this(10);
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean add(Object obj) {
        if (this.isReadOnly) {
            A06(this);
        }
        A04(obj, this, this.length);
        return true;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean addAll(Collection collection) {
        C24750yX.A0G(collection, 0);
        if (this.isReadOnly) {
            A06(this);
        }
        int size = collection.size();
        A05(collection, this, this.length, size);
        if (size <= 0) {
            return false;
        }
        return true;
    }

    @Override // java.util.AbstractList, java.util.List
    public ListIterator listIterator() {
        return listIterator(0);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public Object[] toArray() {
        return C14O.A0S(this.backing, 0, this.length);
    }
}
