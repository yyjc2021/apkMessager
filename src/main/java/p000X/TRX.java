package p000X;

import java.io.UnsupportedEncodingException;
import java.lang.reflect.Array;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Map;
import redex.C$StoreFenceHelper;

/* loaded from: classes11.dex */
public abstract class TRX {
    public static final int[] A00 = {-1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, 36, -1, -1, -1, 37, 38, -1, -1, -1, -1, 39, 40, -1, 41, 42, 43, 0, 1, 2, 3, 4, 5, 6, 7, 8, 9, 44, -1, -1, -1, -1, -1, -1, 10, 11, 12, 13, 14, 15, 16, 17, 18, 19, 20, 21, 22, 23, 24, 25, 26, 27, 28, 29, 30, 31, 32, 33, 34, 35, -1, -1, -1, -1, -1};

    /* JADX WARN: Code restructure failed: missing block: B:41:0x0075, code lost:
    
        r11 = p000X.SX0.A02;
     */
    /* JADX WARN: Removed duplicated region for block: B:22:0x0042  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x004b  */
    /* JADX WARN: Removed duplicated region for block: B:410:0x006b A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:416:0x011c A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:75:0x010d A[LOOP:1: B:63:0x00e3->B:75:0x010d, LOOP_END] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static TF8 A00(Integer num, String str, Map map) throws UnsupportedEncodingException, C56847SYm {
        boolean z;
        String string;
        byte[] bytes;
        int length;
        SX0 sx0;
        TWD twdA0B;
        int i;
        int i2;
        int i3;
        SX8 sx8;
        int i4;
        SU8 su8 = SU8.CHARACTER_SET;
        if (map.containsKey(su8)) {
            z = true;
            string = map.get(su8).toString();
        } else {
            z = false;
            string = "ISO-8859-1";
        }
        if ("Shift_JIS".equals(string)) {
            try {
                bytes = str.getBytes("Shift_JIS");
                length = bytes.length;
            } catch (UnsupportedEncodingException unused) {
            }
            if (length % 2 == 0) {
                for (int i5 = 0; i5 < length; i5 += 2) {
                    int i6 = bytes[i5] & 255;
                    if (i6 < 129 || (i6 > 159 && (i6 < 224 || i6 > 235))) {
                        i4 = 0;
                        boolean z2 = false;
                        boolean z3 = false;
                        while (true) {
                            if (i4 >= str.length()) {
                                char cCharAt = str.charAt(i4);
                                if (cCharAt < '0' || cCharAt > '9') {
                                    int[] iArr = A00;
                                    if (cCharAt >= '`' || iArr[cCharAt] == -1) {
                                        break;
                                    }
                                    z2 = true;
                                } else {
                                    z3 = true;
                                }
                                i4++;
                            } else if (z2) {
                                sx0 = SX0.A01;
                            } else if (z3) {
                                sx0 = SX0.A08;
                            }
                        }
                    }
                }
                sx0 = SX0.A07;
            } else {
                i4 = 0;
                boolean z22 = false;
                boolean z32 = false;
                while (true) {
                    if (i4 >= str.length()) {
                    }
                    i4++;
                }
            }
        }
        C59560TsP c59560TsP = new C59560TsP();
        SX0 sx02 = SX0.A02;
        if (sx0 == sx02 && z && (sx8 = (SX8) SX8.A00.get(string)) != null) {
            c59560TsP.A01(SX0.A03.bits, 4);
            c59560TsP.A01(sx8.values[0], 8);
        }
        SU8 su82 = SU8.GS1_FORMAT;
        if (map.containsKey(su82) && Boolean.valueOf(map.get(su82).toString()).booleanValue()) {
            c59560TsP.A01(SX0.A04.bits, 4);
        }
        c59560TsP.A01(sx0.bits, 4);
        C59560TsP c59560TsP2 = new C59560TsP();
        int iOrdinal = sx0.ordinal();
        if (iOrdinal == 1) {
            int length2 = str.length();
            int i7 = 0;
            while (i7 < length2) {
                int iCharAt = str.charAt(i7) - '0';
                int i8 = i7 + 1;
                if (i7 + 2 < length2) {
                    c59560TsP2.A01((iCharAt * 100) + ((str.charAt(i8) - '0') * 10) + (str.charAt(i7 + 2) - '0'), 10);
                    i7 += 3;
                } else if (i8 < length2) {
                    c59560TsP2.A01((iCharAt * 10) + (str.charAt(i7 + 1) - '0'), 7);
                    i7 += 2;
                } else {
                    c59560TsP2.A01(iCharAt, 4);
                    i7++;
                }
            }
        } else if (iOrdinal == 2) {
            int length3 = str.length();
            int i9 = 0;
            while (i9 < length3) {
                char cCharAt2 = str.charAt(i9);
                int[] iArr2 = A00;
                if (cCharAt2 >= '`' || (i = iArr2[cCharAt2]) == -1) {
                    throw new C56847SYm();
                }
                if (i9 + 1 < length3) {
                    char cCharAt3 = str.charAt(i9 + 1);
                    if (cCharAt3 >= '`' || (i2 = iArr2[cCharAt3]) == -1) {
                        throw new C56847SYm();
                    }
                    c59560TsP2.A01((i * 45) + i2, 11);
                    i9 += 2;
                } else {
                    c59560TsP2.A01(i, 6);
                    i9++;
                }
            }
        } else {
            if (iOrdinal != 4) {
                if (iOrdinal != 6) {
                    throw new C56847SYm("Invalid mode: ".concat(String.valueOf(sx0)));
                }
                try {
                    byte[] bytes2 = str.getBytes("Shift_JIS");
                    int length4 = bytes2.length;
                    for (int i10 = 0; i10 < length4; i10 += 2) {
                        int i11 = ((bytes2[i10] & 255) << 8) | (bytes2[i10 + 1] & 255);
                        int i12 = 33088;
                        if (i11 >= 33088) {
                            if (i11 <= 40956) {
                                i3 = i11 - i12;
                                if (i3 == -1) {
                                    c59560TsP2.A01(((i3 >> 8) * 192) + (i3 & 255), 13);
                                }
                            } else if (i11 >= 57408 && i11 <= 60351) {
                                i12 = 49472;
                                i3 = i11 - i12;
                                if (i3 == -1) {
                                }
                            }
                        }
                        throw new C56847SYm("Invalid byte sequence");
                    }
                } catch (UnsupportedEncodingException e) {
                    throw new C56847SYm(e);
                }
            }
            try {
                for (byte b : str.getBytes(string)) {
                    c59560TsP2.A01(b, 8);
                }
            } catch (UnsupportedEncodingException e2) {
                throw new C56847SYm(e2);
            }
        }
        SU8 su83 = SU8.QR_VERSION;
        if (!map.containsKey(su83)) {
            int iA00 = c59560TsP.A00 + sx0.A00(TWD.A04[0]) + c59560TsP2.A00;
            int i13 = 1;
            do {
                TWD twdA0B2 = TWD.A0B(i13);
                if (A01(twdA0B2, iA00)) {
                    int iA002 = c59560TsP.A00 + sx0.A00(twdA0B2) + c59560TsP2.A00;
                    int i14 = 1;
                    do {
                        twdA0B = TWD.A0B(i14);
                        if (!A01(twdA0B, iA002)) {
                            i14++;
                        }
                    } while (i14 <= 40);
                    throw new C56847SYm("Data too big");
                }
                i13++;
            } while (i13 <= 40);
            throw new C56847SYm("Data too big");
        }
        twdA0B = TWD.A0B(Integer.parseInt(map.get(su83).toString()));
        if (!A01(twdA0B, c59560TsP.A00 + sx0.A00(twdA0B) + c59560TsP2.A00)) {
            throw new C56847SYm("Data too big for requested version");
        }
        C59560TsP c59560TsP3 = new C59560TsP();
        int i15 = c59560TsP.A00;
        C59560TsP.A00(c59560TsP3, c59560TsP3.A00 + i15);
        for (int i16 = 0; i16 < i15; i16++) {
            c59560TsP3.A02(c59560TsP.A03(i16));
        }
        int length5 = sx0 == sx02 ? (c59560TsP2.A00 + 7) / 8 : str.length();
        int iA003 = sx0.A00(twdA0B);
        int i17 = 1 << iA003;
        if (length5 >= i17) {
            throw new C56847SYm(AbstractC10760Rg.A0B(length5, i17 - 1, " is bigger than "));
        }
        c59560TsP3.A01(length5, iA003);
        int i18 = c59560TsP2.A00;
        C59560TsP.A00(c59560TsP3, c59560TsP3.A00 + i18);
        for (int i19 = 0; i19 < i18; i19++) {
            c59560TsP3.A02(c59560TsP2.A03(i19));
        }
        TCI tci = twdA0B.A03[1];
        int i20 = twdA0B.A00;
        int i21 = tci.A00;
        int i22 = 0;
        for (TCH tch : tci.A01) {
            i22 += tch.A00;
        }
        int i23 = i20 - (i21 * i22);
        int i24 = i23 << 3;
        int i25 = c59560TsP3.A00;
        if (i25 > i24) {
            throw new C56847SYm(AbstractC10760Rg.A0C(i25, i24, "data bits cannot fit in the QR Code", " > "));
        }
        int i26 = 0;
        while (c59560TsP3.A00 < i24) {
            c59560TsP3.A02(false);
            i26++;
            if (i26 >= 4) {
                break;
            }
        }
        int i27 = c59560TsP3.A00 & 7;
        if (i27 > 0) {
            while (i27 < 8) {
                c59560TsP3.A02(false);
                i27++;
            }
        }
        int i28 = i23 - ((c59560TsP3.A00 + 7) / 8);
        for (int i29 = 0; i29 < i28; i29++) {
            int i30 = 17;
            if ((i29 & 1) == 0) {
                i30 = 236;
            }
            c59560TsP3.A01(i30, 8);
        }
        int i31 = c59560TsP3.A00;
        if (i31 != i24) {
            throw new C56847SYm("Bits size does not equal capacity");
        }
        TCH[] tchArr = tci.A01;
        int i32 = 0;
        for (TCH tch2 : tchArr) {
            i32 += tch2.A00;
        }
        if ((i31 + 7) / 8 != i23) {
            throw new C56847SYm("Number of bits and data bytes does not match");
        }
        ArrayList arrayListA0u = AnonymousClass001.A0u(i32);
        int i33 = 0;
        int iMax = 0;
        int iMax2 = 0;
        for (int i34 = 0; i34 < i32; i34++) {
            int[] iArr3 = new int[1];
            int[] iArr4 = new int[1];
            if (i34 >= i32) {
                throw new C56847SYm("Block ID too large");
            }
            int i35 = i20 % i32;
            int i36 = i32 - i35;
            int i37 = i20 / i32;
            int i38 = i37 + 1;
            int i39 = i23 / i32;
            int i40 = i39 + 1;
            int i41 = i37 - i39;
            int i42 = i38 - i40;
            if (i41 != i42) {
                throw new C56847SYm("EC bytes mismatch");
            }
            if (i32 != i36 + i35) {
                throw new C56847SYm("RS blocks mismatch");
            }
            if (i20 != ((i39 + i41) * i36) + ((i40 + i42) * i35)) {
                throw new C56847SYm("Total bytes mismatch");
            }
            if (i34 < i36) {
                iArr3[0] = i39;
                iArr4[0] = i41;
            } else {
                iArr3[0] = i40;
                iArr4[0] = i42;
                i41 = i42;
            }
            int i43 = iArr3[0];
            byte[] bArr = new byte[i43];
            int i44 = i33 << 3;
            for (int i45 = 0; i45 < i43; i45++) {
                int i46 = 0;
                int i47 = 0;
                do {
                    if (c59560TsP3.A03(i44)) {
                        i47 |= 1 << (7 - i46);
                    }
                    i44++;
                    i46++;
                } while (i46 < 8);
                bArr[i45] = (byte) i47;
            }
            int i48 = i43 + i41;
            int[] iArr5 = new int[i48];
            for (int i49 = 0; i49 < i43; i49++) {
                iArr5[i49] = bArr[i49] & 255;
            }
            TNF tnf = TNF.A0E;
            ArrayList arrayListA0t = AnonymousClass001.A0t();
            arrayListA0t.add(new THJ(tnf, new int[]{1}));
            if (i41 == 0) {
                throw AnonymousClass001.A0L("No error correction bytes");
            }
            int i50 = i48 - i41;
            if (i50 <= 0) {
                throw AnonymousClass001.A0L("No data bytes provided");
            }
            if (i41 >= arrayListA0t.size()) {
                THJ thjA04 = (THJ) arrayListA0t.get(arrayListA0t.size() - 1);
                for (int size = arrayListA0t.size(); size <= i41; size++) {
                    thjA04 = thjA04.A04(new THJ(tnf, new int[]{1, tnf.A04[size - 1]}));
                    arrayListA0t.add(thjA04);
                }
            }
            THJ thj = (THJ) arrayListA0t.get(i41);
            int[] iArr6 = new int[i50];
            System.arraycopy(iArr5, 0, iArr6, 0, i50);
            THJ thjA02 = new THJ(tnf, iArr6).A02(i41, 1);
            TNF tnf2 = thjA02.A00;
            if (!tnf2.equals(thj.A00)) {
                throw AnonymousClass001.A0L("GenericGFPolys do not have same GenericGF field");
            }
            int[] iArr7 = thj.A01;
            if (iArr7[0] == 0) {
                throw AnonymousClass001.A0L("Divide by 0");
            }
            THJ thjA03 = tnf2.A03;
            int length6 = iArr7.length - 1;
            int iA004 = tnf2.A00(iArr7[length6 - length6]);
            while (thjA02.A01.length - 1 >= length6 && thjA02.A01[0] != 0) {
                int[] iArr8 = thjA02.A01;
                int length7 = iArr8.length - 1;
                int i51 = length7 - length6;
                int iA01 = tnf2.A01(iArr8[length7 - length7], iA004);
                THJ thjA022 = thj.A02(i51, iA01);
                thjA03 = thjA03.A03(tnf2.A02(i51, iA01));
                thjA02 = thjA02.A03(thjA022);
            }
            int[] iArr9 = new THJ[]{thjA03, thjA02}[1].A01;
            int length8 = iArr9.length;
            int i52 = i41 - length8;
            for (int i53 = 0; i53 < i52; i53++) {
                iArr5[i50 + i53] = 0;
            }
            System.arraycopy(iArr9, 0, iArr5, i50 + i52, length8);
            byte[] bArr2 = new byte[i41];
            for (int i54 = 0; i54 < i41; i54++) {
                bArr2[i54] = (byte) iArr5[i43 + i54];
            }
            Sfx sfx = new Sfx();
            sfx.A00 = bArr;
            sfx.A01 = bArr2;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            arrayListA0u.add(sfx);
            iMax = Math.max(iMax, i43);
            iMax2 = Math.max(iMax2, i41);
            i33 += iArr3[0];
        }
        if (i23 != i33) {
            throw new C56847SYm("Data bytes does not match offset");
        }
        C59560TsP c59560TsP4 = new C59560TsP();
        for (int i55 = 0; i55 < iMax; i55++) {
            Iterator it = arrayListA0u.iterator();
            while (it.hasNext()) {
                byte[] bArr3 = ((Sfx) it.next()).A00;
                if (i55 < bArr3.length) {
                    c59560TsP4.A01(bArr3[i55], 8);
                }
            }
        }
        for (int i56 = 0; i56 < iMax2; i56++) {
            Iterator it2 = arrayListA0u.iterator();
            while (it2.hasNext()) {
                byte[] bArr4 = ((Sfx) it2.next()).A01;
                if (i56 < bArr4.length) {
                    c59560TsP4.A01(bArr4[i56], 8);
                }
            }
        }
        int i57 = (c59560TsP4.A00 + 7) / 8;
        if (i20 != i57) {
            throw new C56847SYm(AbstractC10760Rg.A0q("Interleaving error: ", " and ", " differ.", i20, i57));
        }
        TF8 tf8 = new TF8();
        tf8.A04 = num;
        tf8.A01 = sx0;
        tf8.A02 = twdA0B;
        int i58 = (twdA0B.A01 * 4) + 17;
        C57257Sjp c57257Sjp = new C57257Sjp();
        int[] iArrA1Z = AbstractC36435HSq.A1Z();
        iArrA1Z[1] = i58;
        iArrA1Z[0] = i58;
        c57257Sjp.A02 = (byte[][]) Array.newInstance((Class<?>) Byte.TYPE, iArrA1Z);
        c57257Sjp.A01 = i58;
        c57257Sjp.A00 = i58;
        int i59 = 0;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        int i60 = Integer.MAX_VALUE;
        int i61 = -1;
        int i62 = 0;
        do {
            TUJ.A00(c59560TsP4, twdA0B, c57257Sjp, i59);
            int i63 = c57257Sjp.A00;
            int i64 = c57257Sjp.A01;
            byte[][] bArr5 = c57257Sjp.A02;
            int i65 = 0;
            for (int i66 = 0; i66 < i63; i66++) {
                byte b2 = -1;
                int i67 = 0;
                for (int i68 = 0; i68 < i64; i68++) {
                    byte b3 = bArr5[i66][i68];
                    if (b3 == b2) {
                        i67++;
                    } else {
                        if (i67 >= 5) {
                            i65 += (i67 - 5) + 3;
                        }
                        b2 = b3;
                        i67 = 1;
                    }
                }
                if (i67 >= 5) {
                    i65 += (i67 - 5) + 3;
                }
            }
            int i69 = 0;
            for (int i70 = 0; i70 < i64; i70++) {
                byte b4 = -1;
                int i71 = 0;
                for (int i72 = 0; i72 < i63; i72++) {
                    byte b5 = bArr5[i72][i70];
                    if (b5 == b4) {
                        i71++;
                    } else {
                        if (i71 >= 5) {
                            i69 += (i71 - 5) + 3;
                        }
                        b4 = b5;
                        i71 = 1;
                    }
                }
                if (i71 >= 5) {
                    i69 += (i71 - 5) + 3;
                }
            }
            int i73 = i65 + i69;
            int i74 = 0;
            for (int i75 = 0; i75 < i63 - 1; i75++) {
                byte[] bArr6 = bArr5[i75];
                for (int i76 = 0; i76 < i64 - 1; i76++) {
                    byte b6 = bArr6[i76];
                    if (b6 == bArr6[i76 + 1] && b6 == bArr5[i75 + 1][i76] && b6 == bArr5[i75 + 1][i76 + 1]) {
                        i74++;
                    }
                }
            }
            int i77 = i73 + (i74 * 3);
            int i78 = 0;
            for (int i79 = 0; i79 < i63; i79++) {
                for (int i80 = 0; i80 < i64; i80++) {
                    byte[] bArr7 = bArr5[i79];
                    if (i80 + 6 < i64 && bArr7[i80] == 1 && bArr7[i80 + 1] == 0 && bArr7[i80 + 2] == 1 && bArr7[i80 + 3] == 1 && bArr7[i80 + 4] == 1 && bArr7[i80 + 5] == 0 && bArr7[i80 + 6] == 1) {
                        int iMax3 = Math.max(i80 - 4, 0);
                        int iMin = Math.min(i80, bArr7.length);
                        while (true) {
                            if (iMax3 >= iMin) {
                                break;
                            }
                            if (bArr7[iMax3] == 1) {
                                int iMin2 = Math.min(i80 + 11, bArr7.length);
                                for (int iMax4 = Math.max(i80 + 7, 0); iMax4 < iMin2; iMax4++) {
                                    if (bArr7[iMax4] == 1) {
                                        break;
                                    }
                                }
                            } else {
                                iMax3++;
                            }
                        }
                        i78++;
                    }
                    if (i79 + 6 < i63 && bArr5[i79][i80] == 1 && bArr5[i79 + 1][i80] == 0 && bArr5[i79 + 2][i80] == 1 && bArr5[i79 + 3][i80] == 1 && bArr5[i79 + 4][i80] == 1 && bArr5[i79 + 5][i80] == 0 && bArr5[i79 + 6][i80] == 1) {
                        int iMax5 = Math.max(i79 - 4, 0);
                        int length9 = bArr5.length;
                        int iMin3 = Math.min(i79, length9);
                        while (true) {
                            if (iMax5 >= iMin3) {
                                break;
                            }
                            if (bArr5[iMax5][i80] == 1) {
                                int iMin4 = Math.min(i79 + 11, length9);
                                for (int iMax6 = Math.max(i79 + 7, 0); iMax6 < iMin4; iMax6++) {
                                    if (bArr5[iMax6][i80] != 1) {
                                    }
                                }
                            } else {
                                iMax5++;
                            }
                        }
                        i78++;
                    }
                }
            }
            int i81 = i77 + (i78 * 40);
            int i82 = 0;
            for (int i83 = 0; i83 < i63; i83++) {
                byte[] bArr8 = bArr5[i83];
                for (int i84 = 0; i84 < i64; i84++) {
                    if (bArr8[i84] == 1) {
                        i82++;
                    }
                }
            }
            int i85 = i63 * i64;
            int iA0D = i81 + (((AbstractC36435HSq.A0D(i82 << 1, i85) * 10) / i85) * 10);
            if (iA0D < i60) {
                i61 = i62;
                i60 = iA0D;
            }
            i62++;
            i59 = i62;
        } while (i59 < 8);
        int i86 = i61;
        tf8.A00 = i86;
        TUJ.A00(c59560TsP4, twdA0B, c57257Sjp, i86);
        tf8.A03 = c57257Sjp;
        return tf8;
    }

    public static boolean A01(TWD twd, int i) {
        int i2 = twd.A00;
        TCI tci = twd.A03[1];
        int i3 = tci.A00;
        int i4 = 0;
        for (TCH tch : tci.A01) {
            i4 += tch.A00;
        }
        return i2 - (i3 * i4) >= (i + 7) / 8;
    }
}
