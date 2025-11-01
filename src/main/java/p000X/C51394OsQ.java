package p000X;

import com.facebook.common.dextricks.StringTreeSet;
import com.facebook.privacy.e2ee.KeyPairVersion;
import java.util.Arrays;
import java.util.Collection;

/* renamed from: X.OsQ */
/* loaded from: classes10.dex */
public final class C51394OsQ extends AbstractC53767Qaf {
    public int A00;

    public C51394OsQ() {
        long[] jArr = AbstractC42111su.A00;
        A03(this, 6);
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

    public static final int A01(C51394OsQ c51394OsQ, Object obj) {
        long j;
        int iA03 = AnonymousClass001.A03(obj) * (-862048943);
        int i = iA03 ^ (iA03 << 16);
        int i2 = i >>> 7;
        int i3 = i & StringTreeSet.OFFSET_BASE_ENCODING;
        int i4 = ((AbstractC53767Qaf) c51394OsQ).A00;
        int i5 = i2 & i4;
        int i6 = 0;
        while (true) {
            long jA06 = C18Q.A06(c51394OsQ.A04, i5);
            long j2 = i3;
            long j3 = (j2 * 72340172838076673L) ^ jA06;
            for (long j4 = (j3 ^ (-1)) & (j3 - 72340172838076673L) & (-9187201950435737472L); j4 != 0; j4 &= j4 - 1) {
                int iA01 = C18Q.A01(j4, i5, i4);
                if (C24750yX.areEqual(c51394OsQ.A06[iA01], obj)) {
                    return iA01;
                }
            }
            if ((jA06 & ((jA06 ^ (-1)) << 6) & (-9187201950435737472L)) != 0) {
                int iA00 = c51394OsQ.A00(i2);
                if (c51394OsQ.A00 == 0) {
                    long[] jArr = c51394OsQ.A04;
                    if (C18P.A0G(jArr, iA00) != 254) {
                        int i7 = ((AbstractC53767Qaf) c51394OsQ).A00;
                        if (i7 <= 8 || AbstractC52893PvH.A00(c51394OsQ.A01 * 32, i7 * 25) > 0) {
                            long[] jArr2 = AbstractC42111su.A00;
                            int i8 = i7 != 0 ? (i7 * 2) + 1 : 6;
                            Object[] objArr = c51394OsQ.A06;
                            long[] jArr3 = c51394OsQ.A05;
                            int[] iArr = new int[i7];
                            A03(c51394OsQ, i8);
                            long[] jArr4 = c51394OsQ.A04;
                            Object[] objArr2 = c51394OsQ.A06;
                            long[] jArr5 = c51394OsQ.A05;
                            int i9 = ((AbstractC53767Qaf) c51394OsQ).A00;
                            for (int i10 = 0; i10 < i7; i10++) {
                                if (C18P.A0G(jArr, i10) < 128) {
                                    Object obj2 = objArr[i10];
                                    int iA032 = AnonymousClass001.A03(obj2) * (-862048943);
                                    int iA002 = c51394OsQ.A00((iA032 ^ (iA032 << 16)) >>> 7);
                                    int i11 = iA002 >> 3;
                                    int i12 = (iA002 & 7) << 3;
                                    long j5 = (jArr4[i11] & ((255 << i12) ^ (-1))) | ((r1 & StringTreeSet.OFFSET_BASE_ENCODING) << i12);
                                    jArr4[i11] = j5;
                                    C18Q.A0c(jArr4, iA002, i9, j5);
                                    objArr2[iA002] = obj2;
                                    jArr5[iA002] = jArr3[i10];
                                    iArr[i10] = iA002;
                                }
                            }
                            long[] jArr6 = c51394OsQ.A05;
                            int length = jArr6.length;
                            int i13 = 0;
                            while (true) {
                                int i14 = Integer.MAX_VALUE;
                                if (i13 >= length) {
                                    break;
                                }
                                long j6 = jArr6[i13];
                                int i15 = (int) (2147483647L & j6);
                                long j7 = ((j6 & (-4611686018427387904L)) | (((int) ((j6 >> 31) & 2147483647L)) == Integer.MAX_VALUE ? Integer.MAX_VALUE : iArr[r12])) << 31;
                                if (i15 != Integer.MAX_VALUE) {
                                    i14 = iArr[i15];
                                }
                                jArr6[i13] = j7 | i14;
                                i13++;
                            }
                            int i16 = c51394OsQ.A02;
                            if (i16 != Integer.MAX_VALUE) {
                                c51394OsQ.A02 = iArr[i16];
                            }
                            int i17 = c51394OsQ.A03;
                            if (i17 != Integer.MAX_VALUE) {
                                c51394OsQ.A03 = iArr[i17];
                            }
                        } else {
                            Object[] objArr3 = c51394OsQ.A06;
                            long[] jArr7 = c51394OsQ.A05;
                            long[] jArr8 = new long[i7];
                            Arrays.fill(jArr8, 0, i7, 9223372034707292159L);
                            int i18 = (i7 + 7) >> 3;
                            for (int i19 = 0; i19 < i18; i19++) {
                                long j8 = jArr[i19] & (-9187201950435737472L);
                                jArr[i19] = (((-1) ^ j8) + (j8 >>> 7)) & (-72340172838076674L);
                            }
                            int length2 = jArr.length - 1;
                            int i20 = length2 - 1;
                            jArr[i20] = (jArr[i20] & 72057594037927935L) | (-72057594037927936L);
                            jArr[length2] = jArr[0];
                            int i21 = 0;
                            do {
                                long jA0G = C18P.A0G(jArr, i21);
                                if (jA0G != 128 && jA0G == 254) {
                                    int iA033 = AnonymousClass001.A03(objArr3[i21]) * (-862048943);
                                    int i22 = (iA033 ^ (iA033 << 16)) >>> 7;
                                    int iA003 = c51394OsQ.A00(i22);
                                    int i23 = i22 & i7;
                                    if (((iA003 - i23) & i7) / 8 == ((i21 - i23) & i7) / 8) {
                                        int i24 = i21 >> 3;
                                        int i25 = (i21 & 7) << 3;
                                        jArr[i24] = ((r20 & StringTreeSet.OFFSET_BASE_ENCODING) << i25) | (jArr[i24] & ((255 << i25) ^ (-1)));
                                        if (jArr8[i21] == 9223372034707292159L) {
                                            long j9 = i21;
                                            jArr8[i21] = j9 | (j9 << 32);
                                        }
                                    } else {
                                        int i26 = iA003 >> 3;
                                        long j10 = jArr[i26];
                                        int i27 = (iA003 & 7) << 3;
                                        long j11 = (j10 >> i27) & 255;
                                        long j12 = j10 & ((255 << i27) ^ (-1));
                                        long j13 = (r20 & StringTreeSet.OFFSET_BASE_ENCODING) << i27;
                                        if (j11 == 128) {
                                            jArr[i26] = j12 | j13;
                                            int i28 = i21 >> 3;
                                            int i29 = (i21 & 7) << 3;
                                            jArr[i28] = (jArr[i28] & ((255 << i29) ^ (-1))) | (128 << i29);
                                            objArr3[iA003] = objArr3[i21];
                                            objArr3[i21] = null;
                                            jArr7[iA003] = jArr7[i21];
                                            jArr7[i21] = 4611686018427387903L;
                                            int i30 = (int) ((jArr8[i21] >> 32) & KeyPairVersion.UINT32MAX);
                                            if (i30 != Integer.MAX_VALUE) {
                                                jArr8[i30] = iA003 | (jArr8[i30] & (-4294967296L));
                                                j = (jArr8[i21] & KeyPairVersion.UINT32MAX) | (-4294967296L);
                                            } else {
                                                j = (2147483647L << 32) | iA003;
                                            }
                                            jArr8[i21] = j;
                                            jArr8[iA003] = (i21 << 32) | 2147483647L;
                                        } else {
                                            jArr[i26] = j13 | j12;
                                            Object obj3 = objArr3[iA003];
                                            objArr3[iA003] = objArr3[i21];
                                            objArr3[i21] = obj3;
                                            long j14 = jArr7[iA003];
                                            jArr7[iA003] = jArr7[i21];
                                            jArr7[i21] = j14;
                                            int i31 = (int) ((jArr8[i21] >> 32) & KeyPairVersion.UINT32MAX);
                                            if (i31 != Integer.MAX_VALUE) {
                                                long j15 = iA003;
                                                jArr8[i31] = (jArr8[i31] & (-4294967296L)) | j15;
                                                jArr8[i21] = (jArr8[i21] & KeyPairVersion.UINT32MAX) | (j15 << 32);
                                            } else {
                                                long j16 = iA003;
                                                jArr8[i21] = (j16 << 32) | j16;
                                                i31 = i21;
                                            }
                                            jArr8[iA003] = (i31 << 32) | i21;
                                            i21--;
                                        }
                                    }
                                    jArr[length2] = jArr[0];
                                }
                                i21++;
                            } while (i21 != i7);
                            c51394OsQ.A02();
                            long[] jArr9 = c51394OsQ.A05;
                            int length3 = jArr9.length;
                            int i32 = 0;
                            while (true) {
                                int i33 = Integer.MAX_VALUE;
                                if (i32 >= length3) {
                                    break;
                                }
                                long j17 = jArr9[i32];
                                int i34 = (int) (2147483647L & j17);
                                long j18 = ((j17 & (-4611686018427387904L)) | (((int) ((j17 >> 31) & 2147483647L)) == Integer.MAX_VALUE ? Integer.MAX_VALUE : (int) (jArr8[r14] & KeyPairVersion.UINT32MAX))) << 31;
                                if (i34 != Integer.MAX_VALUE) {
                                    i33 = (int) (KeyPairVersion.UINT32MAX & jArr8[i34]);
                                }
                                jArr9[i32] = i33 | j18;
                                i32++;
                            }
                            int i35 = c51394OsQ.A02;
                            if (i35 != Integer.MAX_VALUE) {
                                c51394OsQ.A02 = (int) (jArr8[i35] & KeyPairVersion.UINT32MAX);
                            }
                            int i36 = c51394OsQ.A03;
                            if (i36 != Integer.MAX_VALUE) {
                                c51394OsQ.A03 = (int) (jArr8[i36] & KeyPairVersion.UINT32MAX);
                            }
                        }
                        iA00 = c51394OsQ.A00(i2);
                    }
                }
                c51394OsQ.A01++;
                int i37 = c51394OsQ.A00;
                long[] jArr10 = c51394OsQ.A04;
                int i38 = iA00 >> 3;
                long j19 = jArr10[i38];
                int i39 = (iA00 & 7) << 3;
                c51394OsQ.A00 = i37 - (AnonymousClass001.A1O((((j19 >> i39) & 255) > 128L ? 1 : (((j19 >> i39) & 255) == 128L ? 0 : -1))) ? 1 : 0);
                int i40 = ((AbstractC53767Qaf) c51394OsQ).A00;
                long j20 = (((255 << i39) ^ (-1)) & j19) | (j2 << i39);
                jArr10[i38] = j20;
                C18Q.A0c(jArr10, iA00, i40, j20);
                return iA00;
            }
            i6 += 8;
            i5 = (i5 + i6) & i4;
        }
    }

    private final void A02() {
        int i = super.A00;
        long[] jArr = AbstractC42111su.A00;
        this.A00 = (i == 7 ? 6 : i - (i / 8)) - this.A01;
    }

    public static final void A03(C51394OsQ c51394OsQ, int i) {
        int iMax;
        long[] jArr;
        long[] jArr2;
        if (i > 0) {
            long[] jArr3 = AbstractC42111su.A00;
            iMax = Math.max(7, (-1) >>> Integer.numberOfLeadingZeros(i));
        } else {
            iMax = 0;
        }
        ((AbstractC53767Qaf) c51394OsQ).A00 = iMax;
        if (iMax == 0) {
            jArr = AbstractC42111su.A00;
        } else {
            int i2 = ((((iMax + 1) + 7) + 7) & (-8)) >> 3;
            jArr = new long[i2];
            Arrays.fill(jArr, 0, i2, -9187201950435737472L);
        }
        c51394OsQ.A04 = jArr;
        int i3 = iMax >> 3;
        long j = 255 << ((iMax & 7) << 3);
        jArr[i3] = (jArr[i3] & (j ^ (-1))) | j;
        c51394OsQ.A02();
        c51394OsQ.A06 = iMax == 0 ? AbstractC10900Sa.A02 : new Object[iMax];
        if (iMax == 0) {
            jArr2 = QBF.A00;
        } else {
            jArr2 = new long[iMax];
            Arrays.fill(jArr2, 0, iMax, 4611686018427387903L);
        }
        c51394OsQ.A05 = jArr2;
    }

    public final void A06() {
        this.A01 = 0;
        long[] jArr = this.A04;
        if (jArr != AbstractC42111su.A00) {
            Arrays.fill(jArr, 0, jArr.length, -9187201950435737472L);
            long[] jArr2 = this.A04;
            int i = super.A00;
            int i2 = i >> 3;
            long j = 255 << ((i & 7) << 3);
            jArr2[i2] = (jArr2[i2] & (j ^ (-1))) | j;
        }
        C14O.A0O(this.A06, 0, super.A00);
        long[] jArr3 = this.A05;
        Arrays.fill(jArr3, 0, jArr3.length, 4611686018427387903L);
        this.A02 = Integer.MAX_VALUE;
        this.A03 = Integer.MAX_VALUE;
        A02();
    }

    public final void A07(int i) {
        this.A01--;
        long[] jArr = this.A04;
        int i2 = super.A00;
        int i3 = i >> 3;
        int i4 = (i & 7) << 3;
        long j = (jArr[i3] & ((255 << i4) ^ (-1))) | (254 << i4);
        jArr[i3] = j;
        C18Q.A0c(jArr, i, i2, j);
        this.A06[i] = null;
        long[] jArr2 = this.A05;
        long j2 = jArr2[i];
        int i5 = (int) ((j2 >> 31) & 2147483647L);
        int i6 = (int) (j2 & 2147483647L);
        if (i5 != Integer.MAX_VALUE) {
            jArr2[i5] = (jArr2[i5] & (-2147483648L)) | (i6 & 2147483647L);
        } else {
            this.A02 = i6;
        }
        if (i6 != Integer.MAX_VALUE) {
            jArr2[i6] = ((i5 & 2147483647L) << 31) | (jArr2[i6] & (-4611686016279904257L));
        } else {
            this.A03 = i5;
        }
        jArr2[i] = 4611686018427387903L;
    }

    public final boolean A08(Object obj) {
        int i = this.A01;
        int iA01 = A01(this, obj);
        int iA04 = AbstractC53767Qaf.A04(this, obj, iA01);
        this.A02 = iA01;
        if (this.A03 == iA04) {
            this.A03 = iA01;
        }
        return this.A01 != i;
    }

    public final boolean A09(Object obj) {
        int iA03 = AnonymousClass001.A03(obj) * (-862048943);
        int i = iA03 ^ (iA03 << 16);
        int i2 = i & StringTreeSet.OFFSET_BASE_ENCODING;
        int i3 = super.A00;
        int i4 = (i >>> 7) & i3;
        int i5 = 0;
        while (true) {
            long jA06 = C18Q.A06(this.A04, i4);
            long j = (i2 * 72340172838076673L) ^ jA06;
            for (long j2 = (j ^ (-1)) & (j - 72340172838076673L) & (-9187201950435737472L); j2 != 0; j2 &= j2 - 1) {
                int iA01 = C18Q.A01(j2, i4, i3);
                if (C24750yX.areEqual(this.A06[iA01], obj)) {
                    if (iA01 < 0) {
                        return false;
                    }
                    A07(iA01);
                    return true;
                }
            }
            if ((jA06 & ((jA06 ^ (-1)) << 6) & (-9187201950435737472L)) != 0) {
                return false;
            }
            i5 += 8;
            i4 = (i4 + i5) & i3;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:45:0x0052  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean A0A(Collection collection) {
        C24750yX.A0G(collection, 0);
        Object[] objArr = this.A06;
        int i = this.A01;
        long[] jArr = this.A04;
        int length = jArr.length - 2;
        if (length >= 0) {
            int i2 = 0;
            while (true) {
                long j = jArr[i2];
                if ((C18P.A0C(j) & j & (-9187201950435737472L)) != -9187201950435737472L) {
                    int i3 = 8 - (((i2 - length) ^ (-1)) >>> 31);
                    for (int i4 = 0; i4 < i3; i4++) {
                        if ((255 & j) < 128) {
                            int i5 = (i2 << 3) + i4;
                            if (!AbstractC12100Xa.A15(collection, objArr[i5])) {
                                A07(i5);
                            }
                        }
                        j >>= 8;
                    }
                    if (i3 != 8) {
                        break;
                    }
                    if (i2 == length) {
                        break;
                    }
                    i2++;
                }
            }
        }
        return i != this.A01;
    }
}
