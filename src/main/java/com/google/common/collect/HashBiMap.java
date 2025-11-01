package com.google.common.collect;

import com.google.common.base.Objects;
import com.google.common.base.Preconditions;
import dalvik.annotation.optimization.NeverInline;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.io.Serializable;
import java.util.AbstractMap;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import p000X.AbstractC93754aD;
import p000X.AnonymousClass001;
import p000X.AnonymousClass002;
import p000X.C0RU;
import p000X.C1AH;
import p000X.C1C4;
import p000X.InterfaceC83633uU;
import p000X.PO7;
import p000X.PO8;
import p000X.PO9;
import p000X.POA;

/* loaded from: classes10.dex */
public final class HashBiMap<K, V> extends AbstractMap<K, V> implements InterfaceC83633uU<K, V>, Serializable {
    public transient int A00;
    public transient int A01;
    public transient int A02;
    public transient InterfaceC83633uU A03;
    public transient Set A04;
    public transient int[] A05;
    public transient int[] A06;
    public transient int[] A07;
    public transient int[] A08;
    public transient int[] A09;
    public transient int[] A0A;
    public transient Object[] A0B;
    public transient Object[] A0C;
    public transient int A0D;
    public transient Set A0E;
    public transient Set A0F;

    public class Inverse<K, V> extends AbstractMap<V, K> implements InterfaceC83633uU<V, K>, Serializable {
        public transient Set A00;
        public final HashBiMap forward;

        public Inverse(HashBiMap forward) {
            this.forward = forward;
        }

        private void readObject(ObjectInputStream in) throws ClassNotFoundException, IOException {
            in.defaultReadObject();
            this.forward.A03 = this;
        }

        @Override // p000X.InterfaceC83633uU
        public InterfaceC83633uU BUa() {
            throw C0RU.createAndThrow();
        }

        @Override // java.util.AbstractMap, java.util.Map
        public void clear() {
            this.forward.clear();
        }

        @Override // java.util.AbstractMap, java.util.Map
        public boolean containsKey(Object key) {
            return this.forward.containsValue(key);
        }

        @Override // java.util.AbstractMap, java.util.Map
        public boolean containsValue(Object value) {
            return this.forward.containsKey(value);
        }

        @Override // java.util.AbstractMap, java.util.Map
        public Set entrySet() {
            Set set = this.A00;
            if (set != null) {
                return set;
            }
            PO7 po7 = new PO7(this.forward);
            this.A00 = po7;
            return po7;
        }

        @Override // java.util.AbstractMap, java.util.Map
        public Object get(Object key) {
            HashBiMap hashBiMap = this.forward;
            int iA0D = hashBiMap.A0D(key, C1AH.A02(key));
            if (iA0D == -1) {
                return null;
            }
            return hashBiMap.A0B[iA0D];
        }

        @Override // java.util.AbstractMap, java.util.Map
        public Set keySet() {
            HashBiMap hashBiMap = this.forward;
            Set set = hashBiMap.A04;
            if (set != null) {
                return set;
            }
            POA poa = new POA(hashBiMap);
            hashBiMap.A04 = poa;
            return poa;
        }

        @Override // java.util.AbstractMap, java.util.Map
        public Object put(Object value, Object key) {
            return this.forward.A0E(value, key);
        }

        @Override // java.util.AbstractMap, java.util.Map
        public Object remove(Object value) {
            HashBiMap hashBiMap = this.forward;
            int iA02 = C1AH.A02(value);
            int iA0D = hashBiMap.A0D(value, iA02);
            if (iA0D == -1) {
                return null;
            }
            Object obj = hashBiMap.A0B[iA0D];
            hashBiMap.A0F(iA0D, iA02);
            return obj;
        }

        @Override // java.util.AbstractMap, java.util.Map
        public int size() {
            return this.forward.A02;
        }

        @Override // java.util.AbstractMap, java.util.Map
        public /* bridge */ /* synthetic */ Collection values() {
            return this.forward.keySet();
        }
    }

    public static HashBiMap A00() {
        HashBiMap hashBiMap = new HashBiMap();
        hashBiMap.A02();
        return hashBiMap;
    }

