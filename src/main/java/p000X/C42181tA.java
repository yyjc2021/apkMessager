package p000X;

import com.facebook.common.dextricks.StringTreeSet;
import java.util.Arrays;

/* renamed from: X.1tA, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C42181tA extends AbstractC56239Ryn {
    public int A00;

    public C42181tA() {
        C42121sv c42121sv = AbstractC42111su.A01;
        A01(this, 6);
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

    public static final void A01(C42181tA c42181tA, int i) {
        int iMax;
        long[] jArr;
        if (i > 0) {
            C42121sv c42121sv = AbstractC42111su.A01;
            iMax = Math.max(7, (-1) >>> Integer.numberOfLeadingZeros(i));
        } else {
            iMax = 0;
        }
        ((AbstractC56239Ryn) c42181tA).A00 = iMax;
        if (iMax == 0) {
            jArr = AbstractC42111su.A00;
        } else {
            int i2 = ((((iMax + 1) + 7) + 7) & (-8)) >> 3;
            jArr = new long[i2];
            Arrays.fill(jArr, 0, i2, -9187201950435737472L);
        }
        c42181tA.A03 = jArr;
        int i3 = iMax >> 3;
        long j = 255 << ((iMax & 7) << 3);
        jArr[i3] = (jArr[i3] & (j ^ (-1))) | j;
        int i4 = ((AbstractC56239Ryn) c42181tA).A00;
        C42121sv c42121sv2 = AbstractC42111su.A01;
        c42181tA.A00 = (i4 == 7 ? 6 : i4 - (i4 / 8)) - c42181tA.A01;
        c42181tA.A02 = new long[iMax];
    }

    /* JADX WARN: Code restructure failed: missing block: B:10:0x005b, code lost:
    
        if (((r18 & ((r18 ^ (-1)) << 6)) & (-9187201950435737472L)) == 0) goto L22;
     */
    /* JADX WARN: Code restructure failed: missing block: B:11:0x005d, code lost:
    
        r3 = A00(r15);
     */
    /* JADX WARN: Code restructure failed: missing block: B:12:0x0065, code lost:
    
        if (r36.A00 != 0) goto L48;
     */
    /* JADX WARN: Code restructure failed: missing block: B:14:0x006f, code lost:
    
        if (p000X.C18P.A0G(r6, r3) == 254) goto L48;
     */
    /* JADX WARN: Code restructure failed: missing block: B:16:0x0073, code lost:
    
        if (r7 <= 8) goto L23;
     */
    /* JADX WARN: Code restructure failed: missing block: B:18:0x007b, code lost:
    
        if (p000X.C18Q.A00(r36.A01, r7) > 0) goto L23;
     */
    /* JADX WARN: Code restructure failed: missing block: B:19:0x007d, code lost:
    
        r3 = r36.A02;
        r1 = (r7 + 7) >> 3;
        r0 = 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x0085, code lost:
    
        if (r0 >= r1) goto L59;
     */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x0087, code lost:
    
        r6[r0] = p000X.C18P.A0B(r6[r0] & (-9187201950435737472L));
        r0 = r0 + 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x0099, code lost:
    
        r0 = p000X.AbstractC42111su.A01;
        r1 = 6;
     */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x009c, code lost:
    
        if (r7 == 0) goto L26;
     */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x009e, code lost:
    
        r1 = (r7 * 2) + 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x00a2, code lost:
    
        r0 = r36.A02;
        A01(r36, r1);
        r14 = r36.A03;
        r0 = r36.A02;
        r11 = r36.A00;
        r12 = 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x00b2, code lost:
    
        if (r12 >= r7) goto L62;
     */
    /* JADX WARN: Code restructure failed: missing block: B:29:0x00bc, code lost:
    
        if (p000X.C18P.A0G(r6, r12) >= 128) goto L64;
     */
    /* JADX WARN: Code restructure failed: missing block: B:30:0x00be, code lost:
    
        r20 = r0[r12];
        r2 = ((int) (r20 ^ (r20 >>> 32))) * (-862048943);
        r13 = A00((r2 ^ (r2 << 16)) >>> 7);
        r19 = r13 >> 3;
        r18 = (r13 & 7) << 3;
        r0 = (r14[r19] & ((255 << r18) ^ (-1))) | ((r2 & com.facebook.common.dextricks.StringTreeSet.OFFSET_BASE_ENCODING) << r18);
        r14[r19] = r0;
        p000X.C18Q.A0c(r14, r13, r11, r0);
        r0[r13] = r20;
     */
    /* JADX WARN: Code restructure failed: missing block: B:31:0x00eb, code lost:
    
        r12 = r12 + 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:32:0x00ee, code lost:
    
        p000X.C24750yX.A0G(r6, 0);
        r23 = r6.length - 1;
        r2 = r23 - 1;
        r6[r2] = (r6[r2] & 72057594037927935L) | (-72057594037927936L);
        r6[r23] = r6[0];
        r2 = 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:33:0x0109, code lost:
    
        r12 = p000X.C18P.A0G(r6, r2);
     */
    /* JADX WARN: Code restructure failed: missing block: B:34:0x0111, code lost:
    
        if (r12 == 128) goto L41;
     */
    /* JADX WARN: Code restructure failed: missing block: B:36:0x0115, code lost:
    
        if (r12 != 254) goto L41;
     */
    /* JADX WARN: Code restructure failed: missing block: B:37:0x0117, code lost:
    
        r0 = r3[r2];
        r12 = ((int) (r0 ^ (r0 >>> 32))) * (-862048943);
        r0 = (r12 ^ (r12 << 16)) >>> 7;
        r22 = A00(r0);
        r0 = r0 & r7;
     */
    /* JADX WARN: Code restructure failed: missing block: B:38:0x0135, code lost:
    
        if ((((r22 - r0) & r7) / 8) != (((r2 - r0) & r7) / 8)) goto L52;
     */
    /* JADX WARN: Code restructure failed: missing block: B:39:0x0137, code lost:
    
        r18 = r2 >> 3;
        r14 = (r2 & 7) << 3;
        r6[r18] = ((r12 & com.facebook.common.dextricks.StringTreeSet.OFFSET_BASE_ENCODING) << r14) | (r6[r18] & ((255 << r14) ^ (-1)));
     */
    /* JADX WARN: Code restructure failed: missing block: B:40:0x014d, code lost:
    
        r6[r23] = (r6[0] & 72057594037927935L) | Long.MIN_VALUE;
     */
    /* JADX WARN: Code restructure failed: missing block: B:41:0x0155, code lost:
    
        r2 = r2 + 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:42:0x0157, code lost:
    
        if (r2 != r7) goto L61;
     */
    /* JADX WARN: Code restructure failed: missing block: B:43:0x0159, code lost:
    
        r11 = r36.A00;
        r0 = p000X.AbstractC42111su.A01;
     */
    /* JADX WARN: Code restructure failed: missing block: B:44:0x015e, code lost:
    
        if (r11 != 7) goto L51;
     */
    /* JADX WARN: Code restructure failed: missing block: B:45:0x0160, code lost:
    
        r1 = 6;
     */
    /* JADX WARN: Code restructure failed: missing block: B:46:0x0161, code lost:
    
        r36.A00 = r1 - r36.A01;
     */
    /* JADX WARN: Code restructure failed: missing block: B:47:0x0166, code lost:
    
        r3 = A00(r15);
     */
    /* JADX WARN: Code restructure failed: missing block: B:48:0x016a, code lost:
    
        r36.A01++;
        r2 = r36.A00;
        r1 = r36.A03;
        r17 = r3 >> 3;
        r15 = r1[r17];
        r14 = (r3 & 7) << 3;
        r36.A00 = r2 - (p000X.AnonymousClass001.A1O((((r15 >> r14) & 255) > 128 ? 1 : (((r15 >> r14) & 255) == 128 ? 0 : -1))) ? 1 : 0);
        r4 = (((255 << r14) ^ (-1)) & r15) | (r9 << r14);
        r1[r17] = r4;
        p000X.C18Q.A0c(r1, r3, r11, r4);
     */
    /* JADX WARN: Code restructure failed: missing block: B:51:0x019a, code lost:
    
        r1 = r11 - (r11 / 8);
     */
    /* JADX WARN: Code restructure failed: missing block: B:52:0x019f, code lost:
    
        r19 = r22 >> 3;
        r17 = r6[r19];
        r16 = (r22 & 7) << 3;
        r0 = (r17 >> r16) & 255;
        r17 = r17 & ((255 << r16) ^ (-1));
        r0 = (r12 & com.facebook.common.dextricks.StringTreeSet.OFFSET_BASE_ENCODING) << r16;
     */
    /* JADX WARN: Code restructure failed: missing block: B:53:0x01b7, code lost:
    
        if (r0 != 128) goto L55;
     */
    /* JADX WARN: Code restructure failed: missing block: B:54:0x01b9, code lost:
    
        r6[r19] = r17 | r0;
        r16 = r2 >> 3;
        r14 = (r2 & 7) << 3;
        r6[r16] = (r6[r16] & ((255 << r14) ^ (-1))) | (128 << r14);
        r3[r22] = r3[r2];
        r3[r2] = 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:55:0x01d8, code lost:
    
        r6[r19] = r0 | r17;
        r12 = r3[r22];
        r3[r22] = r3[r2];
        r3[r2] = r12;
        r2 = r2 - 1;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void A03(long j) {
        int iA00;
        int i = ((int) (j ^ (j >>> 32))) * (-862048943);
        int i2 = i ^ (i << 16);
        int i3 = i2 >>> 7;
        int i4 = i2 & StringTreeSet.OFFSET_BASE_ENCODING;
        int i5 = super.A00;
        int i6 = i5;
        int i7 = i3 & i5;
        int i8 = 0;
        loop0: while (true) {
            long[] jArr = this.A03;
            long jA06 = C18Q.A06(jArr, i7);
            long j2 = i4;
            long j3 = (j2 * 72340172838076673L) ^ jA06;
            long j4 = (j3 ^ (-1)) & (j3 - 72340172838076673L) & (-9187201950435737472L);
            while (true) {
                if (j4 == 0) {
                    break;
                }
                iA00 = C18Q.A01(j4, i7, i5);
                if (this.A02[iA00] == j) {
                    break loop0;
                } else {
                    j4 &= j4 - 1;
                }
            }
            i8 += 8;
            i7 = (i7 + i8) & i5;
        }
        this.A02[iA00] = j;
    }
}
