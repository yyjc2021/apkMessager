package p000X;

import com.facebook.media.attachment.Kaleidoscope;
import java.io.Serializable;
import java.util.AbstractMap;
import java.util.Arrays;
import java.util.Collection;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;

/* renamed from: X.Rcr */
/* loaded from: classes10.dex */
public final class C55226Rcr extends AbstractMap implements Serializable {
    public static final Object A09 = AnonymousClass001.A0S();
    public transient int A00 = Math.min(Math.max(12, 1), 1073741823);
    public transient int A01;
    public transient Object A02;
    public transient int[] A03;
    public transient Object[] A04;
    public transient Object[] A05;
    public transient Collection A06;
    public transient Set A07;
    public transient Set A08;

    public C55226Rcr(int i) {
    }

    public static final int A00(C55226Rcr c55226Rcr, Object obj) {
        if (!AnonymousClass001.A1T(c55226Rcr.A02)) {
            int iA00 = AbstractC53269Q9v.A00(obj);
            int i = (1 << (c55226Rcr.A00 & 31)) - 1;
            Object obj2 = c55226Rcr.A02;
            obj2.getClass();
            int iA002 = QTV.A00(obj2, iA00 & i);
            if (iA002 != 0) {
                int i2 = i ^ (-1);
                int i3 = iA00 & i2;
                do {
                    int i4 = iA002 - 1;
                    int[] iArr = c55226Rcr.A03;
                    iArr.getClass();
                    int i5 = iArr[i4];
                    if ((i2 & i5) == i3) {
                        Object[] objArr = c55226Rcr.A04;
                        objArr.getClass();
                        if (AbstractC53271Q9x.A00(obj, objArr[i4])) {
                            return i4;
                        }
                    }
                    iA002 = i5 & i;
                } while (iA002 != 0);
            }
        }
        return -1;
    }

    public static Object A01(int i) {
        if (i >= 2 && i <= 1073741824 && Integer.highestOneBit(i) == i) {
            return i <= 256 ? new byte[i] : i <= 65536 ? new short[i] : new int[i];
        }
        StringBuilder sbA0l = AnonymousClass001.A0l(52);
        sbA0l.append(C18M.A00(1884));
        sbA0l.append(i);
        throw C18O.A0R(sbA0l);
    }

    public static final Object A02(C55226Rcr c55226Rcr, Object obj) {
        Object obj2 = c55226Rcr.A02;
        if (obj2 != null) {
            int i = (1 << (c55226Rcr.A00 & 31)) - 1;
            int[] iArr = c55226Rcr.A03;
            iArr.getClass();
            Object[] objArr = c55226Rcr.A04;
            objArr.getClass();
            int iA00 = AbstractC53269Q9v.A00(obj);
            int i2 = iA00 & i;
            int iA002 = QTV.A00(obj2, i2);
            if (iA002 != 0) {
                int i3 = i ^ (-1);
                int i4 = iA00 & i3;
                int i5 = -1;
                while (true) {
                    int i6 = iA002 - 1;
                    int i7 = iArr[i6];
                    if ((i3 & i7) != i4 || !AbstractC53271Q9x.A00(obj, objArr[i6])) {
                        iA002 = i7 & i;
                        if (iA002 == 0) {
                            break;
                        }
                        i5 = i6;
                    } else {
                        int i8 = i7 & i;
                        if (i5 == -1) {
                            QTV.A01(i2, i8, obj2);
                        } else {
                            iArr[i5] = (i8 & i) | (iArr[i5] & i3);
                        }
                        if (i6 != -1) {
                            Object[] objArr2 = c55226Rcr.A05;
                            objArr2.getClass();
                            Object obj3 = objArr2[i6];
                            c55226Rcr.A04(i6, i);
                            c55226Rcr.A01--;
                            c55226Rcr.A00 += 32;
                            return obj3;
                        }
                    }
                }
            }
        }
        return A09;
    }

    public final Map A03() {
        Object obj = this.A02;
        if (obj instanceof Map) {
            return (Map) obj;
        }
        return null;
    }

