package p000X;

import com.facebook.media.attachment.Kaleidoscope;
import java.math.BigDecimal;

/* renamed from: X.Qjl, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C53953Qjl {
    static {
        byte[] bArr = AbstractC53640QUk.A00;
    }

    /* JADX WARN: Removed duplicated region for block: B:106:0x015f  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x0105 A[Catch: ArithmeticException -> 0x02a6, PHI: r7 r10
      0x0105: PHI (r7v6 char) = (r7v5 char), (r7v18 char) binds: [B:44:0x009a, B:70:0x00f5] A[DONT_GENERATE, DONT_INLINE]
      0x0105: PHI (r10v8 int) = (r10v7 int), (r10v12 int) binds: [B:44:0x009a, B:70:0x00f5] A[DONT_GENERATE, DONT_INLINE], TryCatch #0 {ArithmeticException -> 0x02a6, blocks: (B:3:0x0008, B:9:0x001b, B:18:0x0036, B:21:0x0043, B:28:0x005f, B:30:0x0065, B:34:0x006d, B:40:0x008a, B:42:0x0095, B:45:0x009c, B:48:0x00a2, B:54:0x00ba, B:56:0x00c0, B:60:0x00c8, B:66:0x00e5, B:68:0x00f0, B:71:0x00f7, B:73:0x00fb, B:74:0x00ff, B:76:0x010b, B:78:0x0111, B:80:0x0115, B:94:0x0140, B:101:0x0154, B:107:0x0160, B:86:0x0123, B:88:0x0127, B:75:0x0105, B:16:0x0030, B:180:0x029f, B:181:0x02a5, B:110:0x017b, B:124:0x01af, B:126:0x01b8, B:136:0x0203, B:132:0x01cc, B:134:0x01f8, B:137:0x0206, B:140:0x020e, B:142:0x0214, B:146:0x0220, B:162:0x0254, B:164:0x025a, B:168:0x0262, B:171:0x026d, B:175:0x0281, B:177:0x028c, B:154:0x0234, B:145:0x0219, B:117:0x0191, B:120:0x0199, B:179:0x0298), top: B:185:0x0008 }] */
    /* JADX WARN: Removed duplicated region for block: B:86:0x0123 A[Catch: ArithmeticException -> 0x02a6, PHI: r17
      0x0123: PHI (r17v3 boolean) = (r17v2 boolean), (r17v5 boolean) binds: [B:83:0x011d, B:85:0x0121] A[DONT_GENERATE, DONT_INLINE], TryCatch #0 {ArithmeticException -> 0x02a6, blocks: (B:3:0x0008, B:9:0x001b, B:18:0x0036, B:21:0x0043, B:28:0x005f, B:30:0x0065, B:34:0x006d, B:40:0x008a, B:42:0x0095, B:45:0x009c, B:48:0x00a2, B:54:0x00ba, B:56:0x00c0, B:60:0x00c8, B:66:0x00e5, B:68:0x00f0, B:71:0x00f7, B:73:0x00fb, B:74:0x00ff, B:76:0x010b, B:78:0x0111, B:80:0x0115, B:94:0x0140, B:101:0x0154, B:107:0x0160, B:86:0x0123, B:88:0x0127, B:75:0x0105, B:16:0x0030, B:180:0x029f, B:181:0x02a5, B:110:0x017b, B:124:0x01af, B:126:0x01b8, B:136:0x0203, B:132:0x01cc, B:134:0x01f8, B:137:0x0206, B:140:0x020e, B:142:0x0214, B:146:0x0220, B:162:0x0254, B:164:0x025a, B:168:0x0262, B:171:0x026d, B:175:0x0281, B:177:0x028c, B:154:0x0234, B:145:0x0219, B:117:0x0191, B:120:0x0199, B:179:0x0298), top: B:185:0x0008 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static BigDecimal A00(CharSequence charSequence) {
        long j;
        int i;
        int i2;
        int i3;
        int i4;
        int i5;
        long j2;
        int i6;
        boolean zA1U;
        boolean z;
        int length = charSequence.length();
        int i7 = 0;
        try {
            if (((charSequence.length() - length) | length) < 0) {
                throw AnonymousClass001.A0L("offset < 0 or length > str.length");
            }
            if (!C18O.A1U(length, 32)) {
                char cCharAt = 0 < length ? charSequence.charAt(0) : (char) 0;
                boolean zA1P = AnonymousClass001.A1P(cCharAt, 45);
                if (zA1P || cCharAt == '+') {
                    i7 = 1;
                    cCharAt = 1 < length ? charSequence.charAt(1) : (char) 0;
                    if (cCharAt == 0) {
                        throw AbstractC50863Ofy.A0k("illegal syntax");
                    }
                }
                int i8 = i7;
                int i9 = -1;
                long j3 = 0;
                boolean zA1U2 = false;
                while (i7 < length) {
                    cCharAt = charSequence.charAt(i7);
                    char c = (char) (cCharAt - '0');
                    if (c >= '\n') {
                        if (cCharAt != '.') {
                            break;
                        }
                        zA1U2 |= C18O.A1S(i9);
                        int i10 = i7;
                        while (i10 < length - 4) {
                            int i11 = i10 + 1;
                            int iA00 = C54045Qmw.A00((charSequence.charAt(i11 + 3) << 48) | charSequence.charAt(i11) | (charSequence.charAt(i11 + 1) << 16) | (charSequence.charAt(i11 + 2) << 32));
                            if (iA00 < 0) {
                                break;
                            }
                            j3 = (j3 * 10000) + iA00;
                            i10 += 4;
                        }
                        i9 = i7;
                        i7 = i10;
                    } else {
                        j3 = (j3 * 10) + c;
                    }
                    i7++;
                }
                int i12 = i7 - i8;
                if (i9 < 0) {
                    i9 = i7;
                    j = 0;
                } else {
                    i12--;
                    j = (i9 - i7) + 1;
                }
                if ((cCharAt | ' ') == 101) {
                    i2 = i7 + 1;
                    char cCharAt2 = i2 < length ? charSequence.charAt(i2) : (char) 0;
                    boolean zA1P2 = AnonymousClass001.A1P(cCharAt2, 45);
                    if (zA1P2 || cCharAt2 == '+') {
                        i2++;
                        cCharAt2 = i2 < length ? charSequence.charAt(i2) : (char) 0;
                    }
                    char cCharAt3 = (char) (cCharAt2 - '0');
                    zA1U2 |= C18O.A1U(cCharAt3, 10);
                    long j4 = 0;
                    do {
                        if (j4 < 2147483647L) {
                            j4 = (j4 * 10) + cCharAt3;
                        }
                        i2++;
                        cCharAt3 = (char) ((i2 < length ? charSequence.charAt(i2) : (char) 0) - '0');
                    } while (cCharAt3 < '\n');
                    if (zA1P2) {
                        j4 = -j4;
                    }
                    j += j4;
                    i = i7;
                } else {
                    i = length;
                    i2 = i7;
                }
                AbstractC51877P7s.A01(i2, length, i12, j, zA1U2 | AnonymousClass001.A1O(i12));
                if (i12 >= 19) {
                    return C51873P7o.A00(charSequence, i8, i9, i9 + 1, i, (int) j, zA1P);
                }
                if (zA1P) {
                    j3 = -j3;
                }
                return new BigDecimal(j3).scaleByPowerOfTen((int) j);
            }
            int i13 = 0;
            char cCharAt4 = 0 < length ? charSequence.charAt(0) : (char) 0;
            boolean zA1P3 = AnonymousClass001.A1P(cCharAt4, 45);
            if (zA1P3 || cCharAt4 == '+') {
                i13 = 1;
                if (1 >= length || (cCharAt4 = charSequence.charAt(1)) == 0) {
                    throw AbstractC50863Ofy.A0k("illegal syntax");
                }
            }
            int iMin = Math.min(length - 8, Kaleidoscope.KS_CLASSIFY_ALLOW_STREAMING);
            int i14 = i13;
            while (i14 < iMin) {
                int i15 = 0;
                boolean zA1P4 = true;
                do {
                    zA1P4 &= AnonymousClass001.A1P(48, charSequence.charAt(i15 + i14));
                    i15++;
                } while (i15 < 8);
                if (!zA1P4) {
                    break;
                }
                i14 += 8;
            }
            while (i14 < length && charSequence.charAt(i14) == '0') {
                i14++;
            }
            int i16 = i14;
            while (i16 < iMin) {
                boolean zA1W = true;
                int i17 = 0;
                do {
                    zA1W &= AbstractC22357AkI.A1W((char) (charSequence.charAt(i17 + i16) - '0'), 10);
                    i17++;
                } while (i17 < 8);
                if (!zA1W) {
                    break;
                }
                i16 += 8;
            }
            while (i16 < length) {
                cCharAt4 = charSequence.charAt(i16);
                if (((char) (cCharAt4 - '0')) >= '\n') {
                    break;
                }
                i16++;
            }
            if (cCharAt4 == '.') {
                i4 = i16 + 1;
                while (i4 < iMin) {
                    int i18 = 0;
                    boolean zA1P5 = true;
                    do {
                        zA1P5 &= AnonymousClass001.A1P(48, charSequence.charAt(i18 + i4));
                        i18++;
                    } while (i18 < 8);
                    if (!zA1P5) {
                        break;
                    }
                    i4 += 8;
                }
                while (i4 < length && charSequence.charAt(i4) == '0') {
                    i4++;
                }
                int i19 = i4;
                while (i19 < iMin) {
                    boolean zA1W2 = true;
                    int i20 = 0;
                    do {
                        zA1W2 &= AbstractC22357AkI.A1W((char) (charSequence.charAt(i20 + i19) - '0'), 10);
                        i20++;
                    } while (i20 < 8);
                    if (!zA1W2) {
                        break;
                    }
                    i19 += 8;
                }
                while (i19 < length) {
                    cCharAt4 = charSequence.charAt(i19);
                    if (((char) (cCharAt4 - '0')) >= '\n') {
                        break;
                    }
                    i19++;
                }
                i5 = i16;
                i16 = i19;
                if (i5 >= 0) {
                    i3 = i19 - i4;
                    if (i14 != i5) {
                        i3 = (i19 - i14) - 1;
                    }
                    j2 = (i5 - i19) + 1;
                } else {
                    i3 = i16 - i14;
                    i4 = i16;
                    i5 = i16;
                    j2 = 0;
                }
            }
            if ((cCharAt4 | ' ') == 101) {
                i6 = i16 + 1;
                char cCharAt5 = i6 < length ? charSequence.charAt(i6) : (char) 0;
                boolean z2 = true;
                if (cCharAt5 != '-') {
                    z2 = false;
                    if (cCharAt5 == '+') {
                        i6++;
                        cCharAt5 = i6 < length ? charSequence.charAt(i6) : (char) 0;
                    }
                    char cCharAt6 = (char) (cCharAt5 - '0');
                    zA1U = C18O.A1U(cCharAt6, 10);
                    long j5 = 0;
                    loop12: while (true) {
                        j5 = (j5 * 10) + cCharAt6;
                        do {
                            i6++;
                            if (i6 >= length || (cCharAt6 = (char) (charSequence.charAt(i6) - '0')) >= '\n') {
                                break loop12;
                            }
                        } while (j5 >= 2147483647L);
                    }
                    if (z2) {
                        j5 = -j5;
                    }
                    j2 += j5;
                }
            } else {
                i6 = i16;
                zA1U = false;
                i16 = length;
            }
            if (i13 == i5) {
                z = i5 == i16;
            }
            AbstractC51877P7s.A01(i6, length, i3, j2, zA1U | z);
            return C51873P7o.A00(charSequence, i14, i5, i4, i16, (int) j2, zA1P3);
        } catch (ArithmeticException e) {
            NumberFormatException numberFormatExceptionA0k = AbstractC50863Ofy.A0k("value exceeds limits");
            numberFormatExceptionA0k.initCause(e);
            throw numberFormatExceptionA0k;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:62:0x00b3 A[Catch: ArithmeticException -> 0x0243, PHI: r8 r11
      0x00b3: PHI (r8v6 char) = (r8v5 char), (r8v18 char) binds: [B:37:0x006f, B:57:0x00a3] A[DONT_GENERATE, DONT_INLINE]
      0x00b3: PHI (r11v6 int) = (r11v5 int), (r11v10 int) binds: [B:37:0x006f, B:57:0x00a3] A[DONT_GENERATE, DONT_INLINE], TryCatch #0 {ArithmeticException -> 0x0243, blocks: (B:3:0x0002, B:8:0x001c, B:17:0x0034, B:19:0x003f, B:21:0x0045, B:24:0x004c, B:26:0x0050, B:29:0x0056, B:31:0x005c, B:33:0x0061, B:35:0x006a, B:38:0x0071, B:40:0x0075, B:42:0x007b, B:44:0x0080, B:46:0x0084, B:49:0x008a, B:51:0x0090, B:53:0x0095, B:55:0x009e, B:58:0x00a5, B:60:0x00a9, B:61:0x00ad, B:63:0x00b9, B:65:0x00bf, B:67:0x00c3, B:81:0x00ea, B:89:0x0101, B:94:0x0108, B:73:0x00cf, B:75:0x00d3, B:62:0x00b3, B:15:0x0030, B:96:0x0122, B:171:0x0242, B:99:0x012e, B:113:0x015b, B:125:0x01a2, B:126:0x01a6, B:121:0x0172, B:123:0x0196, B:127:0x01a9, B:130:0x01b1, B:132:0x01b7, B:136:0x01c3, B:152:0x01f3, B:154:0x01f7, B:158:0x01ff, B:161:0x020a, B:165:0x021e, B:167:0x0229, B:144:0x01d5, B:135:0x01bc, B:106:0x0145, B:170:0x023c, B:169:0x0235), top: B:175:0x0002 }] */
    /* JADX WARN: Removed duplicated region for block: B:75:0x00d3 A[Catch: ArithmeticException -> 0x0243, TryCatch #0 {ArithmeticException -> 0x0243, blocks: (B:3:0x0002, B:8:0x001c, B:17:0x0034, B:19:0x003f, B:21:0x0045, B:24:0x004c, B:26:0x0050, B:29:0x0056, B:31:0x005c, B:33:0x0061, B:35:0x006a, B:38:0x0071, B:40:0x0075, B:42:0x007b, B:44:0x0080, B:46:0x0084, B:49:0x008a, B:51:0x0090, B:53:0x0095, B:55:0x009e, B:58:0x00a5, B:60:0x00a9, B:61:0x00ad, B:63:0x00b9, B:65:0x00bf, B:67:0x00c3, B:81:0x00ea, B:89:0x0101, B:94:0x0108, B:73:0x00cf, B:75:0x00d3, B:62:0x00b3, B:15:0x0030, B:96:0x0122, B:171:0x0242, B:99:0x012e, B:113:0x015b, B:125:0x01a2, B:126:0x01a6, B:121:0x0172, B:123:0x0196, B:127:0x01a9, B:130:0x01b1, B:132:0x01b7, B:136:0x01c3, B:152:0x01f3, B:154:0x01f7, B:158:0x01ff, B:161:0x020a, B:165:0x021e, B:167:0x0229, B:144:0x01d5, B:135:0x01bc, B:106:0x0145, B:170:0x023c, B:169:0x0235), top: B:175:0x0002 }] */
    /* JADX WARN: Removed duplicated region for block: B:76:0x00d6  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x0100  */
    /* JADX WARN: Removed duplicated region for block: B:93:0x0107  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static BigDecimal A01(char[] cArr, int i, int i2) {
        long j;
        int i3;
        int i4;
        int i5;
        int i6;
        int i7;
        long j2;
        int i8;
        boolean zA1U;
        boolean z;
        char c;
        boolean z2;
        char c2;
        long j3;
        int i9 = i;
        try {
            if ((((cArr.length - i2) - i) | i | i2) < 0) {
                throw AnonymousClass001.A0L("offset < 0 or length > str.length");
            }
            int i10 = i2 + i;
            if (!C18O.A1U(i2, 32)) {
                int i11 = i9;
                char c3 = i9 < i10 ? cArr[i] : (char) 0;
                boolean zA1P = AnonymousClass001.A1P(c3, 45);
                if (zA1P || c3 == '+') {
                    i9 = i + 1;
                    i11 = i9;
                    c3 = i9 < i10 ? cArr[i9] : (char) 0;
                    if (c3 == 0) {
                        throw AbstractC50863Ofy.A0k("illegal syntax");
                    }
                }
                int i12 = i9;
                int i13 = -1;
                long j4 = 0;
                boolean zA1U2 = false;
                while (i9 < i10) {
                    c3 = cArr[i9];
                    char c4 = (char) (c3 - '0');
                    if (c4 >= '\n') {
                        if (c3 != '.') {
                            break;
                        }
                        zA1U2 |= C18O.A1S(i13);
                        int i14 = i9;
                        while (i14 < i10 - 4) {
                            int i15 = i14 + 1;
                            int iA00 = C54045Qmw.A00((cArr[i15 + 3] << 48) | cArr[i15] | (cArr[i15 + 1] << 16) | (cArr[i15 + 2] << 32));
                            if (iA00 < 0) {
                                break;
                            }
                            j4 = (j4 * 10000) + iA00;
                            i14 += 4;
                        }
                        i13 = i9;
                        i9 = i14;
                    } else {
                        j4 = (j4 * 10) + c4;
                    }
                    i9++;
                }
                int i16 = i9 - i11;
                if (i13 < 0) {
                    i13 = i9;
                    j = 0;
                } else {
                    i16--;
                    j = (i13 - i9) + 1;
                }
                if ((c3 | ' ') == 101) {
                    i4 = i9 + 1;
                    char c5 = i4 < i10 ? cArr[i4] : (char) 0;
                    boolean zA1P2 = AnonymousClass001.A1P(c5, 45);
                    if (zA1P2 || c5 == '+') {
                        i4++;
                        c5 = i4 < i10 ? cArr[i4] : (char) 0;
                    }
                    char c6 = (char) (c5 - '0');
                    zA1U2 |= C18O.A1U(c6, 10);
                    long j5 = 0;
                    do {
                        if (j5 < 2147483647L) {
                            j5 = (j5 * 10) + c6;
                        }
                        i4++;
                        c6 = (char) ((i4 < i10 ? cArr[i4] : (char) 0) - '0');
                    } while (c6 < '\n');
                    if (zA1P2) {
                        j5 = -j5;
                    }
                    j += j5;
                    i3 = i9;
                } else {
                    i3 = i10;
                    i4 = i9;
                }
                AbstractC51877P7s.A01(i4, i10, i16, j, zA1U2 | AnonymousClass001.A1O(i16));
                if (i16 >= 19) {
                    return C51872P7n.A00(cArr, i12, i13, i13 + 1, i3, (int) j, zA1P);
                }
                if (zA1P) {
                    j4 = -j4;
                }
                return new BigDecimal(j4).scaleByPowerOfTen((int) j);
            }
            char c7 = i9 < i10 ? cArr[i] : (char) 0;
            boolean zA1P3 = AnonymousClass001.A1P(c7, 45);
            if ((zA1P3 || c7 == '+') && ((i9 = i + 1) >= i10 || (c7 = cArr[i9]) == 0)) {
                throw AbstractC50863Ofy.A0k("illegal syntax");
            }
            int iMin = Math.min(i10 - 8, Kaleidoscope.KS_CLASSIFY_ALLOW_STREAMING);
            int i17 = i9;
            while (i17 < iMin && C54045Qmw.A05(cArr, i17)) {
                i17 += 8;
            }
            while (i17 < i10 && cArr[i17] == '0') {
                i17++;
            }
            int i18 = i17;
            while (i18 < iMin && C54045Qmw.A04(cArr, i18)) {
                i18 += 8;
            }
            while (i18 < i10) {
                c7 = cArr[i18];
                if (((char) (c7 - '0')) >= '\n') {
                    break;
                }
                i18++;
            }
            if (c7 == '.') {
                i6 = i18 + 1;
                while (i6 < iMin && C54045Qmw.A05(cArr, i6)) {
                    i6 += 8;
                }
                while (i6 < i10 && cArr[i6] == '0') {
                    i6++;
                }
                int i19 = i6;
                while (i19 < iMin && C54045Qmw.A04(cArr, i19)) {
                    i19 += 8;
                }
                while (i19 < i10) {
                    c7 = cArr[i19];
                    if (((char) (c7 - '0')) >= '\n') {
                        break;
                    }
                    i19++;
                }
                i7 = i18;
                i18 = i19;
                if (i7 >= 0) {
                    i5 = i19 - i6;
                    if (i17 != i7) {
                        i5 = (i19 - i17) - 1;
                    }
                    j2 = (i7 - i19) + 1;
                } else {
                    i5 = i18 - i17;
                    i6 = i18;
                    i7 = i18;
                    j2 = 0;
                }
            }
            if ((c7 | ' ') == 101) {
                i8 = i18 + 1;
                if (i8 < i10) {
                    c = cArr[i8];
                    z2 = true;
                    if (c != '-') {
                    }
                    i8++;
                    c = i8 >= i10 ? cArr[i8] : (char) 0;
                    c2 = (char) (c - '0');
                    zA1U = C18O.A1U(c2, 10);
                    j3 = 0;
                    loop8: while (true) {
                        j3 = (j3 * 10) + c2;
                        do {
                            i8++;
                            if (i8 >= i10 || (c2 = (char) (cArr[i8] - '0')) >= '\n') {
                                break loop8;
                            }
                        } while (j3 >= 2147483647L);
                    }
                    if (z2) {
                        j3 = -j3;
                    }
                    j2 += j3;
                } else {
                    c = 0;
                }
                z2 = false;
                if (c == '+') {
                    i8++;
                    if (i8 >= i10) {
                    }
                }
                c2 = (char) (c - '0');
                zA1U = C18O.A1U(c2, 10);
                j3 = 0;
                loop8: while (true) {
                    j3 = (j3 * 10) + c2;
                    do {
                        i8++;
                        if (i8 >= i10) {
                            break loop8;
                        }
                        break loop8;
                        break loop8;
                    } while (j3 >= 2147483647L);
                }
                if (z2) {
                }
                j2 += j3;
            } else {
                i8 = i18;
                zA1U = false;
                i18 = i10;
            }
            if (i9 == i7) {
                z = i7 == i18;
            }
            AbstractC51877P7s.A01(i8, i10, i5, j2, zA1U | z);
            return C51872P7n.A00(cArr, i17, i7, i6, i18, (int) j2, zA1P3);
        } catch (ArithmeticException e) {
            NumberFormatException numberFormatExceptionA0k = AbstractC50863Ofy.A0k("value exceeds limits");
            numberFormatExceptionA0k.initCause(e);
            throw numberFormatExceptionA0k;
        }
    }
}
