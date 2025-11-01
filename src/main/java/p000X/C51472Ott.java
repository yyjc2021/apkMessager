package p000X;

import androidx.media3.common.util.Util;
import com.facebook.privacy.e2ee.KeyPairVersion;
import com.google.common.base.Ascii;
import com.google.common.collect.ImmutableList;
import java.nio.ByteBuffer;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Locale;
import redex.C$StoreFenceHelper;

/* renamed from: X.Ott, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C51472Ott extends AbstractC158377bj {
    public static int A00(C6OJ c6oj, int i) {
        byte[] bArr = c6oj.A02;
        int i2 = c6oj.A01;
        for (int i3 = i2; i3 + 1 < i2 + i; i3++) {
            if ((bArr[i3] & 255) == 255 && bArr[i3 + 1] == 0) {
                System.arraycopy(bArr, i3 + 2, bArr, i3 + 1, (i - (i3 - i2)) - 2);
                i--;
            }
        }
        return i;
    }

    public static int A01(byte[] bArr, int i, int i2) {
        int length;
        int i3 = i;
        while (true) {
            length = bArr.length;
            if (i3 >= length) {
                i3 = length;
                break;
            }
            if (bArr[i3] == 0) {
                break;
            }
            i3++;
        }
        if (i2 == 0 || i2 == 3) {
            return i3;
        }
        while (i3 < length - 1) {
            if ((i3 - i) % 2 != 0 || bArr[i3 + 1] != 0) {
                while (true) {
                    i3++;
                    if (i3 >= length) {
                        i3 = length;
                        break;
                    }
                    if (bArr[i3] == 0) {
                        break;
                    }
                }
            } else {
                return i3;
            }
        }
        return length;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:127:0x020f  */
    /* JADX WARN: Removed duplicated region for block: B:150:0x0267 A[Catch: all -> 0x04c7, Exception | OutOfMemoryError -> 0x04cc, TryCatch #0 {all -> 0x04c7, blocks: (B:46:0x00c2, B:51:0x00e3, B:52:0x00f1, B:55:0x00fa, B:64:0x0124, B:69:0x0145, B:71:0x0149, B:73:0x014d, B:75:0x0151, B:256:0x04a8, B:257:0x04ac, B:258:0x04b7, B:80:0x015d, B:82:0x016a, B:84:0x016e, B:86:0x0172, B:94:0x0195, B:96:0x019e, B:98:0x01a2, B:100:0x01a6, B:102:0x01ae, B:103:0x01b0, B:104:0x01bd, B:113:0x01d4, B:115:0x01e7, B:117:0x01eb, B:119:0x01ef, B:122:0x0201, B:128:0x0211, B:131:0x021b, B:133:0x0222, B:135:0x0226, B:137:0x022d, B:136:0x0229, B:148:0x0253, B:150:0x0267, B:153:0x027e, B:167:0x02bb, B:169:0x02bf, B:171:0x02c6, B:170:0x02c2, B:156:0x0294, B:158:0x0298, B:160:0x029c, B:162:0x02ad, B:255:0x0498, B:180:0x02e6, B:185:0x0313, B:190:0x0321, B:191:0x0325, B:197:0x0337, B:198:0x033c, B:200:0x033f, B:202:0x0343, B:204:0x0347, B:207:0x0366, B:210:0x0370, B:211:0x0375, B:213:0x0379, B:215:0x0383, B:216:0x0387, B:220:0x03b1, B:221:0x03b6, B:223:0x03b9, B:225:0x03bd, B:227:0x03c1, B:229:0x03dd, B:231:0x03e6, B:232:0x03ed, B:234:0x03f0, B:236:0x03f4, B:238:0x03f8, B:239:0x0408, B:240:0x040d, B:242:0x0411, B:244:0x041b, B:245:0x041f, B:251:0x044d, B:253:0x0473, B:254:0x0482), top: B:270:0x007f }] */
    /* JADX WARN: Removed duplicated region for block: B:154:0x0291  */
    /* JADX WARN: Removed duplicated region for block: B:164:0x02b4  */
    /* JADX WARN: Removed duplicated region for block: B:166:0x02b9  */
    /* JADX WARN: Removed duplicated region for block: B:172:0x02d7  */
    /* JADX WARN: Removed duplicated region for block: B:184:0x0311  */
    /* JADX WARN: Removed duplicated region for block: B:192:0x032c  */
    /* JADX WARN: Removed duplicated region for block: B:262:0x04c6 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:33:0x0081  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x00e2  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x0115  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x0144  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static AbstractC51147Okx A02(C6OJ c6oj, int i, int i2, boolean z) {
        int iA0B;
        int iA0D;
        int i3;
        boolean zA1N;
        boolean zA1N2;
        boolean zA1N3;
        boolean zA1N4;
        boolean zA1N5;
        int iA0B2;
        String lowerCase;
        C51475Otw c51475Otw;
        AbstractC51147Okx c51482Ou3;
        int iA0B3 = c6oj.A0B();
        int iA0B4 = c6oj.A0B();
        int iA0B5 = c6oj.A0B();
        if (i >= 3) {
            iA0B = c6oj.A0B();
            iA0D = AbstractC50867Og2.A09(c6oj, i, z ? 1 : 0);
        } else {
            iA0B = 0;
            iA0D = c6oj.A0D();
        }
        int iA0G = i >= 3 ? c6oj.A0G() : 0;
        AbstractC51147Okx abstractC51147Okx = null;
        if (iA0B3 == 0 && iA0B4 == 0 && iA0B5 == 0 && iA0B == 0 && iA0D == 0 && iA0G == 0) {
            i3 = c6oj.A00;
        } else {
            i3 = c6oj.A01 + iA0D;
            if (i3 > c6oj.A00) {
                AbstractC116545dq.A04("Id3Decoder", "Frame size exceeds remaining tag data");
                i3 = c6oj.A00;
            } else {
                if (i != 3) {
                    if (i == 4) {
                        zA1N = AnonymousClass001.A1N(iA0G & 64);
                        zA1N2 = AnonymousClass001.A1N(iA0G & 8);
                        zA1N3 = AnonymousClass001.A1N(iA0G & 4);
                        zA1N4 = AnonymousClass001.A1N(iA0G & 2);
                        zA1N5 = AnonymousClass001.A1N(iA0G & 1);
                    }
                    int i4 = 2;
                    try {
                        try {
                            if (iA0B3 != 84) {
                                if (iA0B4 != 88 || iA0B5 != 88 || (i != 2 && iA0B != 88)) {
                                    String strA04 = A04(i, iA0B3, iA0B4, iA0B5, iA0B);
                                    if (iA0D < 1) {
                                        c51482Ou3 = null;
                                    } else {
                                        int iA0B6 = c6oj.A0B();
                                        byte[] bArr = new byte[iA0D - 1];
                                        c6oj.A0a(bArr, 0, iA0D - 1);
                                        c51482Ou3 = new C51148Oky(strA04, null, A03(bArr, iA0B6, 0));
                                    }
                                } else if (iA0D >= 1) {
                                    int iA0B7 = c6oj.A0B();
                                    byte[] bArr2 = new byte[iA0D - 1];
                                    c6oj.A0a(bArr2, 0, iA0D - 1);
                                    int iA01 = A01(bArr2, 0, iA0B7);
                                    String strA0v = AbstractC50863Ofy.A0v(A05(iA0B7), bArr2, 0, iA01);
                                    if (iA0B7 != 0) {
                                        int i5 = iA0B7 == 3 ? 1 : 2;
                                        c51482Ou3 = new C51148Oky("TXXX", strA0v, A03(bArr2, iA0B7, iA01 + i5));
                                    }
                                } else {
                                    c51482Ou3 = null;
                                }
                                c6oj.A0X(i3);
                                e = null;
                                abstractC51147Okx = c51482Ou3;
                                if (c51482Ou3 != null) {
                                    return c51482Ou3;
                                }
                            } else if (iA0B3 != 87) {
                                if (iA0B3 == 80 && iA0B4 == 82 && iA0B5 == 73 && iA0B == 86) {
                                    byte[] bArr3 = new byte[iA0D];
                                    c6oj.A0a(bArr3, 0, iA0D);
                                    int i6 = 0;
                                    while (true) {
                                        if (i6 >= iA0D) {
                                            i6 = iA0D;
                                            break;
                                        }
                                        if (bArr3[i6] == 0) {
                                            break;
                                        }
                                        i6++;
                                    }
                                    String strA0y = AbstractC50865Og0.A0y(bArr3, 0, i6);
                                    int i7 = i6 + 1;
                                    byte[] bArrCopyOfRange = iA0D <= i7 ? Util.A07 : Arrays.copyOfRange(bArr3, i7, iA0D);
                                    C51477Oty c51477Oty = new C51477Oty("PRIV");
                                    c51477Oty.A00 = strA0y;
                                    c51477Oty.A01 = bArrCopyOfRange;
                                    c51475Otw = c51477Oty;
                                } else if (iA0B3 == 71 && iA0B4 == 69 && iA0B5 == 79 && (iA0B == 66 || i == 2)) {
                                    int iA0B8 = c6oj.A0B();
                                    Charset charsetA05 = A05(iA0B8);
                                    int i8 = iA0D - 1;
                                    byte[] bArr4 = new byte[i8];
                                    c6oj.A0a(bArr4, 0, i8);
                                    int i9 = 0;
                                    while (true) {
                                        if (i9 >= i8) {
                                            i9 = i8;
                                            break;
                                        }
                                        if (bArr4[i9] == 0) {
                                            break;
                                        }
                                        i9++;
                                    }
                                    String strA03 = AbstractC116985ea.A03(AbstractC50865Og0.A0y(bArr4, 0, i9));
                                    int i10 = i9 + 1;
                                    int iA012 = A01(bArr4, i10, iA0B8);
                                    String strA0w = (iA012 <= i10 || iA012 > i8) ? "" : AbstractC50865Og0.A0w(charsetA05, bArr4, iA012, i10);
                                    if (iA0B8 != 0) {
                                        int i11 = iA0B8 == 3 ? 1 : 2;
                                        int i12 = iA012 + i11;
                                        int iA013 = A01(bArr4, i12, iA0B8);
                                        String strA0w2 = (iA013 <= i12 || iA013 > i8) ? "" : AbstractC50865Og0.A0w(charsetA05, bArr4, iA013, i12);
                                        int i13 = iA013 + i11;
                                        byte[] bArrCopyOfRange2 = i8 <= i13 ? Util.A07 : Arrays.copyOfRange(bArr4, i13, i8);
                                        C51481Ou2 c51481Ou2 = new C51481Ou2("GEOB");
                                        c51481Ou2.A02 = strA03;
                                        c51481Ou2.A01 = strA0w;
                                        c51481Ou2.A00 = strA0w2;
                                        c51481Ou2.A03 = bArrCopyOfRange2;
                                        c51475Otw = c51481Ou2;
                                    }
                                } else if (i == 2) {
                                    if (iA0B3 == 80) {
                                        if (iA0B4 == 73 && iA0B5 == 67) {
                                            iA0B2 = c6oj.A0B();
                                            Charset charsetA052 = A05(iA0B2);
                                            int i14 = iA0D - 1;
                                            byte[] bArr5 = new byte[i14];
                                            c6oj.A0a(bArr5, 0, i14);
                                            if (i != 2) {
                                                lowerCase = AbstractC10760Rg.A0Z("image/", Ascii.toLowerCase(AbstractC50865Og0.A0y(bArr5, 0, 3)));
                                                if ("image/jpg".equals(lowerCase)) {
                                                    lowerCase = "image/jpeg";
                                                }
                                            } else {
                                                i4 = 0;
                                                while (true) {
                                                    if (i4 >= i14) {
                                                        i4 = i14;
                                                        break;
                                                    }
                                                    if (bArr5[i4] == 0) {
                                                        break;
                                                    }
                                                    i4++;
                                                }
                                                lowerCase = Ascii.toLowerCase(AbstractC50865Og0.A0y(bArr5, 0, i4));
                                                if (lowerCase.indexOf(47) == -1) {
                                                    lowerCase = AbstractC10760Rg.A0Z("image/", lowerCase);
                                                }
                                            }
                                            int i15 = bArr5[i4 + 1] & 255;
                                            int i16 = i4 + 2;
                                            int iA014 = A01(bArr5, i16, iA0B2);
                                            String strA0w3 = AbstractC50865Og0.A0w(charsetA052, bArr5, iA014, i16);
                                            if (iA0B2 == 0) {
                                                int i17 = iA0B2 == 3 ? 1 : 2;
                                                int i18 = iA014 + i17;
                                                byte[] bArrCopyOfRange3 = i14 <= i18 ? Util.A07 : Arrays.copyOfRange(bArr5, i18, i14);
                                                C51480Ou1 c51480Ou1 = new C51480Ou1("APIC");
                                                c51480Ou1.A02 = lowerCase;
                                                c51480Ou1.A01 = strA0w3;
                                                c51480Ou1.A00 = i15;
                                                c51480Ou1.A03 = bArrCopyOfRange3;
                                                c51475Otw = c51480Ou1;
                                            }
                                        }
                                    } else if (iA0B3 == 67) {
                                        if (iA0B4 == 79) {
                                            if (iA0B5 == 77 && (iA0B == 77 || i == 2)) {
                                                if (iA0D >= 4) {
                                                    int iA0B9 = c6oj.A0B();
                                                    Charset charsetA053 = A05(iA0B9);
                                                    byte[] bArr6 = new byte[3];
                                                    c6oj.A0a(bArr6, 0, 3);
                                                    String str = new String(bArr6, 0, 3);
                                                    int i19 = iA0D - 4;
                                                    byte[] bArr7 = new byte[i19];
                                                    c6oj.A0a(bArr7, 0, iA0D - 4);
                                                    int iA015 = A01(bArr7, 0, iA0B9);
                                                    String strA0v2 = AbstractC50863Ofy.A0v(charsetA053, bArr7, 0, iA015);
                                                    if (iA0B9 != 0) {
                                                        int i20 = iA0B9 == 3 ? 1 : 2;
                                                        int i21 = iA015 + i20;
                                                        int iA016 = A01(bArr7, i21, iA0B9);
                                                        c51482Ou3 = new C51482Ou3(str, strA0v2, (iA016 <= i21 || iA016 > i19) ? "" : AbstractC50865Og0.A0w(charsetA053, bArr7, iA016, i21));
                                                    }
                                                }
                                            }
                                        } else if (iA0B4 == 72) {
                                            if (iA0B5 == 65 && iA0B == 80) {
                                                int i22 = c6oj.A01;
                                                byte[] bArr8 = c6oj.A02;
                                                int i23 = i22;
                                                while (true) {
                                                    int length = bArr8.length;
                                                    if (i23 >= length) {
                                                        i23 = length;
                                                        break;
                                                    }
                                                    if (bArr8[i23] == 0) {
                                                        break;
                                                    }
                                                    i23++;
                                                }
                                                String strA0y2 = AbstractC50865Og0.A0y(bArr8, i22, i23 - i22);
                                                int iA0C = AbstractC50865Og0.A0C(c6oj, i23 + 1);
                                                int iA06 = c6oj.A06();
                                                long jA0L = c6oj.A0L();
                                                if (jA0L == KeyPairVersion.UINT32MAX) {
                                                    jA0L = -1;
                                                }
                                                long jA0L2 = c6oj.A0L();
                                                if (jA0L2 == KeyPairVersion.UINT32MAX) {
                                                    jA0L2 = -1;
                                                }
                                                ArrayList arrayListA0t = AnonymousClass001.A0t();
                                                int i24 = i22 + iA0D;
                                                while (c6oj.A01 < i24) {
                                                    AbstractC51147Okx abstractC51147OkxA02 = A02(c6oj, i, i2, z);
                                                    if (abstractC51147OkxA02 != null) {
                                                        arrayListA0t.add(abstractC51147OkxA02);
                                                    }
                                                }
                                                AbstractC51147Okx[] abstractC51147OkxArr = (AbstractC51147Okx[]) arrayListA0t.toArray(new AbstractC51147Okx[0]);
                                                C51476Otx c51476Otx = new C51476Otx("CHAP");
                                                c51476Otx.A04 = strA0y2;
                                                c51476Otx.A01 = iA0C;
                                                c51476Otx.A00 = iA06;
                                                c51476Otx.A03 = jA0L;
                                                c51476Otx.A02 = jA0L2;
                                                c51476Otx.A05 = abstractC51147OkxArr;
                                                c51475Otw = c51476Otx;
                                            }
                                        } else if (iA0B4 == 84 && iA0B5 == 79 && iA0B == 67) {
                                            int i25 = c6oj.A01;
                                            byte[] bArr9 = c6oj.A02;
                                            int i26 = i25;
                                            while (true) {
                                                int length2 = bArr9.length;
                                                if (i26 >= length2) {
                                                    i26 = length2;
                                                    break;
                                                }
                                                if (bArr9[i26] == 0) {
                                                    break;
                                                }
                                                i26++;
                                            }
                                            Charset charset = StandardCharsets.ISO_8859_1;
                                            String strA0v3 = AbstractC50863Ofy.A0v(charset, bArr9, i25, i26 - i25);
                                            int iA09 = AbstractC50865Og0.A09(c6oj, i26 + 1);
                                            boolean zA1N6 = AnonymousClass001.A1N(iA09 & 2);
                                            boolean zA1N7 = AnonymousClass001.A1N(iA09 & 1);
                                            int iA0B10 = c6oj.A0B();
                                            String[] strArr = new String[iA0B10];
                                            for (int i27 = 0; i27 < iA0B10; i27++) {
                                                int i28 = c6oj.A01;
                                                byte[] bArr10 = c6oj.A02;
                                                int i29 = i28;
                                                while (true) {
                                                    int length3 = bArr10.length;
                                                    if (i29 >= length3) {
                                                        i29 = length3;
                                                        break;
                                                    }
                                                    if (bArr10[i29] != 0) {
                                                        i29++;
                                                    }
                                                }
                                                strArr[i27] = AbstractC50865Og0.A0w(charset, bArr10, i29, i28);
                                                c6oj.A0X(i29 + 1);
                                            }
                                            ArrayList arrayListA0t2 = AnonymousClass001.A0t();
                                            int i30 = i25 + iA0D;
                                            while (c6oj.A01 < i30) {
                                                AbstractC51147Okx abstractC51147OkxA022 = A02(c6oj, i, i2, z);
                                                if (abstractC51147OkxA022 != null) {
                                                    arrayListA0t2.add(abstractC51147OkxA022);
                                                }
                                            }
                                            AbstractC51147Okx[] abstractC51147OkxArr2 = (AbstractC51147Okx[]) arrayListA0t2.toArray(new AbstractC51147Okx[0]);
                                            C51474Otv c51474Otv = new C51474Otv("CTOC");
                                            c51474Otv.A00 = strA0v3;
                                            c51474Otv.A02 = zA1N6;
                                            c51474Otv.A01 = zA1N7;
                                            c51474Otv.A04 = strArr;
                                            c51474Otv.A03 = abstractC51147OkxArr2;
                                            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                            c51482Ou3 = c51474Otv;
                                        }
                                        c6oj.A0X(i3);
                                        e = null;
                                        abstractC51147Okx = c51482Ou3;
                                        if (c51482Ou3 != null) {
                                        }
                                    } else if (iA0B3 == 77 && iA0B4 == 76 && iA0B5 == 76 && iA0B == 84) {
                                        int iA0G2 = c6oj.A0G();
                                        int iA0D2 = c6oj.A0D();
                                        int iA0D3 = c6oj.A0D();
                                        int iA0B11 = c6oj.A0B();
                                        int iA0B12 = c6oj.A0B();
                                        C133336Oj c133336OjA0L = AbstractC50866Og1.A0L(c6oj);
                                        int i31 = ((iA0D - 10) * 8) / (iA0B11 + iA0B12);
                                        int[] iArr = new int[i31];
                                        int[] iArr2 = new int[i31];
                                        for (int i32 = 0; i32 < i31; i32++) {
                                            int iA03 = c133336OjA0L.A03(iA0B11);
                                            int iA032 = c133336OjA0L.A03(iA0B12);
                                            iArr[i32] = iA03;
                                            iArr2[i32] = iA032;
                                        }
                                        C51475Otw c51475Otw2 = new C51475Otw("MLLT");
                                        c51475Otw2.A02 = iA0G2;
                                        c51475Otw2.A00 = iA0D2;
                                        c51475Otw2.A01 = iA0D3;
                                        c51475Otw2.A03 = iArr;
                                        c51475Otw2.A04 = iArr2;
                                        c51475Otw = c51475Otw2;
                                    }
                                    String strA042 = A04(i, iA0B3, iA0B4, iA0B5, iA0B);
                                    byte[] bArrA1Z = AbstractC50866Og1.A1Z(c6oj, iA0D);
                                    C51473Otu c51473Otu = new C51473Otu(strA042);
                                    c51473Otu.A00 = bArrA1Z;
                                    c51475Otw = c51473Otu;
                                } else {
                                    if (iA0B3 == 65) {
                                        if (iA0B4 == 80 && iA0B5 == 73 && iA0B == 67) {
                                            iA0B2 = c6oj.A0B();
                                            Charset charsetA0522 = A05(iA0B2);
                                            int i142 = iA0D - 1;
                                            byte[] bArr52 = new byte[i142];
                                            c6oj.A0a(bArr52, 0, i142);
                                            if (i != 2) {
                                            }
                                            int i152 = bArr52[i4 + 1] & 255;
                                            int i162 = i4 + 2;
                                            int iA0142 = A01(bArr52, i162, iA0B2);
                                            String strA0w32 = AbstractC50865Og0.A0w(charsetA0522, bArr52, iA0142, i162);
                                            if (iA0B2 == 0) {
                                            }
                                        }
                                    }
                                    String strA0422 = A04(i, iA0B3, iA0B4, iA0B5, iA0B);
                                    byte[] bArrA1Z2 = AbstractC50866Og1.A1Z(c6oj, iA0D);
                                    C51473Otu c51473Otu2 = new C51473Otu(strA0422);
                                    c51473Otu2.A00 = bArrA1Z2;
                                    c51475Otw = c51473Otu2;
                                }
                                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                c51482Ou3 = c51475Otw;
                                c6oj.A0X(i3);
                                e = null;
                                abstractC51147Okx = c51482Ou3;
                                if (c51482Ou3 != null) {
                                }
                            } else if (iA0B4 == 88 && iA0B5 == 88 && (i == 2 || iA0B == 88)) {
                                if (iA0D >= 1) {
                                    int iA0B13 = c6oj.A0B();
                                    int i33 = iA0D - 1;
                                    byte[] bArr11 = new byte[i33];
                                    c6oj.A0a(bArr11, 0, iA0D - 1);
                                    int iA017 = A01(bArr11, 0, iA0B13);
                                    String strA0v4 = AbstractC50863Ofy.A0v(A05(iA0B13), bArr11, 0, iA017);
                                    if (iA0B13 != 0) {
                                        int i34 = iA0B13 == 3 ? 1 : 2;
                                        int i35 = iA017 + i34;
                                        int i36 = i35;
                                        while (true) {
                                            if (i36 >= i33) {
                                                i36 = i33;
                                                break;
                                            }
                                            if (bArr11[i36] == 0) {
                                                break;
                                            }
                                            i36++;
                                        }
                                        String strA0w4 = (i36 <= i35 || i36 > i33) ? "" : AbstractC50865Og0.A0w(StandardCharsets.ISO_8859_1, bArr11, i36, i35);
                                        C51478Otz c51478Otz = new C51478Otz("WXXX");
                                        c51478Otz.A00 = strA0v4;
                                        c51478Otz.A01 = strA0w4;
                                        c51475Otw = c51478Otz;
                                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                        c51482Ou3 = c51475Otw;
                                        c6oj.A0X(i3);
                                        e = null;
                                        abstractC51147Okx = c51482Ou3;
                                        if (c51482Ou3 != null) {
                                        }
                                    }
                                }
                                c51482Ou3 = null;
                                c6oj.A0X(i3);
                                e = null;
                                abstractC51147Okx = c51482Ou3;
                                if (c51482Ou3 != null) {
                                }
                            } else {
                                String strA043 = A04(i, iA0B3, iA0B4, iA0B5, iA0B);
                                byte[] bArr12 = new byte[iA0D];
                                c6oj.A0a(bArr12, 0, iA0D);
                                int i37 = 0;
                                while (true) {
                                    if (i37 >= iA0D) {
                                        i37 = iA0D;
                                        break;
                                    }
                                    if (bArr12[i37] == 0) {
                                        break;
                                    }
                                    i37++;
                                }
                                String strA0y3 = AbstractC50865Og0.A0y(bArr12, 0, i37);
                                C51478Otz c51478Otz2 = new C51478Otz(strA043);
                                c51478Otz2.A00 = null;
                                c51478Otz2.A01 = strA0y3;
                                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                c51482Ou3 = c51478Otz2;
                                c6oj.A0X(i3);
                                e = null;
                                abstractC51147Okx = c51482Ou3;
                                if (c51482Ou3 != null) {
                                }
                            }
                        } catch (Exception | OutOfMemoryError e) {
                            e = e;
                        }
                        AbstractC116545dq.A06("Id3Decoder", AbstractC10760Rg.A0H(iA0D, "Failed to decode frame: id=", A04(i, iA0B3, iA0B4, iA0B5, iA0B), ", frameSize="), e);
                        return abstractC51147Okx;
                    } finally {
                        c6oj.A0X(i3);
                    }
                }
                zA1N5 = AnonymousClass001.A1N(iA0G & 128);
                zA1N3 = AnonymousClass001.A1N(iA0G & 64);
                zA1N = AnonymousClass001.A1N(iA0G & 32);
                zA1N4 = false;
                zA1N2 = zA1N5;
                if (!zA1N2 && !zA1N3) {
                    if (zA1N) {
                        iA0D--;
                        c6oj.A0Y(1);
                    }
                    if (zA1N5) {
                        iA0D -= 4;
                        c6oj.A0Y(4);
                    }
                    if (zA1N4) {
                        iA0D = A00(c6oj, iA0D);
                    }
                    int i42 = 2;
                    if (iA0B3 != 84) {
                    }
                    AbstractC116545dq.A06("Id3Decoder", AbstractC10760Rg.A0H(iA0D, "Failed to decode frame: id=", A04(i, iA0B3, iA0B4, iA0B5, iA0B), ", frameSize="), e);
                    return abstractC51147Okx;
                }
                AbstractC116545dq.A04("Id3Decoder", "Skipping unsupported compressed or encrypted frame");
            }
        }
        return null;
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x0022  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static ImmutableList A03(byte[] bArr, int i, int i2) {
        int i3;
        if (i2 < bArr.length) {
            ImmutableList.Builder builder = ImmutableList.builder();
            while (true) {
                int iA01 = A01(bArr, i2, i);
                if (i2 >= iA01) {
                    break;
                }
                builder.add((Object) AbstractC50863Ofy.A0v(A05(i), bArr, i2, iA01 - i2));
                if (i != 0) {
                    i3 = 2;
                    if (i == 3) {
                        i3 = 1;
                    }
                }
                i2 = i3 + iA01;
            }
            ImmutableList immutableListBuild = builder.build();
            if (!immutableListBuild.isEmpty()) {
                return immutableListBuild;
            }
        }
        return ImmutableList.m411of((Object) "");
    }

    public static String A04(int i, int i2, int i3, int i4, int i5) {
        Object[] objArrA1L;
        String str;
        Locale locale = Locale.US;
        if (i == 2) {
            objArrA1L = AbstractC44815L6u.A1Z(Integer.valueOf(i2), i3, i4);
            str = "%c%c%c";
        } else {
            objArrA1L = AbstractC93764aE.A1L(i2, i3, i4, i5);
            str = "%c%c%c%c";
        }
        return String.format(locale, str, objArrA1L);
    }

    public static Charset A05(int i) {
        return i != 1 ? i != 2 ? i != 3 ? StandardCharsets.ISO_8859_1 : StandardCharsets.UTF_8 : StandardCharsets.UTF_16BE : StandardCharsets.UTF_16;
    }

    /* JADX WARN: Removed duplicated region for block: B:28:0x0052  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x0055  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static boolean A06(C6OJ c6oj, int i, int i2, boolean z) {
        int iA0D;
        long jA0D;
        int iA0G;
        boolean zA1N;
        int i3;
        boolean z2;
        int i4;
        int i5 = c6oj.A01;
        while (c6oj.A05() >= i2) {
            try {
                if (i >= 3) {
                    iA0D = c6oj.A06();
                    jA0D = c6oj.A0L();
                    iA0G = c6oj.A0G();
                } else {
                    iA0D = c6oj.A0D();
                    jA0D = c6oj.A0D();
                    iA0G = 0;
                }
                if (iA0D == 0 && jA0D == 0 && iA0G == 0) {
                    break;
                }
                if (i == 4) {
                    if (!z) {
                        if ((8421504 & jA0D) != 0) {
                            return false;
                        }
                        jA0D = AbstractC50867Og2.A0E(jA0D);
                    }
                    zA1N = AnonymousClass001.A1N(iA0G & 64);
                    i3 = iA0G & 1;
                } else if (i == 3) {
                    zA1N = AnonymousClass001.A1N(iA0G & 32);
                    i3 = iA0G & 128;
                } else {
                    zA1N = false;
                    i4 = zA1N ? 1 : 0;
                    if (z2) {
                        i4 += 4;
                    }
                    if (jA0D >= i4 || c6oj.A05() < jA0D) {
                        return false;
                    }
                    c6oj.A0Y((int) jA0D);
                }
                z2 = i3 != 0;
                if (zA1N) {
                }
                if (z2) {
                }
                if (jA0D >= i4) {
                }
                return false;
            } finally {
                c6oj.A0X(i5);
            }
        }
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:40:0x00a3  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0027  */
    @Override // p000X.AbstractC158377bj
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public C6OY A07(C6L2 c6l2, ByteBuffer byteBuffer) {
        String strA0V;
        boolean z;
        byte[] bArrArray = byteBuffer.array();
        int iLimit = byteBuffer.limit();
        int iA00 = 0;
        boolean z2 = false;
        int i = 0;
        ArrayList arrayListA0t = AnonymousClass001.A0t();
        C6OJ c6oj = new C6OJ(bArrArray, iLimit);
        if (c6oj.A05() < 10) {
            strA0V = "Data too short to be an ID3 tag";
        } else {
            int iA0D = c6oj.A0D();
            boolean z3 = false;
            if (iA0D == 4801587) {
                int iA0B = c6oj.A0B();
                int iA0B2 = AbstractC50863Ofy.A0B(c6oj, 1);
                int iA0A = c6oj.A0A();
                if (iA0B == 2) {
                    if ((iA0B2 & 64) != 0) {
                        strA0V = "Skipped ID3 tag with majorVersion=2 and undefined compression scheme";
                    }
                    if ((iA0B2 & 128) != 0) {
                        z3 = true;
                    }
                    i = iA0B;
                    z2 = z3;
                    iA00 = iA0A;
                    z = true;
                } else if (iA0B == 3) {
                    if ((iA0B2 & 64) != 0) {
                        int iA06 = c6oj.A06();
                        c6oj.A0Y(iA06);
                        iA0A -= iA06 + 4;
                    }
                    if ((iA0B2 & 128) != 0) {
                    }
                    i = iA0B;
                    z2 = z3;
                    iA00 = iA0A;
                    z = true;
                } else if (iA0B == 4) {
                    if ((iA0B2 & 64) != 0) {
                        int iA0A2 = c6oj.A0A();
                        c6oj.A0Y(iA0A2 - 4);
                        iA0A -= iA0A2;
                    }
                    if ((iA0B2 & 16) != 0) {
                        iA0A -= 10;
                    }
                    i = iA0B;
                    z2 = z3;
                    iA00 = iA0A;
                    z = true;
                } else {
                    strA0V = AbstractC10760Rg.A0V("Skipped ID3 tag with unsupported majorVersion=", iA0B);
                }
                if (z) {
                    int i2 = c6oj.A01;
                    int i3 = i == 2 ? 6 : 10;
                    if (z2) {
                        iA00 = A00(c6oj, iA00);
                    }
                    c6oj.A0W(i2 + iA00);
                    boolean z4 = false;
                    if (!A06(c6oj, i, i3, false)) {
                        if (i == 4 && A06(c6oj, 4, i3, true)) {
                            z4 = true;
                        } else {
                            AbstractC50865Og0.A1U("Failed to validate ID3 tag with majorVersion=", i, "Id3Decoder");
                        }
                    }
                    while (c6oj.A05() >= i3) {
                        AbstractC51147Okx abstractC51147OkxA02 = A02(c6oj, i, i3, z4);
                        if (abstractC51147OkxA02 != null) {
                            arrayListA0t.add(abstractC51147OkxA02);
                        }
                    }
                    return new C6OY(arrayListA0t);
                }
                return null;
            }
            strA0V = AbstractC10760Rg.A0Z("Unexpected first three bytes of ID3 tag header: 0x", String.format("%06X", AnonymousClass001.A1Z(iA0D)));
        }
        AbstractC116545dq.A04("Id3Decoder", strA0V);
        z = false;
        if (z) {
        }
        return null;
    }
}
