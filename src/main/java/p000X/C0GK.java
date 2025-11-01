package p000X;

import dalvik.annotation.optimization.NeverInline;
import java.io.NotSerializableException;
import java.io.Serializable;
import java.util.Arrays;
import java.util.Collection;
import java.util.Map;
import java.util.Set;
import redex.C$StoreFenceHelper;

/* renamed from: X.0GK, reason: invalid class name */
/* loaded from: classes.dex */
public final class C0GK<K, V> implements Map<K, V>, Serializable, InterfaceC21290rP {
    public static final C0GK A00;
    public C0GO entriesView;
    public int[] hashArray;
    public int hashShift;
    public boolean isReadOnly;
    public Object[] keysArray;
    public AnonymousClass174 keysView;
    public int length;
    public int maxProbeDistance;
    public int modCount;
    public int[] presenceArray;
    public int size;
    public Object[] valuesArray;
    public C17G valuesView;

    static {
        C0GK c0gk = new C0GK(0);
        c0gk.isReadOnly = true;
        A00 = c0gk;
    }

    public final boolean A08(Map.Entry entry) {
        C24750yX.A0G(entry, 0);
        int iA00 = A00(entry.getKey(), this);
        if (iA00 < 0) {
            return false;
        }
        Object[] objArr = this.valuesArray;
        if (objArr != null) {
            return C24750yX.areEqual(objArr[iA00], entry.getValue());
        }
        C24750yX.A08();
        throw C0RU.createAndThrow();
    }

    @Override // java.util.Map
    public void putAll(Map map) {
        C24750yX.A0G(map, 0);
        if (this.isReadOnly) {
            A07();
        }
        Set<Map.Entry<K, V>> setEntrySet = map.entrySet();
        if (setEntrySet.isEmpty()) {
            return;
        }
        A01(setEntrySet.size());
        for (Map.Entry<K, V> entry : setEntrySet) {
            int iA05 = A05(entry.getKey());
            Object[] objArr = this.valuesArray;
            if (objArr == null) {
                objArr = new Object[this.keysArray.length];
                this.valuesArray = objArr;
            }
            if (iA05 >= 0) {
                objArr[iA05] = entry.getValue();
            } else {
                int i = (-iA05) - 1;
                if (!C24750yX.areEqual(entry.getValue(), objArr[i])) {
                    objArr[i] = entry.getValue();
                }
            }
        }
    }

    public C0GK(int i) {
        if (i < 0) {
            throw AnonymousClass001.A0L("capacity must be non-negative.");
        }
        Object[] objArr = new Object[i];
        int[] iArr = new int[i];
        int iHighestOneBit = Integer.highestOneBit((i < 1 ? 1 : i) * 3);
        this.keysArray = objArr;
        this.valuesArray = null;
        this.presenceArray = iArr;
        this.hashArray = new int[iHighestOneBit];
        this.maxProbeDistance = 2;
        this.length = 0;
        this.hashShift = Integer.numberOfLeadingZeros(iHighestOneBit) + 1;
    }

    public static final int A00(Object obj, C0GK c0gk) {
        int iHashCode = ((obj != null ? obj.hashCode() : 0) * (-1640531527)) >>> c0gk.hashShift;
        int i = c0gk.maxProbeDistance;
        while (true) {
            int i2 = c0gk.hashArray[iHashCode];
            if (i2 != 0) {
                if (i2 > 0) {
                    int i3 = i2 - 1;
                    if (C24750yX.areEqual(c0gk.keysArray[i3], obj)) {
                        return i3;
                    }
                }
                i--;
                if (i < 0) {
                    break;
                }
                iHashCode = iHashCode == 0 ? c0gk.hashArray.length - 1 : iHashCode - 1;
            } else {
                break;
            }
        }
        return -1;
    }

