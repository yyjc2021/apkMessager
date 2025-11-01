package p000X;

import androidx.core.view.inputmethod.EditorInfoCompat;
import com.facebook.common.dextricks.StringTreeSet;
import java.io.ByteArrayOutputStream;
import java.net.IDN;
import java.net.InetAddress;
import java.util.Arrays;
import java.util.Locale;

/* renamed from: X.0FT, reason: invalid class name */
/* loaded from: classes.dex */
public abstract class C0FT {
    public static final C03L A00 = new C03L("([0-9a-fA-F]*:[0-9a-fA-F:.]*)|([\\d.]+)");
    public static final byte[] A01;

    public static final String A00(String str) {
        String lowerCase;
        int length;
        boolean z;
        C24750yX.A0G(str, 0);
        if (AbstractC18130li.A0V(str, ":", false)) {
            InetAddress inetAddressA01 = (C24750yX.A0W("[", 1, str) && str.endsWith("]")) ? A01(str, 1, str.length() - 1) : A01(str, 0, str.length());
            if (inetAddressA01 != null) {
                byte[] address = inetAddressA01.getAddress();
                int length2 = address.length;
                if (length2 != 16) {
                    if (length2 == 4) {
                        return inetAddressA01.getHostAddress();
                    }
                    throw AnonymousClass001.A0J(AbstractC10760Rg.A0a("Invalid IPv6 address: '", str, '\''));
                }
                int i = -1;
                int i2 = 0;
                int i3 = 0;
                while (i2 < length2) {
                    int i4 = i2;
                    while (i4 < 16 && address[i4] == 0 && address[i4 + 1] == 0) {
                        i4 += 2;
                    }
                    int i5 = i4 - i2;
                    if (i5 > i3 && i5 >= 4) {
                        i = i2;
                        i3 = i5;
                    }
                    i2 = i4 + 2;
                }
                ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                int i6 = 0;
                while (i6 < length2) {
                    if (i6 == i) {
                        byteArrayOutputStream.write(58);
                        i6 += i3;
                        if (i6 == 16) {
                            byteArrayOutputStream.write(58);
                        }
                    } else {
                        if (i6 > 0) {
                            byteArrayOutputStream.write(58);
                        }
                        long j = ((address[i6] & 255) << 8) | (address[i6 + 1] & 255);
                        if (j == 0) {
                            byteArrayOutputStream.write(48);
                        }
                        long j2 = (j >>> 1) | j;
                        long j3 = j2 | (j2 >>> 2);
                        long j4 = j3 | (j3 >>> 4);
                        long j5 = j4 | (j4 >>> 8);
                        long j6 = j5 | (j5 >>> 16);
                        long j7 = j6 | (j6 >>> 32);
                        long j8 = j7 - ((j7 >>> 1) & 6148914691236517205L);
                        long j9 = ((j8 >>> 2) & 3689348814741910323L) + (j8 & 3689348814741910323L);
                        long j10 = ((j9 >>> 4) + j9) & 1085102592571150095L;
                        long j11 = j10 + (j10 >>> 8);
                        long j12 = j11 + (j11 >>> 16);
                        ByteArrayOutputStream byteArrayOutputStream2 = new ByteArrayOutputStream();
                        for (int i7 = ((int) ((((j12 & 63) + ((j12 >>> 32) & 63)) + 3) / 4)) - 1; i7 >= 0; i7--) {
                            byteArrayOutputStream2.write(new byte[]{A01[(int) (j & 15)]});
                            j >>>= 4;
                        }
                        byte[] byteArray = byteArrayOutputStream2.toByteArray();
                        C24750yX.A0F(byteArray);
                        C24750yX.A0G(byteArray, 0);
                        int length3 = byteArray.length;
                        if (length3 != 0) {
                            byte[] bArr = new byte[length3];
                            int i8 = length3 - 1;
                            if (i8 >= 0) {
                                int i9 = 0;
                                while (true) {
                                    bArr[i8 - i9] = byteArray[i9];
                                    if (i9 == i8) {
                                        break;
                                    }
                                    i9++;
                                }
                            }
                            byteArray = bArr;
                        }
                        byteArrayOutputStream.write(byteArray);
                        i6 += 2;
                    }
                }
                byte[] byteArray2 = byteArrayOutputStream.toByteArray();
                C24750yX.A0C(byteArray2);
                return new String(byteArray2, AnonymousClass062.A05);
            }
        } else {
            try {
                String ascii = IDN.toASCII(str);
                C24750yX.A0C(ascii);
                Locale locale = Locale.US;
                C24750yX.A0D(locale);
                lowerCase = ascii.toLowerCase(locale);
                C24750yX.A0C(lowerCase);
                length = lowerCase.length();
            } catch (IllegalArgumentException unused) {
            }
            if (length != 0) {
                for (int i10 = 0; i10 < length; i10++) {
                    char cCharAt = lowerCase.charAt(i10);
                    if (C24750yX.A00(cCharAt, 31) <= 0 || C24750yX.A00(cCharAt, StringTreeSet.OFFSET_BASE_ENCODING) >= 0 || AbstractC18130li.A04(" #%/:?@[\\]", cCharAt, 0) != -1) {
                        z = true;
                        break;
                    }
                }
                z = false;
                if (z) {
                    return null;
                }
                return lowerCase;
            }
        }
        return null;
    }

