package p000X;

import com.facebook.common.dextricks.StringTreeSet;
import com.facebook.traffic.knob.InbandTelemetryBweEstimate;

/* loaded from: classes11.dex */
public abstract class THB {
    public int A00;
    public int A01;
    public long[] A03 = AbstractC42111su.A00;
    public int[] A02 = S1T.A00;
    public Object[] A04 = AbstractC10900Sa.A02;

    public final Object A02(int i) {
        int iA07 = AbstractC56224RyX.A07(-862048943, i);
        int i2 = iA07 & StringTreeSet.OFFSET_BASE_ENCODING;
        int i3 = this.A00;
        int i4 = (iA07 >>> 7) & i3;
        int i5 = 0;
        while (true) {
            long jA06 = C18Q.A06(this.A03, i4);
            long j = (i2 * 72340172838076673L) ^ jA06;
            for (long jA0L = (j ^ (-1)) & (j - 72340172838076673L) & (-9187201950435737472L); jA0L != 0; jA0L = AbstractC56224RyX.A0L(jA0L)) {
                int iA01 = C18Q.A01(jA0L, i4, i3);
                if (this.A02[iA01] == i) {
                    if (iA01 >= 0) {
                        return this.A04[iA01];
                    }
                    return null;
                }
            }
            if ((AbstractC56225RyY.A0R(jA06) & (-9187201950435737472L)) != 0) {
                return null;
            }
            i5 += 8;
            i4 = (i4 + i5) & i3;
        }
    }

    public final boolean A03(int i) {
        int iA07 = AbstractC56224RyX.A07(-862048943, i);
        int i2 = iA07 & StringTreeSet.OFFSET_BASE_ENCODING;
        int i3 = this.A00;
        int i4 = (iA07 >>> 7) & i3;
        int i5 = 0;
        while (true) {
            long jA06 = C18Q.A06(this.A03, i4);
            long j = (i2 * 72340172838076673L) ^ jA06;
            for (long jA0L = (j ^ (-1)) & (j - 72340172838076673L) & (-9187201950435737472L); jA0L != 0; jA0L = AbstractC56224RyX.A0L(jA0L)) {
                int iA01 = C18Q.A01(jA0L, i4, i3);
                if (this.A02[iA01] == i) {
                    return iA01 >= 0;
                }
            }
            if ((AbstractC56225RyY.A0R(jA06) & (-9187201950435737472L)) != 0) {
                return false;
            }
            i5 += 8;
            i4 = (i4 + i5) & i3;
        }
    }

    public boolean equals(Object obj) {
        boolean zEquals;
        boolean z = true;
        if (obj != this) {
            z = false;
            if (obj instanceof THB) {
                THB thb = (THB) obj;
                if (thb.A01 == this.A01) {
                    int[] iArr = this.A02;
                    Object[] objArr = this.A04;
                    long[] jArr = this.A03;
                    int length = jArr.length - 2;
                    if (length < 0) {
                        return true;
                    }
                    int i = 0;
                    loop0: while (true) {
                        long j = jArr[i];
                        if ((AbstractC56224RyX.A0M(j) & (-9187201950435737472L)) != -9187201950435737472L) {
                            int iA06 = 8 - AbstractC56224RyX.A06(i, length);
                            for (int i2 = 0; i2 < iA06; i2++) {
                                if ((255 & j) < 128) {
                                    int i3 = (i << 3) + i2;
                                    int i4 = iArr[i3];
                                    Object obj2 = objArr[i3];
                                    Object objA02 = thb.A02(i4);
                                    if (obj2 != null) {
                                        zEquals = obj2.equals(objA02);
                                    } else {
                                        if (objA02 != null) {
                                            break loop0;
                                        }
                                        zEquals = thb.A03(i4);
                                    }
                                    if (!zEquals) {
                                        break loop0;
                                    }
                                }
                                j >>= 8;
                            }
                            if (iA06 != 8) {
                                return true;
                            }
                        }
                        if (i == length) {
                            return true;
                        }
                        i++;
                    }
                }
            }
        }
        return z;
    }

    /* JADX WARN: Removed duplicated region for block: B:37:0x0047 A[PHI: r15
      0x0047: PHI (r15v2 int) = (r15v1 int), (r15v4 int) binds: [B:29:0x001e, B:36:0x0045] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public int hashCode() {
        int[] iArr = this.A02;
        Object[] objArr = this.A04;
        long[] jArr = this.A03;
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
                        iA03 += AnonymousClass001.A03(objArr[i3]) ^ iArr[i3];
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

    /* JADX WARN: Removed duplicated region for block: B:51:0x0068 A[PHI: r5
      0x0068: PHI (r5v2 int) = (r5v1 int), (r5v3 int) binds: [B:40:0x002d, B:50:0x0066] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public String toString() {
        if (this.A01 == 0) {
            return "{}";
        }
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append('{');
        int[] iArr = this.A02;
        Object[] objArr = this.A04;
        long[] jArr = this.A03;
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
                            int i5 = iArr[i4];
                            Object obj = objArr[i4];
                            sbA0k.append(i5);
                            sbA0k.append(InbandTelemetryBweEstimate.KEY_VALUE_SEPARATOR);
                            if (obj == this) {
                                obj = "(this)";
                            }
                            sbA0k.append(obj);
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