    public static Object A01(HashBiMap hashBiMap, Object obj, Object obj2, boolean z) {
        int iA02 = C1AH.A02(obj);
        int iA0C = hashBiMap.A0C(obj, iA02);
        if (iA0C != -1) {
            Object obj3 = hashBiMap.A0C[iA0C];
            if (Objects.equal(obj3, obj2)) {
                return obj2;
            }
            A0B(hashBiMap, obj2, iA0C, z);
            return obj3;
        }
        int iA022 = C1AH.A02(obj2);
        int iA0D = hashBiMap.A0D(obj2, iA022);
        if (!z) {
            Preconditions.checkArgument(AnonymousClass001.A1P(iA0D, -1), "Value already present: %s", obj2);
        } else if (iA0D != -1) {
            hashBiMap.A0F(iA0D, iA022);
        }
        hashBiMap.A03(hashBiMap.A02 + 1);
        Object[] objArr = hashBiMap.A0B;
        int i = hashBiMap.A02;
        objArr[i] = obj;
        hashBiMap.A0C[i] = obj2;
        hashBiMap.A06(i, iA02);
        hashBiMap.A07(hashBiMap.A02, iA022);
        int i2 = hashBiMap.A0D;
        int i3 = hashBiMap.A02;
        hashBiMap.A08(i2, i3);
        hashBiMap.A08(i3, -2);
        hashBiMap.A02 = i3 + 1;
        hashBiMap.A01++;
        return null;
    }

    private void A02() {
        int iA00 = C1AH.A00(16);
        this.A02 = 0;
        this.A0B = new Object[16];
        this.A0C = new Object[16];
        int[] iArr = new int[iA00];
        Arrays.fill(iArr, -1);
        this.A05 = iArr;
        int[] iArr2 = new int[iA00];
        Arrays.fill(iArr2, -1);
        this.A06 = iArr2;
        int[] iArr3 = new int[16];
        Arrays.fill(iArr3, -1);
        this.A07 = iArr3;
        int[] iArr4 = new int[16];
        Arrays.fill(iArr4, -1);
        this.A08 = iArr4;
        this.A00 = -2;
        this.A0D = -2;
        int[] iArr5 = new int[16];
        Arrays.fill(iArr5, -1);
        this.A0A = iArr5;
        int[] iArr6 = new int[16];
        Arrays.fill(iArr6, -1);
        this.A09 = iArr6;
    }

    private void A03(int minCapacity) {
        int length = this.A07.length;
        if (length < minCapacity) {
            int iA00 = C1C4.A00(length, minCapacity);
            this.A0B = Arrays.copyOf(this.A0B, iA00);
            this.A0C = Arrays.copyOf(this.A0C, iA00);
            int[] iArr = this.A07;
            int length2 = iArr.length;
            int[] iArrCopyOf = Arrays.copyOf(iArr, iA00);
            Arrays.fill(iArrCopyOf, length2, iA00, -1);
            this.A07 = iArrCopyOf;
            int[] iArr2 = this.A08;
            int length3 = iArr2.length;
            int[] iArrCopyOf2 = Arrays.copyOf(iArr2, iA00);
            Arrays.fill(iArrCopyOf2, length3, iA00, -1);
            this.A08 = iArrCopyOf2;
            int[] iArr3 = this.A0A;
            int length4 = iArr3.length;
            int[] iArrCopyOf3 = Arrays.copyOf(iArr3, iA00);
            Arrays.fill(iArrCopyOf3, length4, iA00, -1);
            this.A0A = iArrCopyOf3;
            int[] iArr4 = this.A09;
            int length5 = iArr4.length;
            int[] iArrCopyOf4 = Arrays.copyOf(iArr4, iA00);
            Arrays.fill(iArrCopyOf4, length5, iA00, -1);
            this.A09 = iArrCopyOf4;
        }
        if (this.A05.length < minCapacity) {
            int iA002 = C1AH.A00(minCapacity);
            int[] iArr5 = new int[iA002];
            Arrays.fill(iArr5, -1);
            this.A05 = iArr5;
            int[] iArr6 = new int[iA002];
            Arrays.fill(iArr6, -1);
            this.A06 = iArr6;
            for (int i = 0; i < this.A02; i++) {
                int iA02 = C1AH.A02(this.A0B[i]);
                int[] iArr7 = this.A05;
                int length6 = iA02 & (iArr7.length - 1);
                this.A07[i] = iArr7[length6];
                iArr7[length6] = i;
                int iA022 = C1AH.A02(this.A0C[i]) & (this.A05.length - 1);
                int[] iArr8 = this.A08;
                int[] iArr9 = this.A06;
                iArr8[i] = iArr9[iA022];
                iArr9[iA022] = i;
            }
        }
    }

