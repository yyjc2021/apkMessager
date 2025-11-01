package p000X;

import com.facebook.common.dextricks.StringTreeSet;
import dalvik.annotation.optimization.NeverInline;
import java.util.Arrays;
import java.util.Iterator;

/* renamed from: X.2JQ, reason: invalid class name */
/* loaded from: classes2.dex */
public final class C2JQ extends AbstractC56240Ryp {
    public int A00;

    public C2JQ(int i) {
        C42121sv c42121sv = AbstractC42111su.A01;
        A03(i + ((i - 1) / 7));
    }

    private final int A00(int i) {
        int i2 = super.A00;
        int i3 = i & i2;
        int i4 = 0;
        while (true) {
            long[] jArr = this.A02;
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

    private final int A01(Object obj) {
        int iHashCode = (obj != null ? obj.hashCode() : 0) * (-862048943);
        int i = iHashCode ^ (iHashCode << 16);
        int i2 = i >>> 7;
        int i3 = i & StringTreeSet.OFFSET_BASE_ENCODING;
        int i4 = super.A00;
        int i5 = i2 & i4;
        int i6 = 0;
        while (true) {
            long[] jArr = this.A02;
            int i7 = i5 >> 3;
            int i8 = (i5 & 7) << 3;
            long j = ((jArr[i7 + 1] << (64 - i8)) & ((-i8) >> 63)) | (jArr[i7] >>> i8);
            long j2 = i3;
            long j3 = (j2 * 72340172838076673L) ^ j;
            for (long j4 = (j3 ^ (-1)) & (j3 - 72340172838076673L) & (-9187201950435737472L); j4 != 0; j4 &= j4 - 1) {
                int iNumberOfTrailingZeros = ((Long.numberOfTrailingZeros(j4) >> 3) + i5) & i4;
                if (C24750yX.areEqual(this.A03[iNumberOfTrailingZeros], obj)) {
                    return iNumberOfTrailingZeros;
                }
            }
            if ((j & ((j ^ (-1)) << 6) & (-9187201950435737472L)) != 0) {
                int iA00 = A00(i2);
                if (this.A00 == 0) {
                    long[] jArr2 = this.A02;
                    if (((jArr2[iA00 >> 3] >> ((iA00 & 7) << 3)) & 255) != 254) {
                        int i9 = super.A00;
                        if (i9 <= 8 || C18Q.A00(this.A01, i9) > 0) {
                            C42121sv c42121sv = AbstractC42111su.A01;
                            int i10 = i9 != 0 ? (i9 * 2) + 1 : 6;
                            Object[] objArr = this.A03;
                            A03(i10);
                            long[] jArr3 = this.A02;
                            Object[] objArr2 = this.A03;
                            int i11 = super.A00;
                            for (int i12 = 0; i12 < i9; i12++) {
                                if (((jArr2[i12 >> 3] >> ((i12 & 7) << 3)) & 255) < 128) {
                                    Object obj2 = objArr[i12];
                                    int iHashCode2 = (obj2 != null ? obj2.hashCode() : 0) * (-862048943);
                                    int iA002 = A00((iHashCode2 ^ (iHashCode2 << 16)) >>> 7);
                                    int i13 = iA002 >> 3;
                                    int i14 = (iA002 & 7) << 3;
                                    long j5 = (jArr3[i13] & ((255 << i14) ^ (-1))) | ((r1 & StringTreeSet.OFFSET_BASE_ENCODING) << i14);
                                    jArr3[i13] = j5;
                                    jArr3[(((iA002 - 7) & i11) + (i11 & 7)) >> 3] = j5;
                                    objArr2[iA002] = obj2;
                                }
                            }
                        } else {
                            Object[] objArr3 = this.A03;
                            int i15 = (i9 + 7) >> 3;
                            for (int i16 = 0; i16 < i15; i16++) {
                                jArr2[i16] = C18P.A0B(jArr2[i16] & (-9187201950435737472L));
                            }
                            int length = jArr2.length - 1;
                            int i17 = length - 1;
                            jArr2[i17] = (jArr2[i17] & 72057594037927935L) | (-72057594037927936L);
                            jArr2[length] = jArr2[0];
                            int i18 = 0;
                            do {
                                long jA0G = C18P.A0G(jArr2, i18);
                                if (jA0G != 128 && jA0G == 254) {
                                    int iA03 = AnonymousClass001.A03(objArr3[i18]) * (-862048943);
                                    int i19 = (iA03 ^ (iA03 << 16)) >>> 7;
                                    int iA003 = A00(i19);
                                    int i20 = i19 & i9;
                                    if (((iA003 - i20) & i9) / 8 == ((i18 - i20) & i9) / 8) {
                                        int i21 = i18 >> 3;
                                        int i22 = (i18 & 7) << 3;
                                        jArr2[i21] = ((r7 & StringTreeSet.OFFSET_BASE_ENCODING) << i22) | (jArr2[i21] & ((255 << i22) ^ (-1)));
                                    } else {
                                        int i23 = iA003 >> 3;
                                        long j6 = jArr2[i23];
                                        int i24 = (iA003 & 7) << 3;
                                        long j7 = (j6 >> i24) & 255;
                                        long j8 = j6 & ((255 << i24) ^ (-1));
                                        long j9 = (r7 & StringTreeSet.OFFSET_BASE_ENCODING) << i24;
                                        if (j7 == 128) {
                                            jArr2[i23] = j8 | j9;
                                            int i25 = i18 >> 3;
                                            int i26 = (i18 & 7) << 3;
                                            jArr2[i25] = (jArr2[i25] & ((255 << i26) ^ (-1))) | (128 << i26);
                                            objArr3[iA003] = objArr3[i18];
                                            objArr3[i18] = null;
                                        } else {
                                            jArr2[i23] = j9 | j8;
                                            Object obj3 = objArr3[iA003];
                                            objArr3[iA003] = objArr3[i18];
                                            objArr3[i18] = obj3;
                                            i18--;
                                        }
                                    }
                                    jArr2[length] = (jArr2[0] & 72057594037927935L) | Long.MIN_VALUE;
                                }
                                i18++;
                            } while (i18 != i9);
                            A02();
                        }
                        iA00 = A00(i2);
                    }
                }
                this.A01++;
                int i27 = this.A00;
                long[] jArr4 = this.A02;
                int i28 = iA00 >> 3;
                long j10 = jArr4[i28];
                int i29 = (iA00 & 7) << 3;
                this.A00 = i27 - (((j10 >> i29) & 255) == 128 ? 1 : 0);
                int i30 = super.A00;
                long j11 = (((255 << i29) ^ (-1)) & j10) | (j2 << i29);
                jArr4[i28] = j11;
                jArr4[(((iA00 - 7) & i30) + (i30 & 7)) >> 3] = j11;
                return iA00;
            }
            i6 += 8;
            i5 = (i5 + i6) & i4;
        }
    }

    private final void A02() {
        int i = super.A00;
        C42121sv c42121sv = AbstractC42111su.A01;
        this.A00 = (i == 7 ? 6 : i - (i / 8)) - this.A01;
    }

    private final void A03(int i) {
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
        }
        this.A02 = jArr;
        int i3 = iMax >> 3;
        long j = 255 << ((iMax & 7) << 3);
        jArr[i3] = (jArr[i3] & (j ^ (-1))) | j;
        A02();
        this.A03 = iMax == 0 ? AbstractC10900Sa.A02 : new Object[iMax];
    }

    public final void A06() {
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
        C14O.A0O(this.A03, 0, super.A00);
        A02();
    }

    public final void A07(int i) {
        this.A01--;
        long[] jArr = this.A02;
        C18Q.A0c(jArr, i, super.A00, C18Q.A05(jArr, i));
        this.A03[i] = null;
    }

    public final void A08(AbstractC56240Ryp abstractC56240Ryp) {
        Object[] objArr = abstractC56240Ryp.A03;
        long[] jArr = abstractC56240Ryp.A02;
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
                        A0A(objArr[(i << 3) + i3]);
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

    /* JADX WARN: Code restructure failed: missing block: B:13:0x0059, code lost:
    
        if (((r11 & ((r11 ^ (-1)) << 6)) & (-9187201950435737472L)) != 0) goto L16;
     */
    /* JADX WARN: Code restructure failed: missing block: B:19:?, code lost:
    
        return;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void A09(Object obj) {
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
                        A07(iA01);
                        return;
                    }
                    return;
                }
                j3 = j2 - 1;
            }
            i += 8;
            i5 = i6 + i;
        }
    }

    public final void A0A(Object obj) {
        this.A03[A01(obj)] = obj;
    }

    public final boolean A0B(Iterable iterable) {
        int i = this.A01;
        Iterator it = iterable.iterator();
        while (it.hasNext()) {
            A0A(it.next());
        }
        return i != this.A01;
    }

    @NeverInline
    public final boolean A0C(Object obj) {
        int i = this.A01;
        this.A03[A01(obj)] = obj;
        return this.A01 != i;
    }

    public final boolean A0D(Object obj) {
        int iA03 = AnonymousClass001.A03(obj) * (-862048943);
        int i = iA03 ^ (iA03 << 16);
        int i2 = i & StringTreeSet.OFFSET_BASE_ENCODING;
        int i3 = super.A00;
        int i4 = (i >>> 7) & i3;
        int i5 = 0;
        while (true) {
            long jA06 = C18Q.A06(this.A02, i4);
            long j = (i2 * 72340172838076673L) ^ jA06;
            for (long j2 = (j ^ (-1)) & (j - 72340172838076673L) & (-9187201950435737472L); j2 != 0; j2 &= j2 - 1) {
                int iA01 = C18Q.A01(j2, i4, i3);
                if (C24750yX.areEqual(this.A03[iA01], obj)) {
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

    public C2JQ() {
        this(6);
    }
}
