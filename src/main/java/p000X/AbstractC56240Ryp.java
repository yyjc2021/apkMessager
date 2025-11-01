package p000X;

import com.facebook.common.dextricks.StringTreeSet;

/* renamed from: X.Ryp */
/* loaded from: classes11.dex */
public abstract class AbstractC56240Ryp {
    public int A00;
    public int A01;
    public long[] A02 = AbstractC42111su.A00;
    public Object[] A03 = AbstractC10900Sa.A02;

    public static C2JQ A04() {
        return new C2JQ(6);
    }

    public final boolean A05(Object obj) {
        int iHashCode = (obj != null ? obj.hashCode() : 0) * (-862048943);
        int i = iHashCode ^ (iHashCode << 16);
        int i2 = i & StringTreeSet.OFFSET_BASE_ENCODING;
        int i3 = this.A00;
        int i4 = (i >>> 7) & i3;
        int i5 = 0;
        while (true) {
            long[] jArr = this.A02;
            int i6 = i4 >> 3;
            int i7 = (i4 & 7) << 3;
            long j = ((jArr[i6 + 1] << (64 - i7)) & ((-i7) >> 63)) | (jArr[i6] >>> i7);
            long j2 = (i2 * 72340172838076673L) ^ j;
            for (long jA0L = (j2 ^ (-1)) & (j2 - 72340172838076673L) & (-9187201950435737472L); jA0L != 0; jA0L = AbstractC56224RyX.A0L(jA0L)) {
                int iNumberOfTrailingZeros = ((Long.numberOfTrailingZeros(jA0L) >> 3) + i4) & i3;
                if (C24750yX.areEqual(this.A03[iNumberOfTrailingZeros], obj)) {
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

    /* JADX WARN: Removed duplicated region for block: B:53:0x0054  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public boolean equals(Object obj) {
        if (obj != this) {
            if (obj instanceof AbstractC56240Ryp) {
                AbstractC56240Ryp abstractC56240Ryp = (AbstractC56240Ryp) obj;
                if (abstractC56240Ryp.A01 == this.A01) {
                    Object[] objArr = this.A03;
                    long[] jArr = this.A02;
                    int length = jArr.length - 2;
                    if (length >= 0) {
                        int i = 0;
                        loop0: while (true) {
                            long j = jArr[i];
                            if ((AbstractC56224RyX.A0M(j) & (-9187201950435737472L)) != -9187201950435737472L) {
                                int iA06 = 8 - AbstractC56224RyX.A06(i, length);
                                for (int i2 = 0; i2 < iA06; i2++) {
                                    if ((255 & j) < 128 && !abstractC56240Ryp.A05(AbstractC56224RyX.A0g(objArr, i, i2))) {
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

    /* JADX WARN: Removed duplicated region for block: B:41:0x004a A[PHI: r14
      0x004a: PHI (r14v4 int) = (r14v3 int), (r14v5 int) binds: [B:31:0x001f, B:40:0x0048] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public int hashCode() {
        int iA03 = (this.A00 * 31) + this.A01;
        Object[] objArr = this.A03;
        long[] jArr = this.A02;
        int length = jArr.length - 2;
        if (length >= 0) {
            int i = 0;
            while (true) {
                long j = jArr[i];
                if ((AbstractC56224RyX.A0M(j) & (-9187201950435737472L)) != -9187201950435737472L) {
                    int iA06 = 8 - AbstractC56224RyX.A06(i, length);
                    for (int i2 = 0; i2 < iA06; i2++) {
                        if ((255 & j) < 128) {
                            Object objA0g = AbstractC56224RyX.A0g(objArr, i, i2);
                            if (!C24750yX.areEqual(objA0g, this)) {
                                iA03 += AnonymousClass001.A03(objA0g);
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
        return iA03;
    }

    /* JADX WARN: Removed duplicated region for block: B:51:0x006c A[PHI: r4
      0x006c: PHI (r4v2 int) = (r4v1 int), (r4v3 int) binds: [B:36:0x0030, B:50:0x006a] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public String toString() {
        U3P u3pA00 = U3P.A00(this, 2);
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append((CharSequence) "[");
        Object[] objArr = this.A03;
        long[] jArr = this.A02;
        int length = jArr.length - 2;
        if (length >= 0) {
            int i = 0;
            int i2 = 0;
            loop0: while (true) {
                long j = jArr[i];
                if ((AbstractC56224RyX.A0M(j) & (-9187201950435737472L)) != -9187201950435737472L) {
                    int iA06 = 8 - AbstractC56224RyX.A06(i, length);
                    for (int i3 = 0; i3 < iA06; i3++) {
                        if ((j & 255) < 128) {
                            Object objA0g = AbstractC56224RyX.A0g(objArr, i, i3);
                            if (i2 == -1) {
                                sbA0k.append((CharSequence) "...");
                                break loop0;
                            }
                            if (i2 != 0) {
                                sbA0k.append((CharSequence) ", ");
                            }
                            sbA0k.append((CharSequence) u3pA00.invoke(objA0g));
                            i2++;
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
            sbA0k.append((CharSequence) "]");
        } else {
            sbA0k.append((CharSequence) "]");
        }
        return C24750yX.A03(sbA0k);
    }
}
