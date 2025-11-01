package p000X;

import com.facebook.common.dextricks.StringTreeSet;
import java.util.Arrays;

/* renamed from: X.S3u, reason: case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C56375S3u extends THL {
    public int A00;

    public C56375S3u(int i) {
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
        A03();
        this.A04 = new Object[iA05];
        this.A02 = new int[iA05];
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

    public static final int A01(C56375S3u c56375S3u, Object obj) {
        int iA07 = AbstractC56224RyX.A07(AnonymousClass001.A03(obj), -862048943);
        int i = iA07 >>> 7;
        int i2 = iA07 & StringTreeSet.OFFSET_BASE_ENCODING;
        int i3 = ((THL) c56375S3u).A00;
        int i4 = i & i3;
        int i5 = 0;
        while (true) {
            long jA06 = C18Q.A06(c56375S3u.A03, i4);
            long j = i2;
            long j2 = (j * 72340172838076673L) ^ jA06;
            for (long jA0L = (j2 ^ (-1)) & (j2 - 72340172838076673L) & (-9187201950435737472L); jA0L != 0; jA0L = AbstractC56224RyX.A0L(jA0L)) {
                int iA01 = C18Q.A01(jA0L, i4, i3);
                if (C24750yX.areEqual(c56375S3u.A04[iA01], obj)) {
                    return iA01;
                }
            }
            if ((AbstractC56225RyY.A0R(jA06) & (-9187201950435737472L)) != 0) {
                int iA00 = c56375S3u.A00(i);
                if (c56375S3u.A00 == 0) {
                    long[] jArr = c56375S3u.A03;
                    if (C18P.A0G(jArr, iA00) != 254) {
                        int i6 = ((THL) c56375S3u).A00;
                        if (i6 <= 8 || C18Q.A00(c56375S3u.A01, i6) > 0) {
                            long[] jArr2 = AbstractC42111su.A00;
                            int i7 = i6 != 0 ? (i6 * 2) + 1 : 6;
                            Object[] objArr = c56375S3u.A04;
                            int[] iArr = c56375S3u.A02;
                            int iA05 = AbstractC56226RyZ.A05(i7);
                            ((THL) c56375S3u).A00 = iA05;
                            long[] jArrA1G = AbstractC56226RyZ.A1G(iA05);
                            c56375S3u.A03 = jArrA1G;
                            AbstractC56226RyZ.A16(iA05, jArrA1G);
                            c56375S3u.A03();
                            Object[] objArr2 = new Object[iA05];
                            c56375S3u.A04 = objArr2;
                            int[] iArr2 = new int[iA05];
                            c56375S3u.A02 = iArr2;
                            long[] jArr3 = c56375S3u.A03;
                            int i8 = ((THL) c56375S3u).A00;
                            for (int i9 = 0; i9 < i6; i9++) {
                                if (C18P.A0G(jArr, i9) < 128) {
                                    Object obj2 = objArr[i9];
                                    int iA002 = c56375S3u.A00(AbstractC56224RyX.A07(AnonymousClass001.A03(obj2), -862048943) >>> 7);
                                    int i10 = iA002 >> 3;
                                    int i11 = (iA002 & 7) << 3;
                                    long j3 = ((r1 & StringTreeSet.OFFSET_BASE_ENCODING) << i11) | (jArr3[i10] & ((255 << i11) ^ (-1)));
                                    jArr3[i10] = j3;
                                    C18Q.A0c(jArr3, iA002, i8, j3);
                                    objArr2[iA002] = obj2;
                                    iArr2[iA002] = iArr[i9];
                                }
                            }
                        } else {
                            Object[] objArr3 = c56375S3u.A04;
                            int[] iArr3 = c56375S3u.A02;
                            int i12 = (i6 + 7) >> 3;
                            for (int i13 = 0; i13 < i12; i13++) {
                                jArr[i13] = C18P.A0B(jArr[i13] & (-9187201950435737472L));
                            }
                            int iA0P = AbstractC56226RyZ.A0P(jArr);
                            int i14 = 0;
                            do {
                                long jA0G = C18P.A0G(jArr, i14);
                                if (jA0G != 128 && jA0G == 254) {
                                    int iA072 = AbstractC56224RyX.A07(AnonymousClass001.A03(objArr3[i14]), -862048943) >>> 7;
                                    int iA003 = c56375S3u.A00(iA072);
                                    int i15 = iA072 & i6;
                                    if (((iA003 - i15) & i6) / 8 == ((i14 - i15) & i6) / 8) {
                                        int i16 = i14 >> 3;
                                        int i17 = (i14 & 7) << 3;
                                        jArr[i16] = ((r16 & StringTreeSet.OFFSET_BASE_ENCODING) << i17) | (jArr[i16] & ((255 << i17) ^ (-1)));
                                    } else {
                                        int i18 = iA003 >> 3;
                                        long j4 = jArr[i18];
                                        int i19 = (iA003 & 7) << 3;
                                        long j5 = (j4 >> i19) & 255;
                                        long j6 = j4 & ((255 << i19) ^ (-1));
                                        long j7 = (r16 & StringTreeSet.OFFSET_BASE_ENCODING) << i19;
                                        if (j5 == 128) {
                                            jArr[i18] = j6 | j7;
                                            int i20 = i14 >> 3;
                                            int i21 = (i14 & 7) << 3;
                                            jArr[i20] = (jArr[i20] & ((255 << i21) ^ (-1))) | (128 << i21);
                                            objArr3[iA003] = objArr3[i14];
                                            objArr3[i14] = null;
                                            iArr3[iA003] = iArr3[i14];
                                            iArr3[i14] = 0;
                                        } else {
                                            jArr[i18] = j7 | j6;
                                            Object obj3 = objArr3[iA003];
                                            objArr3[iA003] = objArr3[i14];
                                            objArr3[i14] = obj3;
                                            AbstractC56224RyX.A1O(iArr3, iA003, i14);
                                            i14--;
                                        }
                                    }
                                    jArr[iA0P] = (jArr[0] & 72057594037927935L) | Long.MIN_VALUE;
                                }
                                i14++;
                            } while (i14 != i6);
                            c56375S3u.A03();
                        }
                        iA00 = c56375S3u.A00(i);
                    }
                }
                c56375S3u.A01++;
                int i22 = c56375S3u.A00;
                long[] jArr4 = c56375S3u.A03;
                int i23 = iA00 >> 3;
                long j8 = jArr4[i23];
                int i24 = (iA00 & 7) << 3;
                c56375S3u.A00 = i22 - (AnonymousClass001.A1O((((j8 >> i24) & 255) > 128L ? 1 : (((j8 >> i24) & 255) == 128L ? 0 : -1))) ? 1 : 0);
                int i25 = ((THL) c56375S3u).A00;
                long j9 = (((255 << i24) ^ (-1)) & j8) | (j << i24);
                jArr4[i23] = j9;
                C18Q.A0c(jArr4, iA00, i25, j9);
                return iA00 ^ (-1);
            }
            i5 += 8;
            i4 = (i4 + i5) & i3;
        }
    }

    public static C56375S3u A02() {
        return new C56375S3u(6);
    }

    private final void A03() {
        int i = super.A00;
        long[] jArr = AbstractC42111su.A00;
        this.A00 = (i == 7 ? 6 : i - (i / 8)) - this.A01;
    }

    public final void A07() {
        this.A01 = 0;
        long[] jArr = this.A03;
        if (jArr != AbstractC42111su.A00) {
            Arrays.fill(jArr, 0, jArr.length, -9187201950435737472L);
            AbstractC56226RyZ.A16(super.A00, this.A03);
        }
        C14O.A0O(this.A04, 0, super.A00);
        A03();
    }

    public final void A08(Object obj, int i) {
        int iA01 = A01(this, obj);
        if (iA01 < 0) {
            iA01 ^= -1;
        }
        this.A04[iA01] = obj;
        this.A02[iA01] = i;
    }

    public C56375S3u() {
        this(6);
    }
}
