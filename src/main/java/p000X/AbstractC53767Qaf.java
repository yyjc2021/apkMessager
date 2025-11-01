package p000X;

import com.facebook.common.dextricks.StringTreeSet;

/* renamed from: X.Qaf */
/* loaded from: classes10.dex */
public abstract class AbstractC53767Qaf {
    public int A00;
    public int A01;
    public long[] A04 = AbstractC42111su.A00;
    public Object[] A06 = AbstractC10900Sa.A02;
    public long[] A05 = QBF.A00;
    public int A02 = Integer.MAX_VALUE;
    public int A03 = Integer.MAX_VALUE;

    public static int A04(AbstractC53767Qaf abstractC53767Qaf, Object obj, int i) {
        abstractC53767Qaf.A06[i] = obj;
        long[] jArr = abstractC53767Qaf.A05;
        int i2 = abstractC53767Qaf.A02;
        jArr[i] = (i2 & 2147483647L) | 4611686016279904256L;
        if (i2 != Integer.MAX_VALUE) {
            jArr[i2] = ((2147483647L & i) << 31) | (jArr[i2] & (-4611686016279904257L));
        }
        return Integer.MAX_VALUE;
    }

    public final boolean A05(Object obj) {
        int iA03 = AnonymousClass001.A03(obj) * (-862048943);
        int i = iA03 ^ (iA03 << 16);
        int i2 = i & StringTreeSet.OFFSET_BASE_ENCODING;
        int i3 = this.A00;
        int i4 = (i >>> 7) & i3;
        int i5 = 0;
        while (true) {
            long jA06 = C18Q.A06(this.A04, i4);
            long j = (i2 * 72340172838076673L) ^ jA06;
            for (long j2 = (j ^ (-1)) & (j - 72340172838076673L) & (-9187201950435737472L); j2 != 0; j2 &= j2 - 1) {
                int iA01 = C18Q.A01(j2, i4, i3);
                if (C24750yX.areEqual(this.A06[iA01], obj)) {
                    return iA01 >= 0;
                }
            }
            if ((jA06 & ((jA06 ^ (-1)) << 6) & (-9187201950435737472L)) != 0) {
                return false;
            }
            i5 += 8;
            i4 = (i4 + i5) & i3;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:53:0x0058  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public boolean equals(Object obj) {
        if (obj != this) {
            if (obj instanceof AbstractC53767Qaf) {
                AbstractC53767Qaf abstractC53767Qaf = (AbstractC53767Qaf) obj;
                if (abstractC53767Qaf.A01 == this.A01) {
                    Object[] objArr = this.A06;
                    long[] jArr = this.A04;
                    int length = jArr.length - 2;
                    if (length >= 0) {
                        int i = 0;
                        loop0: while (true) {
                            long j = jArr[i];
                            if ((C18P.A0C(j) & j & (-9187201950435737472L)) != -9187201950435737472L) {
                                int i2 = 8 - (((i - length) ^ (-1)) >>> 31);
                                for (int i3 = 0; i3 < i2; i3++) {
                                    if ((255 & j) < 128 && !abstractC53767Qaf.A05(objArr[(i << 3) + i3])) {
                                        break loop0;
                                    }
                                    j >>= 8;
                                }
                                if (i2 != 8) {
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

    /* JADX WARN: Removed duplicated region for block: B:41:0x004e A[PHI: r14
      0x004e: PHI (r14v4 int) = (r14v3 int), (r14v5 int) binds: [B:31:0x0020, B:40:0x004c] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public int hashCode() {
        int iA03 = (this.A00 * 31) + this.A01;
        Object[] objArr = this.A06;
        long[] jArr = this.A04;
        int length = jArr.length - 2;
        if (length >= 0) {
            int i = 0;
            while (true) {
                long j = jArr[i];
                if ((C18P.A0C(j) & j & (-9187201950435737472L)) != -9187201950435737472L) {
                    int i2 = 8 - (((i - length) ^ (-1)) >>> 31);
                    for (int i3 = 0; i3 < i2; i3++) {
                        if ((255 & j) < 128) {
                            Object obj = objArr[(i << 3) + i3];
                            if (!C24750yX.areEqual(obj, this)) {
                                iA03 += AnonymousClass001.A03(obj);
                            }
                        }
                        j >>= 8;
                    }
                    if (i2 != 8) {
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

    public String toString() {
        U3P u3p = new U3P(this, 1);
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append((CharSequence) "[");
        Object[] objArr = this.A06;
        long[] jArr = this.A05;
        int i = this.A03;
        int i2 = 0;
        while (true) {
            if (i == Integer.MAX_VALUE) {
                sbA0k.append((CharSequence) "]");
                break;
            }
            int i3 = (int) ((jArr[i] >> 31) & 2147483647L);
            Object obj = objArr[i];
            if (i2 == -1) {
                sbA0k.append((CharSequence) "...");
                break;
            }
            if (i2 != 0) {
                sbA0k.append((CharSequence) ", ");
            }
            sbA0k.append((CharSequence) u3p.invoke(obj));
            i2++;
            i = i3;
        }
        return C24750yX.A03(sbA0k);
    }
}
