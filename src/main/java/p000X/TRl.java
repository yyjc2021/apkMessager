package p000X;

/* loaded from: classes11.dex */
public final class TRl {
    public static final TGa[] A01 = new TGa[0];
    public final TM4 A00 = new TM4();

    /* JADX WARN: Removed duplicated region for block: B:56:0x00c0  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x00d8  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static C59559TsO A00(C59559TsO c59559TsO) throws SSY {
        int[] iArr;
        int length;
        int[] iArr2;
        int[] iArr3;
        int i;
        int i2;
        int i3;
        int i4;
        int i5;
        int i6 = 0;
        while (true) {
            iArr = c59559TsO.A03;
            length = iArr.length;
            if (i6 >= length || iArr[i6] != 0) {
                break;
            }
            i6++;
        }
        if (i6 == length) {
            iArr2 = null;
        } else {
            int i7 = c59559TsO.A01;
            int i8 = i6 / i7;
            int i9 = (i6 % i7) << 5;
            int i10 = iArr[i6];
            int i11 = 0;
            while ((i10 << (31 - i11)) == 0) {
                i11++;
            }
            iArr2 = new int[]{i9 + i11, i8};
        }
        int i12 = length - 1;
        while (true) {
            if (i12 < 0) {
                iArr3 = null;
                break;
            }
            int i13 = iArr[i12];
            if (i13 == 0) {
                i12--;
            } else {
                int i14 = c59559TsO.A01;
                int i15 = i12 / i14;
                int i16 = (i12 % i14) << 5;
                int i17 = 31;
                while ((i13 >>> i17) == 0) {
                    i17--;
                }
                iArr3 = new int[]{i16 + i17, i15};
            }
        }
        if (iArr2 != null && iArr3 != null) {
            int i18 = c59559TsO.A00;
            int i19 = c59559TsO.A02;
            int i20 = iArr2[0];
            boolean z = true;
            int i21 = iArr2[1];
            int i22 = 0;
            while (i20 < i19 && i21 < i18) {
                if (z != c59559TsO.A03(i20, i21)) {
                    i22++;
                    if (i22 == 5) {
                        break;
                    }
                    z = !z;
                }
                i20++;
                i21++;
            }
            if (i20 != i19 && i21 != i18) {
                float f = (i20 - i20) / 7.0f;
                int i23 = iArr3[1];
                int i24 = iArr3[0];
                if (i20 < i24 && i21 < i23 && ((i = i23 - i21) == i24 - i20 || (i24 = i + i20) < i19)) {
                    int iA03 = AbstractC50863Ofy.A03((i24 - i20) + 1, f);
                    int iA032 = AbstractC50863Ofy.A03(i + 1, f);
                    if (iA03 > 0 && iA032 > 0 && iA032 == iA03) {
                        int i25 = (int) (f / 2.0f);
                        int i26 = i21 + i25;
                        int i27 = i20 + i25;
                        int i28 = (((int) ((iA03 - 1) * f)) + i27) - i24;
                        if (i28 <= 0) {
                            i2 = (((int) ((iA032 - 1) * f)) + i26) - i23;
                            if (i2 > 0) {
                                if (i2 <= i25) {
                                    i26 -= i2;
                                }
                            }
                            C59559TsO c59559TsO2 = new C59559TsO(iA03, iA032);
                            i3 = 0;
                            do {
                                i4 = ((int) (i3 * f)) + i26;
                                i5 = 0;
                                do {
                                    if (c59559TsO.A03(((int) (i5 * f)) + i27, i4)) {
                                        c59559TsO2.A01(i5, i3);
                                    }
                                    i5++;
                                } while (i5 < iA03);
                                i3++;
                            } while (i3 < iA032);
                            return c59559TsO2;
                        }
                        if (i28 <= i25) {
                            i27 -= i28;
                            i2 = (((int) ((iA032 - 1) * f)) + i26) - i23;
                            if (i2 > 0) {
                            }
                            C59559TsO c59559TsO22 = new C59559TsO(iA03, iA032);
                            i3 = 0;
                            do {
                                i4 = ((int) (i3 * f)) + i26;
                                i5 = 0;
                                do {
                                    if (c59559TsO.A03(((int) (i5 * f)) + i27, i4)) {
                                    }
                                    i5++;
                                } while (i5 < iA03);
                                i3++;
                            } while (i3 < iA032);
                            return c59559TsO22;
                        }
                    }
                }
            }
        }
        throw SSY.A00;
    }
}
