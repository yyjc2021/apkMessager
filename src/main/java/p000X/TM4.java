package p000X;

import com.facebook.common.dextricks.StringTreeSet;
import java.io.UnsupportedEncodingException;
import java.util.ArrayList;
import java.util.Map;
import redex.C$StoreFenceHelper;

/* loaded from: classes11.dex */
public final class TM4 {
    public final C57115Sei A00;

    public TM4() {
        TNF tnf = TNF.A0E;
        C57115Sei c57115Sei = new C57115Sei();
        c57115Sei.A00 = tnf;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        this.A00 = c57115Sei;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Removed duplicated region for block: B:206:0x0445  */
    /* JADX WARN: Removed duplicated region for block: B:214:0x0460  */
    /* JADX WARN: Removed duplicated region for block: B:217:0x0479  */
    /* JADX WARN: Removed duplicated region for block: B:264:0x04e1  */
    /* JADX WARN: Removed duplicated region for block: B:284:0x0515 A[PHI: r24
      0x0515: PHI (r24v8 int) = (r24v3 int), (r24v7 int), (r24v3 int) binds: [B:274:0x04f7, B:282:0x050f, B:224:0x0489] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:294:0x052a  */
    /* JADX WARN: Removed duplicated region for block: B:303:0x053a  */
    /* JADX WARN: Removed duplicated region for block: B:305:0x053e  */
    /* JADX WARN: Removed duplicated region for block: B:306:0x053f  */
    /* JADX WARN: Removed duplicated region for block: B:554:0x0519 A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private C57194SiQ A00(TFv tFv, Map map) throws C56844SYh, SSZ, SSX {
        int iA01;
        SX0 sx0;
        int iA012;
        int i;
        int i2;
        int iA013;
        int iA014;
        String strName;
        boolean z;
        boolean z2;
        boolean z3;
        int i3;
        String string;
        int length;
        int[] iArr;
        TWD twdA02 = tFv.A02();
        Integer num = tFv.A01().A01;
        TSD tsdA01 = tFv.A01();
        TWD twdA022 = tFv.A02();
        EnumC56726STj enumC56726STj = EnumC56726STj.values()[tsdA01.A00];
        C59559TsO c59559TsO = tFv.A00;
        int i4 = c59559TsO.A00;
        for (int i5 = 0; i5 < i4; i5++) {
            for (int i6 = 0; i6 < i4; i6++) {
                if (enumC56726STj.A00(i5, i6)) {
                    c59559TsO.A00(i6, i5);
                }
            }
        }
        int i7 = twdA022.A01;
        int i8 = (i7 * 4) + 17;
        C59559TsO c59559TsO2 = new C59559TsO(i8, i8);
        c59559TsO2.A02(0, 0, 9, 9);
        int i9 = i8 - 8;
        c59559TsO2.A02(i9, 0, 8, 9);
        c59559TsO2.A02(0, i9, 9, 8);
        int[] iArr2 = twdA022.A02;
        int length2 = iArr2.length;
        for (int i10 = 0; i10 < length2; i10++) {
            int i11 = iArr2[i10] - 2;
            for (int i12 = 0; i12 < length2; i12++) {
                if ((i10 != 0 || (i12 != 0 && i12 != length2 - 1)) && (i10 != length2 - 1 || i12 != 0)) {
                    c59559TsO2.A02(iArr2[i12] - 2, i11, 5, 5);
                }
            }
        }
        int i13 = i8 - 17;
        c59559TsO2.A02(6, 9, 1, i13);
        c59559TsO2.A02(9, 6, i13, 1);
        if (i7 > 6) {
            int i14 = i8 - 11;
            c59559TsO2.A02(i14, 0, 3, 6);
            c59559TsO2.A02(0, i14, 6, 3);
        }
        int i15 = twdA022.A00;
        byte[] bArr = new byte[i15];
        int i16 = i4 - 1;
        boolean z4 = true;
        int i17 = 0;
        int i18 = 0;
        int i19 = 0;
        while (i16 > 0) {
            if (i16 == 6) {
                i16 = 5;
            }
            for (int i20 = 0; i20 < i4; i20++) {
                int i21 = i20;
                if (z4) {
                    i21 = i16 - i20;
                }
                int i22 = 0;
                do {
                    if (!c59559TsO2.A03(i16 - i22, i21)) {
                        i18++;
                        i19 <<= 1;
                        if (c59559TsO.A03(i16 - i22, i21)) {
                            i19 |= 1;
                        }
                        if (i18 == 8) {
                            bArr[i17] = (byte) i19;
                            i17++;
                            i18 = 0;
                            i19 = 0;
                        }
                    }
                    i22++;
                } while (i22 < 2);
            }
            z4 = !z4;
            i16 -= 2;
        }
        if (i17 != i15) {
            throw SSZ.A00();
        }
        if (i15 != twdA02.A00) {
            throw new IllegalArgumentException();
        }
        TCI tci = twdA02.A03[num.intValue()];
        TCH[] tchArr = tci.A01;
        int i23 = 0;
        for (TCH tch : tchArr) {
            i23 += tch.A00;
        }
        Sfw[] sfwArr = new Sfw[i23];
        int i24 = 0;
        for (TCH tch2 : tchArr) {
            int i25 = 0;
            while (i25 < tch2.A00) {
                int i26 = tch2.A01;
                byte[] bArr2 = new byte[tci.A00 + i26];
                Sfw sfw = new Sfw();
                sfw.A00 = i26;
                sfw.A01 = bArr2;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                sfwArr[i24] = sfw;
                i25++;
                i24++;
            }
        }
        int length3 = sfwArr[0].A01.length;
        int i27 = i23 - 1;
        while (i27 >= 0 && sfwArr[i27].A01.length != length3) {
            i27--;
        }
        int i28 = i27 + 1;
        int i29 = length3 - tci.A00;
        int i30 = 0;
        for (int i31 = 0; i31 < i29; i31++) {
            int i32 = 0;
            while (i32 < i24) {
                sfwArr[i32].A01[i31] = bArr[i30];
                i32++;
                i30++;
            }
        }
        int i33 = i28;
        while (i33 < i24) {
            sfwArr[i33].A01[i29] = bArr[i30];
            i33++;
            i30++;
        }
        while (i29 < length3) {
            int i34 = 0;
            while (i34 < i24) {
                int i35 = i29 + 1;
                if (i34 < i28) {
                    i35 = i29;
                }
                sfwArr[i34].A01[i35] = bArr[i30];
                i34++;
                i30++;
            }
            i29++;
        }
        int i36 = 0;
        for (int i37 = 0; i37 < i23; i37++) {
            i36 += sfwArr[i37].A00;
        }
        byte[] bArr3 = new byte[i36];
        int i38 = 0;
        for (int i39 = 0; i39 < i23; i39++) {
            Sfw sfw2 = sfwArr[i39];
            byte[] bArr4 = sfw2.A01;
            int i40 = sfw2.A00;
            int length4 = bArr4.length;
            int[] iArr3 = new int[length4];
            for (int i41 = 0; i41 < length4; i41++) {
                iArr3[i41] = bArr4[i41] & 255;
            }
            try {
                C57115Sei c57115Sei = this.A00;
                int i42 = length4 - i40;
                TNF tnf = c57115Sei.A00;
                THJ thj = new THJ(tnf, iArr3);
                int[] iArr4 = new int[i42];
                boolean z5 = true;
                for (int i43 = 0; i43 < i42; i43++) {
                    int iA00 = thj.A00(tnf.A04[tnf.A00 + i43]);
                    iArr4[(i42 - 1) - i43] = iA00;
                    if (iA00 != 0) {
                        z5 = false;
                    }
                }
                if (!z5) {
                    THJ thj2 = new THJ(tnf, iArr4);
                    THJ thjA02 = tnf.A02(i42, 1);
                    THJ thjA03 = thj2;
                    if (thjA02.A01.length - 1 < thj2.A01.length - 1) {
                        thjA03 = thjA02;
                        thjA02 = thj2;
                    }
                    TNF tnf2 = c57115Sei.A00;
                    THJ thj3 = tnf2.A03;
                    THJ thj4 = thj3;
                    THJ thjA032 = tnf2.A02;
                    do {
                        THJ thj5 = thjA03;
                        thjA03 = thjA02;
                        thjA02 = thj5;
                        THJ thj6 = thj4;
                        thj4 = thjA032;
                        int[] iArr5 = thj5.A01;
                        length = iArr5.length - 1;
                        if (length < i42 / 2) {
                            int i44 = thjA032.A01[r7.length - 1];
                            if (i44 == 0) {
                                throw new C56844SYh("sigmaTilde(0) was zero");
                            }
                            int iA002 = tnf2.A00(i44);
                            THJ[] thjArr = {thjA032.A01(iA002), thj5.A01(iA002)};
                            THJ thj7 = thjArr[0];
                            THJ thj8 = thjArr[1];
                            int[] iArr6 = thj7.A01;
                            int length5 = iArr6.length - 1;
                            int i45 = 0;
                            int i46 = 1;
                            if (length5 == 1) {
                                iArr = new int[]{iArr6[0]};
                            } else {
                                iArr = new int[length5];
                                while (true) {
                                    TNF tnf3 = c57115Sei.A00;
                                    if (i46 >= tnf3.A01 || i45 >= length5) {
                                        break;
                                    }
                                    if (thj7.A00(i46) == 0) {
                                        iArr[i45] = tnf3.A00(i46);
                                        i45++;
                                    }
                                    i46++;
                                }
                                if (i45 != length5) {
                                    throw new C56844SYh("Error locator degree does not match number of roots");
                                }
                            }
                            int length6 = iArr.length;
                            int[] iArr7 = new int[length6];
                            for (int i47 = 0; i47 < length6; i47++) {
                                TNF tnf4 = c57115Sei.A00;
                                int iA003 = tnf4.A00(iArr[i47]);
                                int iA015 = 1;
                                for (int i48 = 0; i48 < length6; i48++) {
                                    if (i47 != i48) {
                                        int iA016 = tnf4.A01(iArr[i48], iA003);
                                        int i49 = iA016 & (-2);
                                        if ((iA016 & 1) == 0) {
                                            i49 = iA016 | 1;
                                        }
                                        iA015 = tnf4.A01(iA015, i49);
                                    }
                                }
                                iArr7[i47] = tnf4.A01(thj8.A00(iA003), tnf4.A00(iA015));
                                if (tnf4.A00 != 0) {
                                    iArr7[i47] = tnf4.A01(iArr7[i47], iA003);
                                }
                            }
                            for (int i50 = 0; i50 < length6; i50++) {
                                int i51 = length4 - 1;
                                int i52 = iArr[i50];
                                if (i52 == 0) {
                                    throw new IllegalArgumentException();
                                }
                                int i53 = i51 - tnf.A05[i52];
                                if (i53 < 0) {
                                    throw new C56844SYh("Bad error location");
                                }
                                iArr3[i53] = iArr3[i53] ^ iArr7[i50];
                            }
                        } else {
                            if (iArr5[0] == 0) {
                                throw new C56844SYh("r_{i-1} was zero");
                            }
                            THJ thjA033 = thj3;
                            int iA004 = tnf2.A00(iArr5[length - length]);
                            while (thjA03.A01.length - 1 >= length && thjA03.A01[0] != 0) {
                                int[] iArr8 = thjA03.A01;
                                int length7 = iArr8.length - 1;
                                int i54 = length7 - length;
                                int iA017 = tnf2.A01(iArr8[length7 - length7], iA004);
                                thjA033 = thjA033.A03(tnf2.A02(i54, iA017));
                                thjA03 = thjA03.A03(thj5.A02(i54, iA017));
                            }
                            thjA032 = thjA033.A04(thjA032).A03(thj6);
                        }
                    } while (thjA03.A01.length - 1 < length);
                    throw AnonymousClass001.A0P("Division algorithm failed to reduce polynomial?");
                }
                for (int i55 = 0; i55 < i40; i55++) {
                    bArr4[i55] = (byte) iArr3[i55];
                }
                int i56 = 0;
                while (i56 < i40) {
                    bArr3[i38] = bArr4[i56];
                    i56++;
                    i38++;
                }
            } catch (C56844SYh unused) {
                if (AbstractC56851SYq.A00) {
                    throw new SSX();
                }
                throw SSX.A00;
            }
        }
        C57290SkU c57290SkU = new C57290SkU();
        c57290SkU.A02 = bArr3;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        StringBuilder sbA0l = AnonymousClass001.A0l(50);
        ArrayList arrayListA0u = AnonymousClass001.A0u(1);
        SX8 sx8 = null;
        int iA018 = -1;
        int iA019 = -1;
        boolean z6 = false;
        do {
            try {
                if (c57290SkU.A00() < 4 || (iA01 = c57290SkU.A01(4)) == 0) {
                    sx0 = SX0.A0A;
                } else if (iA01 == 1) {
                    sx0 = SX0.A08;
                } else if (iA01 == 2) {
                    sx0 = SX0.A01;
                } else if (iA01 == 3) {
                    sx0 = SX0.A09;
                } else if (iA01 == 4) {
                    sx0 = SX0.A02;
                } else if (iA01 == 5) {
                    sx0 = SX0.A04;
                } else if (iA01 == 7) {
                    sx0 = SX0.A03;
                } else if (iA01 == 8) {
                    sx0 = SX0.A07;
                } else if (iA01 == 9) {
                    sx0 = SX0.A05;
                } else {
                    if (iA01 != 13) {
                        throw new IllegalArgumentException();
                    }
                    sx0 = SX0.A06;
                }
                int iOrdinal = sx0.ordinal();
                switch (iOrdinal) {
                    case 0:
                        break;
                    case 1:
                    case 2:
                    case 4:
                    case 6:
                    default:
                        int iA0110 = c57290SkU.A01(sx0.A00(twdA02));
                        if (iOrdinal == 1) {
                            while (true) {
                                if (iA0110 >= 3) {
                                    if (c57290SkU.A00() >= 10 && (iA014 = c57290SkU.A01(10)) < 1000) {
                                        sbA0l.append(TKE.A00(iA014 / 100));
                                        sbA0l.append(TKE.A00((iA014 / 10) % 10));
                                        sbA0l.append(TKE.A00(iA014 % 10));
                                        iA0110 -= 3;
                                    }
                                } else if (iA0110 == 2) {
                                    if (c57290SkU.A00() >= 7 && (iA013 = c57290SkU.A01(7)) < 100) {
                                        sbA0l.append(TKE.A00(iA013 / 10));
                                        int iA0111 = iA013 % 10;
                                        sbA0l.append(TKE.A00(iA0111));
                                    }
                                } else if (iA0110 == 1) {
                                    if (c57290SkU.A00() >= 4 && (iA0111 = c57290SkU.A01(4)) < 10) {
                                        sbA0l.append(TKE.A00(iA0111));
                                    }
                                }
                            }
                            throw SSZ.A00();
                        }
                        if (iOrdinal == 2) {
                            while (true) {
                                if (iA0110 <= 1) {
                                    if (iA0110 == 1) {
                                        if (c57290SkU.A00() >= 6) {
                                            sbA0l.append(TKE.A00(c57290SkU.A01(6)));
                                        }
                                    }
                                    if (z6) {
                                        for (int length8 = sbA0l.length(); length8 < sbA0l.length(); length8++) {
                                            if (sbA0l.charAt(length8) == '%') {
                                                if (length8 >= sbA0l.length() - 1 || sbA0l.charAt(length8 + 1) != '%') {
                                                    sbA0l.setCharAt(length8, (char) 29);
                                                } else {
                                                    sbA0l.deleteCharAt(length8 + 1);
                                                }
                                            }
                                        }
                                    }
                                } else if (c57290SkU.A00() >= 11) {
                                    int iA0112 = c57290SkU.A01(11);
                                    sbA0l.append(TKE.A00(iA0112 / 45));
                                    sbA0l.append(TKE.A00(iA0112 % 45));
                                    iA0110 -= 2;
                                }
                            }
                            throw SSZ.A00();
                        }
                        if (iOrdinal != 4) {
                            if (iOrdinal != 6) {
                                throw SSZ.A00();
                            }
                            if (iA0110 * 13 > c57290SkU.A00()) {
                                throw SSZ.A00();
                            }
                            byte[] bArr5 = new byte[iA0110 * 2];
                            int i57 = 0;
                            while (iA0110 > 0) {
                                int iA0113 = c57290SkU.A01(13);
                                int i58 = (iA0113 % 192) | ((iA0113 / 192) << 8);
                                int i59 = 49472;
                                if (i58 < 7936) {
                                    i59 = 33088;
                                }
                                int i60 = i58 + i59;
                                bArr5[i57] = (byte) (i60 >> 8);
                                bArr5[i57 + 1] = (byte) i60;
                                i57 += 2;
                                iA0110--;
                            }
                            try {
                                sbA0l.append(new String(bArr5, "SJIS"));
                            } catch (UnsupportedEncodingException unused2) {
                                throw SSZ.A00();
                            }
                        } else {
                            if ((iA0110 << 3) > c57290SkU.A00()) {
                                throw SSZ.A00();
                            }
                            byte[] bArr6 = new byte[iA0110];
                            for (int i61 = 0; i61 < iA0110; i61++) {
                                bArr6[i61] = (byte) c57290SkU.A01(8);
                            }
                            if (sx8 == null) {
                                boolean z7 = T99.A01;
                                if (map != null) {
                                    EnumC56743SUb enumC56743SUb = EnumC56743SUb.A01;
                                    if (map.containsKey(enumC56743SUb)) {
                                        string = map.get(enumC56743SUb).toString();
                                    } else {
                                        boolean z8 = true;
                                        int i62 = 0;
                                        if (iA0110 > 3 && bArr6[0] == -17 && bArr6[1] == -69) {
                                            z = true;
                                            if (bArr6[2] != -65) {
                                            }
                                            int i63 = 0;
                                            z2 = true;
                                            z3 = true;
                                            i3 = 0;
                                            int i64 = 0;
                                            char c = 0;
                                            int i65 = 0;
                                            int i66 = 0;
                                            int i67 = 0;
                                            int i68 = 0;
                                            int i69 = 0;
                                            int i70 = 0;
                                            int i71 = 0;
                                            while (true) {
                                                if (i3 < iA0110) {
                                                }
                                                i3++;
                                            }
                                            string = "UTF8";
                                            if (z3) {
                                                strName = "SJIS";
                                                if (z2) {
                                                    if (z8) {
                                                    }
                                                }
                                            }
                                        } else {
                                            z = false;
                                            int i632 = 0;
                                            z2 = true;
                                            z3 = true;
                                            i3 = 0;
                                            int i642 = 0;
                                            char c2 = 0;
                                            int i652 = 0;
                                            int i662 = 0;
                                            int i672 = 0;
                                            int i682 = 0;
                                            int i692 = 0;
                                            int i702 = 0;
                                            int i712 = 0;
                                            while (true) {
                                                if (i3 < iA0110) {
                                                    if (z3 && i642 > 0) {
                                                        z3 = false;
                                                    }
                                                    if (z2 && c2 > 0) {
                                                        z2 = false;
                                                    }
                                                } else if (z8 || z2 || z3) {
                                                    int i72 = bArr6[i3] & 255;
                                                    if (z3) {
                                                        int i73 = i72 & 128;
                                                        if (i642 > 0) {
                                                            if (i73 != 0) {
                                                                i642--;
                                                            } else {
                                                                z3 = false;
                                                            }
                                                        } else if (i73 != 0) {
                                                            if ((i72 & 64) != 0) {
                                                                i642++;
                                                                if ((i72 & 32) == 0) {
                                                                    i652++;
                                                                } else {
                                                                    i642++;
                                                                    if ((i72 & 16) == 0) {
                                                                        i662++;
                                                                    } else {
                                                                        i642++;
                                                                        if ((i72 & 8) == 0) {
                                                                            i672++;
                                                                        }
                                                                    }
                                                                }
                                                            }
                                                        }
                                                    }
                                                    if (z8 && i72 > 127) {
                                                        if (i72 < 160) {
                                                            z8 = false;
                                                        } else if (i72 < 192 || i72 == 215 || i72 == 247) {
                                                            i692++;
                                                        }
                                                    }
                                                    if (z2) {
                                                        if (c2 > 0) {
                                                            if (i72 < 64 || i72 == 127 || i72 > 252) {
                                                                z2 = false;
                                                            } else {
                                                                c2 = 0;
                                                            }
                                                        } else if (i72 != 128 && i72 != 160 && i72 <= 239) {
                                                            if (i72 <= 160) {
                                                                if (i72 <= 127) {
                                                                    i702 = 0;
                                                                }
                                                                i712 = 0;
                                                            } else if (i72 < 224) {
                                                                i632++;
                                                                i712++;
                                                                if (i712 > i682) {
                                                                    i682 = i712;
                                                                }
                                                                i702 = 0;
                                                            }
                                                            c2 = 1;
                                                            i702++;
                                                            if (i702 > i62) {
                                                                i62 = i702;
                                                            }
                                                            i712 = 0;
                                                        }
                                                    }
                                                    i3++;
                                                }
                                            }
                                            string = "UTF8";
                                            if (z3 || (!z && i652 + i662 + i672 <= 0)) {
                                                strName = "SJIS";
                                                if (z2 || (!T99.A01 && i682 < 3 && i62 < 3)) {
                                                    if (z8) {
                                                        if (!z2) {
                                                            if (!z3) {
                                                                string = T99.A00;
                                                            }
                                                        }
                                                    } else if (!z2 || ((i682 != 2 || i632 != 2) && i692 * 10 < iA0110)) {
                                                        strName = "ISO8859_1";
                                                    }
                                                }
                                            }
                                        }
                                    }
                                    strName = string;
                                }
                            } else {
                                strName = sx8.name();
                            }
                            try {
                                sbA0l.append(new String(bArr6, strName));
                                arrayListA0u.add(bArr6);
                            } catch (UnsupportedEncodingException unused3) {
                                throw SSZ.A00();
                            }
                        }
                        break;
                    case 3:
                        if (c57290SkU.A00() < 16) {
                            throw SSZ.A00();
                        }
                        iA018 = c57290SkU.A01(8);
                        iA019 = c57290SkU.A01(8);
                        break;
                    case 5:
                        int iA0114 = c57290SkU.A01(8);
                        if ((iA0114 & 128) == 0) {
                            i2 = iA0114 & StringTreeSet.OFFSET_BASE_ENCODING;
                        } else {
                            if ((iA0114 & 192) == 128) {
                                iA012 = c57290SkU.A01(8);
                                i = (iA0114 & 63) << 8;
                            } else {
                                if ((iA0114 & 224) != 192) {
                                    throw SSZ.A00();
                                }
                                iA012 = c57290SkU.A01(16);
                                i = (iA0114 & 31) << 16;
                            }
                            i2 = iA012 | i;
                        }
                        if (i2 < 0 || i2 >= 900) {
                            throw SSZ.A00();
                        }
                        sx8 = (SX8) AbstractC93744aC.A0h(SX8.A01, i2);
                        if (sx8 == null) {
                            throw SSZ.A00();
                        }
                        break;
                    case 7:
                    case 8:
                        z6 = true;
                        break;
                    case 9:
                        int iA0115 = c57290SkU.A01(4);
                        int iA0116 = c57290SkU.A01(sx0.A00(twdA02));
                        if (iA0115 == 1) {
                            if (iA0116 * 13 > c57290SkU.A00()) {
                                throw SSZ.A00();
                            }
                            byte[] bArr7 = new byte[iA0116 * 2];
                            int i74 = 0;
                            while (iA0116 > 0) {
                                int iA0117 = c57290SkU.A01(13);
                                int i75 = (iA0117 % 96) | ((iA0117 / 96) << 8);
                                int i76 = 42657;
                                if (i75 < 959) {
                                    i76 = 41377;
                                }
                                int i77 = i75 + i76;
                                bArr7[i74] = (byte) (i77 >> 8);
                                bArr7[i74 + 1] = (byte) i77;
                                i74 += 2;
                                iA0116--;
                            }
                            try {
                                sbA0l.append(new String(bArr7, "GB2312"));
                            } catch (UnsupportedEncodingException unused4) {
                                throw SSZ.A00();
                            }
                        }
                        break;
                }
            } catch (IllegalArgumentException unused5) {
                throw SSZ.A00();
            }
        } while (sx0 != SX0.A0A);
        String string2 = sbA0l.toString();
        if (arrayListA0u.isEmpty()) {
            arrayListA0u = null;
        }
        String strA00 = TKF.A00(num);
        C57194SiQ c57194SiQ = new C57194SiQ();
        c57194SiQ.A06 = bArr3;
        c57194SiQ.A04 = string2;
        c57194SiQ.A05 = arrayListA0u;
        c57194SiQ.A03 = strA00;
        c57194SiQ.A00 = iA019;
        c57194SiQ.A01 = iA018;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c57194SiQ;
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x0024 A[Catch: SSX | SSZ -> 0x0088, TryCatch #2 {SSX | SSZ -> 0x0088, blocks: (B:13:0x0020, B:15:0x0024, B:19:0x0038, B:21:0x003e, B:22:0x0041, B:23:0x0044, B:24:0x0047, B:25:0x0055, B:27:0x005b, B:28:0x005d, B:30:0x0061, B:32:0x006b, B:33:0x0071, B:34:0x0074, B:35:0x0077, B:37:0x0085, B:37:0x0085), top: B:43:0x0020 }] */
    /* JADX WARN: Removed duplicated region for block: B:27:0x005b A[Catch: SSX | SSZ -> 0x0088, TryCatch #2 {SSX | SSZ -> 0x0088, blocks: (B:13:0x0020, B:15:0x0024, B:19:0x0038, B:21:0x003e, B:22:0x0041, B:23:0x0044, B:24:0x0047, B:25:0x0055, B:27:0x005b, B:28:0x005d, B:30:0x0061, B:32:0x006b, B:33:0x0071, B:34:0x0074, B:35:0x0077, B:37:0x0085, B:37:0x0085), top: B:43:0x0020 }] */
    /* JADX WARN: Removed duplicated region for block: B:51:0x0077 A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public C57194SiQ A01(C59559TsO c59559TsO, Map map) throws SSZ, SSX {
        SSX e;
        int i;
        C59559TsO c59559TsO2;
        TFv tFv = new TFv();
        int i2 = c59559TsO.A00;
        if (i2 < 21 || (i2 & 3) != 1) {
            throw SSZ.A00();
        }
        tFv.A00 = c59559TsO;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        SSZ ssz = null;
        try {
            return A00(tFv, map);
        } catch (SSX e2) {
            e = e2;
            try {
                if (tFv.A01 != null) {
                    EnumC56726STj enumC56726STj = EnumC56726STj.values()[tFv.A01.A00];
                    C59559TsO c59559TsO3 = tFv.A00;
                    int i3 = c59559TsO3.A00;
                    for (int i4 = 0; i4 < i3; i4++) {
                        for (int i5 = 0; i5 < i3; i5++) {
                            if (enumC56726STj.A00(i4, i5)) {
                                c59559TsO3.A00(i5, i4);
                            }
                        }
                    }
                }
                tFv.A02 = null;
                tFv.A01 = null;
                tFv.A03 = true;
                tFv.A02();
                tFv.A01();
                i = 0;
                while (true) {
                    c59559TsO2 = tFv.A00;
                    if (i < c59559TsO2.A02) {
                        C57194SiQ c57194SiQA00 = A00(tFv, map);
                        C57116Sej c57116Sej = new C57116Sej();
                        c57116Sej.A00 = true;
                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                        c57194SiQA00.A02 = c57116Sej;
                        return c57194SiQA00;
                    }
                    for (int i6 = i + 1; i6 < c59559TsO2.A00; i6++) {
                        if (c59559TsO2.A03(i, i6) != c59559TsO2.A03(i6, i)) {
                            c59559TsO2.A00(i6, i);
                            c59559TsO2.A00(i, i6);
                        }
                    }
                    i++;
                }
            } catch (SSX | SSZ unused) {
                if (ssz != null) {
                    throw ssz;
                }
                throw e;
            }
        } catch (SSZ e3) {
            e = null;
            ssz = e3;
            if (tFv.A01 != null) {
            }
            tFv.A02 = null;
            tFv.A01 = null;
            tFv.A03 = true;
            tFv.A02();
            tFv.A01();
            i = 0;
            while (true) {
                c59559TsO2 = tFv.A00;
                if (i < c59559TsO2.A02) {
                }
                i++;
            }
        }
    }
}
