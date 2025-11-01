package p000X;

import com.facebook.common.dextricks.StringTreeSet;
import java.util.Arrays;

/* renamed from: X.S3s */
/* loaded from: classes11.dex */
public final class C56373S3s extends THB {
    public int A00;

    public C56373S3s(int i) {
        if (i < 0) {
            THX.A00("Capacity must be a positive value.");
            throw C0RU.createAndThrow();
        }
        long[] jArr = AbstractC42111su.A00;
        int iA05 = AbstractC56226RyZ.A05(i == 7 ? 8 : i + ((i - 1) / 7));
        super.A00 = iA05;
        long[] jArrA1G = AbstractC56226RyZ.A1G(iA05);
        this.A03 = jArrA1G;
        AbstractC56226RyZ.A16(iA05, jArrA1G);
        A01();
        this.A02 = new int[iA05];
        this.A04 = new Object[iA05];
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
        long[] jArr = AbstractC42111su.A00;
        this.A00 = (i == 7 ? 6 : i - (i / 8)) - this.A01;
    }

    public final void A04() {
        this.A01 = 0;
        long[] jArr = this.A03;
        if (jArr != AbstractC42111su.A00) {
            Arrays.fill(jArr, 0, jArr.length, -9187201950435737472L);
            AbstractC56226RyZ.A16(super.A00, this.A03);
        }
        C14O.A0O(this.A04, 0, super.A00);
        A01();
    }

