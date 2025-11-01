package p000X;

import com.facebook.wearable.common.comms.hera.host.applinks.AppLinksTransportProvider;

/* renamed from: X.QmW */
/* loaded from: classes10.dex */
public abstract class AbstractC54026QmW {
    public static final QZB A00;

    static {
        C54095Qou.A0P();
        A00 = new QZB();
    }

    public static int A00(String str) {
        int length = str.length();
        int i = 0;
        int i2 = 0;
        while (i2 < length && str.charAt(i2) < '\u0080') {
            i2++;
        }
        int i3 = length;
        while (true) {
            if (i2 >= length) {
                break;
            }
            char cCharAt = str.charAt(i2);
            if (cCharAt < '\u0800') {
                i3 += ('\u007f' - cCharAt) >>> 31;
                i2++;
            } else {
                while (i2 < length) {
                    char cCharAt2 = str.charAt(i2);
                    if (cCharAt2 < '\u0800') {
                        i += ('\u007f' - cCharAt2) >>> 31;
                    } else {
                        i += 2;
                        if (cCharAt2 >= '\ud800' && cCharAt2 <= '\udfff') {
                            if (Character.codePointAt(str, i2) < 65536) {
                                throw new C52318PkZ(i2, length);
                            }
                            i2++;
                        }
                    }
                    i2++;
                }
                i3 += i;
            }
        }
        if (i3 >= length) {
            return i3;
        }
        throw AbstractC93754aD.A0k("UTF-8 length does not fit in int: ", i3 + 4294967296L);
    }

    /* JADX WARN: Removed duplicated region for block: B:90:0x0049  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static int A01(String str, byte[] bArr, int i, int i2) {
        int i3;
        int i4;
        int i5;
        int i6;
        int i7;
        char cCharAt;
        int length = str.length();
        int iA08 = 0;
        while (true) {
            i3 = i + i2;
            if (iA08 >= length || (i7 = iA08 + i) >= i3 || (cCharAt = str.charAt(iA08)) >= '\u0080') {
                break;
            }
            iA08 = AbstractC50863Ofy.A08(cCharAt, bArr, i7, iA08);
        }
        if (iA08 == length) {
            return i + length;
        }
        int i8 = i + iA08;
        while (iA08 < length) {
            char cCharAt2 = str.charAt(iA08);
            if (cCharAt2 >= '\u0080') {
                if (cCharAt2 >= '\u0800') {
                    if ((cCharAt2 >= '\ud800' && cCharAt2 <= '\udfff') || i8 > i3 - 3) {
                        if (i8 > i3 - 4) {
                            if (cCharAt2 < '\ud800' || cCharAt2 > '\udfff' || ((i6 = iA08 + 1) != length && Character.isSurrogatePair(cCharAt2, str.charAt(i6)))) {
                                throw AbstractC50865Og0.A0f(cCharAt2, i8);
                            }
                            throw new C52318PkZ(iA08, length);
                        }
                        int i9 = iA08 + 1;
                        if (i9 != length) {
                            char cCharAt3 = str.charAt(i9);
                            if (Character.isSurrogatePair(cCharAt2, cCharAt3)) {
                                int i10 = i8 + 1;
                                int i11 = i10 + 1;
                                int i12 = i11 + 1;
                                int codePoint = Character.toCodePoint(cCharAt2, cCharAt3);
                                bArr[i8] = (byte) ((codePoint >>> 18) | 240);
                                AbstractC50863Ofy.A1D(codePoint >>> 12, bArr, i10);
                                AbstractC50863Ofy.A1D(codePoint >>> 6, bArr, i11);
                                i8 = i12 + 1;
                                AbstractC50863Ofy.A1D(codePoint, bArr, i12);
                                iA08 = i9;
                            } else {
                                iA08 = i9;
                            }
                        }
                        throw new C52318PkZ(iA08 - 1, length);
                    }
                    int i13 = i8 + 1;
                    i4 = i13 + 1;
                    i5 = i4 + 1;
                    bArr[i8] = (byte) ((cCharAt2 >>> '\f') | 480);
                    AbstractC50863Ofy.A1D(cCharAt2 >>> 6, bArr, i13);
                    AbstractC50863Ofy.A1D(cCharAt2, bArr, i4);
                    i8 = i5;
                }
                iA08++;
            } else if (i8 < i3) {
                i5 = i8 + 1;
                bArr[i8] = (byte) cCharAt2;
                i8 = i5;
                iA08++;
            }
            if (i8 <= i3 - 2) {
                i4 = i8 + 1;
                i5 = i4 + 1;
                bArr[i8] = (byte) ((cCharAt2 >>> 6) | AppLinksTransportProvider.DATAX_OUTGOING_MTU);
            }
            AbstractC50863Ofy.A1D(cCharAt2, bArr, i4);
            i8 = i5;
            iA08++;
        }
        return i8;
    }

    public static /* bridge */ /* synthetic */ int A02(byte[] bArr, int i, int i2) {
        int i3 = i2 - i;
        byte b = bArr[i - 1];
        if (i3 == 0) {
            if (b <= -12) {
                return b;
            }
            return -1;
        }
        if (i3 == 1) {
            byte b2 = bArr[i];
            if (b > -12 || b2 > -65) {
                return -1;
            }
            return (b2 << 8) ^ b;
        }
        if (i3 != 2) {
            throw new AssertionError();
        }
        byte b3 = bArr[i];
        byte b4 = bArr[i + 1];
        if (b > -12 || b3 > -65 || b4 > -65) {
            return -1;
        }
        return (b4 << 16) ^ ((b3 << 8) ^ b);
    }

    public static boolean A03(byte[] bArr) {
        return A00.A01(bArr, 0, bArr.length);
    }

    public static boolean A04(byte[] bArr, int i, int i2) {
        return A00.A01(bArr, i, i2);
    }
}
