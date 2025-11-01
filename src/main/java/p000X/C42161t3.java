package p000X;

import com.facebook.common.dextricks.StringTreeSet;
import java.util.Arrays;

/* renamed from: X.1t3, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C42161t3 extends AbstractC56238Rym {
    public int A00;

    public C42161t3() {
        C42121sv c42121sv = AbstractC42111su.A01;
        A02(this, 6);
    }

    private final int A00(int i) {
        int i2 = super.A00;
        int i3 = i & i2;
        int i4 = 0;
        while (true) {
            long jA06 = C18Q.A06(this.A03, i3);
            long jA0C = jA06 & C18P.A0C(jA06) & (-9187201950435737472L);
            if (jA0C != 0) {
                return (i3 + (Long.numberOfTrailingZeros(jA0C) >> 3)) & i2;
            }
            i4 += 8;
            i3 = (i3 + i4) & i2;
        }
    }

    private final void A01() {
        int i = super.A00;
        C42121sv c42121sv = AbstractC42111su.A01;
        this.A00 = (i == 7 ? 6 : i - (i / 8)) - this.A01;
    }

    public static final void A02(C42161t3 c42161t3, int i) {
        int iMax;
        long[] jArr;
        if (i > 0) {
            C42121sv c42121sv = AbstractC42111su.A01;
            iMax = Math.max(7, (-1) >>> Integer.numberOfLeadingZeros(i));
        } else {
            iMax = 0;
        }
        ((AbstractC56238Rym) c42161t3).A00 = iMax;
        if (iMax == 0) {
            jArr = AbstractC42111su.A00;
        } else {
            int i2 = ((((iMax + 1) + 7) + 7) & (-8)) >> 3;
            jArr = new long[i2];
            Arrays.fill(jArr, 0, i2, -9187201950435737472L);
        }
        c42161t3.A03 = jArr;
        int i3 = iMax >> 3;
        long j = 255 << ((iMax & 7) << 3);
        jArr[i3] = (jArr[i3] & (j ^ (-1))) | j;
        c42161t3.A01();
        c42161t3.A02 = new long[iMax];
        c42161t3.A04 = new Object[iMax];
    }

    public final Object A05(long j) {
        int iA00 = C18O.A00(j) * (-862048943);
        int i = iA00 ^ (iA00 << 16);
        int i2 = i & StringTreeSet.OFFSET_BASE_ENCODING;
        int i3 = super.A00;
        int i4 = (i >>> 7) & i3;
        int i5 = 0;
        while (true) {
            long[] jArr = this.A03;
            long jA06 = C18Q.A06(jArr, i4);
            long j2 = (i2 * 72340172838076673L) ^ jA06;
            for (long j3 = (j2 ^ (-1)) & (j2 - 72340172838076673L) & (-9187201950435737472L); j3 != 0; j3 &= j3 - 1) {
                int iA01 = C18Q.A01(j3, i4, i3);
                if (this.A02[iA01] == j) {
                    if (iA01 < 0) {
                        return null;
                    }
                    this.A01--;
                    int i6 = iA01 >> 3;
                    int i7 = (iA01 & 7) << 3;
                    long j4 = (jArr[i6] & ((255 << i7) ^ (-1))) | (254 << i7);
                    jArr[i6] = j4;
                    C18Q.A0c(jArr, iA01, i3, j4);
                    Object[] objArr = this.A04;
                    Object obj = objArr[iA01];
                    objArr[iA01] = null;
                    return obj;
                }
            }
            if ((jA06 & ((jA06 ^ (-1)) << 6) & (-9187201950435737472L)) != 0) {
                return null;
            }
            i5 += 8;
            i4 = (i4 + i5) & i3;
        }
    }

    public final void A06() {
        this.A01 = 0;
        long[] jArr = this.A03;
        if (jArr != AbstractC42111su.A00) {
            Arrays.fill(jArr, 0, jArr.length, -9187201950435737472L);
            long[] jArr2 = this.A03;
            int i = super.A00;
            int i2 = i >> 3;
            long j = 255 << ((i & 7) << 3);
            jArr2[i2] = (jArr2[i2] & (j ^ (-1))) | j;
        }
        C14O.A0O(this.A04, 0, super.A00);
        A01();
    }

    /* JADX WARN: Code restructure failed: missing block: B:10:0x005a, code lost:
    
        if (((r19 & ((r19 ^ (-1)) << 6)) & (-9187201950435737472L)) == 0) goto L22;
     */
    /* JADX WARN: Code restructure failed: missing block: B:11:0x005c, code lost:
    
        r7 = A00(r14);
     */
    /* JADX WARN: Code restructure failed: missing block: B:12:0x0064, code lost:
    
        if (r36.A00 != 0) goto L45;
     */
    /* JADX WARN: Code restructure failed: missing block: B:14:0x006e, code lost:
    
        if (p000X.C18P.A0G(r4, r7) == 254) goto L45;
     */
    /* JADX WARN: Code restructure failed: missing block: B:16:0x0072, code lost:
    
        if (r6 <= 8) goto L23;
     */
    /* JADX WARN: Code restructure failed: missing block: B:18:0x007a, code lost:
    
        if (p000X.C18Q.A00(r36.A01, r6) > 0) goto L23;
     */
    /* JADX WARN: Code restructure failed: missing block: B:19:0x007c, code lost:
    
        r8 = r36.A02;
        r9 = r36.A04;
        r1 = (r6 + 7) >> 3;
        r0 = 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x0086, code lost:
    
        if (r0 >= r1) goto L55;
     */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x0088, code lost:
    
        r4[r0] = p000X.C18P.A0B(r4[r0] & (-9187201950435737472L));
        r0 = r0 + 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x009a, code lost:
    
        r0 = p000X.AbstractC42111su.A01;
        r1 = 6;
     */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x009d, code lost:
    
        if (r6 == 0) goto L26;
     */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x009f, code lost:
    
        r1 = (r6 * 2) + 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x00a3, code lost:
    
        r0 = r36.A02;
        r0 = r36.A04;
        A02(r36, r1);
        r13 = r36.A03;
        r0 = r36.A02;
        r0 = r36.A04;
        r15 = r36.A00;
        r9 = 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x00bb, code lost:
    
        if (r9 >= r6) goto L58;
     */
    /* JADX WARN: Code restructure failed: missing block: B:29:0x00c5, code lost:
    
        if (p000X.C18P.A0G(r4, r9) >= 128) goto L60;
     */
    /* JADX WARN: Code restructure failed: missing block: B:30:0x00c7, code lost:
    
        r20 = r0[r9];
        r7 = ((int) (r20 ^ (r20 >>> 32))) * (-862048943);
        r12 = A00((r7 ^ (r7 << 16)) >>> 7);
        r19 = r12 >> 3;
        r18 = (r12 & 7) << 3;
        r0 = (r13[r19] & ((255 << r18) ^ (-1))) | ((r7 & com.facebook.common.dextricks.StringTreeSet.OFFSET_BASE_ENCODING) << r18);
        r13[r19] = r0;
        p000X.C18Q.A0c(r13, r12, r15, r0);
        r0[r12] = r20;
        r0[r12] = r0[r9];
     */
    /* JADX WARN: Code restructure failed: missing block: B:31:0x00f8, code lost:
    
        r9 = r9 + 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:32:0x00fb, code lost:
    
        p000X.C24750yX.A0G(r4, 0);
        r25 = r4.length - 1;
        r7 = r25 - 1;
        r4[r7] = (r4[r7] & 72057594037927935L) | (-72057594037927936L);
        r4[r25] = r4[0];
        r7 = 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:33:0x0115, code lost:
    
        r15 = p000X.C18P.A0G(r4, r7);
     */
    /* JADX WARN: Code restructure failed: missing block: B:34:0x011d, code lost:
    
        if (r15 == 128) goto L41;
     */
    /* JADX WARN: Code restructure failed: missing block: B:36:0x0121, code lost:
    
        if (r15 != 254) goto L41;
     */
    /* JADX WARN: Code restructure failed: missing block: B:37:0x0123, code lost:
    
        r0 = r8[r7];
        r12 = ((int) (r0 ^ (r0 >>> 32))) * (-862048943);
        r12 = r12 ^ (r12 << 16);
        r0 = r12 >>> 7;
        r24 = A00(r0);
        r0 = r0 & r6;
     */
    /* JADX WARN: Code restructure failed: missing block: B:38:0x0141, code lost:
    
        if ((((r24 - r0) & r6) / 8) != (((r7 - r0) & r6) / 8)) goto L48;
     */
    /* JADX WARN: Code restructure failed: missing block: B:39:0x0143, code lost:
    
        r0 = r12 & com.facebook.common.dextricks.StringTreeSet.OFFSET_BASE_ENCODING;
        r19 = r7 >> 3;
        r12 = (r7 & 7) << 3;
        r4[r19] = (r0 << r12) | (r4[r19] & ((255 << r12) ^ (-1)));
     */
    /* JADX WARN: Code restructure failed: missing block: B:40:0x0159, code lost:
    
        r4[r25] = (r4[0] & 72057594037927935L) | Long.MIN_VALUE;
     */
    /* JADX WARN: Code restructure failed: missing block: B:41:0x0165, code lost:
    
        r7 = r7 + 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:42:0x0167, code lost:
    
        if (r7 != r6) goto L57;
     */
    /* JADX WARN: Code restructure failed: missing block: B:43:0x0169, code lost:
    
        A01();
     */
    /* JADX WARN: Code restructure failed: missing block: B:44:0x016c, code lost:
    
        r7 = A00(r14);
     */
    /* JADX WARN: Code restructure failed: missing block: B:45:0x0170, code lost:
    
        r36.A01++;
        r4 = r36.A00;
        r1 = r36.A03;
        r16 = r7 >> 3;
        r14 = r1[r16];
        r6 = (r7 & 7) << 3;
        r36.A00 = r4 - (p000X.AnonymousClass001.A1O((((r14 >> r6) & 255) > 128 ? 1 : (((r14 >> r6) & 255) == 128 ? 0 : -1))) ? 1 : 0);
        r0 = r36.A00;
        r2 = (((255 << r6) ^ (-1)) & r14) | (r10 << r6);
        r1[r16] = r2;
        p000X.C18Q.A0c(r1, r7, r0, r2);
     */
    /* JADX WARN: Code restructure failed: missing block: B:48:0x01a6, code lost:
    
        r21 = r24 >> 3;
        r19 = r4[r21];
        r18 = (r24 & 7) << 3;
        r0 = (r19 >> r18) & 255;
        r19 = r19 & ((255 << r18) ^ (-1));
        r0 = (r12 & com.facebook.common.dextricks.StringTreeSet.OFFSET_BASE_ENCODING) << r18;
     */
    /* JADX WARN: Code restructure failed: missing block: B:49:0x01be, code lost:
    
        if (r0 != 128) goto L51;
     */
    /* JADX WARN: Code restructure failed: missing block: B:50:0x01c0, code lost:
    
        r4[r21] = r19 | r0;
        r17 = r7 >> 3;
        r12 = (r7 & 7) << 3;
        r4[r17] = (r4[r17] & ((255 << r12) ^ (-1))) | (128 << r12);
        r8[r24] = r8[r7];
        r8[r7] = 0;
        r9[r24] = r9[r7];
        r9[r7] = null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:51:0x01e6, code lost:
    
        r4[r21] = r0 | r19;
        r15 = r8[r24];
        r8[r24] = r8[r7];
        r8[r7] = r15;
        r1 = r9[r24];
        r9[r24] = r9[r7];
        r9[r7] = r1;
        r7 = r7 - 1;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void A07(long j, Object obj) {
        int iA00;
        int i = ((int) (j ^ (j >>> 32))) * (-862048943);
        int i2 = i ^ (i << 16);
        int i3 = i2 >>> 7;
        int i4 = i2 & StringTreeSet.OFFSET_BASE_ENCODING;
        int i5 = super.A00;
        int i6 = i3 & i5;
        int i7 = 0;
        loop0: while (true) {
            long[] jArr = this.A03;
            long jA06 = C18Q.A06(jArr, i6);
            long j2 = i4;
            long j3 = (j2 * 72340172838076673L) ^ jA06;
            long j4 = (j3 ^ (-1)) & (j3 - 72340172838076673L) & (-9187201950435737472L);
            while (true) {
                if (j4 == 0) {
                    break;
                }
                iA00 = C18Q.A01(j4, i6, i5);
                if (this.A02[iA00] == j) {
                    break loop0;
                } else {
                    j4 &= j4 - 1;
                }
            }
            i7 += 8;
            i6 = (i6 + i7) & i5;
        }
        this.A02[iA00] = j;
        this.A04[iA00] = obj;
    }
}
