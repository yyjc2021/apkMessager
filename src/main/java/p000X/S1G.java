package p000X;

import com.facebook.common.dextricks.StringTreeSet;
import java.util.Arrays;

/* loaded from: classes11.dex */
public final class S1G extends S1F {
    public int A00;

    public S1G(int i) {
        if (i < 0) {
            THX.A00("Capacity must be a positive value.");
            throw C0RU.createAndThrow();
        }
        long[] jArr = AbstractC42111su.A00;
        A02(i == 7 ? 8 : i + ((i - 1) / 7));
    }

    private final int A00(int i) {
        int i2 = super.A00;
        int i3 = i & i2;
        int i4 = 0;
        while (true) {
            long[] jArr = this.A03;
            int i5 = i3 >> 3;
            int i6 = (i3 & 7) << 3;
            long j = ((jArr[i5 + 1] << (64 - i6)) & ((-i6) >> 63)) | (jArr[i5] >>> i6);
            long j2 = j & (((-1) ^ j) << 7) & (-9187201950435737472L);
            if (j2 != 0) {
                return (i3 + (Long.numberOfTrailingZeros(j2) >> 3)) & i2;
            }
            i4 += 8;
            i3 = (i3 + i4) & i2;
        }
    }

    public static final int A01(S1G s1g, int i) {
        int i2 = (-862048943) * i;
        int i3 = i2 ^ (i2 << 16);
        int i4 = i3 >>> 7;
        int i5 = i3 & StringTreeSet.OFFSET_BASE_ENCODING;
        int i6 = ((S1F) s1g).A00;
        int i7 = i4 & i6;
        int i8 = 0;
        while (true) {
            long[] jArr = s1g.A03;
            int i9 = i7 >> 3;
            int i10 = (i7 & 7) << 3;
            long j = ((jArr[i9 + 1] << (64 - i10)) & ((-i10) >> 63)) | (jArr[i9] >>> i10);
            long j2 = i5;
            long j3 = (j2 * 72340172838076673L) ^ j;
            for (long jA0L = (j3 ^ (-1)) & (j3 - 72340172838076673L) & (-9187201950435737472L); jA0L != 0; jA0L = AbstractC56224RyX.A0L(jA0L)) {
                int iA01 = C18Q.A01(jA0L, i7, i6);
                if (s1g.A02[iA01] == i) {
                    return iA01;
                }
            }
            if ((j & ((j ^ (-1)) << 6) & (-9187201950435737472L)) != 0) {
                int iA00 = s1g.A00(i4);
                if (s1g.A00 == 0 && C18P.A0G(jArr, iA00) != 254) {
                    if (i6 <= 8 || C18Q.A00(s1g.A01, i6) > 0) {
                        long[] jArr2 = AbstractC42111su.A00;
                        int i11 = i6 != 0 ? (i6 * 2) + 1 : 6;
                        int[] iArr = s1g.A02;
                        s1g.A02(i11);
                        long[] jArr3 = s1g.A03;
                        int[] iArr2 = s1g.A02;
                        int i12 = ((S1F) s1g).A00;
                        for (int i13 = 0; i13 < i6; i13++) {
                            if (C18P.A0G(jArr, i13) < 128) {
                                int i14 = iArr[i13];
                                int iA002 = s1g.A00(AbstractC56224RyX.A07(-862048943, i14) >>> 7);
                                int i15 = iA002 >> 3;
                                int i16 = (iA002 & 7) << 3;
                                long j4 = (jArr3[i15] & ((255 << i16) ^ (-1))) | ((r1 & StringTreeSet.OFFSET_BASE_ENCODING) << i16);
                                jArr3[i15] = j4;
                                C18Q.A0c(jArr3, iA002, i12, j4);
                                iArr2[iA002] = i14;
                            }
                        }
                    } else {
                        int[] iArr3 = s1g.A02;
                        int i17 = (i6 + 7) >> 3;
                        for (int i18 = 0; i18 < i17; i18++) {
                            jArr[i18] = C18P.A0B(jArr[i18] & (-9187201950435737472L));
                        }
                        int length = jArr.length - 1;
                        int i19 = length - 1;
                        jArr[i19] = (jArr[i19] & 72057594037927935L) | (-72057594037927936L);
                        jArr[length] = jArr[0];
                        int i20 = 0;
                        while (i20 != i6) {
                            long jA0G = C18P.A0G(jArr, i20);
                            if (jA0G != 128 && jA0G == 254) {
                                int iA07 = AbstractC56224RyX.A07(iArr3[i20], -862048943) >>> 7;
                                int iA003 = s1g.A00(iA07);
                                int i21 = iA07 & i6;
                                if (((iA003 - i21) & i6) / 8 == ((i20 - i21) & i6) / 8) {
                                    int i22 = i20 >> 3;
                                    int i23 = (i20 & 7) << 3;
                                    jArr[i22] = ((r13 & StringTreeSet.OFFSET_BASE_ENCODING) << i23) | (jArr[i22] & ((255 << i23) ^ (-1)));
                                } else {
                                    int i24 = iA003 >> 3;
                                    long j5 = jArr[i24];
                                    int i25 = (iA003 & 7) << 3;
                                    long j6 = (j5 >> i25) & 255;
                                    long j7 = j5 & ((255 << i25) ^ (-1));
                                    long j8 = (r13 & StringTreeSet.OFFSET_BASE_ENCODING) << i25;
                                    if (j6 == 128) {
                                        jArr[i24] = j7 | j8;
                                        int i26 = i20 >> 3;
                                        int i27 = (i20 & 7) << 3;
                                        jArr[i26] = (jArr[i26] & ((255 << i27) ^ (-1))) | (128 << i27);
                                        iArr3[iA003] = iArr3[i20];
                                        iArr3[i20] = 0;
                                    } else {
                                        jArr[i24] = j8 | j7;
                                        AbstractC56224RyX.A1O(iArr3, iA003, i20);
                                        i20--;
                                    }
                                }
                                jArr[length] = (jArr[0] & 72057594037927935L) | Long.MIN_VALUE;
                            }
                            i20++;
                        }
                        A03(s1g);
                    }
                    iA00 = s1g.A00(i4);
                }
                s1g.A01++;
                int i28 = s1g.A00;
                long[] jArr4 = s1g.A03;
                int i29 = iA00 >> 3;
                long j9 = jArr4[i29];
                int i30 = (iA00 & 7) << 3;
                s1g.A00 = i28 - (((j9 >> i30) & 255) == 128 ? 1 : 0);
                int i31 = ((S1F) s1g).A00;
                long j10 = (((255 << i30) ^ (-1)) & j9) | (j2 << i30);
                jArr4[i29] = j10;
                jArr4[(((iA00 - 7) & i31) + (i31 & 7)) >> 3] = j10;
                return iA00;
            }
            i8 += 8;
            i7 = (i7 + i8) & i6;
        }
    }

