package org.tukaani.p133xz.lzma;

import com.facebook.media.attachment.Kaleidoscope;
import org.tukaani.p133xz.p134lz.LZEncoder;
import org.tukaani.p133xz.rangecoder.RangeEncoder;
import p000X.AbstractC10880Rw;
import p000X.AnonymousClass002;
import p000X.C0S6;
import p000X.C10720Rc;
import p000X.C10750Rf;
import p000X.C10820Rp;
import p000X.C10840Rr;

/* loaded from: classes.dex */
public final class LZMAEncoderNormal extends LZMAEncoder {
    public int A00;
    public int A01;
    public C0S6 A02;
    public C10720Rc A03;
    public int[] A04;
    public C10750Rf[] A05;

    @Override // org.tukaani.p133xz.lzma.LZMAEncoder
    public void A05() {
        this.A00 = 0;
        this.A01 = 0;
        super.A05();
    }

    static {
        try {
            Class.forName("org.tukaani.xz.lzma.LZMAEncoderNormal");
        } catch (ClassNotFoundException e) {
            throw AnonymousClass002.A0A(e);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:197:0x050e  */
    /* JADX WARN: Removed duplicated region for block: B:223:0x058b  */
    /* JADX WARN: Removed duplicated region for block: B:235:0x05b9  */
    /* JADX WARN: Removed duplicated region for block: B:307:0x0407 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:314:0x02b8 A[SYNTHETIC] */
    @Override // org.tukaani.p133xz.lzma.LZMAEncoder
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public int A01() {
        int[] iArr;
        int[] iArr2;
        int i;
        int i2;
        int i3;
        C10750Rf c10750Rf;
        C10720Rc c10720Rc;
        int i4;
        boolean z;
        int i5;
        int i6;
        int[] iArr3;
        int i7;
        int i8;
        C0S6 c0s6;
        int[] iArr4;
        int i9;
        int i10;
        int i11 = this.A00;
        if (i11 < this.A01) {
            C10750Rf[] c10750RfArr = this.A05;
            int i12 = c10750RfArr[i11].A02;
            i3 = i12 - i11;
            this.A00 = i12;
            c10750Rf = c10750RfArr[i12];
        } else {
            this.A00 = 0;
            this.A01 = 0;
            ((LZMAEncoder) this).A01 = -1;
            if (((LZMAEncoder) this).A03 == -1) {
                ((LZMAEncoder) this).A03 = 0;
                this.A02 = ((LZMAEncoder) this).A07.A06();
            }
            LZEncoder lZEncoder = ((LZMAEncoder) this).A07;
            int i13 = lZEncoder.A03;
            int i14 = lZEncoder.A02;
            int i15 = i14;
            int iMin = Math.min(i13 - i14, 273);
            if (iMin < 2) {
                return 1;
            }
            int i16 = 0;
            int i17 = 0;
            do {
                iArr = this.A04;
                iArr2 = ((AbstractC10880Rw) this).A02;
                int iA05 = lZEncoder.A05(iArr2[i16], iMin);
                iArr[i16] = iA05;
                if (iA05 < 2) {
                    iArr[i16] = 0;
                } else if (iA05 > iArr[i17]) {
                    i17 = i16;
                }
                i16++;
            } while (i16 < 4);
            int i18 = iArr[i17];
            int i19 = ((LZMAEncoder) this).A06;
            if (i18 >= i19) {
                ((LZMAEncoder) this).A01 = i17;
                A06(i18 - 1);
                return iArr[i17];
            }
            C0S6 c0s62 = this.A02;
            int i20 = c0s62.A00;
            if (i20 > 0) {
                int i21 = i20 - 1;
                i = c0s62.A02[i21];
                int i22 = c0s62.A01[i21];
                if (i >= i19) {
                    ((LZMAEncoder) this).A01 = i22 + 4;
                    A06(i - 1);
                    return i;
                }
            } else {
                i = 0;
            }
            byte[] bArr = lZEncoder.A08;
            int i23 = bArr[i15] & 255;
            int i24 = bArr[i15 - (iArr2[0] + 1)] & 255;
            if (i < 2 && i23 != i24 && i18 < 2) {
                return 1;
            }
            int i25 = ((AbstractC10880Rw) this).A00;
            int i26 = i15 & i25;
            int i27 = bArr[i15 - 1] & 255;
            C10820Rp c10820Rp = ((LZMAEncoder) this).A0A;
            C10720Rc c10720Rc2 = ((AbstractC10880Rw) this).A01;
            int iA00 = c10820Rp.A00(c10720Rc2, i23, i24, i27, i15);
            C10750Rf[] c10750RfArr2 = this.A05;
            C10750Rf c10750Rf2 = c10750RfArr2[1];
            c10750Rf2.A00(iA00, 0, -1);
            short[][] sArr = ((AbstractC10880Rw) this).A0A;
            int i28 = c10720Rc2.A00;
            short s = sArr[i28][i26];
            int[] iArr5 = RangeEncoder.A06;
            int i29 = iArr5[(s ^ 2047) >>> 4];
            int iA04 = AnonymousClass002.A04(iArr5, ((AbstractC10880Rw) this).A04[i28], 2047, i29);
            if (i24 == i23 && (i10 = iA04 + iArr5[((AbstractC10880Rw) this).A05[i28] >>> 4] + iArr5[((AbstractC10880Rw) this).A0B[i28][i26] >>> 4]) < c10750Rf2.A04) {
                c10750Rf2.A00(i10, 0, 0);
            }
            int iMax = Math.max(i, i18);
            this.A01 = iMax;
            if (iMax < 2) {
                ((LZMAEncoder) this).A01 = c10750Rf2.A00;
                return 1;
            }
            if (((LZMAEncoder) this).A02 <= 0) {
                ((LZMAEncoder) this).A02 = 128;
                int i30 = 0;
                while (true) {
                    if (i30 >= 4) {
                        break;
                    }
                    int i31 = 0;
                    while (true) {
                        i9 = ((LZMAEncoder) this).A05;
                        if (i31 >= i9) {
                            break;
                        }
                        this.A0D[i30][i31] = RangeEncoder.A00(((AbstractC10880Rw) this).A08[i30], i31);
                        i31++;
                    }
                    for (int i32 = 14; i32 < i9; i32++) {
                        int[] iArr6 = this.A0D[i30];
                        iArr6[i32] = iArr6[i32] + ((((i32 >>> 1) - 1) - 4) << 4);
                    }
                    int i33 = 0;
                    do {
                        this.A0E[i30][i33] = this.A0D[i30][i33];
                        i33++;
                    } while (i33 < 4);
                    i30++;
                }
                int i34 = 4;
                int i35 = 4;
                do {
                    int i36 = ((i34 & 1) | 2) << ((i34 >>> 1) - 1);
                    short[][] sArr2 = ((AbstractC10880Rw) this).A09;
                    int length = sArr2[i34 - 4].length;
                    for (int i37 = 0; i37 < length; i37++) {
                        short[] sArr3 = sArr2[i34 - 4];
                        int length2 = (i35 - i36) | sArr3.length;
                        int iA042 = 0;
                        int i38 = 1;
                        do {
                            int i39 = length2 & 1;
                            length2 >>>= 1;
                            iA042 = AnonymousClass002.A04(iArr5, sArr3[i38], (-i39) & 2047, iA042);
                            i38 = (i38 << 1) | i39;
                        } while (length2 != 1);
                        int i40 = 0;
                        do {
                            this.A0E[i40][i35] = this.A0D[i40][i34] + iA042;
                            i40++;
                        } while (i40 < 4);
                        i35++;
                    }
                    i34++;
                } while (i34 < 14);
            }
            if (((LZMAEncoder) this).A00 <= 0) {
                ((LZMAEncoder) this).A00 = 16;
                int i41 = 0;
                do {
                    int[] iArr7 = this.A0C;
                    short[] sArr4 = ((AbstractC10880Rw) this).A03;
                    int length3 = i41 | sArr4.length;
                    int iA043 = 0;
                    int i42 = 1;
                    do {
                        int i43 = length3 & 1;
                        length3 >>>= 1;
                        iA043 = AnonymousClass002.A04(iArr5, sArr4[i42], (-i43) & 2047, iA043);
                        i42 = (i42 << 1) | i43;
                    } while (length3 != 1);
                    iArr7[i41] = iA043;
                    i41++;
                } while (i41 < 16);
            }
            ((LZMAEncoder) this).A08.A01();
            C10840Rr c10840Rr = ((LZMAEncoder) this).A09;
            c10840Rr.A01();
            C10750Rf c10750Rf3 = c10750RfArr2[0];
            c10750Rf3.A07.A00 = i28;
            System.arraycopy(iArr2, 0, c10750Rf3.A08, 0, 4);
            for (int i44 = this.A01; i44 >= 2; i44--) {
                c10750RfArr2[i44].A04 = Kaleidoscope.KS_CLASSIFY_ALLOW_STREAMING;
            }
            int i45 = 0;
            do {
                int i46 = iArr[i45];
                if (i46 >= 2) {
                    int iA044 = A04(c10720Rc2, iA04, i45, i26);
                    do {
                        int i47 = c10840Rr.A02[i26][i46 - 2] + iA044;
                        C10750Rf c10750Rf4 = c10750RfArr2[i46];
                        if (i47 < c10750Rf4.A04) {
                            c10750Rf4.A00(i47, 0, i45);
                        }
                        i46--;
                    } while (i46 >= 2);
                }
                i45++;
            } while (i45 < 4);
            int iMax2 = Math.max(iArr[0] + 1, 2);
            if (iMax2 <= i) {
                int i48 = i29 + iArr5[((AbstractC10880Rw) this).A04[c10720Rc2.A00] >>> 4];
                int i49 = 0;
                while (true) {
                    c0s6 = this.A02;
                    iArr4 = c0s6.A02;
                    if (iMax2 <= iArr4[i49]) {
                        break;
                    }
                    i49++;
                }
                while (true) {
                    int i50 = c0s6.A01[i49];
                    int iA02 = A02(i48, i50, iMax2, i26);
                    if (iA02 < c10750RfArr2[iMax2].A04) {
                        c10750RfArr2[iMax2].A00(iA02, 0, i50 + 4);
                    }
                    if (iMax2 == iArr4[i49] && (i49 = i49 + 1) == c0s6.A00) {
                        break;
                    }
                    iMax2++;
                }
            }
            int iMin2 = Math.min(lZEncoder.A03 - lZEncoder.A02, 4095);
            while (true) {
                i2 = this.A00 + 1;
                this.A00 = i2;
                if (i2 >= this.A01) {
                    break;
                }
                ((LZMAEncoder) this).A03++;
                C0S6 c0s6A06 = lZEncoder.A06();
                this.A02 = c0s6A06;
                int i51 = c0s6A06.A00;
                if (i51 > 0 && c0s6A06.A02[i51 - 1] >= i19) {
                    break;
                }
                iMin2--;
                i15++;
                int i52 = i15 & i25;
                C10750Rf[] c10750RfArr3 = this.A05;
                C10750Rf c10750Rf5 = c10750RfArr3[i2];
                int i53 = c10750Rf5.A02;
                boolean z2 = c10750Rf5.A06;
                if (z2) {
                    i53--;
                    boolean z3 = c10750Rf5.A05;
                    c10720Rc = c10750Rf5.A07;
                    if (z3) {
                        int i54 = c10750RfArr3[c10750Rf5.A03].A07.A00;
                        c10720Rc.A00 = i54;
                        if (c10750Rf5.A01 < 4) {
                            c10720Rc.A01();
                            c10720Rc.A00();
                        } else {
                            i8 = 7;
                            if (i54 >= 7) {
                                i8 = 10;
                            }
                        }
                    } else {
                        i8 = c10750RfArr3[i53].A07.A00;
                    }
                    c10720Rc.A00 = i8;
                    c10720Rc.A00();
                } else {
                    c10720Rc = c10750Rf5.A07;
                    c10720Rc.A00 = c10750RfArr3[i53].A07.A00;
                }
                if (i53 == i2 - 1) {
                    if (c10750Rf5.A00 == 0) {
                        c10720Rc.A00 = c10720Rc.A00 < 7 ? 9 : 11;
                    } else {
                        c10720Rc.A00();
                    }
                    System.arraycopy(c10750RfArr3[i53].A08, 0, c10750Rf5.A08, 0, 4);
                } else {
                    if (z2 && c10750Rf5.A05) {
                        i53 = c10750Rf5.A03;
                        i4 = c10750Rf5.A01;
                    } else {
                        i4 = c10750Rf5.A00;
                        if (i4 >= 4) {
                            c10720Rc.A00 = c10720Rc.A00 >= 7 ? 10 : 7;
                        }
                        int i55 = 1;
                        int[] iArr8 = c10750Rf5.A08;
                        if (i4 >= 4) {
                            int[] iArr9 = c10750RfArr3[i53].A08;
                            iArr8[0] = iArr9[i4];
                            while (i55 <= i4) {
                                iArr8[i55] = iArr9[i55 - 1];
                                i55++;
                            }
                            while (i55 < 4) {
                                iArr8[i55] = iArr9[i55];
                                i55++;
                            }
                        } else {
                            iArr8[0] = i4 - 4;
                            System.arraycopy(c10750RfArr3[i53].A08, 0, iArr8, 1, 3);
                        }
                    }
                    c10720Rc.A01();
                    int i552 = 1;
                    int[] iArr82 = c10750Rf5.A08;
                    if (i4 >= 4) {
                    }
                }
                int i56 = this.A00;
                C10750Rf c10750Rf6 = c10750RfArr2[i56];
                int i57 = c10750Rf6.A04;
                C10720Rc c10720Rc3 = c10750Rf6.A07;
                short[][] sArr5 = ((AbstractC10880Rw) this).A0A;
                int i58 = c10720Rc3.A00;
                int iA045 = AnonymousClass002.A04(iArr5, sArr5[i58][i52], 2047, i57);
                short[] sArr6 = ((AbstractC10880Rw) this).A04;
                int iA046 = AnonymousClass002.A04(iArr5, sArr6[i58], 2047, iA045);
                int i59 = 0;
                int i60 = lZEncoder.A02;
                int i61 = bArr[i60] & 255;
                C10750Rf[] c10750RfArr4 = this.A05;
                C10750Rf c10750Rf7 = c10750RfArr4[i56];
                int[] iArr10 = c10750Rf7.A08;
                int i62 = iArr10[0];
                int i63 = bArr[i60 - (i62 + 1)] & 255;
                int i64 = c10750Rf7.A04;
                int i65 = bArr[i60 - 1] & 255;
                C10720Rc c10720Rc4 = c10750Rf7.A07;
                int iA002 = i64 + c10820Rp.A00(c10720Rc4, i61, i63, i65, i15);
                int i66 = i56 + 1;
                C10750Rf c10750Rf8 = c10750RfArr4[i66];
                if (iA002 < c10750Rf8.A04) {
                    c10750Rf8.A00(iA002, i56, -1);
                    z = true;
                } else {
                    z = false;
                }
                if (i63 != i61 || (c10750Rf8.A02 != i56 && c10750Rf8.A00 == 0)) {
                    if (!z && i63 != i61 && iMin2 > 2) {
                        int iMin3 = Math.min(i19, iMin2 - 1);
                        int i67 = i60 + 1;
                        int i68 = (i67 - i62) - 1;
                        int i69 = 0;
                        while (i69 < iMin3 && bArr[i67 + i69] == bArr[i68 + i69]) {
                            i69++;
                        }
                        if (i69 >= 2) {
                            C10720Rc c10720Rc5 = this.A03;
                            c10720Rc5.A00 = c10720Rc4.A00;
                            c10720Rc5.A00();
                            int iA03 = iA002 + A03(c10720Rc5, i69, (i15 + 1) & ((AbstractC10880Rw) this).A00);
                            int i70 = i66 + i69;
                            while (true) {
                                int i71 = this.A01;
                                if (i71 >= i70) {
                                    break;
                                }
                                int i72 = i71 + 1;
                                this.A01 = i72;
                                c10750RfArr4[i72].A04 = Kaleidoscope.KS_CLASSIFY_ALLOW_STREAMING;
                            }
                            C10750Rf c10750Rf9 = c10750RfArr4[i70];
                            if (iA03 < c10750Rf9.A04) {
                                c10750Rf9.A04 = iA03;
                                c10750Rf9.A02 = i66;
                                c10750Rf9.A00 = 0;
                                c10750Rf9.A06 = true;
                                c10750Rf9.A05 = false;
                            }
                        }
                    } else if (iMin2 < 2) {
                    }
                    int iMin4 = Math.min(iMin2, i19);
                    int i73 = 2;
                    do {
                        int iA052 = lZEncoder.A05(iArr10[i59], iMin4);
                        if (iA052 >= 2) {
                            while (true) {
                                i5 = this.A01;
                                i6 = i56 + iA052;
                                if (i5 >= i6) {
                                    break;
                                }
                                int i74 = i5 + 1;
                                this.A01 = i74;
                                c10750RfArr4[i74].A04 = Kaleidoscope.KS_CLASSIFY_ALLOW_STREAMING;
                            }
                            int iA047 = A04(c10720Rc4, iA046, i59, i52);
                            int i75 = iA052;
                            do {
                                iArr3 = c10840Rr.A02[i52];
                                int i76 = iArr3[i75 - 2] + iA047;
                                if (i76 < c10750RfArr4[i56 + i75].A04) {
                                    c10750RfArr4[i56 + i75].A00(i76, i56, i59);
                                }
                                i75--;
                            } while (i75 >= 2);
                            if (i59 == 0) {
                                i73 = iA052 + 1;
                            }
                            int iMin5 = Math.min(i19, (iMin2 - iA052) - 1);
                            int i77 = i60 + iA052 + 1;
                            int i78 = (i77 - iArr10[i59]) - 1;
                            int i79 = 0;
                            while (i79 < iMin5 && bArr[i77 + i79] == bArr[i78 + i79]) {
                                i79++;
                            }
                            if (i79 >= 2) {
                                int i80 = iA047 + iArr3[iA052 - 2];
                                C10720Rc c10720Rc6 = this.A03;
                                c10720Rc6.A00 = c10720Rc4.A00;
                                c10720Rc6.A01();
                                int i81 = i60 + iA052;
                                int i82 = i15 + iA052;
                                int iA003 = i80 + c10820Rp.A00(c10720Rc6, bArr[i81] & 255, i61, bArr[i81 - 1] & 255, i82);
                                c10720Rc6.A00();
                                int iA032 = iA003 + A03(c10720Rc6, i79, (i82 + 1) & ((AbstractC10880Rw) this).A00);
                                int i83 = i6 + 1;
                                int i84 = i79 + i83;
                                while (i5 < i84) {
                                    i5++;
                                    this.A01 = i5;
                                    c10750RfArr4[i5].A04 = Kaleidoscope.KS_CLASSIFY_ALLOW_STREAMING;
                                }
                                C10750Rf c10750Rf10 = c10750RfArr4[i84];
                                if (iA032 < c10750Rf10.A04) {
                                    c10750Rf10.A04 = iA032;
                                    c10750Rf10.A02 = i83;
                                    c10750Rf10.A00 = 0;
                                    c10750Rf10.A06 = true;
                                    c10750Rf10.A05 = true;
                                    c10750Rf10.A03 = i56;
                                    c10750Rf10.A01 = i59;
                                }
                            }
                        }
                        i59++;
                    } while (i59 < 4);
                    C0S6 c0s63 = this.A02;
                    int i85 = c0s63.A00;
                    int i86 = i85;
                    if (i85 > 0) {
                        int[] iArr11 = c0s63.A02;
                        if (iArr11[i86 - 1] > iMin2) {
                            c0s63.A00 = 0;
                            int i87 = 0;
                            while (true) {
                                int i88 = iArr11[i87];
                                i86 = i87 + 1;
                                c0s63.A00 = i86;
                                if (i88 >= iMin2) {
                                    break;
                                }
                                i87 = i86;
                            }
                            iArr11[i87] = iMin2;
                        }
                        int i89 = iArr11[i86 - 1];
                        if (i89 >= i73) {
                            while (true) {
                                i7 = this.A01;
                                if (i7 >= i56 + i89) {
                                    break;
                                }
                                int i90 = i7 + 1;
                                this.A01 = i90;
                                c10750RfArr4[i90].A04 = Kaleidoscope.KS_CLASSIFY_ALLOW_STREAMING;
                            }
                            int i91 = iA045 + iArr5[sArr6[c10720Rc4.A00] >>> 4];
                            int i92 = 0;
                            while (i73 > iArr11[i92]) {
                                i92++;
                            }
                            while (true) {
                                int i93 = c0s63.A01[i92];
                                int iA022 = A02(i91, i93, i73, i52);
                                if (iA022 < c10750RfArr4[i56 + i73].A04) {
                                    c10750RfArr4[i56 + i73].A00(iA022, i56, i93 + 4);
                                }
                                if (i73 == iArr11[i92]) {
                                    int iMin6 = Math.min(i19, (iMin2 - i73) - 1);
                                    int i94 = i60 + i73 + 1;
                                    int i95 = (i94 - i93) - 1;
                                    int i96 = 0;
                                    while (i96 < iMin6 && bArr[i94 + i96] == bArr[i95 + i96]) {
                                        i96++;
                                    }
                                    if (i96 >= 2) {
                                        C10720Rc c10720Rc7 = this.A03;
                                        int i97 = c10720Rc4.A00;
                                        c10720Rc7.A00 = i97;
                                        c10720Rc7.A00 = i97 >= 7 ? 10 : 7;
                                        int i98 = i60 + i73;
                                        int i99 = i15 + i73;
                                        int iA004 = iA022 + c10820Rp.A00(c10720Rc7, bArr[i98] & 255, i61, bArr[i98 - 1] & 255, i99);
                                        c10720Rc7.A00();
                                        int iA033 = iA004 + A03(c10720Rc7, i96, (i99 + 1) & ((AbstractC10880Rw) this).A00);
                                        int i100 = i56 + i73 + 1 + i96;
                                        while (i7 < i100) {
                                            i7++;
                                            this.A01 = i7;
                                            c10750RfArr4[i7].A04 = Kaleidoscope.KS_CLASSIFY_ALLOW_STREAMING;
                                        }
                                        C10750Rf c10750Rf11 = c10750RfArr4[i100];
                                        if (iA033 < c10750Rf11.A04) {
                                            c10750Rf11.A04 = iA033;
                                            c10750Rf11.A02 = i73 + i56 + 1;
                                            c10750Rf11.A00 = 0;
                                            c10750Rf11.A06 = true;
                                            c10750Rf11.A05 = true;
                                            c10750Rf11.A03 = i56;
                                            c10750Rf11.A01 = i93 + 4;
                                        }
                                    }
                                    i92++;
                                    if (i92 == i86) {
                                        break;
                                    }
                                }
                                i73++;
                            }
                        }
                    }
                } else {
                    short[] sArr7 = ((AbstractC10880Rw) this).A05;
                    int i101 = c10720Rc4.A00;
                    int i102 = iA046 + iArr5[sArr7[i101] >>> 4] + iArr5[((AbstractC10880Rw) this).A0B[i101][i52] >>> 4];
                    if (i102 <= c10750Rf8.A04) {
                        c10750Rf8.A00(i102, i56, 0);
                    }
                    if (iMin2 < 2) {
                    }
                }
            }
            this.A01 = i2;
            C10750Rf[] c10750RfArr5 = this.A05;
            int i103 = c10750RfArr5[i2].A02;
            while (true) {
                C10750Rf c10750Rf12 = c10750RfArr5[i2];
                if (c10750Rf12.A06) {
                    C10750Rf c10750Rf13 = c10750RfArr5[i103];
                    c10750Rf13.A02 = i2;
                    c10750Rf13.A00 = -1;
                    int i104 = i103 - 1;
                    this.A00 = i103;
                    i2 = i103;
                    if (c10750Rf12.A05) {
                        C10750Rf c10750Rf14 = c10750RfArr5[i104];
                        c10750Rf14.A02 = i104 + 1;
                        c10750Rf14.A00 = c10750Rf12.A01;
                        this.A00 = i104;
                        i2 = i104;
                        i103 = c10750Rf12.A03;
                    } else {
                        i103 = i104;
                    }
                }
                C10750Rf c10750Rf15 = c10750RfArr5[i103];
                int i105 = c10750Rf15.A02;
                c10750Rf15.A02 = i2;
                this.A00 = i103;
                i2 = i103;
                if (i103 <= 0) {
                    break;
                }
                i103 = i105;
            }
            i3 = c10750RfArr5[0].A02;
            this.A00 = i3;
            c10750Rf = c10750RfArr5[i3];
        }
        ((LZMAEncoder) this).A01 = c10750Rf.A00;
        return i3;
    }
}