    private void A04(int entry, int keyHash) {
        Preconditions.checkArgument(AbstractC93754aD.A1U(entry, -1));
        int[] iArr = this.A05;
        int length = keyHash & (iArr.length - 1);
        int i = iArr[length];
        int[] iArr2 = this.A07;
        if (i == entry) {
            iArr[length] = iArr2[entry];
        } else {
            int i2 = iArr2[i];
            while (true) {
                int i3 = i;
                i = i2;
                if (i2 == -1) {
                    StringBuilder sbA0k = AnonymousClass001.A0k();
                    sbA0k.append("Expected to find entry with key ");
                    throw AnonymousClass001.A0J(AnonymousClass001.A0b(this.A0B[entry], sbA0k));
                }
                if (i2 == entry) {
                    iArr2[i3] = iArr2[entry];
                    break;
                }
                i2 = iArr2[i2];
            }
        }
        iArr2[entry] = -1;
    }

    private void A05(int entry, int valueHash) {
        Preconditions.checkArgument(AbstractC93754aD.A1U(entry, -1));
        int length = valueHash & (this.A05.length - 1);
        int[] iArr = this.A06;
        int i = iArr[length];
        int[] iArr2 = this.A08;
        if (i == entry) {
            iArr[length] = iArr2[entry];
        } else {
            int i2 = iArr2[i];
            while (true) {
                int i3 = i;
                i = i2;
                if (i2 == -1) {
                    StringBuilder sbA0k = AnonymousClass001.A0k();
                    sbA0k.append("Expected to find entry with value ");
                    throw AnonymousClass001.A0J(AnonymousClass001.A0b(this.A0C[entry], sbA0k));
                }
                if (i2 == entry) {
                    iArr2[i3] = iArr2[entry];
                    break;
                }
                i2 = iArr2[i2];
            }
        }
        iArr2[entry] = -1;
    }

    private void A06(int entry, int keyHash) {
        if (entry == -1) {
            Preconditions.checkArgument(false);
            throw C0RU.createAndThrow();
        }
        int[] iArr = this.A05;
        int length = keyHash & (iArr.length - 1);
        this.A07[entry] = iArr[length];
        iArr[length] = entry;
    }

    private void A07(int entry, int valueHash) {
        if (entry == -1) {
            Preconditions.checkArgument(false);
            throw C0RU.createAndThrow();
        }
        int length = valueHash & (this.A05.length - 1);
        int[] iArr = this.A08;
        int[] iArr2 = this.A06;
        iArr[entry] = iArr2[length];
        iArr2[length] = entry;
    }

    private void A08(int prev, int next) {
        if (prev == -2) {
            this.A00 = next;
        } else {
            this.A09[prev] = next;
        }
        if (next == -2) {
            this.A0D = prev;
        } else {
            this.A0A[next] = prev;
        }
    }

