package p000X;

import com.facebook.common.dextricks.StringTreeSet;

/* loaded from: classes11.dex */
public abstract class S1F {
    public int A00;
    public int A01;
    public long[] A03 = AbstractC42111su.A00;
    public int[] A02 = S1T.A00;

    public final boolean A04(int i) {
        int iA07 = AbstractC56224RyX.A07(-862048943, i);
        int i2 = iA07 & StringTreeSet.OFFSET_BASE_ENCODING;
        int i3 = this.A00;
        int i4 = (iA07 >>> 7) & i3;
        int i5 = 0;
        while (true) {
            long[] jArr = this.A03;
            int i6 = i4 >> 3;
            int i7 = (i4 & 7) << 3;
            long j = ((jArr[i6 + 1] << (64 - i7)) & ((-i7) >> 63)) | (jArr[i6] >>> i7);
            long j2 = (i2 * 72340172838076673L) ^ j;
            for (long jA0L = (j2 ^ (-1)) & (j2 - 72340172838076673L) & (-9187201950435737472L); jA0L != 0; jA0L = AbstractC56224RyX.A0L(jA0L)) {
                int iNumberOfTrailingZeros = ((Long.numberOfTrailingZeros(jA0L) >> 3) + i4) & i3;
                if (this.A02[iNumberOfTrailingZeros] == i) {
                    return iNumberOfTrailingZeros >= 0;
                }
            }
            if ((j & ((j ^ (-1)) << 6) & (-9187201950435737472L)) != 0) {
                return false;
            }
            i5 += 8;
            i4 = (i4 + i5) & i3;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:53:0x0055  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public boolean equals(Object obj) {
        if (obj != this) {
            if (obj instanceof S1F) {
                S1F s1f = (S1F) obj;
                if (s1f.A01 == this.A01) {
                    int[] iArr = this.A02;
                    long[] jArr = this.A03;
                    int length = jArr.length - 2;
                    if (length >= 0) {
                        int i = 0;
                        loop0: while (true) {
                            long j = jArr[i];
                            if ((AbstractC56224RyX.A0M(j) & (-9187201950435737472L)) != -9187201950435737472L) {
                                int iA06 = 8 - AbstractC56224RyX.A06(i, length);
                                for (int i2 = 0; i2 < iA06; i2++) {
                                    if ((255 & j) < 128 && !s1f.A04(iArr[(i << 3) + i2])) {
                                        break loop0;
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

    /* JADX WARN: Removed duplicated region for block: B:37:0x003c A[PHI: r14
      0x003c: PHI (r14v2 int) = (r14v1 int), (r14v4 int) binds: [B:29:0x001a, B:36:0x003a] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public int hashCode() {
        int[] iArr = this.A02;
        long[] jArr = this.A03;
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
                        i2 += iArr[(i << 3) + i3];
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

    /* JADX WARN: Removed duplicated region for block: B:53:0x0062 A[PHI: r2
      0x0062: PHI (r2v2 int) = (r2v1 int), (r2v3 int) binds: [B:37:0x002b, B:52:0x0060] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append((CharSequence) "[");
        int[] iArr = this.A02;
        long[] jArr = this.A03;
        int length = jArr.length - 2;
        if (length >= 0) {
            int i = 0;
            int i2 = 0;
            loop0: while (true) {
                long j = jArr[i];
                if ((AbstractC56224RyX.A0M(j) & (-9187201950435737472L)) != -9187201950435737472L) {
                    int iA09 = AbstractC56224RyX.A09(i, length);
                    for (int i3 = 0; i3 < iA09; i3++) {
                        if ((j & 255) < 128) {
                            int i4 = iArr[(i << 3) + i3];
                            if (i2 == -1) {
                                sbA0k.append((CharSequence) "...");
                                break loop0;
                            }
                            if (i2 != 0) {
                                sbA0k.append((CharSequence) ", ");
                            }
                            sbA0k.append(i4);
                            i2++;
                        }
                        j >>= 8;
                    }
                    if (iA09 != 8) {
                        break;
                    }
                    if (i == length) {
                        break;
                    }
                    i++;
                }
            }
            sbA0k.append((CharSequence) "]");
        } else {
            sbA0k.append((CharSequence) "]");
        }
        return C24750yX.A03(sbA0k);
    }
}
