package p000X;

import java.util.Iterator;
import java.util.List;
import redex.C$StoreFenceHelper;

/* loaded from: classes11.dex */
public final class TRo {
    public C59559TsO A00;
    public List A01;
    public boolean A02;
    public int[] A03;

    public static boolean A00(TRo tRo) {
        List<SSa> list = tRo.A01;
        int size = list.size();
        float fA01 = 0.0f;
        int i = 0;
        float f = 0.0f;
        for (SSa sSa : list) {
            if (sSa.A01 >= 2) {
                i++;
                f += sSa.A00;
            }
        }
        if (i < 3) {
            return false;
        }
        float f2 = f / size;
        Iterator it = list.iterator();
        while (it.hasNext()) {
            fA01 += AbstractC165607oQ.A01(((SSa) it.next()).A00, f2);
        }
        return fA01 <= f * 0.05f;
    }

    /* JADX WARN: Code restructure failed: missing block: B:19:0x0059, code lost:
    
        r16 = Float.NaN;
     */
    /* JADX WARN: Code restructure failed: missing block: B:78:0x011a, code lost:
    
        r2 = Float.NaN;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final boolean A01(TRo tRo, int[] iArr, int i, int i2) {
        int length;
        float f;
        float f2;
        List list;
        SSa sSa;
        int i3;
        int i4;
        int i5;
        int i6;
        int i7;
        int i8 = i;
        int i9 = 0;
        int i10 = iArr[0] + iArr[1];
        int i11 = iArr[2];
        int i12 = iArr[3];
        int i13 = i10 + i11 + i12 + iArr[4];
        int i14 = (int) (((i2 - r0) - i12) - (i11 / 2.0f));
        C59559TsO c59559TsO = tRo.A00;
        int i15 = c59559TsO.A00;
        int[] iArr2 = tRo.A03;
        int i16 = 0;
        while (true) {
            length = iArr2.length;
            if (i16 >= length) {
                break;
            }
            iArr2[i16] = 0;
            i16++;
        }
        int i17 = i8;
        while (true) {
            if (i17 < 0) {
                break;
            }
            if (c59559TsO.A03(i14, i17)) {
                AbstractC56224RyX.A1N(iArr2, 2);
                i17--;
            } else {
                while (!c59559TsO.A03(i14, i17) && (i7 = iArr2[1]) <= i11) {
                    iArr2[1] = i7 + 1;
                    i17--;
                    if (i17 < 0) {
                        break;
                    }
                }
                if (iArr2[1] > i11) {
                    break;
                }
                while (c59559TsO.A03(i14, i17) && (i6 = iArr2[0]) <= i11) {
                    iArr2[0] = i6 + 1;
                    i17--;
                    if (i17 < 0) {
                        break;
                    }
                }
                if (iArr2[0] > i11) {
                    break;
                }
                while (true) {
                    i8++;
                    if (i8 >= i15 || !c59559TsO.A03(i14, i8)) {
                        break;
                    }
                    AbstractC56224RyX.A1N(iArr2, 2);
                }
                if (i8 == i15) {
                    break;
                }
                while (i8 < i15 && !c59559TsO.A03(i14, i8)) {
                    int i18 = iArr2[3];
                    if (i18 >= i11) {
                        break;
                    }
                    iArr2[3] = i18 + 1;
                    i8++;
                }
                if (i8 == i15 || iArr2[3] >= i11) {
                    break;
                }
                while (i8 < i15 && c59559TsO.A03(i14, i8)) {
                    int i19 = iArr2[4];
                    if (i19 >= i11) {
                        break;
                    }
                    iArr2[4] = i19 + 1;
                    i8++;
                }
                int i20 = iArr2[4];
                if (i20 < i11) {
                    int i21 = iArr2[0] + iArr2[1];
                    int i22 = iArr2[2];
                    if (AbstractC36435HSq.A0D(i21 + i22 + iArr2[3] + i20, i13) * 5 >= i13 * 2 || !A02(iArr2)) {
                        break;
                    }
                    f = ((i8 - i20) - r15) - (i22 / 2.0f);
                }
            }
        }
        if (!Float.isNaN(f)) {
            int i23 = (int) f;
            int i24 = iArr[2];
            int i25 = c59559TsO.A02;
            for (int i26 = 0; i26 < length; i26++) {
                iArr2[i26] = 0;
            }
            int i27 = i14;
            while (true) {
                if (i27 < 0) {
                    break;
                }
                if (c59559TsO.A03(i27, i23)) {
                    AbstractC56224RyX.A1N(iArr2, 2);
                    i27--;
                } else {
                    while (!c59559TsO.A03(i27, i23) && (i5 = iArr2[1]) <= i24) {
                        iArr2[1] = i5 + 1;
                        i27--;
                        if (i27 < 0) {
                            break;
                        }
                    }
                    if (iArr2[1] > i24) {
                        break;
                    }
                    while (c59559TsO.A03(i27, i23) && (i4 = iArr2[0]) <= i24) {
                        iArr2[0] = i4 + 1;
                        i27--;
                        if (i27 < 0) {
                            break;
                        }
                    }
                    if (iArr2[0] > i24) {
                        break;
                    }
                    while (true) {
                        i14++;
                        if (i14 >= i25 || !c59559TsO.A03(i14, i23)) {
                            break;
                        }
                        AbstractC56224RyX.A1N(iArr2, 2);
                    }
                    if (i14 == i25) {
                        break;
                    }
                    while (i14 < i25 && !c59559TsO.A03(i14, i23)) {
                        int i28 = iArr2[3];
                        if (i28 >= i24) {
                            break;
                        }
                        iArr2[3] = i28 + 1;
                        i14++;
                    }
                    if (i14 == i25 || iArr2[3] >= i24) {
                        break;
                    }
                    while (i14 < i25 && c59559TsO.A03(i14, i23)) {
                        int i29 = iArr2[4];
                        if (i29 >= i24) {
                            break;
                        }
                        iArr2[4] = i29 + 1;
                        i14++;
                    }
                    int i30 = iArr2[4];
                    if (i30 < i24) {
                        int i31 = iArr2[0] + iArr2[1];
                        int i32 = iArr2[2];
                        if (AbstractC36435HSq.A0D(i31 + i32 + iArr2[3] + i30, i13) * 5 >= i13 || !A02(iArr2)) {
                            break;
                        }
                        f2 = ((i14 - i30) - r15) - (i32 / 2.0f);
                    }
                }
            }
            if (!Float.isNaN(f2)) {
                int i33 = (int) f2;
                for (int i34 = 0; i34 < length; i34++) {
                    iArr2[i34] = 0;
                }
                int i35 = 0;
                while (i23 >= i35 && i33 >= i35 && c59559TsO.A03(i33 - i35, i23 - i35)) {
                    AbstractC56224RyX.A1N(iArr2, 2);
                    i35++;
                }
                if (iArr2[2] != 0) {
                    while (i23 >= i35 && i33 >= i35 && !c59559TsO.A03(i33 - i35, i23 - i35)) {
                        AbstractC56224RyX.A1N(iArr2, 1);
                        i35++;
                    }
                    if (iArr2[1] == 0) {
                        return false;
                    }
                    while (i23 >= i35 && i33 >= i35 && c59559TsO.A03(i33 - i35, i23 - i35)) {
                        AbstractC56224RyX.A1N(iArr2, 0);
                        i35++;
                    }
                    if (iArr2[0] != 0) {
                        int i36 = 1;
                        while (i23 + i36 < i15 && i33 + i36 < i25 && c59559TsO.A03(i33 + i36, i23 + i36)) {
                            AbstractC56224RyX.A1N(iArr2, 2);
                            i36++;
                        }
                        while (true) {
                            int i37 = i23 + i36;
                            if (i37 >= i15 || (i3 = i33 + i36) >= i25 || c59559TsO.A03(i3, i37)) {
                                break;
                            }
                            AbstractC56224RyX.A1N(iArr2, 3);
                            i36++;
                        }
                        if (iArr2[3] == 0) {
                            return false;
                        }
                        while (i23 + i36 < i15 && i33 + i36 < i25 && c59559TsO.A03(i33 + i36, i23 + i36)) {
                            AbstractC56224RyX.A1N(iArr2, 4);
                            i36++;
                        }
                        int i38 = iArr2[4];
                        if (i38 != 0) {
                            int i39 = 0;
                            int i40 = 0;
                            while (true) {
                                int i41 = iArr2[i39];
                                if (i41 == 0) {
                                    break;
                                }
                                i40 += i41;
                                i39++;
                                if (i39 >= 5) {
                                    if (i40 >= 7) {
                                        float f3 = i40 / 7.0f;
                                        float f4 = f3 / 1.333f;
                                        if (AbstractC56225RyY.A02(iArr2, f3, 0) < f4 && AbstractC56225RyY.A02(iArr2, f3, 1) < f4 && AbstractC56225RyY.A02(iArr2, f3 * 3.0f, 2) < 3.0f * f4 && AbstractC56225RyY.A02(iArr2, f3, 3) < f4 && AbstractC165607oQ.A01(f3, i38) < f4) {
                                            float f5 = i13 / 7.0f;
                                            while (true) {
                                                list = tRo.A01;
                                                if (i9 >= list.size()) {
                                                    SSa sSa2 = new SSa();
                                                    ((TGa) sSa2).A00 = f2;
                                                    ((TGa) sSa2).A01 = f;
                                                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                                    sSa2.A00 = f5;
                                                    sSa2.A01 = 1;
                                                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                                    list.add(sSa2);
                                                    return true;
                                                }
                                                sSa = (SSa) list.get(i9);
                                                if (AbstractC165607oQ.A01(f, ((TGa) sSa).A01) <= f5 && AbstractC165607oQ.A01(f2, ((TGa) sSa).A00) <= f5) {
                                                    float f6 = sSa.A00;
                                                    float fA01 = AbstractC165607oQ.A01(f5, f6);
                                                    if (fA01 <= 1.0f || fA01 <= f6) {
                                                        break;
                                                    }
                                                }
                                                i9++;
                                            }
                                            int i42 = sSa.A01;
                                            int i43 = i42 + 1;
                                            float f7 = i42;
                                            float f8 = i43;
                                            float f9 = ((f7 * ((TGa) sSa).A00) + f2) / f8;
                                            float f10 = ((f7 * ((TGa) sSa).A01) + f) / f8;
                                            float f11 = ((f7 * sSa.A00) + f5) / f8;
                                            SSa sSa3 = new SSa();
                                            ((TGa) sSa3).A00 = f9;
                                            ((TGa) sSa3).A01 = f10;
                                            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                            sSa3.A00 = f11;
                                            sSa3.A01 = i43;
                                            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                            list.set(i9, sSa3);
                                            return true;
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
        return false;
    }

    public static boolean A02(int[] iArr) {
        int i = 0;
        int i2 = 0;
        while (true) {
            int i3 = iArr[i];
            if (i3 == 0) {
                break;
            }
            i2 += i3;
            i++;
            if (i >= 5) {
                if (i2 >= 7) {
                    float f = i2 / 7.0f;
                    float f2 = f / 2.0f;
                    if (AbstractC56225RyY.A02(iArr, f, 0) >= f2 || AbstractC56225RyY.A02(iArr, f, 1) >= f2 || AbstractC56225RyY.A02(iArr, f * 3.0f, 2) >= 3.0f * f2 || AbstractC56225RyY.A02(iArr, f, 3) >= f2 || AbstractC56225RyY.A02(iArr, f, 4) >= f2) {
                        break;
                    }
                    return true;
                }
            }
        }
        return false;
    }
}