    public static final boolean A02(String str) {
        int i;
        C24750yX.A0G(str, 0);
        int length = str.length();
        int i2 = 0;
        if (length < 0) {
            throw AnonymousClass001.A0L(AbstractC10760Rg.A0C(length, 0, "endIndex < beginIndex: ", " < "));
        }
        if (length > length) {
            throw AnonymousClass001.A0L(AbstractC10760Rg.A0C(length, length, "endIndex > string.length: ", " > "));
        }
        long j = 0;
        while (i2 < length) {
            char cCharAt = str.charAt(i2);
            long j2 = 1;
            if (cCharAt >= '\u0080') {
                if (cCharAt < '\u0800') {
                    i = 2;
                } else if (cCharAt < '\ud800' || cCharAt > '\udfff') {
                    i = 3;
                } else {
                    char cCharAt2 = i2 + 1 < length ? str.charAt(i2 + 1) : (char) 0;
                    if (cCharAt <= '\udbff' && cCharAt2 >= '\udc00' && cCharAt2 <= '\udfff') {
                        j += 4;
                        i2 += 2;
                    }
                }
                j2 = i;
            }
            j += j2;
            i2++;
        }
        return length == ((int) j);
    }

    static {
        byte[] bArrCopyOf;
        int i;
        int i2;
        char cCharAt;
        int length = "0123456789abcdef".length();
        byte[] bArr = new byte[length * 4];
        int i3 = 0;
        while (true) {
            if (i3 >= length) {
                bArrCopyOf = Arrays.copyOf(bArr, length);
                break;
            }
            char cCharAt2 = "0123456789abcdef".charAt(i3);
            if (C24750yX.A00(cCharAt2, 128) >= 0) {
                int i4 = i3;
                while (i3 < length) {
                    char cCharAt3 = "0123456789abcdef".charAt(i3);
                    if (C24750yX.A00(cCharAt3, 128) < 0) {
                        byte b = (byte) cCharAt3;
                        int i5 = i4 + 1;
                        bArr[i4] = b;
                        i3++;
                        while (true) {
                            i4 = i5;
                            if (i3 >= length || C24750yX.A00("0123456789abcdef".charAt(i3), 128) >= 0) {
                                break;
                            }
                            i5++;
                            bArr[i4] = (byte) "0123456789abcdef".charAt(i3);
                            i3++;
                        }
                    } else {
                        if (C24750yX.A00(cCharAt3, EditorInfoCompat.MEMORY_EFFICIENT_TEXT_LENGTH) < 0) {
                            i = i4 + 1;
                            bArr[i4] = (byte) ((cCharAt3 >> 6) | 192);
                        } else if ('\ud800' > cCharAt3 || cCharAt3 >= '\ue000') {
                            int i6 = i4 + 1;
                            bArr[i4] = (byte) ((cCharAt3 >> '\f') | 224);
                            i = i6 + 1;
                            bArr[i6] = (byte) (((cCharAt3 >> 6) & 63) | 128);
                        } else if (C24750yX.A00(cCharAt3, 56319) > 0 || length <= i3 + 1 || '\udc00' > (cCharAt = "0123456789abcdef".charAt(i3 + 1)) || cCharAt >= '\ue000') {
                            i2 = i4 + 1;
                            bArr[i4] = 63;
                            i3++;
                            i4 = i2;
                        } else {
                            int iCharAt = ((cCharAt3 << '\n') + "0123456789abcdef".charAt(i3 + 1)) - 56613888;
                            int i7 = i4 + 1;
                            bArr[i4] = (byte) ((iCharAt >> 18) | 240);
                            int i8 = i7 + 1;
                            bArr[i7] = (byte) (((iCharAt >> 12) & 63) | 128);
                            int i9 = i8 + 1;
                            bArr[i8] = (byte) (((iCharAt >> 6) & 63) | 128);
                            byte b2 = (byte) ((iCharAt & 63) | 128);
                            i2 = i9 + 1;
                            bArr[i9] = b2;
                            i3 += 2;
                            i4 = i2;
                        }
                        byte b3 = (byte) ((cCharAt3 & '?') | 128);
                        i2 = i + 1;
                        bArr[i] = b3;
                        i3++;
                        i4 = i2;
                    }
                }
                bArrCopyOf = Arrays.copyOf(bArr, i4);
            } else {
                bArr[i3] = (byte) cCharAt2;
                i3++;
            }
        }
        C24750yX.A0C(bArrCopyOf);
        A01 = bArrCopyOf;
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x002d  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x0059  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x009a  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x00c2 A[LOOP:2: B:42:0x0086->B:62:0x00c2, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:76:0x00e5 A[ADDED_TO_REGION, EDGE_INSN: B:76:0x00e5->B:71:0x00e5 BREAK  A[LOOP:0: B:3:0x000b->B:34:0x005c], REMOVE, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:89:0x00e5 A[EDGE_INSN: B:89:0x00e5->B:71:0x00e5 BREAK  A[LOOP:2: B:42:0x0086->B:62:0x00c2], SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final InetAddress A01(String str, int i, int i2) {
        int i3;
        char c;
        int i4;
        int i5 = i;
        byte[] bArr = new byte[16];
        int i6 = 0;
        int i7 = -1;
        int i8 = -1;
        while (true) {
            if (i5 < i2) {
                if (i6 != 16) {
                    if (i5 + 2 <= i2 && str.startsWith("::", i5)) {
                        if (i7 != -1) {
                            break;
                        }
                        i5 += 2;
                        i6 += 2;
                        i7 = i6;
                        if (i5 == i2) {
                            break;
                        }
                        i8 = i5;
                        int i9 = 0;
                        while (i5 < i2) {
                        }
                        i3 = i5 - i8;
                        if (i3 != 0) {
                        }
                    } else if (i6 == 0) {
                        i8 = i5;
                        int i92 = 0;
                        while (i5 < i2) {
                            char cCharAt = str.charAt(i5);
                            if ('0' <= cCharAt) {
                                if (cCharAt >= ':') {
                                    char c2 = 'a';
                                    if ('a' > cCharAt) {
                                        c2 = 'A';
                                        if ('A' > cCharAt) {
                                            break;
                                        }
                                        c = 'G';
                                    } else {
                                        c = 'g';
                                    }
                                    if (cCharAt >= c) {
                                        break;
                                    }
                                    i4 = (cCharAt - c2) + 10;
                                } else {
                                    i4 = cCharAt - '0';
                                }
                                if (i4 == -1) {
                                    break;
                                }
                                i92 = (i92 << 4) + i4;
                                i5++;
                            } else {
                                break;
                            }
                        }
                        i3 = i5 - i8;
                        if (i3 != 0 || i3 > 4) {
                            break;
                        }
                        int i10 = i6 + 1;
                        bArr[i6] = (byte) ((i92 >>> 8) & 255);
                        i6 = i10 + 1;
                        bArr[i10] = (byte) (i92 & 255);
                    } else {
                        if (str.startsWith(":", i5)) {
                            i5++;
                            i8 = i5;
                            int i922 = 0;
                            while (i5 < i2) {
                            }
                            i3 = i5 - i8;
                            if (i3 != 0) {
                                break;
                            }
                            break;
                            break;
                        }
                        if (str.startsWith(".", i5)) {
                            int i11 = i6 - 2;
                            int i12 = i8;
                            int i13 = i11;
                            loop2: while (true) {
                                if (i8 < i2) {
                                    if (i13 != 16) {
                                        if (i13 != i11) {
                                            if (str.charAt(i8) != '.') {
                                                break;
                                            }
                                            i12 = i8 + 1;
                                            i8 = i12;
                                            int i14 = 0;
                                            while (i8 < i2) {
                                            }
                                            if (i8 - i12 != 0) {
                                            }
                                        } else {
                                            i8 = i12;
                                            int i142 = 0;
                                            while (i8 < i2) {
                                                char cCharAt2 = str.charAt(i8);
                                                if (C24750yX.A00(cCharAt2, 48) >= 0 && C24750yX.A00(cCharAt2, 57) <= 0) {
                                                    if ((i142 == 0 && i12 != i8) || (i142 = ((i142 * 10) + cCharAt2) - 48) > 255) {
                                                        break loop2;
                                                    }
                                                    i8++;
                                                } else {
                                                    break;
                                                }
                                            }
                                            if (i8 - i12 != 0) {
                                                break;
                                            }
                                            bArr[i13] = (byte) i142;
                                            i13++;
                                            i12 = i8;
                                        }
                                    } else {
                                        break;
                                    }
                                } else if (i13 == i11 + 4) {
                                    i6 += 2;
                                }
                            }
                        }
                    }
                } else {
                    break;
                }
            } else {
                break;
            }
        }
        if (i6 != 16) {
            if (i7 != -1) {
                int i15 = i6 - i7;
                System.arraycopy(bArr, i7, bArr, 16 - i15, i15);
                Arrays.fill(bArr, i7, (16 - i6) + i7, (byte) 0);
            }
            return null;
        }
        return InetAddress.getByAddress(bArr);
    }
}
