package p000X;

import com.facebook.common.dextricks.StringTreeSet;
import com.facebook.traffic.knob.InbandTelemetryBweEstimate;

/* renamed from: X.Ryl */
/* loaded from: classes11.dex */
public abstract class AbstractC56237Ryl {
    public int A00;
    public int A01;
    public long[] A02 = AbstractC42111su.A00;
    public Object[] A03;
    public Object[] A04;

    public AbstractC56237Ryl() {
        Object[] objArr = AbstractC10900Sa.A02;
        this.A03 = objArr;
        this.A04 = objArr;
    }

    public static C42121sv A03() {
        long[] jArr = AbstractC42111su.A00;
        return new C42121sv(6);
    }

    public final Object A04(Object obj) {
        int i = 0;
        int iA07 = AbstractC56224RyX.A07(AnonymousClass001.A03(obj), -862048943);
        int i2 = iA07 & StringTreeSet.OFFSET_BASE_ENCODING;
        int i3 = this.A00;
        int i4 = iA07 >>> 7;
        while (true) {
            int i5 = i4 & i3;
            long[] jArr = this.A02;
            int i6 = i5 >> 3;
            int i7 = (i5 & 7) << 3;
            long j = ((jArr[i6 + 1] << (64 - i7)) & ((-i7) >> 63)) | (jArr[i6] >>> i7);
            long j2 = (i2 * 72340172838076673L) ^ j;
            for (long jA0L = (j2 ^ (-1)) & (j2 - 72340172838076673L) & (-9187201950435737472L); jA0L != 0; jA0L = AbstractC56224RyX.A0L(jA0L)) {
                int iA01 = C18Q.A01(jA0L, i5, i3);
                if (C24750yX.areEqual(this.A03[iA01], obj)) {
                    if (iA01 >= 0) {
                        return this.A04[iA01];
                    }
                    return null;
                }
            }
            if ((j & ((j ^ (-1)) << 6) & (-9187201950435737472L)) != 0) {
                return null;
            }
            i += 8;
            i4 = i5 + i;
        }
    }

    public final boolean A05(Object obj) {
        int iA07 = AbstractC56224RyX.A07(AnonymousClass001.A03(obj), -862048943);
        int i = iA07 & StringTreeSet.OFFSET_BASE_ENCODING;
        int i2 = this.A00;
        int i3 = (iA07 >>> 7) & i2;
        int i4 = 0;
        while (true) {
            long jA06 = C18Q.A06(this.A02, i3);
            long j = (i * 72340172838076673L) ^ jA06;
            for (long jA0L = (j ^ (-1)) & (j - 72340172838076673L) & (-9187201950435737472L); jA0L != 0; jA0L = AbstractC56224RyX.A0L(jA0L)) {
                int iA01 = C18Q.A01(jA0L, i3, i2);
                if (C24750yX.areEqual(this.A03[iA01], obj)) {
                    return iA01 >= 0;
                }
            }
            if ((AbstractC56225RyY.A0R(jA06) & (-9187201950435737472L)) != 0) {
                return false;
            }
            i4 += 8;
            i3 = (i3 + i4) & i2;
        }
    }

    public final boolean A06(Object obj) {
        int iA07 = AbstractC56224RyX.A07(AnonymousClass001.A03(obj), -862048943);
        int i = iA07 & StringTreeSet.OFFSET_BASE_ENCODING;
        int i2 = this.A00;
        int i3 = (iA07 >>> 7) & i2;
        int i4 = 0;
        while (true) {
            long jA06 = C18Q.A06(this.A02, i3);
            long j = (i * 72340172838076673L) ^ jA06;
            for (long jA0L = (j ^ (-1)) & (j - 72340172838076673L) & (-9187201950435737472L); jA0L != 0; jA0L = AbstractC56224RyX.A0L(jA0L)) {
                int iA01 = C18Q.A01(jA0L, i3, i2);
                if (C24750yX.areEqual(this.A03[iA01], obj)) {
                    return iA01 >= 0;
                }
            }
            if ((AbstractC56225RyY.A0R(jA06) & (-9187201950435737472L)) != 0) {
                return false;
            }
            i4 += 8;
            i3 = (i3 + i4) & i2;
        }
    }

