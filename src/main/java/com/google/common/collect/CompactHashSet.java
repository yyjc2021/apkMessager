package com.google.common.collect;

import com.google.common.base.Objects;
import com.google.common.base.Preconditions;
import com.google.common.collect.CompactHashSet;
import java.io.IOException;
import java.io.InvalidObjectException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.io.Serializable;
import java.util.AbstractSet;
import java.util.Arrays;
import java.util.ConcurrentModificationException;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.NoSuchElementException;
import java.util.Set;
import p000X.AbstractC10760Rg;
import p000X.AbstractC59912nm;
import p000X.C0RU;
import p000X.C18N;
import p000X.C1AH;

/* loaded from: classes3.dex */
public class CompactHashSet<E> extends AbstractSet<E> implements Serializable {
    public transient int A00;
    public transient Object A01;
    public transient int[] A02;
    public transient Object[] A03;
    public transient int A04;

    public CompactHashSet(int expectedSize) {
        A06(expectedSize);
    }

    private Set A00() {
        Object obj = this.A01;
        if (obj instanceof Set) {
            return (Set) obj;
        }
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    private void readObject(ObjectInputStream stream) throws ClassNotFoundException, IOException {
        stream.defaultReadObject();
        int i = stream.readInt();
        if (i < 0) {
            throw new InvalidObjectException(AbstractC10760Rg.A0V("Invalid size: ", i));
        }
        A06(i);
        for (int i2 = 0; i2 < i; i2++) {
            add(stream.readObject());
        }
    }

    private void writeObject(ObjectOutputStream stream) throws IOException {
        stream.defaultWriteObject();
        stream.writeInt(size());
        Iterator<E> it = iterator();
        while (it.hasNext()) {
            stream.writeObject(it.next());
        }
    }

    public int A01() {
        boolean z = this.A01 == null;
        if (!z) {
            Preconditions.checkState(z, "Arrays already allocated");
            throw C0RU.createAndThrow();
        }
        int i = this.A00;
        int iMax = Math.max(4, C1AH.A00(i + 1));
        this.A01 = AbstractC59912nm.A02(iMax);
        this.A00 = (this.A00 & (-32)) | ((32 - Integer.numberOfLeadingZeros(iMax - 1)) & 31);
        this.A02 = new int[i];
        this.A03 = new Object[i];
        return i;
    }

    public int A02() {
        return isEmpty() ? -1 : 0;
    }

    public int A03(int entryIndex) {
        int i = entryIndex + 1;
        if (i >= this.A04) {
            return -1;
        }
        return i;
    }

    public int A04(int indexBeforeRemove, int indexRemoved) {
        return indexBeforeRemove - 1;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public Set A05() {
        LinkedHashSet linkedHashSet = new LinkedHashSet(((1 << (this.A00 & 31)) - 1) + 1, 1.0f);
        int iA02 = A02();
        while (iA02 >= 0) {
            Object[] objArr = this.A03;
            objArr.getClass();
            linkedHashSet.add(objArr[iA02]);
            iA02 = A03(iA02);
        }
        this.A01 = linkedHashSet;
        this.A02 = null;
        this.A03 = null;
        this.A00 += 32;
        return linkedHashSet;
    }

    public void A06(int expectedSize) {
        this.A00 = Math.min(Math.max(expectedSize, 1), 1073741823);
    }

    public void A07(int newCapacity) {
        int[] iArr = this.A02;
        iArr.getClass();
        this.A02 = Arrays.copyOf(iArr, newCapacity);
        Object[] objArr = this.A03;
        objArr.getClass();
        this.A03 = Arrays.copyOf(objArr, newCapacity);
    }

    public void A08(int dstIndex, int mask) {
        int i;
        int i2;
        Object obj = this.A01;
        obj.getClass();
        int[] iArr = this.A02;
        iArr.getClass();
        Object[] objArr = this.A03;
        objArr.getClass();
        int size = size() - 1;
        if (dstIndex >= size) {
            objArr[dstIndex] = null;
            iArr[dstIndex] = 0;
            return;
        }
        Object obj2 = objArr[size];
        objArr[dstIndex] = obj2;
        objArr[size] = null;
        iArr[dstIndex] = iArr[size];
        iArr[size] = 0;
        int iA02 = C1AH.A02(obj2) & mask;
        int iA00 = AbstractC59912nm.A00(obj, iA02);
        int i3 = size + 1;
        if (iA00 == i3) {
            AbstractC59912nm.A03(iA02, dstIndex + 1, obj);
            return;
        }
        do {
            i = iA00 - 1;
            i2 = iArr[i];
            iA00 = i2 & mask;
        } while (iA00 != i3);
        iArr[i] = (i2 & (mask ^ (-1))) | ((dstIndex + 1) & mask);
    }

    public void A09(Object entryIndex, int object, int hash, int mask) {
        int[] iArr = this.A02;
        iArr.getClass();
        iArr[object] = hash & (mask ^ (-1));
        Object[] objArr = this.A03;
        objArr.getClass();
        objArr[object] = entryIndex;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public boolean add(Object object) {
        int iMin;
        if (this.A01 == null) {
            A01();
        }
        Set setA00 = A00();
        if (setA00 == null) {
            int[] iArr = this.A02;
            iArr.getClass();
            Object[] objArr = this.A03;
            objArr.getClass();
            int i = this.A04;
            int i2 = i + 1;
            int iA02 = C1AH.A02(object);
            int i3 = (1 << (this.A00 & 31)) - 1;
            int i4 = iA02 & i3;
            Object obj = this.A01;
            obj.getClass();
            int iA00 = AbstractC59912nm.A00(obj, i4);
            if (iA00 != 0) {
                int i5 = i3 ^ (-1);
                int i6 = iA02 & i5;
                int i7 = 0;
                while (true) {
                    int i8 = iA00 - 1;
                    int i9 = iArr[i8];
                    if ((i9 & i5) == i6 && Objects.equal(object, objArr[i8])) {
                        return false;
                    }
                    int i10 = i9 & i3;
                    i7++;
                    if (i10 != 0) {
                        iA00 = i10;
                    } else if (i7 >= 9) {
                        setA00 = A05();
                    } else if (i2 <= i3) {
                        iArr[i8] = (i9 & i5) | ((i + 1) & i3);
                    }
                }
            } else if (i2 <= i3) {
                Object obj2 = this.A01;
                obj2.getClass();
                AbstractC59912nm.A03(i4, i + 1, obj2);
            } else {
                int i11 = (i3 < 32 ? 4 : 2) * (i3 + 1);
                Object objA02 = AbstractC59912nm.A02(i11);
                int i12 = i11 - 1;
                if (i != 0) {
                    AbstractC59912nm.A03(iA02 & i12, i + 1, objA02);
                }
                Object obj3 = this.A01;
                obj3.getClass();
                int[] iArr2 = this.A02;
                iArr2.getClass();
                for (int i13 = 0; i13 <= i3; i13++) {
                    int iA002 = AbstractC59912nm.A00(obj3, i13);
                    while (iA002 != 0) {
                        int i14 = iA002 - 1;
                        int i15 = iArr2[i14];
                        int i16 = (i15 & (i3 ^ (-1))) | i13;
                        int i17 = i16 & i12;
                        int iA003 = AbstractC59912nm.A00(objA02, i17);
                        AbstractC59912nm.A03(i17, iA002, objA02);
                        iArr2[i14] = (i16 & (i12 ^ (-1))) | (iA003 & i12);
                        iA002 = i15 & i3;
                    }
                }
                this.A01 = objA02;
                this.A00 = (this.A00 & (-32)) | ((32 - Integer.numberOfLeadingZeros(i12)) & 31);
                i3 = i12;
            }
            int[] iArr3 = this.A02;
            iArr3.getClass();
            int length = iArr3.length;
            if (i2 > length && (iMin = Math.min(1073741823, (Math.max(1, length >>> 1) + length) | 1)) != length) {
                A07(iMin);
            }
            A09(object, i, iA02, i3);
            this.A04 = i2;
            this.A00 += 32;
            return true;
        }
        return setA00.add(object);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public void clear() {
        if (this.A01 != null) {
            this.A00 += 32;
            Set setA00 = A00();
            if (setA00 != null) {
                this.A00 = Math.min(Math.max(size(), 3), 1073741823);
                setA00.clear();
                this.A01 = null;
            } else {
                Object[] objArr = this.A03;
                objArr.getClass();
                Arrays.fill(objArr, 0, this.A04, (Object) null);
                Object obj = this.A01;
                obj.getClass();
                if (obj instanceof byte[]) {
                    Arrays.fill((byte[]) obj, (byte) 0);
                } else if (obj instanceof short[]) {
                    Arrays.fill((short[]) obj, (short) 0);
                } else {
                    Arrays.fill((int[]) obj, 0);
                }
                int[] iArr = this.A02;
                iArr.getClass();
                Arrays.fill(iArr, 0, this.A04, 0);
            }
            this.A04 = 0;
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public boolean contains(Object object) {
        int i;
        if (!(this.A01 == null)) {
            Set setA00 = A00();
            if (setA00 != null) {
                return setA00.contains(object);
            }
            int iA02 = C1AH.A02(object);
            int i2 = (1 << (this.A00 & 31)) - 1;
            Object obj = this.A01;
            obj.getClass();
            int iA00 = AbstractC59912nm.A00(obj, iA02 & i2);
            if (iA00 != 0) {
                int i3 = i2 ^ (-1);
                int i4 = iA02 & i3;
                do {
                    int i5 = iA00 - 1;
                    int[] iArr = this.A02;
                    iArr.getClass();
                    int i6 = iArr[i5];
                    if ((i6 & i3) == i4) {
                        Object[] objArr = this.A03;
                        objArr.getClass();
                        if (Objects.equal(object, objArr[i5])) {
                            return true;
                        }
                    }
                    i = i6 & i2;
                    iA00 = i;
                } while (i != 0);
            }
        }
        return false;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public boolean isEmpty() {
        return size() == 0;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    public Iterator iterator() {
        Set setA00 = A00();
        return setA00 != null ? setA00.iterator() : new Iterator() { // from class: X.56M
            public int A00;
            public int A01;
            public int A02 = -1;

            {
                this.A01 = this.A03.A00;
                this.A00 = this.A03.A02();
            }

            @Override // java.util.Iterator
            public boolean hasNext() {
                return this.A00 >= 0;
            }

            @Override // java.util.Iterator
            public Object next() {
                CompactHashSet compactHashSet = this.A03;
                if (compactHashSet.A00 != this.A01) {
                    throw new ConcurrentModificationException();
                }
                if (!hasNext()) {
                    throw new NoSuchElementException();
                }
                int i = this.A00;
                this.A02 = i;
                Object[] objArr = compactHashSet.A03;
                objArr.getClass();
                Object obj = objArr[i];
                this.A00 = compactHashSet.A03(this.A00);
                return obj;
            }

            @Override // java.util.Iterator
            public void remove() {
                CompactHashSet compactHashSet = this.A03;
                if (compactHashSet.A00 != this.A01) {
                    throw new ConcurrentModificationException();
                }
                Preconditions.checkState(C18O.A1S(this.A02), AbstractC50862Ofx.A00(0));
                this.A01 += 32;
                int i = this.A02;
                Object[] objArr = compactHashSet.A03;
                objArr.getClass();
                compactHashSet.remove(objArr[i]);
                this.A00 = compactHashSet.A04(this.A00, this.A02);
                this.A02 = -1;
            }
        };
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public boolean remove(Object object) {
        Object obj = this.A01;
        if (!(obj == null)) {
            Set setA00 = A00();
            if (setA00 != null) {
                return setA00.remove(object);
            }
            int i = (1 << (this.A00 & 31)) - 1;
            obj.getClass();
            int[] iArr = this.A02;
            iArr.getClass();
            Object[] objArr = this.A03;
            objArr.getClass();
            int iA01 = AbstractC59912nm.A01(object, null, obj, iArr, objArr, null, i);
            if (iA01 != -1) {
                A08(iA01, i);
                this.A04--;
                this.A00 += 32;
                return true;
            }
        }
        return false;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public int size() {
        Set setA00 = A00();
        return setA00 != null ? setA00.size() : this.A04;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public Object[] toArray(Object[] a) {
        if (this.A01 == null) {
            if (a.length > 0) {
                a[0] = null;
            }
            return a;
        }
        Set setA00 = A00();
        if (setA00 != null) {
            return setA00.toArray(a);
        }
        Object[] objArr = this.A03;
        objArr.getClass();
        int i = this.A04;
        Preconditions.checkPositionIndexes(0, i, objArr.length);
        int length = a.length;
        if (length < i) {
            if (length != 0) {
                a = Arrays.copyOf(a, 0);
            }
            a = Arrays.copyOf(a, i);
        } else if (length > i) {
            a[i] = null;
        }
        System.arraycopy(objArr, 0, a, 0, i);
        return a;
    }

    public CompactHashSet() {
        A06(3);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public Object[] toArray() {
        if (this.A01 == null) {
            return C18N.A1Z();
        }
        Set setA00 = A00();
        if (setA00 != null) {
            return setA00.toArray();
        }
        Object[] objArr = this.A03;
        objArr.getClass();
        return Arrays.copyOf(objArr, this.A04);
    }
}
