package com.google.common.collect;

import com.google.common.base.Objects;
import com.google.common.base.Preconditions;
import com.google.common.collect.CompactHashMap;
import java.io.IOException;
import java.io.InvalidObjectException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.io.Serializable;
import java.util.AbstractCollection;
import java.util.AbstractMap;
import java.util.AbstractSet;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;
import p000X.AbstractC10760Rg;
import p000X.AbstractC59912nm;
import p000X.AnonymousClass001;
import p000X.C0RU;
import p000X.C1AH;
import p000X.C94934cS;

/* loaded from: classes2.dex */
public class CompactHashMap<K, V> extends AbstractMap<K, V> implements Serializable {
    public static final Object A09 = new Object();
    public transient int A00;
    public transient int A01;
    public transient Object A02;
    public transient int[] A03;
    public transient Object[] A04;
    public transient Object[] A05;
    public transient Collection A06;
    public transient Set A07;
    public transient Set A08;

    public CompactHashMap(int expectedSize) {
        A0B(expectedSize);
    }

    public static int A00(CompactHashMap compactHashMap, Object obj) {
        if (!(compactHashMap.A02 == null)) {
            int iA02 = C1AH.A02(obj);
            int i = (1 << (compactHashMap.A00 & 31)) - 1;
            Object obj2 = compactHashMap.A02;
            obj2.getClass();
            int iA00 = AbstractC59912nm.A00(obj2, iA02 & i);
            if (iA00 != 0) {
                int i2 = i ^ (-1);
                int i3 = iA02 & i2;
                do {
                    int i4 = iA00 - 1;
                    int[] iArr = compactHashMap.A03;
                    iArr.getClass();
                    int i5 = iArr[i4];
                    if ((i5 & i2) == i3) {
                        Object[] objArr = compactHashMap.A04;
                        objArr.getClass();
                        if (Objects.equal(obj, objArr[i4])) {
                            return i4;
                        }
                    }
                    iA00 = i5 & i;
                } while (iA00 != 0);
            }
        }
        return -1;
    }

    public static Object A01(CompactHashMap compactHashMap, Object obj) {
        Object obj2 = compactHashMap.A02;
        if (obj2 != null) {
            int i = (1 << (compactHashMap.A00 & 31)) - 1;
            int[] iArr = compactHashMap.A03;
            iArr.getClass();
            Object[] objArr = compactHashMap.A04;
            objArr.getClass();
            int iA01 = AbstractC59912nm.A01(obj, null, obj2, iArr, objArr, null, i);
            if (iA01 != -1) {
                Object[] objArr2 = compactHashMap.A05;
                objArr2.getClass();
                Object obj3 = objArr2[iA01];
                compactHashMap.A0D(iA01, i);
                compactHashMap.A01--;
                compactHashMap.A00 += 32;
                return obj3;
            }
        }
        return A09;
    }

    /* JADX WARN: Multi-variable type inference failed */
    private void readObject(ObjectInputStream stream) throws ClassNotFoundException, IOException {
        stream.defaultReadObject();
        int i = stream.readInt();
        if (i < 0) {
            throw new InvalidObjectException(AbstractC10760Rg.A0V("Invalid size: ", i));
        }
        A0B(i);
        for (int i2 = 0; i2 < i; i2++) {
            put(stream.readObject(), stream.readObject());
        }
    }

    private void writeObject(ObjectOutputStream stream) throws IOException {
        stream.defaultWriteObject();
        stream.writeInt(size());
        Map mapA03 = A03();
        Iterator itA12 = mapA03 != null ? AnonymousClass001.A12(mapA03) : new C94934cS(this);
        while (itA12.hasNext()) {
            Map.Entry entryA13 = AnonymousClass001.A13(itA12);
            stream.writeObject(entryA13.getKey());
            stream.writeObject(entryA13.getValue());
        }
    }

    public Map A03() {
        Object obj = this.A02;
        if (obj instanceof Map) {
            return (Map) obj;
        }
        return null;
    }

    public int A04() {
        boolean z = this.A02 == null;
        if (!z) {
            Preconditions.checkState(z, "Arrays already allocated");
            throw C0RU.createAndThrow();
        }
        int i = this.A00;
        int iMax = Math.max(4, C1AH.A00(i + 1));
        this.A02 = AbstractC59912nm.A02(iMax);
        this.A00 = (this.A00 & (-32)) | ((32 - Integer.numberOfLeadingZeros(iMax - 1)) & 31);
        this.A03 = new int[i];
        this.A04 = new Object[i];
        this.A05 = new Object[i];
        return i;
    }

    public int A05() {
        return isEmpty() ? -1 : 0;
    }

