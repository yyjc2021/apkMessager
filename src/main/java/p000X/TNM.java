package p000X;

import com.facebook.common.dextricks.StringTreeSet;
import com.facebook.traffic.knob.InbandTelemetryBweEstimate;
import java.util.NoSuchElementException;

/* loaded from: classes11.dex */
public abstract class TNM {
    public int A00;
    public int A01;
    public int[] A02;
    public int[] A03;
    public long[] A04 = AbstractC42111su.A00;

    public TNM() {
        int[] iArr = S1T.A00;
        this.A02 = iArr;
        this.A03 = iArr;
    }

    public static final int A03(TNM tnm, int i) {
        int iA07 = AbstractC56224RyX.A07(-862048943, i);
        int i2 = iA07 & StringTreeSet.OFFSET_BASE_ENCODING;
        int i3 = tnm.A00;
        int i4 = (iA07 >>> 7) & i3;
        int i5 = 0;
        while (true) {
            long jA06 = C18Q.A06(tnm.A04, i4);
            long j = (i2 * 72340172838076673L) ^ jA06;
            for (long jA0L = (j ^ (-1)) & (j - 72340172838076673L) & (-9187201950435737472L); jA0L != 0; jA0L = AbstractC56224RyX.A0L(jA0L)) {
                int iA01 = C18Q.A01(jA0L, i4, i3);
                if (tnm.A02[iA01] == i) {
                    return iA01;
                }
            }
            if ((AbstractC56225RyY.A0R(jA06) & (-9187201950435737472L)) != 0) {
                return -1;
            }
            i5 += 8;
            i4 = (i4 + i5) & i3;
        }
    }

    public final int A04(int i) {
        int iA03 = A03(this, i);
        if (iA03 >= 0) {
            return this.A03[iA03];
        }
        String strA0V = AbstractC10760Rg.A0V("Cannot find value for key ", i);
        C24750yX.A0G(strA0V, 0);
        throw new NoSuchElementException(strA0V);
    }

    public final boolean A05(int i) {
        return A03(this, i) >= 0;
    }

    public boolean equals(Object obj) {
        boolean z = true;
        if (obj != this) {
            z = false;
            if (obj instanceof TNM) {
                TNM tnm = (TNM) obj;
                if (tnm.A01 == this.A01) {
                    int[] iArr = this.A02;
                    int[] iArr2 = this.A03;
                    long[] jArr = this.A04;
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
                                    int i5 = iArr2[i3];
                                    int iA03 = A03(tnm, i4);
                                    if (iA03 < 0 || i5 != tnm.A03[iA03]) {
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

    /* JADX WARN: Removed duplicated region for block: B:37:0x0043 A[PHI: r15
      0x0043: PHI (r15v2 int) = (r15v1 int), (r15v4 int) binds: [B:29:0x001e, B:36:0x0041] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public int hashCode() {
        int[] iArr = this.A02;
        int[] iArr2 = this.A03;
        long[] jArr = this.A04;
        int length = jArr.length - 2;
        if (length < 0) {
            return 0;
        }
        int i = 0;
        int i2 = 0;
        while (true) {
            long j = jArr[i];
            if ((AbstractC56224RyX.A0M(j) & (-9187201950435737472L)) != -9187201950435737472L) {
                int iA06 = 8 - AbstractC56224RyX.A06(i, length);
                for (int i3 = 0; i3 < iA06; i3++) {
                    if ((255 & j) < 128) {
                        int i4 = (i << 3) + i3;
                        i2 += iArr2[i4] ^ iArr[i4];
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
        return i2;
    }

    /* JADX WARN: Removed duplicated region for block: B:45:0x0062 A[PHI: r5
      0x0062: PHI (r5v2 int) = (r5v1 int), (r5v3 int) binds: [B:37:0x002d, B:44:0x0060] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public String toString() {
        int i = this.A01;
        if (i == 0) {
            return "{}";
        }
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append('{');
        int[] iArr = this.A02;
        int[] iArr2 = this.A03;
        long[] jArr = this.A04;
        int length = jArr.length - 2;
        if (length >= 0) {
            int i2 = 0;
            int i3 = 0;
            while (true) {
                long j = jArr[i2];
                if ((AbstractC56224RyX.A0M(j) & (-9187201950435737472L)) != -9187201950435737472L) {
                    int iA06 = 8 - AbstractC56224RyX.A06(i2, length);
                    for (int i4 = 0; i4 < iA06; i4++) {
                        if ((255 & j) < 128) {
                            int i5 = (i2 << 3) + i4;
                            int i6 = iArr[i5];
                            int i7 = iArr2[i5];
                            sbA0k.append(i6);
                            sbA0k.append(InbandTelemetryBweEstimate.KEY_VALUE_SEPARATOR);
                            sbA0k.append(i7);
                            i3++;
                            AbstractC56226RyZ.A1D(sbA0k, i3, i);
                        }
                        j >>= 8;
                    }
                    if (iA06 != 8) {
                        break;
                    }
                    if (i2 == length) {
                        break;
                    }
                    i2++;
                }
            }
        }
        String strA0f = AnonymousClass001.A0f(sbA0k);
        C24750yX.A0C(strA0f);
        return strA0f;
    }
}
