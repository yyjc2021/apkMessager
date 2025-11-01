package p000X;

/* renamed from: X.0mx */
/* loaded from: classes.dex */
public abstract class AbstractC18850mx {
    public static final int[] A00;
    public static final int[] A01;
    public static final long[] A02;
    public static final int[] A03;

    /* JADX WARN: Removed duplicated region for block: B:72:0x008b A[ADDED_TO_REGION, LOOP:2: B:72:0x008b->B:76:0x00a3, LOOP_START, PHI: r3
      0x008b: PHI (r3v1 int) = (r3v0 int), (r3v2 int) binds: [B:70:0x007b, B:76:0x00a3] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final long A04(String str, C18670md c18670md, int i, int i2) {
        C24750yX.A0G(c18670md, 3);
        AbstractC18550mR.A02(i, i2, str.length());
        C18680me c18680me = c18670md.A01;
        if (!c18680me.A04) {
            String str2 = c18680me.A01;
            String str3 = c18680me.A02;
            boolean z = c18680me.A03;
            int i3 = i;
            int length = str2.length();
            int i4 = (i2 - i) - length;
            int length2 = str3.length();
            if (i4 <= length2) {
                throw new NumberFormatException(AbstractC10760Rg.A13("Expected a hexadecimal number with prefix \"", str2, "\" and suffix \"", str3, "\", but was ", C24750yX.A05(str, i, i2)));
            }
            if (length != 0) {
                for (int i5 = 0; i5 < length; i5++) {
                    if (!C0R4.A01(str2.charAt(i5), str.charAt(i + i5), z)) {
                        A06(i, str, i2, str2, "prefix");
                        break;
                    }
                }
                i3 = i + length;
                int i6 = i2 - length2;
                if (length2 != 0) {
                    for (int i7 = 0; i7 < length2; i7++) {
                        if (!C0R4.A01(str3.charAt(i7), str.charAt(i6 + i7), z)) {
                            A06(i6, str, i2, str3, "suffix");
                            break;
                        }
                    }
                }
                A08(str, i3, i6);
                i += str2.length();
                i2 -= str3.length();
            } else {
                int i62 = i2 - length2;
                if (length2 != 0) {
                }
                A08(str, i3, i62);
                i += str2.length();
                i2 -= str3.length();
            }
            throw C0RU.createAndThrow();
        }
        A08(str, i, i2);
        long j = 0;
        while (i < i2) {
            long j2 = j << 4;
            char cCharAt = str.charAt(i);
            if ((cCharAt >>> '\b') == 0) {
                long j3 = A02[cCharAt];
                if (j3 >= 0) {
                    j = j2 | j3;
                    i++;
                }
            }
            A07(str, i);
            throw C0RU.createAndThrow();
        }
        return j;
    }

    static {
        int length;
        int length2;
        int[] iArr = new int[256];
        int i = 0;
        for (int i2 = 0; i2 < 256; i2++) {
            iArr[i2] = "0123456789abcdef".charAt(i2 & 15) | ("0123456789abcdef".charAt(i2 >> 4) << '\b');
        }
        A00 = iArr;
        int[] iArr2 = new int[256];
        for (int i3 = 0; i3 < 256; i3++) {
            iArr2[i3] = "0123456789ABCDEF".charAt(i3 & 15) | ("0123456789ABCDEF".charAt(i3 >> 4) << '\b');
        }
        A01 = iArr2;
        int[] iArr3 = new int[256];
        int i4 = 0;
        do {
            iArr3[i4] = -1;
            i4++;
        } while (i4 < 256);
        int i5 = 0;
        int i6 = 0;
        while (true) {
            length = "0123456789abcdef".length();
            if (i5 >= length) {
                break;
            }
            iArr3["0123456789abcdef".charAt(i5)] = i6;
            i5++;
            i6++;
        }
        int i7 = 0;
        int i8 = 0;
        while (true) {
            length2 = "0123456789ABCDEF".length();
            if (i7 >= length2) {
                break;
            }
            iArr3["0123456789ABCDEF".charAt(i7)] = i8;
            i7++;
            i8++;
        }
        A03 = iArr3;
        long[] jArr = new long[256];
        int i9 = 0;
        do {
            jArr[i9] = -1;
            i9++;
        } while (i9 < 256);
        int i10 = 0;
        int i11 = 0;
        while (i10 < length) {
            jArr["0123456789abcdef".charAt(i10)] = i11;
            i10++;
            i11++;
        }
        int i12 = 0;
        while (i < length2) {
            jArr["0123456789ABCDEF".charAt(i)] = i12;
            i++;
            i12++;
        }
        A02 = jArr;
    }

    public static final int A01(long j) {
        if (0 <= j && j <= 2147483647L) {
            return (int) j;
        }
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("The resulting string length is too big: ");
        throw AnonymousClass001.A0L(AnonymousClass001.A0b(AbstractC14570dp.A01(j, 10), sbA0k));
    }

    public static final long A03(long j, int i, int i2) {
        if (i <= 0) {
            throw AnonymousClass001.A0L("Failed requirement.");
        }
        long j2 = i;
        return (j * j2) + (i2 * (j2 - 1));
    }

    public static final void A08(String str, int i, int i2) {
        int i3 = i2 - i;
        if (i3 < 1) {
            A05(i, i2, str, 1, "at least");
            throw C0RU.createAndThrow();
        }
        if (i3 > 16) {
            int i4 = (i3 + i) - 16;
            while (i < i4) {
                if (str.charAt(i) != '0') {
                    StringBuilder sbA0k = AnonymousClass001.A0k();
                    sbA0k.append("Expected the hexadecimal digit '0' at index ");
                    sbA0k.append(i);
                    sbA0k.append(", but was '");
                    sbA0k.append(str.charAt(i));
                    throw new NumberFormatException(AnonymousClass001.A0e("'.\nThe result won't fit the type being parsed.", sbA0k));
                }
                i++;
            }
        }
    }

    public static final byte A00(String str, int i) {
        int[] iArr;
        int i2;
        int i3;
        char cCharAt = str.charAt(i);
        if ((cCharAt >>> '\b') == 0 && (i2 = (iArr = A03)[cCharAt]) >= 0) {
            i++;
            char cCharAt2 = str.charAt(i);
            if ((cCharAt2 >>> '\b') == 0 && (i3 = iArr[cCharAt2]) >= 0) {
                return (byte) ((i2 << 4) | i3);
            }
        }
        A07(str, i);
        throw C0RU.createAndThrow();
    }

    public static final int A02(String str, char[] cArr, int i) {
        int length = str.length();
        if (length != 0) {
            if (length != 1) {
                str.getChars(0, length, cArr, i);
            } else {
                cArr[i] = str.charAt(0);
            }
        }
        return i + length;
    }

    public static final void A05(int i, int i2, String str, int i3, String str2) {
        String strA05 = C24750yX.A05(str, i, i2);
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("Expected ");
        sbA0k.append(str2);
        sbA0k.append(' ');
        sbA0k.append(i3);
        sbA0k.append(" hexadecimal digits at index ");
        sbA0k.append(i);
        sbA0k.append(", but was \"");
        sbA0k.append(strA05);
        sbA0k.append("\" of length ");
        sbA0k.append(i2 - i);
        throw new NumberFormatException(sbA0k.toString());
    }

    public static final void A06(int i, String str, int i2, String str2, String str3) {
        int length = str2.length() + i;
        if (length > i2) {
            length = i2;
        }
        String strA05 = C24750yX.A05(str, i, length);
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("Expected ");
        sbA0k.append(str3);
        sbA0k.append(" \"");
        sbA0k.append(str2);
        sbA0k.append("\" at index ");
        sbA0k.append(i);
        sbA0k.append(", but was ");
        throw new NumberFormatException(AnonymousClass001.A0e(strA05, sbA0k));
    }

    public static final void A07(String str, int i) {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("Expected a hexadecimal digit at index ");
        sbA0k.append(i);
        sbA0k.append(", but was ");
        throw new NumberFormatException(AnonymousClass001.A0g(sbA0k, str.charAt(i)));
    }
}