    public final boolean A07(Object obj) {
        Object[] objArr = this.A04;
        long[] jArr = this.A02;
        int length = jArr.length - 2;
        if (length < 0) {
            return false;
        }
        int i = 0;
        while (true) {
            long j = jArr[i];
            if ((AbstractC56224RyX.A0M(j) & (-9187201950435737472L)) != -9187201950435737472L) {
                int iA06 = 8 - AbstractC56224RyX.A06(i, length);
                for (int i2 = 0; i2 < iA06; i2++) {
                    if ((255 & j) < 128 && C24750yX.areEqual(obj, AbstractC56224RyX.A0g(objArr, i, i2))) {
                        return true;
                    }
                    j >>= 8;
                }
                if (iA06 != 8) {
                    return false;
                }
            }
            if (i == length) {
                return false;
            }
            i++;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:62:0x0067  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public boolean equals(Object obj) {
        boolean zEquals;
        if (obj != this) {
            if (obj instanceof AbstractC56237Ryl) {
                AbstractC56237Ryl abstractC56237Ryl = (AbstractC56237Ryl) obj;
                if (abstractC56237Ryl.A01 == this.A01) {
                    Object[] objArr = this.A03;
                    Object[] objArr2 = this.A04;
                    long[] jArr = this.A02;
                    int length = jArr.length - 2;
                    if (length >= 0) {
                        int i = 0;
                        loop0: while (true) {
                            long j = jArr[i];
                            if ((AbstractC56224RyX.A0M(j) & (-9187201950435737472L)) != -9187201950435737472L) {
                                int iA06 = 8 - AbstractC56224RyX.A06(i, length);
                                for (int i2 = 0; i2 < iA06; i2++) {
                                    if ((255 & j) < 128) {
                                        int i3 = (i << 3) + i2;
                                        Object obj2 = objArr[i3];
                                        Object obj3 = objArr2[i3];
                                        Object objA04 = abstractC56237Ryl.A04(obj2);
                                        if (obj3 != null) {
                                            zEquals = obj3.equals(objA04);
                                        } else {
                                            if (objA04 != null) {
                                                break loop0;
                                            }
                                            zEquals = abstractC56237Ryl.A06(obj2);
                                        }
                                        if (!zEquals) {
                                            break loop0;
                                        }
                                    }
                                    j >>= 8;
                                }
                                if (iA06 != 8) {
                                    break;
                                }
                                if (i == length) {
                                    break;
                                }
                                i++;
                            }
                        }
                    }
                }
            }
            return false;
        }
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:37:0x004b A[PHI: r15
      0x004b: PHI (r15v2 int) = (r15v1 int), (r15v4 int) binds: [B:29:0x001e, B:36:0x0049] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public int hashCode() {
        Object[] objArr = this.A03;
        Object[] objArr2 = this.A04;
        long[] jArr = this.A02;
        int length = jArr.length - 2;
        if (length < 0) {
            return 0;
        }
        int i = 0;
        int iA03 = 0;
        while (true) {
            long j = jArr[i];
            if ((AbstractC56224RyX.A0M(j) & (-9187201950435737472L)) != -9187201950435737472L) {
                int iA06 = 8 - AbstractC56224RyX.A06(i, length);
                for (int i2 = 0; i2 < iA06; i2++) {
                    if ((255 & j) < 128) {
                        int i3 = (i << 3) + i2;
                        Object obj = objArr[i3];
                        iA03 += AnonymousClass001.A03(objArr2[i3]) ^ AnonymousClass001.A03(obj);
                    }
                    j >>= 8;
                }
                if (iA06 != 8) {
                    break;
                }
                if (i == length) {
                    break;
                }
                i++;
            }
        }
        return iA03;
    }

    /* JADX WARN: Removed duplicated region for block: B:57:0x006c A[PHI: r6
      0x006c: PHI (r6v2 int) = (r6v1 int), (r6v3 int) binds: [B:43:0x002d, B:56:0x006a] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public String toString() {
        if (this.A01 == 0) {
            return "{}";
        }
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append('{');
        Object[] objArr = this.A03;
        Object[] objArr2 = this.A04;
        long[] jArr = this.A02;
        int length = jArr.length - 2;
        if (length >= 0) {
            int i = 0;
            int i2 = 0;
            while (true) {
                long j = jArr[i];
                if ((AbstractC56224RyX.A0M(j) & (-9187201950435737472L)) != -9187201950435737472L) {
                    int iA06 = 8 - AbstractC56224RyX.A06(i, length);
                    for (int i3 = 0; i3 < iA06; i3++) {
                        if ((255 & j) < 128) {
                            int i4 = (i << 3) + i3;
                            Object obj = objArr[i4];
                            Object obj2 = objArr2[i4];
                            if (obj == this) {
                                obj = "(this)";
                            }
                            sbA0k.append(obj);
                            sbA0k.append(InbandTelemetryBweEstimate.KEY_VALUE_SEPARATOR);
                            if (obj2 == this) {
                                obj2 = "(this)";
                            }
                            sbA0k.append(obj2);
                            i2++;
                            AbstractC56226RyZ.A1D(sbA0k, i2, this.A01);
                        }
                        j >>= 8;
                    }
                    if (iA06 != 8) {
                        break;
                    }
                    if (i == length) {
                        break;
                    }
                    i++;
                }
            }
        }
        String strA0f = AnonymousClass001.A0f(sbA0k);
        C24750yX.A0C(strA0f);
        return strA0f;
    }
}
