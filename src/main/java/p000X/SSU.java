package p000X;

import java.lang.reflect.Array;

/* loaded from: classes11.dex */
public final class SSU extends AbstractC57114Seh {
    public static final byte[] A03 = new byte[0];
    public C59559TsO A00;
    public byte[] A01;
    public int[] A02;

    public C59559TsO A00() throws SSY {
        C59559TsO c59559TsO;
        int[] iArr;
        int i;
        int i2;
        C59559TsO c59559TsO2 = this.A00;
        if (c59559TsO2 != null) {
            return c59559TsO2;
        }
        Sl6 sl6 = super.A00;
        int i3 = sl6.A01;
        int i4 = sl6.A00;
        if (i3 < 40 || i4 < 40) {
            c59559TsO = new C59559TsO(i3, i4);
            if (this.A01.length < i3) {
                this.A01 = new byte[i3];
            }
            int i5 = 0;
            do {
                iArr = this.A02;
                iArr[i5] = 0;
                i5++;
            } while (i5 < 32);
            for (int i6 = 1; i6 < 5; i6++) {
                byte[] bArrA01 = sl6.A01(this.A01, (i4 * i6) / 5);
                int i7 = (i3 << 2) / 5;
                for (int i8 = i3 / 5; i8 < i7; i8++) {
                    AbstractC56224RyX.A1N(iArr, (bArrA01[i8] & 255) >> 3);
                }
            }
            int length = iArr.length;
            int i9 = 0;
            int i10 = 0;
            int i11 = 0;
            for (int i12 = 0; i12 < length; i12++) {
                int i13 = iArr[i12];
                if (i13 > i9) {
                    i11 = i12;
                    i9 = i13;
                }
                if (i13 > i10) {
                    i10 = i13;
                }
            }
            int i14 = 0;
            int i15 = 0;
            for (int i16 = 0; i16 < length; i16++) {
                int i17 = i16 - i11;
                int i18 = iArr[i16] * i17 * i17;
                if (i18 > i15) {
                    i14 = i16;
                    i15 = i18;
                }
            }
            if (i11 <= i14) {
                int i19 = i11;
                i11 = i14;
                i14 = i19;
            }
            if (i11 - i14 <= length / 16) {
                throw SSY.A00;
            }
            int i20 = i11 - 1;
            int i21 = -1;
            for (int i22 = i20; i22 > i14; i22--) {
                int i23 = i22 - i14;
                int i24 = i23 * i23 * (i11 - i22) * (i10 - iArr[i22]);
                if (i24 > i21) {
                    i20 = i22;
                    i21 = i24;
                }
            }
            int i25 = i20 << 3;
            byte[] bArrA00 = sl6.A00();
            for (int i26 = 0; i26 < i4; i26++) {
                int i27 = i26 * i3;
                for (int i28 = 0; i28 < i3; i28++) {
                    if ((bArrA00[i27 + i28] & 255) < i25) {
                        c59559TsO.A01(i28, i26);
                    }
                }
            }
        } else {
            byte[] bArrA002 = sl6.A00();
            int i29 = i3 >> 3;
            if ((i3 & 7) != 0) {
                i29++;
            }
            int i30 = i4 >> 3;
            if ((i4 & 7) != 0) {
                i30++;
            }
            int i31 = i4 - 8;
            int i32 = i3 - 8;
            int[][] iArr2 = (int[][]) Array.newInstance((Class<?>) Integer.TYPE, i30, i29);
            for (int i33 = 0; i33 < i30; i33++) {
                int i34 = i33 << 3;
                if (i34 > i31) {
                    i34 = i31;
                }
                for (int i35 = 0; i35 < i29; i35++) {
                    int i36 = i35 << 3;
                    if (i36 > i32) {
                        i36 = i32;
                    }
                    int i37 = (i34 * i3) + i36;
                    int i38 = 255;
                    int i39 = 0;
                    int i40 = 0;
                    int i41 = 0;
                    do {
                        int i42 = 0;
                        do {
                            int i43 = bArrA002[i37 + i42] & 255;
                            i40 += i43;
                            if (i43 < i38) {
                                i38 = i43;
                            }
                            if (i43 > i41) {
                                i41 = i43;
                            }
                            i42++;
                        } while (i42 < 8);
                        i2 = i41 - i38;
                        if (i2 > 24) {
                            while (true) {
                                i39++;
                                i37 += i3;
                                if (i39 >= 8) {
                                    break;
                                }
                                int i44 = 0;
                                do {
                                    i40 += bArrA002[i37 + i44] & 255;
                                    i44++;
                                } while (i44 < 8);
                            }
                        }
                        i39++;
                        i37 += i3;
                    } while (i39 < 8);
                    int i45 = i40 >> 6;
                    if (i2 <= 24) {
                        i45 = i38 / 2;
                        if (i33 > 0 && i35 > 0) {
                            int[] iArr3 = iArr2[i33 - 1];
                            int i46 = i35 - 1;
                            int i47 = ((iArr3[i35] + (iArr2[i33][i46] * 2)) + iArr3[i46]) / 4;
                            if (i38 < i47) {
                                i45 = i47;
                            }
                        }
                    }
                    iArr2[i33][i35] = i45;
                }
            }
            c59559TsO = new C59559TsO(i3, i4);
            for (int i48 = 0; i48 < i30; i48++) {
                int i49 = i48 << 3;
                if (i49 > i31) {
                    i49 = i31;
                }
                int i50 = i30 - 3;
                if (i48 < 2) {
                    i = 2;
                } else {
                    i = i48;
                    if (i48 > i50) {
                        i = i50;
                    }
                }
                for (int i51 = 0; i51 < i29; i51++) {
                    int i52 = i51 << 3;
                    if (i52 > i32) {
                        i52 = i32;
                    }
                    int i53 = i29 - 3;
                    if (i51 < 2) {
                        i53 = 2;
                    } else if (i51 <= i53) {
                        i53 = i51;
                    }
                    int i54 = -2;
                    int i55 = 0;
                    do {
                        int[] iArr4 = iArr2[i + i54];
                        i55 += iArr4[i53 - 2] + iArr4[i53 - 1] + iArr4[i53] + iArr4[i53 + 1] + iArr4[i53 + 2];
                        i54++;
                    } while (i54 <= 2);
                    int i56 = i55 / 25;
                    int i57 = (i49 * i3) + i52;
                    int i58 = 0;
                    while (i58 < 8) {
                        int i59 = 0;
                        do {
                            if ((bArrA002[i57 + i59] & 255) <= i56) {
                                c59559TsO.A01(i52 + i59, i49 + i58);
                            }
                            i59++;
                        } while (i59 < 8);
                        i58++;
                        i57 += i3;
                    }
                }
            }
        }
        this.A00 = c59559TsO;
        return c59559TsO;
    }
}
