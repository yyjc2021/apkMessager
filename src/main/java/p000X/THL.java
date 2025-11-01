package p000X;

import com.facebook.common.dextricks.StringTreeSet;
import com.facebook.traffic.knob.InbandTelemetryBweEstimate;
import java.util.NoSuchElementException;

/* loaded from: classes11.dex */
public abstract class THL {
    public int A00;
    public int A01;
    public long[] A03 = AbstractC42111su.A00;
    public Object[] A04 = AbstractC10900Sa.A02;
    public int[] A02 = S1T.A00;

    public final int A04(Object obj) {
        int i = 0;
        int iA07 = AbstractC56224RyX.A07(AnonymousClass001.A03(obj), -862048943);
        int i2 = iA07 & StringTreeSet.OFFSET_BASE_ENCODING;
        int i3 = this.A00;
        int i4 = iA07 >>> 7;
        while (true) {
            int i5 = i4 & i3;
            long jA06 = C18Q.A06(this.A03, i5);
            long j = (i2 * 72340172838076673L) ^ jA06;
            for (long jA0L = (j ^ (-1)) & (j - 72340172838076673L) & (-9187201950435737472L); jA0L != 0; jA0L = AbstractC56224RyX.A0L(jA0L)) {
                int iA01 = C18Q.A01(jA0L, i5, i3);
                if (C24750yX.areEqual(this.A04[iA01], obj)) {
                    return iA01;
                }
            }
            if ((AbstractC56225RyY.A0R(jA06) & (-9187201950435737472L)) != 0) {
                return -1;
            }
            i += 8;
            i4 = i5 + i;
        }
    }

    public final int A05(Object obj) {
        int iA04 = A04(obj);
        if (iA04 >= 0) {
            return this.A02[iA04];
        }
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("There is no key ");
        sbA0k.append(obj);
        String strA0e = AnonymousClass001.A0e(" in the map", sbA0k);
        C24750yX.A0G(strA0e, 0);
        throw new NoSuchElementException(strA0e);
    }

    public final int A06(Object obj, int i) {
        int iA04 = A04(obj);
        return iA04 >= 0 ? this.A02[iA04] : i;
    }

    public boolean equals(Object obj) {
        boolean z = true;
        if (obj != this) {
            z = false;
            if (obj instanceof THL) {
                THL thl = (THL) obj;
                if (thl.A01 == this.A01) {
                    Object[] objArr = this.A04;
                    int[] iArr = this.A02;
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
                                    Object obj2 = objArr[i3];
                                    int i4 = iArr[i3];
                                    int iA04 = thl.A04(obj2);
                                    if (iA04 < 0 || i4 != thl.A02[iA04]) {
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

    /* JADX WARN: Removed duplicated region for block: B:14:0x0047 A[PHI: r15
      0x0047: PHI (r15v2 int) = (r15v1 int), (r15v4 int) binds: [B:6:0x001e, B:13:0x0045] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public int hashCode() {
        Object[] objArr = this.A04;
        int[] iArr = this.A02;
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
                        iA03 += iArr[i3] ^ AnonymousClass001.A03(objArr[i3]);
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

    /* JADX WARN: Removed duplicated region for block: B:21:0x0068 A[PHI: r5
      0x0068: PHI (r5v2 int) = (r5v1 int), (r5v3 int) binds: [B:10:0x002d, B:20:0x0066] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public String toString() {
        if (this.A01 == 0) {
            return "{}";
        }
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append('{');
        Object[] objArr = this.A04;
        int[] iArr = this.A02;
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
                            Object obj = objArr[i4];
                            int i5 = iArr[i4];
                            if (obj == this) {
                                obj = "(this)";
                            }
                            sbA0k.append(obj);
                            sbA0k.append(InbandTelemetryBweEstimate.KEY_VALUE_SEPARATOR);
                            sbA0k.append(i5);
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
