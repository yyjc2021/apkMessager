package p000X;

import androidx.media3.common.util.Util;
import com.facebook.privacy.e2ee.KeyPairVersion;
import com.google.common.base.Ascii;
import com.google.common.collect.ImmutableList;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Locale;
import redex.C$StoreFenceHelper;

/* renamed from: X.QnO, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public abstract class AbstractC54060QnO {
    public static final C53284QAl A00 = new Object() { // from class: X.QAl
    };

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

    /* JADX WARN: Removed duplicated region for block: B:11:0x0022  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static ImmutableList A02(byte[] bArr, int i, int i2) {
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

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:129:0x0213  */
    /* JADX WARN: Removed duplicated region for block: B:152:0x026b A[Catch: all -> 0x04d3, Exception | OutOfMemoryError -> 0x04d8, TryCatch #0 {all -> 0x04d3, blocks: (B:48:0x00c6, B:53:0x00e7, B:54:0x00f5, B:57:0x00fe, B:66:0x0128, B:71:0x0149, B:73:0x014d, B:75:0x0151, B:77:0x0155, B:258:0x04b4, B:259:0x04b8, B:260:0x04c3, B:82:0x0161, B:84:0x016e, B:86:0x0172, B:88:0x0176, B:96:0x0199, B:98:0x01a2, B:100:0x01a6, B:102:0x01aa, B:104:0x01b2, B:105:0x01b4, B:106:0x01c1, B:115:0x01d8, B:117:0x01eb, B:119:0x01ef, B:121:0x01f3, B:124:0x0205, B:130:0x0215, B:133:0x021f, B:135:0x0226, B:137:0x022a, B:139:0x0231, B:138:0x022d, B:150:0x0257, B:152:0x026b, B:155:0x0282, B:169:0x02bf, B:171:0x02c3, B:173:0x02ca, B:172:0x02c6, B:158:0x0298, B:160:0x029c, B:162:0x02a0, B:164:0x02b1, B:257:0x04a4, B:182:0x02ea, B:187:0x0317, B:192:0x0325, B:193:0x0329, B:199:0x033b, B:200:0x0340, B:202:0x0343, B:204:0x0347, B:206:0x034b, B:209:0x036a, B:212:0x0374, B:213:0x0379, B:215:0x037d, B:217:0x0389, B:218:0x038f, B:222:0x03bb, B:223:0x03c0, B:225:0x03c3, B:227:0x03c7, B:229:0x03cb, B:231:0x03e7, B:233:0x03f0, B:234:0x03f7, B:236:0x03fa, B:238:0x03fe, B:240:0x0402, B:241:0x0412, B:242:0x0417, B:244:0x041b, B:246:0x0427, B:247:0x042b, B:253:0x0459, B:255:0x047f, B:256:0x048e), top: B:272:0x0083 }] */
    /* JADX WARN: Removed duplicated region for block: B:156:0x0295  */
    /* JADX WARN: Removed duplicated region for block: B:166:0x02b8  */
    /* JADX WARN: Removed duplicated region for block: B:168:0x02bd  */
    /* JADX WARN: Removed duplicated region for block: B:174:0x02db  */
    /* JADX WARN: Removed duplicated region for block: B:186:0x0315  */
    /* JADX WARN: Removed duplicated region for block: B:194:0x0330  */
    /* JADX WARN: Removed duplicated region for block: B:264:0x04d2 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:35:0x0085  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x00e6  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x0119  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x0148  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static AbstractC54207QyL A03(C6OJ c6oj, C53284QAl c53284QAl, int i, int i2, boolean z) {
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
        PcF pcF;
        AbstractC54207QyL pcM;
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
        AbstractC54207QyL abstractC54207QyL = null;
        if (iA0B3 == 0 && iA0B4 == 0 && iA0B5 == 0 && iA0B == 0 && iA0D == 0 && iA0G == 0) {
            i3 = c6oj.A00;
        } else {
            i3 = c6oj.A01 + iA0D;
            if (i3 > c6oj.A00) {
                AbstractC116545dq.A04("Id3Decoder", "Frame size exceeds remaining tag data");
                i3 = c6oj.A00;
            } else if (c53284QAl == null) {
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
                                        pcM = null;
                                    } else {
                                        int iA0B6 = c6oj.A0B();
                                        byte[] bArr = new byte[iA0D - 1];
                                        c6oj.A0a(bArr, 0, iA0D - 1);
                                        pcM = new PcN(strA04, null, A02(bArr, iA0B6, 0));
                                    }
                                } else if (iA0D >= 1) {
                                    int iA0B7 = c6oj.A0B();
                                    byte[] bArr2 = new byte[iA0D - 1];
                                    c6oj.A0a(bArr2, 0, iA0D - 1);
                                    int iA01 = A01(bArr2, 0, iA0B7);
                                    String strA0v = AbstractC50863Ofy.A0v(A05(iA0B7), bArr2, 0, iA01);
                                    if (iA0B7 != 0) {
                                        int i5 = iA0B7 == 3 ? 1 : 2;
                                        pcM = new PcN("TXXX", strA0v, A02(bArr2, iA0B7, iA01 + i5));
                                    }
                                } else {
                                    pcM = null;
                                }
                                c6oj.A0X(i3);
                                e = null;
                                abstractC54207QyL = pcM;
                                if (pcM != null) {
                                    return pcM;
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
                                    PcH pcH = new PcH("PRIV");
                                    pcH.A00 = strA0y;
                                    pcH.A01 = bArrCopyOfRange;
                                    pcF = pcH;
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
                                        PcL pcL = new PcL("GEOB");
                                        pcL.A02 = strA03;
                                        pcL.A01 = strA0w;
                                        pcL.A00 = strA0w2;
                                        pcL.A03 = bArrCopyOfRange2;
                                        pcF = pcL;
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
                                                PcK pcK = new PcK("APIC");
                                                pcK.A02 = lowerCase;
                                                pcK.A01 = strA0w3;
                                                pcK.A00 = i15;
                                                pcK.A03 = bArrCopyOfRange3;
                                                pcF = pcK;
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
                                                        pcM = new PcM(str, strA0v2, (iA016 <= i21 || iA016 > i19) ? "" : AbstractC50865Og0.A0w(charsetA053, bArr7, iA016, i21));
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
                                                    AbstractC54207QyL abstractC54207QyLA03 = A03(c6oj, c53284QAl, i, i2, z);
                                                    if (abstractC54207QyLA03 != null) {
                                                        arrayListA0t.add(abstractC54207QyLA03);
                                                    }
                                                }
                                                AbstractC54207QyL[] abstractC54207QyLArr = (AbstractC54207QyL[]) arrayListA0t.toArray(new AbstractC54207QyL[0]);
                                                PcG pcG = new PcG("CHAP");
                                                pcG.A04 = strA0y2;
                                                pcG.A01 = iA0C;
                                                pcG.A00 = iA06;
                                                pcG.A03 = jA0L;
                                                pcG.A02 = jA0L2;
                                                pcG.A05 = abstractC54207QyLArr;
                                                pcF = pcG;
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
                                                AbstractC54207QyL abstractC54207QyLA032 = A03(c6oj, c53284QAl, i, i2, z);
                                                if (abstractC54207QyLA032 != null) {
                                                    arrayListA0t2.add(abstractC54207QyLA032);
                                                }
                                            }
                                            AbstractC54207QyL[] abstractC54207QyLArr2 = (AbstractC54207QyL[]) arrayListA0t2.toArray(new AbstractC54207QyL[0]);
                                            PcE pcE = new PcE("CTOC");
                                            pcE.A00 = strA0v3;
                                            pcE.A02 = zA1N6;
                                            pcE.A01 = zA1N7;
                                            pcE.A04 = strArr;
                                            pcE.A03 = abstractC54207QyLArr2;
                                            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                            pcM = pcE;
                                        }
                                        c6oj.A0X(i3);
                                        e = null;
                                        abstractC54207QyL = pcM;
                                        if (pcM != null) {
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
                                        PcF pcF2 = new PcF("MLLT");
                                        pcF2.A02 = iA0G2;
                                        pcF2.A00 = iA0D2;
                                        pcF2.A01 = iA0D3;
                                        pcF2.A03 = iArr;
                                        pcF2.A04 = iArr2;
                                        pcF = pcF2;
                                    }
                                    String strA042 = A04(i, iA0B3, iA0B4, iA0B5, iA0B);
                                    byte[] bArrA1Z = AbstractC50866Og1.A1Z(c6oj, iA0D);
                                    PcD pcD = new PcD(strA042);
                                    pcD.A00 = bArrA1Z;
                                    pcF = pcD;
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
                                    PcD pcD2 = new PcD(strA0422);
                                    pcD2.A00 = bArrA1Z2;
                                    pcF = pcD2;
                                }
                                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                pcM = pcF;
                                c6oj.A0X(i3);
                                e = null;
                                abstractC54207QyL = pcM;
                                if (pcM != null) {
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
                                        PcI pcI = new PcI("WXXX");
                                        pcI.A00 = strA0v4;
                                        pcI.A01 = strA0w4;
                                        pcF = pcI;
                                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                        pcM = pcF;
                                        c6oj.A0X(i3);
                                        e = null;
                                        abstractC54207QyL = pcM;
                                        if (pcM != null) {
                                        }
                                    }
                                }
                                pcM = null;
                                c6oj.A0X(i3);
                                e = null;
                                abstractC54207QyL = pcM;
                                if (pcM != null) {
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
                                PcI pcI2 = new PcI(strA043);
                                pcI2.A00 = null;
                                pcI2.A01 = strA0y3;
                                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                pcM = pcI2;
                                c6oj.A0X(i3);
                                e = null;
                                abstractC54207QyL = pcM;
                                if (pcM != null) {
                                }
                            }
                        } catch (Exception | OutOfMemoryError e) {
                            e = e;
                        }
                        AbstractC116545dq.A06("Id3Decoder", AbstractC10760Rg.A0H(iA0D, "Failed to decode frame: id=", A04(i, iA0B3, iA0B4, iA0B5, iA0B), ", frameSize="), e);
                        return abstractC54207QyL;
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
                    return abstractC54207QyL;
                }
                AbstractC116545dq.A04("Id3Decoder", "Skipping unsupported compressed or encrypted frame");
            }
        }
        return null;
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
}