    public static void A09(HashBiMap hashBiMap, int i, int i2, int i3) {
        int i4;
        int i5;
        Preconditions.checkArgument(AbstractC93754aD.A1U(i, -1));
        hashBiMap.A04(i, i2);
        hashBiMap.A05(i, i3);
        int[] iArr = hashBiMap.A0A;
        int i6 = iArr[i];
        int[] iArr2 = hashBiMap.A09;
        hashBiMap.A08(i6, iArr2[i]);
        int i7 = hashBiMap.A02 - 1;
        if (i7 != i) {
            int i8 = iArr[i7];
            int i9 = iArr2[i7];
            hashBiMap.A08(i8, i);
            hashBiMap.A08(i, i9);
            Object[] objArr = hashBiMap.A0B;
            Object obj = objArr[i7];
            Object[] objArr2 = hashBiMap.A0C;
            Object obj2 = objArr2[i7];
            objArr[i] = obj;
            objArr2[i] = obj2;
            int iA02 = C1AH.A02(obj);
            int[] iArr3 = hashBiMap.A05;
            int length = iA02 & (iArr3.length - 1);
            int i10 = iArr3[length];
            if (i10 == i7) {
                iArr3[length] = i;
            } else {
                int[] iArr4 = hashBiMap.A07;
                int i11 = iArr4[i10];
                while (true) {
                    i4 = i10;
                    i10 = i11;
                    if (i11 == i7) {
                        break;
                    } else {
                        i11 = iArr4[i11];
                    }
                }
                iArr4[i4] = i;
            }
            int[] iArr5 = hashBiMap.A07;
            iArr5[i] = iArr5[i7];
            iArr5[i7] = -1;
            int iA022 = C1AH.A02(obj2) & (hashBiMap.A05.length - 1);
            int[] iArr6 = hashBiMap.A06;
            int i12 = iArr6[iA022];
            if (i12 == i7) {
                iArr6[iA022] = i;
            } else {
                int[] iArr7 = hashBiMap.A08;
                int i13 = iArr7[i12];
                while (true) {
                    i5 = i12;
                    i12 = i13;
                    if (i13 == i7) {
                        break;
                    } else {
                        i13 = iArr7[i13];
                    }
                }
                iArr7[i5] = i;
            }
            int[] iArr8 = hashBiMap.A08;
            iArr8[i] = iArr8[i7];
            iArr8[i7] = -1;
        }
        Object[] objArr3 = hashBiMap.A0B;
        int i14 = hashBiMap.A02;
        int i15 = i14 - 1;
        objArr3[i15] = null;
        hashBiMap.A0C[i15] = null;
        hashBiMap.A02 = i14 - 1;
        hashBiMap.A01++;
    }

    public static void A0A(HashBiMap entry, Object newKey, int force) {
        Preconditions.checkArgument(AbstractC93754aD.A1U(force, -1));
        int iA0C = entry.A0C(newKey, C1AH.A02(newKey));
        int i = entry.A0D;
        if (iA0C != -1) {
            throw AnonymousClass002.A05(newKey, "Key already present in map: ", AnonymousClass001.A0k());
        }
        if (i == force) {
            i = entry.A0A[force];
        } else if (i == entry.A02) {
            i = -1;
        }
        if (-2 == force) {
            iA0C = entry.A09[force];
        } else if (-2 != entry.A02) {
            iA0C = -2;
        }
        entry.A08(entry.A0A[force], entry.A09[force]);
        entry.A04(force, C1AH.A02(entry.A0B[force]));
        entry.A0B[force] = newKey;
        entry.A06(force, C1AH.A02(newKey));
        entry.A08(i, force);
        entry.A08(force, iA0C);
    }

    public static void A0B(HashBiMap hashBiMap, Object obj, int i, boolean z) {
        Preconditions.checkArgument(AbstractC93754aD.A1U(i, -1));
        int iA02 = C1AH.A02(obj);
        int iA0D = hashBiMap.A0D(obj, iA02);
        if (iA0D != -1) {
            if (!z) {
                throw AnonymousClass002.A05(obj, "Value already present in map: ", AnonymousClass001.A0k());
            }
            hashBiMap.A0F(iA0D, iA02);
            if (i == hashBiMap.A02) {
                i = iA0D;
            }
        }
        hashBiMap.A05(i, C1AH.A02(hashBiMap.A0C[i]));
        hashBiMap.A0C[i] = obj;
        hashBiMap.A07(i, iA02);
    }

    /* JADX WARN: Multi-variable type inference failed */
    private void readObject(ObjectInputStream stream) throws ClassNotFoundException, IOException {
        stream.defaultReadObject();
        int i = stream.readInt();
        A02();
        for (int i2 = 0; i2 < i; i2++) {
            put(stream.readObject(), stream.readObject());
        }
    }

    private void writeObject(ObjectOutputStream stream) throws IOException {
        stream.defaultWriteObject();
        stream.writeInt(size());
        Iterator itA10 = AnonymousClass001.A10(this);
        while (itA10.hasNext()) {
            Map.Entry entryA13 = AnonymousClass001.A13(itA10);
            stream.writeObject(entryA13.getKey());
            stream.writeObject(entryA13.getValue());
        }
    }

