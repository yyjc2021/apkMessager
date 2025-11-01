package p000X;

import java.io.NotSerializableException;
import java.io.Serializable;
import java.util.AbstractList;
import java.util.Arrays;
import java.util.Collection;
import java.util.ConcurrentModificationException;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.RandomAccess;
import redex.C$StoreFenceHelper;

/* renamed from: X.10J, reason: invalid class name */
/* loaded from: classes.dex */
public final class C10J<E> extends C0NM<E> implements List<E>, RandomAccess, Serializable, C0KQ {
    public Object[] backing;
    public int length;
    public final int offset;
    public final C10J parent;
    public final C09H root;

    public C10J(C10J c10j, C09H c09h, Object[] objArr, int i, int i2) {
        C24750yX.A0G(objArr, 1);
        C24750yX.A0G(c09h, 5);
        this.backing = objArr;
        this.offset = i;
        this.length = i2;
        this.parent = c10j;
        this.root = c09h;
        ((AbstractList) this).modCount = ((AbstractList) c09h).modCount;
    }

    @Override // java.util.AbstractList, java.util.List
    public boolean addAll(int i, Collection collection) {
        C24750yX.A0G(collection, 1);
        A04();
        A03();
        AbstractC18550mR.A01(i, this.length);
        int size = collection.size();
        A07(this.offset + i, collection, size);
        return size > 0;
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.List
    public Iterator iterator() {
        return listIterator(0);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean removeAll(Collection collection) {
        C24750yX.A0G(collection, 0);
        A04();
        A03();
        return A00(collection, this.offset, this.length, false) > 0;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean retainAll(Collection collection) {
        C24750yX.A0G(collection, 0);
        A04();
        A03();
        return A00(collection, this.offset, this.length, true) > 0;
    }

    @Override // java.util.AbstractList, java.util.List
    public List subList(int i, int i2) {
        AbstractC18550mR.A03(i, i2, this.length);
        return new C10J(this, this.root, this.backing, this.offset + i, i2 - i);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public Object[] toArray(Object[] objArr) {
        C24750yX.A0G(objArr, 0);
        A03();
        int length = objArr.length;
        int i = this.length;
        Object[] objArr2 = this.backing;
        int i2 = this.offset;
        int i3 = i + i2;
        if (length < i) {
            Object[] objArrCopyOfRange = Arrays.copyOfRange(objArr2, i2, i3, objArr.getClass());
            C24750yX.A0C(objArrCopyOfRange);
            return objArrCopyOfRange;
        }
        C14O.A0P(objArr2, objArr, 0, i2, i3);
        int i4 = this.length;
        if (i4 < length) {
            objArr[i4] = null;
        }
        return objArr;
    }

    private final int A00(Collection collection, int i, int i2, boolean z) {
        C10J c10j = this.parent;
        int iA00 = c10j != null ? c10j.A00(collection, i, i2, z) : C09H.A00(collection, this.root, i, i2, z);
        if (iA00 > 0) {
            ((AbstractList) this).modCount++;
        }
        this.length -= iA00;
        return iA00;
    }

    private final Object A02(int i) {
        ((AbstractList) this).modCount++;
        C10J c10j = this.parent;
        this.length--;
        return c10j != null ? c10j.A02(i) : C09H.A02(this.root, i);
    }

    private final void A03() {
        if (((AbstractList) this.root).modCount != ((AbstractList) this).modCount) {
            throw new ConcurrentModificationException();
        }
    }

    private final void A04() {
        C09H c09h = this.root;
        C09H c09h2 = C09H.A00;
        if (c09h.isReadOnly) {
            throw AnonymousClass001.A0p();
        }
    }

    private final void A05(int i, int i2) {
        if (i2 > 0) {
            ((AbstractList) this).modCount++;
        }
        C10J c10j = this.parent;
        if (c10j != null) {
            c10j.A05(i, i2);
        } else {
            C09H.A07(this.root, i, i2);
        }
        this.length -= i2;
    }

    private final void A06(int i, Object obj) {
        ((AbstractList) this).modCount++;
        C10J c10j = this.parent;
        if (c10j != null) {
            c10j.A06(i, obj);
        } else {
            C09H.A04(obj, this.root, i);
        }
        C09H c09h = this.root;
        C09H c09h2 = C09H.A00;
        this.backing = c09h.backing;
        this.length++;
    }

    private final void A07(int i, Collection collection, int i2) {
        ((AbstractList) this).modCount++;
        C10J c10j = this.parent;
        if (c10j != null) {
            c10j.A07(i, collection, i2);
        } else {
            C09H.A05(collection, this.root, i, i2);
        }
        C09H c09h = this.root;
        C09H c09h2 = C09H.A00;
        this.backing = c09h.backing;
        this.length += i2;
    }

    private final Object writeReplace() throws NotSerializableException {
        C09H c09h = this.root;
        C09H c09h2 = C09H.A00;
        if (!c09h.isReadOnly) {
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
        A03();
        return this.length;
    }

    @Override // p000X.C0NM
    public Object A0O(int i) {
        A04();
        A03();
        AbstractC18550mR.A00(i, this.length);
        return A02(this.offset + i);
    }

    @Override // p000X.C0NM, java.util.AbstractList, java.util.List
    public void add(int i, Object obj) {
        A04();
        A03();
        AbstractC18550mR.A01(i, this.length);
        A06(this.offset + i, obj);
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public void clear() {
        A04();
        A03();
        A05(this.offset, this.length);
    }

    @Override // java.util.AbstractList, java.util.Collection, java.util.List
    public boolean equals(Object obj) {
        A03();
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof List)) {
            return false;
        }
        List list = (List) obj;
        Object[] objArr = this.backing;
        int i = this.offset;
        int i2 = this.length;
        if (i2 != list.size()) {
            return false;
        }
        for (int i3 = 0; i3 < i2; i3++) {
            if (!C24750yX.areEqual(objArr[i + i3], list.get(i3))) {
                return false;
            }
        }
        return true;
    }

    @Override // java.util.AbstractList, java.util.List
    public Object get(int i) {
        A03();
        AbstractC18550mR.A00(i, this.length);
        return this.backing[this.offset + i];
    }

    @Override // java.util.AbstractList, java.util.Collection, java.util.List
    public int hashCode() {
        A03();
        Object[] objArr = this.backing;
        int i = this.offset;
        int i2 = this.length;
        int iA03 = 1;
        for (int i3 = 0; i3 < i2; i3++) {
            iA03 = (iA03 * 31) + AnonymousClass001.A03(objArr[i + i3]);
        }
        return iA03;
    }

    @Override // java.util.AbstractList, java.util.List
    public int indexOf(Object obj) {
        A03();
        for (int i = 0; i < this.length; i++) {
            if (C24750yX.areEqual(this.backing[this.offset + i], obj)) {
                return i;
            }
        }
        return -1;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean isEmpty() {
        A03();
        return this.length == 0;
    }

    @Override // java.util.AbstractList, java.util.List
    public int lastIndexOf(Object obj) {
        A03();
        int i = this.length;
        do {
            i--;
            if (i < 0) {
                return -1;
            }
        } while (!C24750yX.areEqual(this.backing[this.offset + i], obj));
        return i;
    }

    @Override // java.util.AbstractList, java.util.List
    public ListIterator listIterator(int i) {
        A03();
        AbstractC18550mR.A01(i, this.length);
        C10F c10f = new C10F();
        c10f.A03 = this;
        c10f.A01 = i;
        c10f.A02 = -1;
        c10f.A00 = ((AbstractList) this).modCount;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c10f;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean remove(Object obj) {
        A04();
        A03();
        int iIndexOf = indexOf(obj);
        if (iIndexOf < 0) {
            return false;
        }
        remove(iIndexOf);
        return true;
    }

    @Override // p000X.C0NM, java.util.AbstractList, java.util.List
    public Object set(int i, Object obj) {
        A04();
        A03();
        AbstractC18550mR.A00(i, this.length);
        Object[] objArr = this.backing;
        int i2 = this.offset + i;
        Object obj2 = objArr[i2];
        objArr[i2] = obj;
        return obj2;
    }

    @Override // java.util.AbstractCollection
    public String toString() {
        A03();
        return AbstractC265815s.A00(this, this.backing, this.offset, this.length);
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean add(Object obj) {
        A04();
        A03();
        A06(this.offset + this.length, obj);
        return true;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean addAll(Collection collection) {
        C24750yX.A0G(collection, 0);
        A04();
        A03();
        int size = collection.size();
        A07(this.offset + this.length, collection, size);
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
        A03();
        Object[] objArr = this.backing;
        int i = this.offset;
        return C14O.A0S(objArr, i, this.length + i);
    }
}
