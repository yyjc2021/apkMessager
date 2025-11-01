package p000X;

import com.facebook.common.dextricks.StringTreeSet;
import com.facebook.traffic.knob.InbandTelemetryBweEstimate;

/* renamed from: X.Rym */
/* loaded from: classes11.dex */
public abstract class AbstractC56238Rym {
    public int A00;
    public int A01;
    public long[] A03 = AbstractC42111su.A00;
    public long[] A02 = AbstractC42171t9.A00;
    public Object[] A04 = AbstractC10900Sa.A02;

    public final Object A03(long j) {
        int i = ((int) (j ^ (j >>> 32))) * (-862048943);
        int i2 = i ^ (i << 16);
        int i3 = i2 & StringTreeSet.OFFSET_BASE_ENCODING;
        int i4 = this.A00;
        int i5 = (i2 >>> 7) & i4;
        int i6 = 0;
        while (true) {
            long[] jArr = this.A03;
            int i7 = i5 >> 3;
            int i8 = (i5 & 7) << 3;
            long j2 = ((jArr[i7 + 1] << (64 - i8)) & ((-i8) >> 63)) | (jArr[i7] >>> i8);
            long j3 = (i3 * 72340172838076673L) ^ j2;
            for (long jA0L = (j3 ^ (-1)) & (j3 - 72340172838076673L) & (-9187201950435737472L); jA0L != 0; jA0L = AbstractC56224RyX.A0L(jA0L)) {
                int iA01 = C18Q.A01(jA0L, i5, i4);
                if (this.A02[iA01] == j) {
                    if (iA01 >= 0) {
                        return this.A04[iA01];
                    }
                    return null;
                }
            }
            if ((j2 & ((j2 ^ (-1)) << 6) & (-9187201950435737472L)) != 0) {
                return null;
            }
            i6 += 8;
            i5 = (i5 + i6) & i4;
        }
    }

    public final boolean A04(long j) {
        int iA07 = AbstractC56224RyX.A07(C18O.A00(j), -862048943);
        int i = iA07 & StringTreeSet.OFFSET_BASE_ENCODING;
        int i2 = this.A00;
        int i3 = (iA07 >>> 7) & i2;
        int i4 = 0;
        while (true) {
            long jA06 = C18Q.A06(this.A03, i3);
            long j2 = (i * 72340172838076673L) ^ jA06;
            for (long jA0L = (j2 ^ (-1)) & (j2 - 72340172838076673L) & (-9187201950435737472L); jA0L != 0; jA0L = AbstractC56224RyX.A0L(jA0L)) {
                int iA01 = C18Q.A01(jA0L, i3, i2);
                if (this.A02[iA01] == j) {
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

    /* JADX WARN: Removed duplicated region for block: B:62:0x0067  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public boolean equals(Object obj) {
        boolean zEquals;
        if (obj != this) {
            if (obj instanceof AbstractC56238Rym) {
                AbstractC56238Rym abstractC56238Rym = (AbstractC56238Rym) obj;
                if (abstractC56238Rym.A01 == this.A01) {
                    long[] jArr = this.A02;
                    Object[] objArr = this.A04;
                    long[] jArr2 = this.A03;
                    int length = jArr2.length - 2;
                    if (length >= 0) {
                        int i = 0;
                        loop0: while (true) {
                            long j = jArr2[i];
                            if ((AbstractC56224RyX.A0M(j) & (-9187201950435737472L)) != -9187201950435737472L) {
                                int iA06 = 8 - AbstractC56224RyX.A06(i, length);
                                for (int i2 = 0; i2 < iA06; i2++) {
                                    if ((255 & j) < 128) {
                                        int i3 = (i << 3) + i2;
                                        long j2 = jArr[i3];
                                        Object obj2 = objArr[i3];
                                        Object objA03 = abstractC56238Rym.A03(j2);
                                        if (obj2 != null) {
                                            zEquals = obj2.equals(objA03);
                                        } else {
                                            if (objA03 != null) {
                                                break loop0;
                                            }
                                            zEquals = abstractC56238Rym.A04(j2);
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
        long[] jArr = this.A02;
        Object[] objArr = this.A04;
        long[] jArr2 = this.A03;
        int length = jArr2.length - 2;
        if (length < 0) {
            return 0;
        }
        int i = 0;
        int iA03 = 0;
        while (true) {
            long j = jArr2[i];
            if ((AbstractC56224RyX.A0M(j) & (-9187201950435737472L)) != -9187201950435737472L) {
                int iA06 = 8 - AbstractC56224RyX.A06(i, length);
                for (int i2 = 0; i2 < iA06; i2++) {
                    if ((255 & j) < 128) {
                        int i3 = (i << 3) + i2;
                        long j2 = jArr[i3];
                        iA03 += AnonymousClass001.A03(objArr[i3]) ^ C18O.A00(j2);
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

    /* JADX WARN: Removed duplicated region for block: B:51:0x0068 A[PHI: r7
      0x0068: PHI (r7v2 int) = (r7v1 int), (r7v3 int) binds: [B:40:0x002d, B:50:0x0066] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public String toString() {
        if (this.A01 == 0) {
            return "{}";
        }
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append('{');
        long[] jArr = this.A02;
        Object[] objArr = this.A04;
        long[] jArr2 = this.A03;
        int length = jArr2.length - 2;
        if (length >= 0) {
            int i = 0;
            int i2 = 0;
            while (true) {
                long j = jArr2[i];
                if ((AbstractC56224RyX.A0M(j) & (-9187201950435737472L)) != -9187201950435737472L) {
                    int iA06 = 8 - AbstractC56224RyX.A06(i, length);
                    for (int i3 = 0; i3 < iA06; i3++) {
                        if ((255 & j) < 128) {
                            int i4 = (i << 3) + i3;
                            long j2 = jArr[i4];
                            Object obj = objArr[i4];
                            sbA0k.append(j2);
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