    public int A06(int entryIndex) {
        int i = entryIndex + 1;
        if (i >= this.A01) {
            return -1;
        }
        return i;
    }

    public int A07(int indexBeforeRemove, int indexRemoved) {
        return indexBeforeRemove - 1;
    }

    public LinkedHashMap A08(int tableSize) {
        return new LinkedHashMap(tableSize, 1.0f);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public Map A09() {
        LinkedHashMap linkedHashMapA08 = A08(((1 << (this.A00 & 31)) - 1) + 1);
        int iA05 = A05();
        while (iA05 >= 0) {
            Object[] objArr = this.A04;
            objArr.getClass();
            Object obj = objArr[iA05];
            Object[] objArr2 = this.A05;
            objArr2.getClass();
            linkedHashMapA08.put(obj, objArr2[iA05]);
            iA05 = A06(iA05);
        }
        this.A02 = linkedHashMapA08;
        this.A03 = null;
        this.A04 = null;
        this.A05 = null;
        this.A00 += 32;
        return linkedHashMapA08;
    }

    public void A0A(int index) {
    }

    public void A0B(int expectedSize) {
        boolean z = expectedSize >= 0;
        if (z) {
            this.A00 = Math.min(Math.max(expectedSize, 1), 1073741823);
        } else {
            Preconditions.checkArgument(z, "Expected size must be >= 0");
            throw C0RU.createAndThrow();
        }
    }

    public void A0C(int newCapacity) {
        int[] iArr = this.A03;
        iArr.getClass();
        this.A03 = Arrays.copyOf(iArr, newCapacity);
        Object[] objArr = this.A04;
        objArr.getClass();
        this.A04 = Arrays.copyOf(objArr, newCapacity);
        Object[] objArr2 = this.A05;
        objArr2.getClass();
        this.A05 = Arrays.copyOf(objArr2, newCapacity);
    }

    public void A0D(int dstIndex, int mask) {
        int i;
        int i2;
        Object obj = this.A02;
        obj.getClass();
        int[] iArr = this.A03;
        iArr.getClass();
        Object[] objArr = this.A04;
        objArr.getClass();
        Object[] objArr2 = this.A05;
        objArr2.getClass();
        int size = size() - 1;
        if (dstIndex >= size) {
            objArr[dstIndex] = null;
            objArr2[dstIndex] = null;
            iArr[dstIndex] = 0;
            return;
        }
        Object obj2 = objArr[size];
        objArr[dstIndex] = obj2;
        objArr2[dstIndex] = objArr2[size];
        objArr[size] = null;
        objArr2[size] = null;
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

    public void A0E(Object entryIndex, int key, Object value, int hash, int mask) {
        int[] iArr = this.A03;
        iArr.getClass();
        iArr[key] = hash & (mask ^ (-1));
        Object[] objArr = this.A04;
        objArr.getClass();
        objArr[key] = entryIndex;
        Object[] objArr2 = this.A05;
        objArr2.getClass();
        objArr2[key] = value;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public void clear() {
        if (this.A02 != null) {
            this.A00 += 32;
            Map mapA03 = A03();
            if (mapA03 != null) {
                this.A00 = Math.min(Math.max(size(), 3), 1073741823);
                mapA03.clear();
                this.A02 = null;
            } else {
                Object[] objArr = this.A04;
                objArr.getClass();
                Arrays.fill(objArr, 0, this.A01, (Object) null);
                Object[] objArr2 = this.A05;
                objArr2.getClass();
                Arrays.fill(objArr2, 0, this.A01, (Object) null);
                Object obj = this.A02;
                obj.getClass();
                if (obj instanceof byte[]) {
                    Arrays.fill((byte[]) obj, (byte) 0);
                } else if (obj instanceof short[]) {
                    Arrays.fill((short[]) obj, (short) 0);
                } else {
                    Arrays.fill((int[]) obj, 0);
                }
                int[] iArr = this.A03;
                iArr.getClass();
                Arrays.fill(iArr, 0, this.A01, 0);
            }
            this.A01 = 0;
        }
    }

    @Override // java.util.AbstractMap, java.util.Map
    public boolean containsKey(Object key) {
        Map mapA03 = A03();
        return mapA03 != null ? mapA03.containsKey(key) : A00(this, key) != -1;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public boolean containsValue(Object value) {
        Map mapA03 = A03();
        if (mapA03 != null) {
            return mapA03.containsValue(value);
        }
        for (int i = 0; i < this.A01; i++) {
            Object[] objArr = this.A05;
            objArr.getClass();
            if (Objects.equal(value, objArr[i])) {
                return true;
            }
        }
        return false;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public Set entrySet() {
        Set set = this.A07;
        if (set != null) {
            return set;
        }
        AbstractSet<Map.Entry<K, V>> abstractSet = new AbstractSet<Map.Entry<K, V>>() { // from class: X.4cQ
            @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
            public void clear() {
                this.A00.clear();
            }

            @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
            public boolean contains(Object o) {
                CompactHashMap compactHashMap = this.A00;
                Map mapA03 = compactHashMap.A03();
                if (mapA03 != null) {
                    return mapA03.entrySet().contains(o);
                }
                if (!(o instanceof Map.Entry)) {
                    return false;
                }
                Map.Entry entry = (Map.Entry) o;
                int iA00 = CompactHashMap.A00(compactHashMap, entry.getKey());
                if (iA00 == -1) {
                    return false;
                }
                Object[] objArr = compactHashMap.A05;
                objArr.getClass();
                return Objects.equal(objArr[iA00], entry.getValue());
            }

            @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
            public Iterator iterator() {
                CompactHashMap compactHashMap = this.A00;
                Map mapA03 = compactHashMap.A03();
                return mapA03 != null ? AnonymousClass001.A12(mapA03) : new C94934cS(compactHashMap);
            }

            @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
            public boolean remove(Object o) {
                CompactHashMap compactHashMap = this.A00;
                Map mapA03 = compactHashMap.A03();
                if (mapA03 != null) {
                    return mapA03.entrySet().remove(o);
                }
                if (o instanceof Map.Entry) {
                    Map.Entry entry = (Map.Entry) o;
                    if (compactHashMap.A02 != null) {
                        int i = (1 << (compactHashMap.A00 & 31)) - 1;
                        Object key = entry.getKey();
                        Object value = entry.getValue();
                        Object obj = compactHashMap.A02;
                        obj.getClass();
                        int[] iArr = compactHashMap.A03;
                        iArr.getClass();
                        Object[] objArr = compactHashMap.A04;
                        objArr.getClass();
                        Object[] objArr2 = compactHashMap.A05;
                        objArr2.getClass();
                        int iA01 = AbstractC59912nm.A01(key, value, obj, iArr, objArr, objArr2, i);
                        if (iA01 != -1) {
                            compactHashMap.A0D(iA01, i);
                            compactHashMap.A01--;
                            compactHashMap.A00 += 32;
                            return true;
                        }
                    }
                }
                return false;
            }

            @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
            public int size() {
                return this.A00.size();
            }
        };
        this.A07 = abstractSet;
        return abstractSet;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public Object get(Object key) {
        Map mapA03 = A03();
        if (mapA03 != null) {
            return mapA03.get(key);
        }
        int iA00 = A00(this, key);
        if (iA00 == -1) {
            return null;
        }
        A0A(iA00);
        Object[] objArr = this.A05;
        objArr.getClass();
        return objArr[iA00];
    }

    @Override // java.util.AbstractMap, java.util.Map
    public boolean isEmpty() {
        return size() == 0;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public Set keySet() {
        Set set = this.A08;
        if (set != null) {
            return set;
        }
        AbstractSet<K> abstractSet = new AbstractSet<K>() { // from class: X.3bZ
            @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
            public void clear() {
                this.A00.clear();
            }

            @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
            public boolean contains(Object o) {
                return this.A00.containsKey(o);
            }

            @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
            public Iterator iterator() {
                CompactHashMap compactHashMap = this.A00;
                Map mapA03 = compactHashMap.A03();
                return mapA03 != null ? C18O.A0v(mapA03) : new C37Y(compactHashMap);
            }

            @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
            public boolean remove(Object o) {
                CompactHashMap compactHashMap = this.A00;
                Map mapA03 = compactHashMap.A03();
                return mapA03 != null ? mapA03.keySet().remove(o) : CompactHashMap.A01(compactHashMap, o) != CompactHashMap.A09;
            }

            @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
            public int size() {
                return this.A00.size();
            }
        };
        this.A08 = abstractSet;
        return abstractSet;
    }

    /* JADX WARN: Removed duplicated region for block: B:37:0x00bb  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x00c7  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x00db  */
    @Override // java.util.AbstractMap, java.util.Map
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Object put(Object key, Object value) {
        int i;
        int i2;
        int i3;
        int i4;
        int iMin;
        if (this.A02 == null) {
            A04();
        }
        Map mapA03 = A03();
        if (mapA03 == null) {
            int[] iArr = this.A03;
            iArr.getClass();
            Object[] objArr = this.A04;
            objArr.getClass();
            Object[] objArr2 = this.A05;
            objArr2.getClass();
            int i5 = this.A01;
            int i6 = i5 + 1;
            int iA02 = C1AH.A02(key);
            int i7 = (1 << (this.A00 & 31)) - 1;
            int i8 = iA02 & i7;
            Object obj = this.A02;
            obj.getClass();
            int iA00 = AbstractC59912nm.A00(obj, i8);
            if (iA00 == 0) {
                if (i6 <= i7) {
                    Object obj2 = this.A02;
                    obj2.getClass();
                    AbstractC59912nm.A03(i8, i5 + 1, obj2);
                    i3 = i7;
                }
                int i9 = (i7 < 32 ? 4 : 2) * (i7 + 1);
                Object objA02 = AbstractC59912nm.A02(i9);
                i3 = i9 - 1;
                if (i5 != 0) {
                    AbstractC59912nm.A03(iA02 & i3, i5 + 1, objA02);
                }
                Object obj3 = this.A02;
                obj3.getClass();
                int[] iArr2 = this.A03;
                iArr2.getClass();
                for (i4 = 0; i4 <= i7; i4++) {
                    int iA002 = AbstractC59912nm.A00(obj3, i4);
                    while (iA002 != 0) {
                        int i10 = iA002 - 1;
                        int i11 = iArr2[i10];
                        int i12 = (i11 & (i7 ^ (-1))) | i4;
                        int i13 = i12 & i3;
                        int iA003 = AbstractC59912nm.A00(objA02, i13);
                        AbstractC59912nm.A03(i13, iA002, objA02);
                        iArr2[i10] = (i12 & (i3 ^ (-1))) | (iA003 & i3);
                        iA002 = i11 & i7;
                    }
                }
                this.A02 = objA02;
                this.A00 = (this.A00 & (-32)) | ((32 - Integer.numberOfLeadingZeros(i3)) & 31);
            } else {
                int i14 = i7 ^ (-1);
                int i15 = iA02 & i14;
                int i16 = 0;
                do {
                    i = iA00 - 1;
                    i2 = iArr[i];
                    if ((i2 & i14) == i15 && Objects.equal(key, objArr[i])) {
                        Object obj4 = objArr2[i];
                        objArr2[i] = value;
                        A0A(i);
                        return obj4;
                    }
                    iA00 = i2 & i7;
                    i16++;
                } while (iA00 != 0);
                if (i16 >= 9) {
                    mapA03 = A09();
                } else {
                    if (i6 <= i7) {
                        iArr[i] = (i2 & i14) | ((i5 + 1) & i7);
                        i3 = i7;
                    }
                    int i92 = (i7 < 32 ? 4 : 2) * (i7 + 1);
                    Object objA022 = AbstractC59912nm.A02(i92);
                    i3 = i92 - 1;
                    if (i5 != 0) {
                    }
                    Object obj32 = this.A02;
                    obj32.getClass();
                    int[] iArr22 = this.A03;
                    iArr22.getClass();
                    while (i4 <= i7) {
                    }
                    this.A02 = objA022;
                    this.A00 = (this.A00 & (-32)) | ((32 - Integer.numberOfLeadingZeros(i3)) & 31);
                }
            }
            int[] iArr3 = this.A03;
            iArr3.getClass();
            int length = iArr3.length;
            if (i6 > length && (iMin = Math.min(1073741823, (Math.max(1, length >>> 1) + length) | 1)) != length) {
                A0C(iMin);
            }
            A0E(key, i5, value, iA02, i3);
            this.A01 = i6;
            this.A00 += 32;
            return null;
        }
        return mapA03.put(key, value);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public Object remove(Object key) {
        Map mapA03 = A03();
        if (mapA03 != null) {
            return mapA03.remove(key);
        }
        Object objA01 = A01(this, key);
        if (objA01 == A09) {
            return null;
        }
        return objA01;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public int size() {
        Map mapA03 = A03();
        return mapA03 != null ? mapA03.size() : this.A01;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public Collection values() {
        Collection collection = this.A06;
        if (collection != null) {
            return collection;
        }
        AbstractCollection<V> abstractCollection = new AbstractCollection<V>() { // from class: X.6hU
            @Override // java.util.AbstractCollection, java.util.Collection
            public void clear() {
                this.A00.clear();
            }

            @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable
            public Iterator iterator() {
                final CompactHashMap compactHashMap = this.A00;
                Map mapA03 = compactHashMap.A03();
                return mapA03 != null ? C18O.A0u(mapA03) : new AbstractC64022vA() { // from class: X.6jj
                    {
                        super(this.A00);
                    }

                    @Override // p000X.AbstractC64022vA
                    public Object A00(int entry) {
                        Object[] objArr = this.A00.A05;
                        objArr.getClass();
                        return objArr[entry];
                    }
                };
            }

            @Override // java.util.AbstractCollection, java.util.Collection
            public int size() {
                return this.A00.size();
            }
        };
        this.A06 = abstractCollection;
        return abstractCollection;
    }

    public CompactHashMap() {
        A0B(3);
    }
}
