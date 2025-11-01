package p000X;

import com.facebook.common.dextricks.StringTreeSet;

/* renamed from: X.Ryn */
/* loaded from: classes11.dex */
public abstract class AbstractC56239Ryn {
    public int A00;
    public int A01;
    public long[] A03 = AbstractC42111su.A00;
    public long[] A02 = AbstractC42171t9.A00;

    public final boolean A02(long j) {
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

    /* JADX WARN: Removed duplicated region for block: B:53:0x0055  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public boolean equals(Object obj) {
        if (obj != this) {
            if (obj instanceof AbstractC56239Ryn) {
                AbstractC56239Ryn abstractC56239Ryn = (AbstractC56239Ryn) obj;
                if (abstractC56239Ryn.A01 == this.A01) {
                    long[] jArr = this.A02;
                    long[] jArr2 = this.A03;
                    int length = jArr2.length - 2;
                    if (length >= 0) {
                        int i = 0;
                        loop0: while (true) {
                            long j = jArr2[i];
                            if ((AbstractC56224RyX.A0M(j) & (-9187201950435737472L)) != -9187201950435737472L) {
                                int iA06 = 8 - AbstractC56224RyX.A06(i, length);
                                for (int i2 = 0; i2 < iA06; i2++) {
                                    if ((255 & j) < 128 && !abstractC56239Ryn.A02(jArr[(i << 3) + i2])) {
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

    /* JADX WARN: Removed duplicated region for block: B:37:0x0040 A[PHI: r14
      0x0040: PHI (r14v2 int) = (r14v1 int), (r14v4 int) binds: [B:29:0x001a, B:36:0x003e] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public int hashCode() {
        long[] jArr = this.A02;
        long[] jArr2 = this.A03;
        int length = jArr2.length - 2;
        if (length < 0) {
            return 0;
        }
        int i = 0;
        int iA00 = 0;
        while (true) {
            long j = jArr2[i];
            if ((AbstractC56224RyX.A0M(j) & (-9187201950435737472L)) != -9187201950435737472L) {
                int iA06 = 8 - AbstractC56224RyX.A06(i, length);
                for (int i2 = 0; i2 < iA06; i2++) {
                    if ((255 & j) < 128) {
                        iA00 += C18O.A00(jArr[(i << 3) + i2]);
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
        return iA00;
    }

    /* JADX WARN: Removed duplicated region for block: B:53:0x0062 A[PHI: r3
      0x0062: PHI (r3v2 int) = (r3v1 int), (r3v3 int) binds: [B:37:0x002b, B:52:0x0060] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append((CharSequence) "[");
        long[] jArr = this.A02;
        long[] jArr2 = this.A03;
        int length = jArr2.length - 2;
        if (length >= 0) {
            int i = 0;
            int i2 = 0;
            loop0: while (true) {
                long j = jArr2[i];
                if ((AbstractC56224RyX.A0M(j) & (-9187201950435737472L)) != -9187201950435737472L) {
                    int iA09 = AbstractC56224RyX.A09(i, length);
                    for (int i3 = 0; i3 < iA09; i3++) {
                        if ((j & 255) < 128) {
                            long j2 = jArr[(i << 3) + i3];
                            if (i2 == -1) {
                                sbA0k.append((CharSequence) "...");
                                break loop0;
                            }
                            if (i2 != 0) {
                                sbA0k.append((CharSequence) ", ");
                            }
                            sbA0k.append(j2);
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
