package p000X;

import com.facebook.common.dextricks.StringTreeSet;
import java.util.Arrays;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* renamed from: X.S3q, reason: case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C56371S3q extends TNM {
    public int A00;

    public /* synthetic */ C56371S3q(DefaultConstructorMarker defaultConstructorMarker, int i, int i2) {
        long[] jArr = AbstractC42111su.A00;
        A02(this, 6);
    }

    private final int A00(int i) {
        int i2 = super.A00;
        int i3 = i & i2;
        int i4 = 0;
        while (true) {
            long jA06 = C18Q.A06(this.A04, i3);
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

    public static final void A02(C56371S3q c56371S3q, int i) {
        int iA05 = AbstractC56226RyZ.A05(i);
        ((TNM) c56371S3q).A00 = iA05;
        long[] jArrA1G = AbstractC56226RyZ.A1G(iA05);
        c56371S3q.A04 = jArrA1G;
        AbstractC56226RyZ.A16(iA05, jArrA1G);
        c56371S3q.A01();
        c56371S3q.A02 = new int[iA05];
        c56371S3q.A03 = new int[iA05];
    }

    public final void A06() {
        this.A01 = 0;
        long[] jArr = this.A04;
        if (jArr != AbstractC42111su.A00) {
            Arrays.fill(jArr, 0, jArr.length, -9187201950435737472L);
            AbstractC56226RyZ.A16(super.A00, this.A04);
        }
        A01();
    }

    /* JADX WARN: Code restructure failed: missing block: B:10:0x0052, code lost:
    
        if ((p000X.AbstractC56225RyY.A0R(r17) & (-9187201950435737472L)) == 0) goto L22;
     */
    /* JADX WARN: Code restructure failed: missing block: B:11:0x0054, code lost:
    
        r1 = A00(r9);
     */
    /* JADX WARN: Code restructure failed: missing block: B:12:0x005c, code lost:
    
        if (r33.A00 != 0) goto L45;
     */
    /* JADX WARN: Code restructure failed: missing block: B:14:0x0066, code lost:
    
        if (p000X.C18P.A0G(r6, r1) == 254) goto L45;
     */
    /* JADX WARN: Code restructure failed: missing block: B:16:0x006a, code lost:
    
        if (r7 <= 8) goto L23;
     */
    /* JADX WARN: Code restructure failed: missing block: B:18:0x0072, code lost:
    
        if (p000X.C18Q.A00(r33.A01, r7) > 0) goto L23;
     */
    /* JADX WARN: Code restructure failed: missing block: B:19:0x0074, code lost:
    
        r12 = r33.A02;
        r11 = r33.A03;
        r14 = (r7 + 7) >> 3;
        r10 = 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x007f, code lost:
    
        if (r10 >= r14) goto L57;
     */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x0081, code lost:
    
        r6[r10] = p000X.C18P.A0B(r6[r10] & (-9187201950435737472L));
        r10 = r10 + 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x0093, code lost:
    
        r0 = p000X.AbstractC42111su.A00;
        r1 = 6;
     */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x0096, code lost:
    
        if (r7 == 0) goto L26;
     */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x0098, code lost:
    
        r1 = (r7 * 2) + 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x009c, code lost:
    
        r0 = r33.A02;
        r0 = r33.A03;
        A02(r33, r1);
        r14 = r33.A04;
        r0 = r33.A02;
        r0 = r33.A03;
        r15 = r33.A00;
        r12 = 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x00b4, code lost:
    
        if (r12 >= r7) goto L60;
     */
    /* JADX WARN: Code restructure failed: missing block: B:29:0x00be, code lost:
    
        if (p000X.C18P.A0G(r6, r12) >= 128) goto L62;
     */
    /* JADX WARN: Code restructure failed: missing block: B:30:0x00c0, code lost:
    
        r11 = r0[r12];
        r10 = A00(p000X.AbstractC56224RyX.A07(-862048943, r11) >>> 7);
        r21 = r10 >> 3;
        r20 = (r10 & 7) << 3;
        r0 = ((r1 & com.facebook.common.dextricks.StringTreeSet.OFFSET_BASE_ENCODING) << r20) | (r14[r21] & ((255 << r20) ^ (-1)));
        r14[r21] = r0;
        p000X.C18Q.A0c(r14, r10, r15, r0);
        r0[r10] = r11;
        r0[r10] = r0[r12];
     */
    /* JADX WARN: Code restructure failed: missing block: B:31:0x00ec, code lost:
    
        r12 = r12 + 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:32:0x00ef, code lost:
    
        r26 = p000X.AbstractC56226RyZ.A0P(r6);
        r10 = 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:33:0x00f4, code lost:
    
        r14 = p000X.C18P.A0G(r6, r10);
     */
    /* JADX WARN: Code restructure failed: missing block: B:34:0x00fc, code lost:
    
        if (r14 == 128) goto L41;
     */
    /* JADX WARN: Code restructure failed: missing block: B:36:0x0100, code lost:
    
        if (r14 != 254) goto L41;
     */
    /* JADX WARN: Code restructure failed: missing block: B:37:0x0102, code lost:
    
        r0 = p000X.AbstractC56224RyX.A07(r12[r10], -862048943) >>> 7;
        r14 = A00(r0);
        r0 = r0 & r7;
     */
    /* JADX WARN: Code restructure failed: missing block: B:38:0x011b, code lost:
    
        if ((((r14 - r0) & r7) / 8) != (((r10 - r0) & r7) / 8)) goto L50;
     */
    /* JADX WARN: Code restructure failed: missing block: B:39:0x011d, code lost:
    
        r19 = r10 >> 3;
        r18 = (r10 & 7) << 3;
        r6[r19] = ((r15 & com.facebook.common.dextricks.StringTreeSet.OFFSET_BASE_ENCODING) << r18) | (r6[r19] & ((255 << r18) ^ (-1)));
     */
    /* JADX WARN: Code restructure failed: missing block: B:40:0x0134, code lost:
    
        r6[r26] = (r6[0] & 72057594037927935L) | Long.MIN_VALUE;
     */
    /* JADX WARN: Code restructure failed: missing block: B:41:0x0140, code lost:
    
        r10 = r10 + 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:42:0x0142, code lost:
    
        if (r10 != r7) goto L59;
     */
    /* JADX WARN: Code restructure failed: missing block: B:43:0x0144, code lost:
    
        A01();
     */
    /* JADX WARN: Code restructure failed: missing block: B:44:0x0147, code lost:
    
        r1 = A00(r9);
     */
    /* JADX WARN: Code restructure failed: missing block: B:45:0x014b, code lost:
    
        r33.A01++;
        r10 = r33.A00;
        r9 = r33.A04;
        r16 = r1 >> 3;
        r14 = r9[r16];
        r13 = (r1 & 7) << 3;
        r33.A00 = r10 - (p000X.AnonymousClass001.A1O((((r14 >> r13) & 255) > 128 ? 1 : (((r14 >> r13) & 255) == 128 ? 0 : -1))) ? 1 : 0);
        r0 = r33.A00;
        r2 = (((255 << r13) ^ (-1)) & r14) | (r4 << r13);
        r9[r16] = r2;
        p000X.C18Q.A0c(r9, r1, r0, r2);
        r12 = r1 ^ (-1);
     */
    /* JADX WARN: Code restructure failed: missing block: B:50:0x0187, code lost:
    
        r21 = r14 >> 3;
        r19 = r6[r21];
        r18 = (r14 & 7) << 3;
        r0 = (r19 >> r18) & 255;
        r19 = r19 & ((255 << r18) ^ (-1));
        r0 = (r15 & com.facebook.common.dextricks.StringTreeSet.OFFSET_BASE_ENCODING) << r18;
     */
    /* JADX WARN: Code restructure failed: missing block: B:51:0x019f, code lost:
    
        if (r0 != 128) goto L53;
     */
    /* JADX WARN: Code restructure failed: missing block: B:52:0x01a1, code lost:
    
        r6[r21] = r19 | r0;
        r18 = r10 >> 3;
        r17 = (r10 & 7) << 3;
        r6[r18] = (r6[r18] & ((255 << r17) ^ (-1))) | (128 << r17);
        r12[r14] = r12[r10];
        r12[r10] = 0;
        r11[r14] = r11[r10];
        r11[r10] = 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:53:0x01c6, code lost:
    
        r6[r21] = r0 | r19;
        p000X.AbstractC56224RyX.A1O(r12, r14, r10);
        p000X.AbstractC56224RyX.A1O(r11, r14, r10);
        r10 = r10 - 1;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void A07(int i, int i2) {
        int iA01;
        int iA07 = AbstractC56224RyX.A07(-862048943, i);
        int i3 = iA07 >>> 7;
        int i4 = iA07 & StringTreeSet.OFFSET_BASE_ENCODING;
        int i5 = super.A00;
        int i6 = i3 & i5;
        int i7 = 0;
        loop0: while (true) {
            long[] jArr = this.A04;
            long jA06 = C18Q.A06(jArr, i6);
            long j = i4;
            long j2 = (j * 72340172838076673L) ^ jA06;
            long jA0L = (j2 ^ (-1)) & (j2 - 72340172838076673L) & (-9187201950435737472L);
            while (true) {
                if (jA0L == 0) {
                    break;
                }
                iA01 = C18Q.A01(jA0L, i6, i5);
                if (this.A02[iA01] == i) {
                    break loop0;
                } else {
                    jA0L = AbstractC56224RyX.A0L(jA0L);
                }
            }
            i7 += 8;
            i6 = (i6 + i7) & i5;
        }
        if (iA01 < 0) {
            iA01 ^= -1;
        }
        this.A02[iA01] = i;
        this.A03[iA01] = i2;
    }

    public C56371S3q() {
        long[] jArr = AbstractC42111su.A00;
        A02(this, 6);
    }
}