    public final void A04(int i, int i2) {
        int i3;
        int i4;
        Object obj = this.A02;
        obj.getClass();
        int[] iArr = this.A03;
        iArr.getClass();
        Object[] objArr = this.A04;
        objArr.getClass();
        Object[] objArr2 = this.A05;
        objArr2.getClass();
        int size = size() - 1;
        if (i >= size) {
            objArr[i] = null;
            objArr2[i] = null;
            iArr[i] = 0;
            return;
        }
        Object obj2 = objArr[size];
        objArr[i] = obj2;
        objArr2[i] = objArr2[size];
        objArr[size] = null;
        objArr2[size] = null;
        iArr[i] = iArr[size];
        iArr[size] = 0;
        int iA00 = AbstractC53269Q9v.A00(obj2) & i2;
        int iA002 = QTV.A00(obj, iA00);
        int i5 = size + 1;
        if (iA002 == i5) {
            QTV.A01(iA00, i + 1, obj);
            return;
        }
        do {
            i3 = iA002 - 1;
            i4 = iArr[i3];
            iA002 = i4 & i2;
        } while (iA002 != i5);
        iArr[i3] = ((i + 1) & i2) | (i4 & (i2 ^ (-1)));
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final void clear() {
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
    public final boolean containsKey(Object obj) {
        Map mapA03 = A03();
        return mapA03 != null ? mapA03.containsKey(obj) : A00(this, obj) != -1;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final boolean containsValue(Object obj) {
        Map mapA03 = A03();
        if (mapA03 != null) {
            return mapA03.containsValue(obj);
        }
        for (int i = 0; i < this.A01; i++) {
            Object[] objArr = this.A05;
            objArr.getClass();
            if (AbstractC53271Q9x.A00(obj, objArr[i])) {
                return true;
            }
        }
        return false;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Set entrySet() {
        Set set = this.A08;
        if (set != null) {
            return set;
        }
        C55232Rcy c55232Rcy = new C55232Rcy(this);
        this.A08 = c55232Rcy;
        return c55232Rcy;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Object get(Object obj) {
        Map mapA03 = A03();
        if (mapA03 != null) {
            return mapA03.get(obj);
        }
        int iA00 = A00(this, obj);
        if (iA00 == -1) {
            return null;
        }
        Object[] objArr = this.A05;
        objArr.getClass();
        return objArr[iA00];
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final boolean isEmpty() {
        return size() == 0;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Set keySet() {
        Set set = this.A07;
        if (set != null) {
            return set;
        }
        C55233Rcz c55233Rcz = new C55233Rcz(this);
        this.A07 = c55233Rcz;
        return c55233Rcz;
    }

    /* JADX WARN: Removed duplicated region for block: B:110:0x0142  */
    @Override // java.util.AbstractMap, java.util.Map
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object put(Object obj, Object obj2) {
        int i;
        int i2;
        int iMin;
        if (this.A02 == null) {
            int i3 = this.A00;
            int iMax = Math.max(i3 + 1, 2);
            int iHighestOneBit = Integer.highestOneBit(iMax);
            if (iMax > iHighestOneBit && (iHighestOneBit = iHighestOneBit + iHighestOneBit) <= 0) {
                iHighestOneBit = Kaleidoscope.KS_CLASSIFY_ALLOW_STREAMING;
            }
            int iMax2 = Math.max(4, iHighestOneBit);
            this.A02 = A01(iMax2);
            this.A00 = ((32 - Integer.numberOfLeadingZeros(iMax2 - 1)) & 31) | (this.A00 & (-32));
            this.A03 = new int[i3];
            this.A04 = new Object[i3];
            this.A05 = new Object[i3];
        }
        Map mapA03 = A03();
        if (mapA03 == null) {
            int[] iArr = this.A03;
            iArr.getClass();
            Object[] objArr = this.A04;
            objArr.getClass();
            Object[] objArr2 = this.A05;
            objArr2.getClass();
            int i4 = this.A01;
            int i5 = i4 + 1;
            int iA00 = AbstractC53269Q9v.A00(obj);
            int i6 = (1 << (this.A00 & 31)) - 1;
            int i7 = iA00 & i6;
            Object obj3 = this.A02;
            obj3.getClass();
            int iA002 = QTV.A00(obj3, i7);
            if (iA002 != 0) {
                int i8 = i6 ^ (-1);
                int i9 = i8 & iA00;
                int i10 = 0;
                do {
                    i = iA002 - 1;
                    i2 = iArr[i];
                    if ((i2 & i8) == i9 && AbstractC53271Q9x.A00(obj, objArr[i])) {
                        Object obj4 = objArr2[i];
                        objArr2[i] = obj2;
                        return obj4;
                    }
                    iA002 = i2 & i6;
                    i10++;
                } while (iA002 != 0);
                if (i10 >= 9) {
                    mapA03 = new LinkedHashMap(((1 << (this.A00 & 31)) - 1) + 1, 1.0f);
                    if (!isEmpty()) {
                        int i11 = 0;
                        do {
                            Object[] objArr3 = this.A04;
                            objArr3.getClass();
                            Object obj5 = objArr3[i11];
                            Object[] objArr4 = this.A05;
                            objArr4.getClass();
                            mapA03.put(obj5, objArr4[i11]);
                            i11++;
                            if (i11 >= this.A01) {
                                break;
                            }
                        } while (i11 >= 0);
                    }
                    this.A02 = mapA03;
                    this.A03 = null;
                    this.A04 = null;
                    this.A05 = null;
                    this.A00 += 32;
                } else if (i5 <= i6) {
                    iArr[i] = (i8 & i2) | (i5 & i6);
                }
            } else if (i5 <= i6) {
                Object obj6 = this.A02;
                obj6.getClass();
                QTV.A01(i7, i5, obj6);
            } else {
                int i12 = (i6 < 32 ? 4 : 2) * (i6 + 1);
                Object objA01 = A01(i12);
                int i13 = i12 - 1;
                if (i4 != 0) {
                    QTV.A01(iA00 & i13, i4 + 1, objA01);
                }
                Object obj7 = this.A02;
                obj7.getClass();
                int[] iArr2 = this.A03;
                iArr2.getClass();
                for (int i14 = 0; i14 <= i6; i14++) {
                    int iA003 = QTV.A00(obj7, i14);
                    while (iA003 != 0) {
                        int i15 = iA003 - 1;
                        int i16 = iArr2[i15];
                        int i17 = ((i6 ^ (-1)) & i16) | i14;
                        int i18 = i17 & i13;
                        int iA004 = QTV.A00(objA01, i18);
                        QTV.A01(i18, iA003, objA01);
                        iArr2[i15] = ((i13 ^ (-1)) & i17) | (iA004 & i13);
                        iA003 = i16 & i6;
                    }
                }
                this.A02 = objA01;
                this.A00 = ((32 - Integer.numberOfLeadingZeros(i13)) & 31) | (this.A00 & (-32));
                i6 = i13;
            }
            int[] iArr3 = this.A03;
            iArr3.getClass();
            int length = iArr3.length;
            if (i5 > length && (iMin = Math.min(1073741823, (Math.max(1, length >>> 1) + length) | 1)) != length) {
                int[] iArr4 = this.A03;
                iArr4.getClass();
                this.A03 = Arrays.copyOf(iArr4, iMin);
                Object[] objArr5 = this.A04;
                objArr5.getClass();
                this.A04 = Arrays.copyOf(objArr5, iMin);
                Object[] objArr6 = this.A05;
                objArr6.getClass();
                this.A05 = Arrays.copyOf(objArr6, iMin);
            }
            int[] iArr5 = this.A03;
            iArr5.getClass();
            iArr5[i4] = (i6 ^ (-1)) & iA00;
            Object[] objArr7 = this.A04;
            objArr7.getClass();
            objArr7[i4] = obj;
            Object[] objArr8 = this.A05;
            objArr8.getClass();
            objArr8[i4] = obj2;
            this.A01 = i5;
            this.A00 += 32;
            return null;
        }
        return mapA03.put(obj, obj2);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Object remove(Object obj) {
        Map mapA03 = A03();
        if (mapA03 != null) {
            return mapA03.remove(obj);
        }
        Object objA02 = A02(this, obj);
        if (objA02 == A09) {
            return null;
        }
        return objA02;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final int size() {
        Map mapA03 = A03();
        return mapA03 != null ? mapA03.size() : this.A01;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Collection values() {
        Collection collection = this.A06;
        if (collection != null) {
            return collection;
        }
        C55210Rca c55210Rca = new C55210Rca(this);
        this.A06 = c55210Rca;
        return c55210Rca;
    }

    public C55226Rcr() {
    }
}