    private final void A01(int i) {
        Object[] objArrCopyOf;
        Object[] objArr = this.keysArray;
        int length = objArr.length;
        int i2 = this.length;
        int i3 = length - i2;
        int size = i2 - size();
        if (i3 < i && i3 + size >= i && size >= length / 4) {
            A04(true);
            return;
        }
        int i4 = i2 + i;
        if (i4 < 0) {
            throw new OutOfMemoryError();
        }
        if (i4 > length) {
            int i5 = length + (length >> 1);
            if (i5 - i4 < 0) {
                i5 = i4;
            }
            int i6 = 2147483639;
            if (i5 - 2147483639 <= 0) {
                i6 = i5;
            } else if (i4 > 2147483639) {
                i6 = Integer.MAX_VALUE;
            }
            Object[] objArrCopyOf2 = Arrays.copyOf(objArr, i6);
            C24750yX.A0C(objArrCopyOf2);
            this.keysArray = objArrCopyOf2;
            Object[] objArr2 = this.valuesArray;
            if (objArr2 != null) {
                objArrCopyOf = Arrays.copyOf(objArr2, i6);
                C24750yX.A0C(objArrCopyOf);
            } else {
                objArrCopyOf = null;
            }
            this.valuesArray = objArrCopyOf;
            int[] iArrCopyOf = Arrays.copyOf(this.presenceArray, i6);
            C24750yX.A0C(iArrCopyOf);
            this.presenceArray = iArrCopyOf;
            if (i6 < 1) {
                i6 = 1;
            }
            int iHighestOneBit = Integer.highestOneBit(i6 * 3);
            if (iHighestOneBit > this.hashArray.length) {
                A02(iHighestOneBit);
            }
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:14:0x003e, code lost:
    
        r2[r4] = r6 + 1;
        r7.presenceArray[r6] = r4;
        r6 = r5;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private final void A02(int i) {
        this.modCount++;
        int i2 = 0;
        if (this.length > size()) {
            A04(false);
        }
        this.hashArray = new int[i];
        this.hashShift = Integer.numberOfLeadingZeros(i) + 1;
        while (i2 < this.length) {
            int i3 = i2 + 1;
            Object obj = this.keysArray[i2];
            int iHashCode = ((obj != null ? obj.hashCode() : 0) * (-1640531527)) >>> this.hashShift;
            int i4 = this.maxProbeDistance;
            while (true) {
                int[] iArr = this.hashArray;
                if (iArr[iHashCode] == 0) {
                    break;
                }
                i4--;
                if (i4 < 0) {
                    throw AnonymousClass001.A0P("This cannot happen with fixed magic multiplier and grow-only hash array. Have object hashCodes changed?");
                }
                iHashCode = iHashCode == 0 ? iArr.length - 1 : iHashCode - 1;
            }
        }
    }

    public static final void A03(C0GK c0gk, int i) {
        int i2;
        Object[] objArr = c0gk.keysArray;
        C24750yX.A0G(objArr, 0);
        objArr[i] = null;
        Object[] objArr2 = c0gk.valuesArray;
        if (objArr2 != null) {
            objArr2[i] = null;
        }
        int i3 = c0gk.presenceArray[i];
        int i4 = c0gk.maxProbeDistance * 2;
        int[] iArr = c0gk.hashArray;
        int length = iArr.length;
        int i5 = length / 2;
        if (i4 > i5) {
            i4 = i5;
        }
        int i6 = 0;
        int i7 = i3;
        do {
            int i8 = i3;
            i3--;
            if (i8 == 0) {
                i3 = length - 1;
            }
            i6++;
            if (i6 > c0gk.maxProbeDistance || (i2 = iArr[i3]) == 0) {
                iArr[i7] = 0;
                break;
            }
            if (i2 < 0) {
                iArr[i7] = -1;
            } else {
                int iA03 = ((AnonymousClass001.A03(c0gk.keysArray[i2 - 1]) * (-1640531527)) >>> c0gk.hashShift) - i3;
                iArr = c0gk.hashArray;
                length = iArr.length;
                if ((iA03 & (length - 1)) >= i6) {
                    iArr[i7] = i2;
                    c0gk.presenceArray[i2 - 1] = i7;
                }
                i4--;
            }
            i7 = i3;
            i6 = 0;
            i4--;
        } while (i4 >= 0);
        iArr[i7] = -1;
        c0gk.presenceArray[i] = -1;
        c0gk.size = c0gk.size() - 1;
        c0gk.modCount++;
    }

    private final void A04(boolean z) {
        int i;
        Object[] objArr = this.valuesArray;
        int i2 = 0;
        int i3 = 0;
        while (true) {
            i = this.length;
            if (i2 >= i) {
                break;
            }
            int[] iArr = this.presenceArray;
            int i4 = iArr[i2];
            if (i4 >= 0) {
                Object[] objArr2 = this.keysArray;
                objArr2[i3] = objArr2[i2];
                if (objArr != null) {
                    objArr[i3] = objArr[i2];
                }
                if (z) {
                    iArr[i3] = i4;
                    this.hashArray[i4] = i3 + 1;
                }
                i3++;
            }
            i2++;
        }
        AbstractC265815s.A01(this.keysArray, i3, i);
        if (objArr != null) {
            AbstractC265815s.A01(objArr, i3, this.length);
        }
        this.length = i3;
    }

    private final Object writeReplace() throws NotSerializableException {
        if (!this.isReadOnly) {
            throw new NotSerializableException("The map cannot be serialized while it is being built.");
        }
        C18300lz c18300lz = new C18300lz();
        c18300lz.map = this;
        return c18300lz;
    }

    public final int A05(Object obj) {
        if (this.isReadOnly) {
            A07();
        }
        while (true) {
            int iHashCode = ((obj != null ? obj.hashCode() : 0) * (-1640531527)) >>> this.hashShift;
            int i = this.maxProbeDistance * 2;
            int length = this.hashArray.length / 2;
            if (i > length) {
                i = length;
            }
            int i2 = 0;
            while (true) {
                int[] iArr = this.hashArray;
                int i3 = iArr[iHashCode];
                if (i3 <= 0) {
                    int i4 = this.length;
                    Object[] objArr = this.keysArray;
                    if (i4 < objArr.length) {
                        this.length = i4 + 1;
                        objArr[i4] = obj;
                        this.presenceArray[i4] = iHashCode;
                        iArr[iHashCode] = i4 + 1;
                        this.size = size() + 1;
                        this.modCount++;
                        if (i2 > this.maxProbeDistance) {
                            this.maxProbeDistance = i2;
                        }
                        return i4;
                    }
                    A01(1);
                } else {
                    if (C24750yX.areEqual(this.keysArray[i3 - 1], obj)) {
                        return -i3;
                    }
                    i2++;
                    if (i2 > i) {
                        A02(this.hashArray.length * 2);
                        break;
                    }
                    iHashCode = iHashCode == 0 ? this.hashArray.length - 1 : iHashCode - 1;
                }
            }
        }
    }

    @NeverInline
    public final C0GK A06() {
        if (this.isReadOnly) {
            A07();
        }
        this.isReadOnly = true;
        return size() > 0 ? this : A00;
    }

    public final void A07() {
        if (this.isReadOnly) {
            throw AnonymousClass001.A0p();
        }
    }

    @Override // java.util.Map
    public boolean containsValue(Object obj) {
        int i = this.length;
        while (true) {
            i--;
            if (i < 0) {
                return false;
            }
            if (this.presenceArray[i] >= 0) {
                Object[] objArr = this.valuesArray;
                C24750yX.A0F(objArr);
                if (C24750yX.areEqual(objArr[i], obj)) {
                    return true;
                }
            }
        }
    }

    @Override // java.util.Map
    public final /* bridge */ Set entrySet() {
        C0GO c0go = this.entriesView;
        if (c0go != null) {
            return c0go;
        }
        C0GO c0go2 = new C0GO(this);
        this.entriesView = c0go2;
        return c0go2;
    }

    @Override // java.util.Map
    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof Map)) {
            return false;
        }
        Map map = (Map) obj;
        if (size() != map.size()) {
            return false;
        }
        Set<Map.Entry<K, V>> setEntrySet = map.entrySet();
        C24750yX.A0G(setEntrySet, 0);
        for (Map.Entry<K, V> entry : setEntrySet) {
            if (entry == null) {
                return false;
            }
            try {
                if (!A08(entry)) {
                    return false;
                }
            } catch (ClassCastException unused) {
                return false;
            }
        }
        return true;
    }

    @Override // java.util.Map
    public int hashCode() {
        C0GP c0gp = new C0GP(this);
        int i = 0;
        while (c0gp.hasNext()) {
            int i2 = c0gp.A01;
            C0GK c0gk = c0gp.A03;
            if (i2 >= c0gk.length) {
                throw AnonymousClass001.A14();
            }
            c0gp.A01 = i2 + 1;
            c0gp.A02 = i2;
            Object obj = c0gk.keysArray[i2];
            int iHashCode = 0;
            int iHashCode2 = obj != null ? obj.hashCode() : 0;
            Object[] objArr = c0gk.valuesArray;
            if (objArr == null) {
                C24750yX.A08();
                throw C0RU.createAndThrow();
            }
            Object obj2 = objArr[c0gp.A02];
            if (obj2 != null) {
                iHashCode = obj2.hashCode();
            }
            c0gp.A01();
            i += iHashCode2 ^ iHashCode;
        }
        return i;
    }

    @Override // java.util.Map
    public final /* bridge */ Set keySet() {
        AnonymousClass174 anonymousClass174 = this.keysView;
        if (anonymousClass174 != null) {
            return anonymousClass174;
        }
        AnonymousClass174 anonymousClass1742 = new AnonymousClass174();
        anonymousClass1742.A00 = this;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        this.keysView = anonymousClass1742;
        return anonymousClass1742;
    }

    @Override // java.util.Map
    public Object put(Object obj, Object obj2) {
        if (this.isReadOnly) {
            A07();
        }
        int iA05 = A05(obj);
        Object[] objArr = this.valuesArray;
        if (objArr == null) {
            objArr = new Object[this.keysArray.length];
            this.valuesArray = objArr;
        }
        if (iA05 >= 0) {
            objArr[iA05] = obj2;
            return null;
        }
        int i = (-iA05) - 1;
        Object obj3 = objArr[i];
        objArr[i] = obj2;
        return obj3;
    }

    @Override // java.util.Map
    public final /* bridge */ int size() {
        return this.size;
    }

    @Override // java.util.Map
    public final /* bridge */ Collection values() {
        C17G c17g = this.valuesView;
        if (c17g != null) {
            return c17g;
        }
        C17G c17g2 = new C17G();
        c17g2.A00 = this;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        this.valuesView = c17g2;
        return c17g2;
    }

    @Override // java.util.Map
    public void clear() {
        A07();
        int i = this.length;
        int i2 = i - 1;
        if (i2 >= 0) {
            int i3 = 0;
            while (true) {
                int[] iArr = this.presenceArray;
                int i4 = iArr[i3];
                if (i4 >= 0) {
                    this.hashArray[i4] = 0;
                    iArr[i3] = -1;
                }
                if (i3 == i2) {
                    break;
                } else {
                    i3++;
                }
            }
        }
        AbstractC265815s.A01(this.keysArray, 0, i);
        Object[] objArr = this.valuesArray;
        if (objArr != null) {
            AbstractC265815s.A01(objArr, 0, this.length);
        }
        this.size = 0;
        this.length = 0;
        this.modCount++;
    }

    @Override // java.util.Map
    public boolean containsKey(Object obj) {
        return A00(obj, this) >= 0;
    }

    @Override // java.util.Map
    public Object get(Object obj) {
        int iA00 = A00(obj, this);
        if (iA00 < 0) {
            return null;
        }
        Object[] objArr = this.valuesArray;
        if (objArr != null) {
            return objArr[iA00];
        }
        C24750yX.A08();
        throw C0RU.createAndThrow();
    }

    @Override // java.util.Map
    public boolean isEmpty() {
        return size() == 0;
    }

    @Override // java.util.Map
    public Object remove(Object obj) {
        A07();
        int iA00 = A00(obj, this);
        if (iA00 < 0) {
            return null;
        }
        Object[] objArr = this.valuesArray;
        C24750yX.A0F(objArr);
        Object obj2 = objArr[iA00];
        A03(this, iA00);
        return obj2;
    }

    public String toString() {
        StringBuilder sbA0l = AnonymousClass001.A0l((size() * 3) + 2);
        sbA0l.append("{");
        C0GP c0gp = new C0GP(this);
        int i = 0;
        while (c0gp.hasNext()) {
            if (i > 0) {
                AnonymousClass001.A1G(sbA0l);
            }
            int i2 = c0gp.A01;
            C0GK c0gk = c0gp.A03;
            if (i2 >= c0gk.length) {
                throw AnonymousClass001.A14();
            }
            c0gp.A01 = i2 + 1;
            c0gp.A02 = i2;
            Object obj = c0gk.keysArray[i2];
            if (obj == c0gk) {
                sbA0l.append("(this Map)");
            } else {
                sbA0l.append(obj);
            }
            sbA0l.append('=');
            Object[] objArr = c0gk.valuesArray;
            C24750yX.A0F(objArr);
            Object obj2 = objArr[c0gp.A02];
            if (obj2 == c0gk) {
                sbA0l.append("(this Map)");
            } else {
                sbA0l.append(obj2);
            }
            c0gp.A01();
            i++;
        }
        String strA0e = AnonymousClass001.A0e("}", sbA0l);
        C24750yX.A0C(strA0e);
        return strA0e;
    }

    public C0GK() {
        this(8);
    }
}