    private final void A02(int i) {
        int iMax;
        long[] jArr;
        if (i > 0) {
            long[] jArr2 = AbstractC42111su.A00;
            iMax = Math.max(7, (-1) >>> Integer.numberOfLeadingZeros(i));
        } else {
            iMax = 0;
        }
        super.A00 = iMax;
        if (iMax == 0) {
            jArr = AbstractC42111su.A00;
        } else {
            int i2 = ((((iMax + 1) + 7) + 7) & (-8)) >> 3;
            jArr = new long[i2];
            Arrays.fill(jArr, 0, i2, -9187201950435737472L);
        }
        this.A03 = jArr;
        int i3 = iMax >> 3;
        long j = 255 << ((iMax & 7) << 3);
        jArr[i3] = (jArr[i3] & (j ^ (-1))) | j;
        A03(this);
        this.A02 = new int[iMax];
    }

    public static final void A03(S1G s1g) {
        int i = ((S1F) s1g).A00;
        long[] jArr = AbstractC42111su.A00;
        s1g.A00 = (i == 7 ? 6 : i - (i / 8)) - s1g.A01;
    }

    public final boolean A05(int i) {
        int i2 = this.A01;
        this.A02[A01(this, i)] = i;
        return this.A01 != i2;
    }

    public final boolean A06(int i) {
        int iA07 = AbstractC56224RyX.A07(-862048943, i);
        int i2 = iA07 & StringTreeSet.OFFSET_BASE_ENCODING;
        int i3 = super.A00;
        int i4 = (iA07 >>> 7) & i3;
        int i5 = 0;
        while (true) {
            long jA06 = C18Q.A06(this.A03, i4);
            long j = (i2 * 72340172838076673L) ^ jA06;
            for (long jA0L = (j ^ (-1)) & (j - 72340172838076673L) & (-9187201950435737472L); jA0L != 0; jA0L = AbstractC56224RyX.A0L(jA0L)) {
                int iA01 = C18Q.A01(jA0L, i4, i3);
                if (this.A02[iA01] == i) {
                    if (iA01 < 0) {
                        return false;
                    }
                    this.A01--;
                    long[] jArr = this.A03;
                    C18Q.A0c(jArr, iA01, super.A00, C18Q.A05(jArr, iA01));
                    return true;
                }
            }
            if ((AbstractC56225RyY.A0R(jA06) & (-9187201950435737472L)) != 0) {
                return false;
            }
            i5 += 8;
            i4 = (i4 + i5) & i3;
        }
    }

    public S1G() {
        this(6);
    }
}