    /* JADX WARN: Code restructure failed: missing block: B:33:0x0073, code lost:
    
        if ((p000X.AbstractC56225RyY.A0R(r15) & (-9187201950435737472L)) != 0) goto L35;
     */
    /* JADX WARN: Code restructure failed: missing block: B:39:?, code lost:
    
        return;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void A05(int i) {
        int iA07 = AbstractC56224RyX.A07(-862048943, i);
        int i2 = iA07 & StringTreeSet.OFFSET_BASE_ENCODING;
        int i3 = super.A00;
        int i4 = (iA07 >>> 7) & i3;
        int i5 = 0;
        while (true) {
            long[] jArr = this.A03;
            long jA06 = C18Q.A06(jArr, i4);
            long j = (i2 * 72340172838076673L) ^ jA06;
            long j2 = (j ^ (-1)) & (j - 72340172838076673L);
            long j3 = -9187201950435737472L;
            while (true) {
                j2 &= j3;
                if (j2 == 0) {
                    break;
                }
                int iA01 = C18Q.A01(j2, i4, i3);
                if (this.A02[iA01] == i) {
                    if (iA01 >= 0) {
                        this.A01--;
                        int i6 = iA01 >> 3;
                        int i7 = (iA01 & 7) << 3;
                        long j4 = (jArr[i6] & ((255 << i7) ^ (-1))) | (254 << i7);
                        jArr[i6] = j4;
                        C18Q.A0c(jArr, iA01, i3, j4);
                        this.A04[iA01] = null;
                        return;
                    }
                    return;
                }
                j3 = j2 - 1;
            }
            i5 += 8;
            i4 = (i4 + i5) & i3;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:100:0x0136, code lost:
    
        r17 = r9 >> 3;
        r16 = (r9 & 7) << 3;
        r6[r17] = ((r14 & com.facebook.common.dextricks.StringTreeSet.OFFSET_BASE_ENCODING) << r16) | (r6[r17] & ((255 << r16) ^ (-1)));
     */
    /* JADX WARN: Code restructure failed: missing block: B:101:0x014b, code lost:
    
        r6[r26] = (r6[0] & 72057594037927935L) | Long.MIN_VALUE;
     */
    /* JADX WARN: Code restructure failed: missing block: B:102:0x0157, code lost:
    
        r9 = r9 + 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:103:0x0159, code lost:
    
        if (r9 != r7) goto L118;
     */
    /* JADX WARN: Code restructure failed: missing block: B:104:0x015b, code lost:
    
        A01();
     */
    /* JADX WARN: Code restructure failed: missing block: B:105:0x015e, code lost:
    
        r9 = A00(r30);
     */
    /* JADX WARN: Code restructure failed: missing block: B:106:0x0164, code lost:
    
        r33.A01++;
        r10 = r33.A00;
        r1 = r33.A03;
        r16 = r9 >> 3;
        r14 = r1[r16];
        r13 = (r9 & 7) << 3;
        r33.A00 = r10 - (p000X.AnonymousClass001.A1O((((r14 >> r13) & 255) > 128 ? 1 : (((r14 >> r13) & 255) == 128 ? 0 : -1))) ? 1 : 0);
        r0 = r33.A00;
        r2 = (((255 << r13) ^ (-1)) & r14) | (r4 << r13);
        r1[r16] = r2;
        p000X.C18Q.A0c(r1, r9, r0, r2);
     */
    /* JADX WARN: Code restructure failed: missing block: B:109:0x019a, code lost:
    
        r19 = r12 >> 3;
        r17 = r6[r19];
        r16 = (r12 & 7) << 3;
        r0 = (r17 >> r16) & 255;
        r17 = r17 & ((255 << r16) ^ (-1));
        r0 = (r14 & com.facebook.common.dextricks.StringTreeSet.OFFSET_BASE_ENCODING) << r16;
     */
    /* JADX WARN: Code restructure failed: missing block: B:110:0x01b2, code lost:
    
        if (r0 != 128) goto L112;
     */
    /* JADX WARN: Code restructure failed: missing block: B:111:0x01b4, code lost:
    
        r6[r19] = r17 | r0;
        r16 = r9 >> 3;
        r15 = (r9 & 7) << 3;
        r6[r16] = (r6[r16] & ((255 << r15) ^ (-1))) | (128 << r15);
        r11[r12] = r11[r9];
        r11[r9] = 0;
        r10[r12] = r10[r9];
        r10[r9] = null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:112:0x01da, code lost:
    
        r6[r19] = r0 | r17;
        p000X.AbstractC56224RyX.A1O(r11, r12, r9);
        r1 = r10[r12];
        r10[r12] = r10[r9];
        r10[r9] = r1;
        r9 = r9 - 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:71:0x0053, code lost:
    
        if ((p000X.AbstractC56225RyY.A0R(r15) & (-9187201950435737472L)) == 0) goto L83;
     */
    /* JADX WARN: Code restructure failed: missing block: B:72:0x0055, code lost:
    
        r9 = A00(r30);
     */
    /* JADX WARN: Code restructure failed: missing block: B:73:0x005f, code lost:
    
        if (r33.A00 != 0) goto L106;
     */
    /* JADX WARN: Code restructure failed: missing block: B:75:0x0069, code lost:
    
        if (p000X.C18P.A0G(r6, r9) == 254) goto L106;
     */
    /* JADX WARN: Code restructure failed: missing block: B:77:0x006d, code lost:
    
        if (r7 <= 8) goto L84;
     */
    /* JADX WARN: Code restructure failed: missing block: B:79:0x0075, code lost:
    
        if (p000X.C18Q.A00(r33.A01, r7) > 0) goto L84;
     */
    /* JADX WARN: Code restructure failed: missing block: B:80:0x0077, code lost:
    
        r11 = r33.A02;
        r10 = r33.A04;
        r12 = (r7 + 7) >> 3;
        r9 = 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:81:0x0082, code lost:
    
        if (r9 >= r12) goto L116;
     */
    /* JADX WARN: Code restructure failed: missing block: B:82:0x0084, code lost:
    
        r6[r9] = p000X.C18P.A0B(r6[r9] & (-9187201950435737472L));
        r9 = r9 + 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:84:0x0096, code lost:
    
        r0 = p000X.AbstractC42111su.A00;
        r1 = 6;
     */
    /* JADX WARN: Code restructure failed: missing block: B:85:0x0099, code lost:
    
        if (r7 == 0) goto L87;
     */
    /* JADX WARN: Code restructure failed: missing block: B:86:0x009b, code lost:
    
        r1 = (r7 * 2) + 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:87:0x009f, code lost:
    
        r0 = r33.A02;
        r0 = r33.A04;
        r1 = p000X.AbstractC56226RyZ.A05(r1);
        r33.A00 = r1;
        r0 = p000X.AbstractC56226RyZ.A1G(r1);
        r33.A03 = r0;
        p000X.AbstractC56226RyZ.A16(r1, r0);
        A01();
        r15 = new int[r1];
        r33.A02 = r15;
        r14 = new java.lang.Object[r1];
        r33.A04 = r14;
        r13 = r33.A03;
        r0 = r33.A00;
        r12 = 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:88:0x00c8, code lost:
    
        if (r12 >= r7) goto L119;
     */
    /* JADX WARN: Code restructure failed: missing block: B:90:0x00d2, code lost:
    
        if (p000X.C18P.A0G(r6, r12) >= 128) goto L121;
     */
    /* JADX WARN: Code restructure failed: missing block: B:91:0x00d4, code lost:
    
        r11 = r0[r12];
        r10 = A00(p000X.AbstractC56224RyX.A07(-862048943, r11) >>> 7);
        r20 = r10 >> 3;
        r9 = (r10 & 7) << 3;
        r0 = ((r1 & com.facebook.common.dextricks.StringTreeSet.OFFSET_BASE_ENCODING) << r9) | (r13[r20] & ((255 << r9) ^ (-1)));
        r13[r20] = r0;
        p000X.C18Q.A0c(r13, r10, r0, r0);
        r15[r10] = r11;
        r14[r10] = r0[r12];
     */
    /* JADX WARN: Code restructure failed: missing block: B:92:0x0103, code lost:
    
        r12 = r12 + 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:93:0x0106, code lost:
    
        r26 = p000X.AbstractC56226RyZ.A0P(r6);
        r9 = 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:94:0x010b, code lost:
    
        r12 = p000X.C18P.A0G(r6, r9);
     */
    /* JADX WARN: Code restructure failed: missing block: B:95:0x0113, code lost:
    
        if (r12 == 128) goto L102;
     */
    /* JADX WARN: Code restructure failed: missing block: B:97:0x0117, code lost:
    
        if (r12 != 254) goto L102;
     */
    /* JADX WARN: Code restructure failed: missing block: B:98:0x0119, code lost:
    
        r13 = p000X.AbstractC56224RyX.A07(r11[r9], -862048943) >>> 7;
        r12 = A00(r13);
        r13 = r13 & r7;
     */
    /* JADX WARN: Code restructure failed: missing block: B:99:0x0134, code lost:
    
        if ((((r12 - r13) & r7) / 8) != (((r9 - r13) & r7) / 8)) goto L109;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void A06(int i, Object obj) {
        int iA00;
        int iA07 = AbstractC56224RyX.A07(-862048943, i);
        int i2 = iA07 >>> 7;
        int i3 = iA07 & StringTreeSet.OFFSET_BASE_ENCODING;
        int i4 = super.A00;
        int i5 = i2 & i4;
        int i6 = 0;
        loop0: while (true) {
            long[] jArr = this.A03;
            long jA06 = C18Q.A06(jArr, i5);
            long j = i3;
            long j2 = (j * 72340172838076673L) ^ jA06;
            long jA0L = (j2 ^ (-1)) & (j2 - 72340172838076673L) & (-9187201950435737472L);
            while (true) {
                if (jA0L == 0) {
                    break;
                }
                iA00 = C18Q.A01(jA0L, i5, i4);
                if (this.A02[iA00] == i) {
                    break loop0;
                } else {
                    jA0L = AbstractC56224RyX.A0L(jA0L);
                }
            }
            i6 += 8;
            i5 = (i5 + i6) & i4;
        }
        this.A02[iA00] = i;
        this.A04[iA00] = obj;
    }

    public C56373S3s() {
        this(6);
    }
}