    public int A0C(Object key, int keyHash) {
        int[] iArr = this.A05;
        int[] iArr2 = this.A07;
        Object[] objArr = this.A0B;
        for (int i = iArr[keyHash & (iArr.length - 1)]; i != -1; i = iArr2[i]) {
            if (Objects.equal(objArr[i], key)) {
                return i;
            }
        }
        return -1;
    }

    public int A0D(Object value, int valueHash) {
        int[] iArr = this.A06;
        int[] iArr2 = this.A08;
        Object[] objArr = this.A0C;
        for (int i = iArr[valueHash & (this.A05.length - 1)]; i != -1; i = iArr2[i]) {
            if (Objects.equal(objArr[i], value)) {
                return i;
            }
        }
        return -1;
    }

    public Object A0E(Object obj, Object obj2) {
        int iA02 = C1AH.A02(obj);
        int iA0D = A0D(obj, iA02);
        if (iA0D != -1) {
            Object obj3 = this.A0B[iA0D];
            if (Objects.equal(obj3, obj2)) {
                return obj2;
            }
            A0A(this, obj2, iA0D);
            return obj3;
        }
        int i = this.A0D;
        int iA022 = C1AH.A02(obj2);
        Preconditions.checkArgument(AnonymousClass001.A1P(A0C(obj2, iA022), -1), "Key already present: %s", obj2);
        A03(this.A02 + 1);
        Object[] objArr = this.A0B;
        int i2 = this.A02;
        objArr[i2] = obj2;
        this.A0C[i2] = obj;
        A06(i2, iA022);
        A07(this.A02, iA02);
        int i3 = i == -2 ? this.A00 : this.A09[i];
        int i4 = this.A02;
        A08(i, i4);
        A08(i4, i3);
        this.A02 = i4 + 1;
        this.A01++;
        return null;
    }

    @NeverInline
    public void A0F(int entry, int valueHash) {
        A09(this, entry, C1AH.A02(this.A0B[entry]), valueHash);
    }

    @Override // p000X.InterfaceC83633uU
    @NeverInline
    public InterfaceC83633uU BUa() {
        InterfaceC83633uU interfaceC83633uU = this.A03;
        if (interfaceC83633uU != null) {
            return interfaceC83633uU;
        }
        Inverse inverse = new Inverse(this);
        this.A03 = inverse;
        return inverse;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public void clear() {
        Arrays.fill(this.A0B, 0, this.A02, (Object) null);
        Arrays.fill(this.A0C, 0, this.A02, (Object) null);
        Arrays.fill(this.A05, -1);
        Arrays.fill(this.A06, -1);
        Arrays.fill(this.A07, 0, this.A02, -1);
        Arrays.fill(this.A08, 0, this.A02, -1);
        Arrays.fill(this.A0A, 0, this.A02, -1);
        Arrays.fill(this.A09, 0, this.A02, -1);
        this.A02 = 0;
        this.A00 = -2;
        this.A0D = -2;
        this.A01++;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public boolean containsKey(Object key) {
        return A0C(key, C1AH.A02(key)) != -1;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public boolean containsValue(Object value) {
        return A0D(value, C1AH.A02(value)) != -1;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public Set entrySet() {
        Set set = this.A0E;
        if (set != null) {
            return set;
        }
        PO8 po8 = new PO8(this);
        this.A0E = po8;
        return po8;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public Object get(Object key) {
        int iA0C = A0C(key, C1AH.A02(key));
        if (iA0C == -1) {
            return null;
        }
        return this.A0C[iA0C];
    }

    @Override // java.util.AbstractMap, java.util.Map
    public Set keySet() {
        Set set = this.A0F;
        if (set != null) {
            return set;
        }
        PO9 po9 = new PO9(this);
        this.A0F = po9;
        return po9;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public Object put(Object key, Object value) {
        return A01(this, key, value, false);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public Object remove(Object key) {
        int iA02 = C1AH.A02(key);
        int iA0C = A0C(key, iA02);
        if (iA0C == -1) {
            return null;
        }
        Object obj = this.A0C[iA0C];
        A09(this, iA0C, iA02, C1AH.A02(obj));
        return obj;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public int size() {
        return this.A02;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public /* bridge */ /* synthetic */ Collection values() {
        Set set = this.A04;
        if (set != null) {
            return set;
        }
        POA poa = new POA(this);
        this.A04 = poa;
        return poa;
    }
}
