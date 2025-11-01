package p000X;

import com.facebook.common.dextricks.StringTreeSet;
import dalvik.annotation.optimization.NeverInline;
import java.util.Arrays;

/* renamed from: X.1sv */
/* loaded from: classes2.dex */
public final class C42121sv extends AbstractC56237Ryl {
    public int A00;

    public C42121sv(int i) {
        if (i < 0) {
            THX.A00(AbstractC56223RyW.A00(56));
            throw C0RU.createAndThrow();
        }
        C42121sv c42121sv = AbstractC42111su.A01;
        A02(i == 7 ? 8 : i + ((i - 1) / 7));
    }

    private final int A00(int i) {
        int i2 = super.A00;
        int i3 = i & i2;
        int i4 = 0;
        while (true) {
            long jA06 = C18Q.A06(this.A02, i3);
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

    private final void A02(int i) {
        int iMax;
        long[] jArr;
        if (i > 0) {
            C42121sv c42121sv = AbstractC42111su.A01;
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
            int i3 = iMax >> 3;
            long j = 255 << ((iMax & 7) << 3);
            jArr[i3] = (jArr[i3] & (j ^ (-1))) | j;
        }
        this.A02 = jArr;
        A01();
        this.A03 = iMax == 0 ? AbstractC10900Sa.A02 : new Object[iMax];
        this.A04 = iMax == 0 ? AbstractC10900Sa.A02 : new Object[iMax];
    }

    public final int A08(Object obj) {
        int iA03 = AnonymousClass001.A03(obj) * (-862048943);
        int i = iA03 ^ (iA03 << 16);
        int i2 = i >>> 7;
        int i3 = i & StringTreeSet.OFFSET_BASE_ENCODING;
        int i4 = super.A00;
        int i5 = i2 & i4;
        int i6 = 0;
        while (true) {
            long jA06 = C18Q.A06(this.A02, i5);
            long j = i3;
            long j2 = (j * 72340172838076673L) ^ jA06;
            for (long j3 = (j2 ^ (-1)) & (j2 - 72340172838076673L) & (-9187201950435737472L); j3 != 0; j3 &= j3 - 1) {
                int iA01 = C18Q.A01(j3, i5, i4);
                if (C24750yX.areEqual(this.A03[iA01], obj)) {
                    return iA01;
                }
            }
            if ((jA06 & ((jA06 ^ (-1)) << 6) & (-9187201950435737472L)) != 0) {
                int iA00 = A00(i2);
                if (this.A00 == 0) {
                    long[] jArr = this.A02;
                    if (C18P.A0G(jArr, iA00) != 254) {
                        int i7 = super.A00;
                        if (i7 <= 8 || C18Q.A00(this.A01, i7) > 0) {
                            C42121sv c42121sv = AbstractC42111su.A01;
                            int i8 = i7 != 0 ? (i7 * 2) + 1 : 6;
                            Object[] objArr = this.A03;
                            Object[] objArr2 = this.A04;
                            A02(i8);
                            long[] jArr2 = this.A02;
                            Object[] objArr3 = this.A03;
                            Object[] objArr4 = this.A04;
                            int i9 = super.A00;
                            for (int i10 = 0; i10 < i7; i10++) {
                                if (C18P.A0G(jArr, i10) < 128) {
                                    Object obj2 = objArr[i10];
                                    int iA032 = AnonymousClass001.A03(obj2) * (-862048943);
                                    int iA002 = A00((iA032 ^ (iA032 << 16)) >>> 7);
                                    int i11 = iA002 >> 3;
                                    int i12 = (iA002 & 7) << 3;
                                    long j4 = ((r1 & StringTreeSet.OFFSET_BASE_ENCODING) << i12) | (jArr2[i11] & ((255 << i12) ^ (-1)));
                                    jArr2[i11] = j4;
                                    C18Q.A0c(jArr2, iA002, i9, j4);
                                    objArr3[iA002] = obj2;
                                    objArr4[iA002] = objArr2[i10];
                                }
                            }
                        } else {
                            Object[] objArr5 = this.A03;
                            Object[] objArr6 = this.A04;
                            int i13 = (i7 + 7) >> 3;
                            for (int i14 = 0; i14 < i13; i14++) {
                                jArr[i14] = C18P.A0B(jArr[i14] & (-9187201950435737472L));
                            }
                            C24750yX.A0G(jArr, 0);
                            int length = jArr.length - 1;
                            int i15 = length - 1;
                            jArr[i15] = (jArr[i15] & 72057594037927935L) | (-72057594037927936L);
                            jArr[length] = jArr[0];
                            int i16 = 0;
                            do {
                                long jA0G = C18P.A0G(jArr, i16);
                                if (jA0G != 128 && jA0G == 254) {
                                    int iA033 = AnonymousClass001.A03(objArr5[i16]) * (-862048943);
                                    int i17 = (iA033 ^ (iA033 << 16)) >>> 7;
                                    int iA003 = A00(i17);
                                    int i18 = i17 & i7;
                                    if (((iA003 - i18) & i7) / 8 == ((i16 - i18) & i7) / 8) {
                                        int i19 = i16 >> 3;
                                        int i20 = (i16 & 7) << 3;
                                        jArr[i19] = ((r15 & StringTreeSet.OFFSET_BASE_ENCODING) << i20) | (((255 << i20) ^ (-1)) & jArr[i19]);
                                    } else {
                                        int i21 = iA003 >> 3;
                                        long j5 = jArr[i21];
                                        int i22 = (iA003 & 7) << 3;
                                        long j6 = (j5 >> i22) & 255;
                                        jArr[i21] = (j5 & ((255 << i22) ^ (-1))) | ((r15 & StringTreeSet.OFFSET_BASE_ENCODING) << i22);
                                        if (j6 == 128) {
                                            int i23 = i16 >> 3;
                                            int i24 = (i16 & 7) << 3;
                                            jArr[i23] = (((255 << i24) ^ (-1)) & jArr[i23]) | (128 << i24);
                                            objArr5[iA003] = objArr5[i16];
                                            objArr5[i16] = null;
                                            objArr6[iA003] = objArr6[i16];
                                            objArr6[i16] = null;
                                        } else {
                                            Object obj3 = objArr5[iA003];
                                            objArr5[iA003] = objArr5[i16];
                                            objArr5[i16] = obj3;
                                            Object obj4 = objArr6[iA003];
                                            objArr6[iA003] = objArr6[i16];
                                            objArr6[i16] = obj4;
                                            i16--;
                                        }
                                    }
                                    jArr[length] = jArr[0];
                                }
                                i16++;
                            } while (i16 != i7);
                            A01();
                        }
                        iA00 = A00(i2);
                    }
                }
                this.A01++;
                int i25 = this.A00;
                long[] jArr3 = this.A02;
                int i26 = iA00 >> 3;
                long j7 = jArr3[i26];
                int i27 = (iA00 & 7) << 3;
                this.A00 = i25 - (AnonymousClass001.A1O((((j7 >> i27) & 255) > 128L ? 1 : (((j7 >> i27) & 255) == 128L ? 0 : -1))) ? 1 : 0);
                int i28 = super.A00;
                long j8 = (((255 << i27) ^ (-1)) & j7) | (j << i27);
                jArr3[i26] = j8;
                C18Q.A0c(jArr3, iA00, i28, j8);
                return iA00 ^ (-1);
            }
            i6 += 8;
            i5 = (i5 + i6) & i4;
        }
    }

    public final Object A09(int i) {
        this.A01--;
        long[] jArr = this.A02;
        C18Q.A0c(jArr, i, super.A00, C18Q.A05(jArr, i));
        this.A03[i] = null;
        Object[] objArr = this.A04;
        Object obj = objArr[i];
        objArr[i] = null;
        return obj;
    }

    /* JADX WARN: Code restructure failed: missing block: B:34:0x005a, code lost:
    
        if (((r11 & ((r11 ^ (-1)) << 6)) & (-9187201950435737472L)) != 0) goto L38;
     */
    /* JADX WARN: Code restructure failed: missing block: B:41:?, code lost:
    
        return null;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object A0A(Object obj) {
        int i = 0;
        int iA03 = AnonymousClass001.A03(obj) * (-862048943);
        int i2 = iA03 ^ (iA03 << 16);
        int i3 = i2 & StringTreeSet.OFFSET_BASE_ENCODING;
        int i4 = super.A00;
        int i5 = i2 >>> 7;
        while (true) {
            int i6 = i5 & i4;
            long jA06 = C18Q.A06(this.A02, i6);
            long j = (i3 * 72340172838076673L) ^ jA06;
            long j2 = (j ^ (-1)) & (j - 72340172838076673L);
            long j3 = -9187201950435737472L;
            while (true) {
                j2 &= j3;
                if (j2 == 0) {
                    break;
                }
                int iA01 = C18Q.A01(j2, i6, i4);
                if (C24750yX.areEqual(this.A03[iA01], obj)) {
                    if (iA01 >= 0) {
                        return A09(iA01);
                    }
                    return null;
                }
                j3 = j2 - 1;
            }
            i += 8;
            i5 = i6 + i;
        }
    }

    public final void A0B() {
        this.A01 = 0;
        long[] jArr = this.A02;
        if (jArr != AbstractC42111su.A00) {
            Arrays.fill(jArr, 0, jArr.length, -9187201950435737472L);
            long[] jArr2 = this.A02;
            int i = super.A00;
            int i2 = i >> 3;
            long j = 255 << ((i & 7) << 3);
            jArr2[i2] = (jArr2[i2] & (j ^ (-1))) | j;
        }
        C14O.A0O(this.A04, 0, super.A00);
        C14O.A0O(this.A03, 0, super.A00);
        A01();
    }

    public final void A0C(AbstractC56237Ryl abstractC56237Ryl) {
        Object[] objArr = abstractC56237Ryl.A03;
        Object[] objArr2 = abstractC56237Ryl.A04;
        long[] jArr = abstractC56237Ryl.A02;
        int length = jArr.length - 2;
        if (length < 0) {
            return;
        }
        int i = 0;
        while (true) {
            long j = jArr[i];
            if ((C18P.A0C(j) & j & (-9187201950435737472L)) != -9187201950435737472L) {
                int i2 = 8 - (((i - length) ^ (-1)) >>> 31);
                for (int i3 = 0; i3 < i2; i3++) {
                    if ((255 & j) < 128) {
                        int i4 = (i << 3) + i3;
                        A0E(objArr[i4], objArr2[i4]);
                    }
                    j >>= 8;
                }
                if (i2 != 8) {
                    return;
                }
            }
            if (i == length) {
                return;
            } else {
                i++;
            }
        }
    }

    public final void A0D(Object obj, Object obj2) {
        int iA08 = A08(obj);
        if (iA08 < 0) {
            iA08 ^= -1;
        }
        Object[] objArr = this.A04;
        this.A03[iA08] = obj;
        objArr[iA08] = obj2;
    }

    @NeverInline
    public final void A0E(Object obj, Object obj2) {
        int iA08 = A08(obj);
        if (iA08 < 0) {
            iA08 ^= -1;
        }
        this.A03[iA08] = obj;
        this.A04[iA08] = obj2;
    }

    public C42121sv() {
        this(6);
    }
}
