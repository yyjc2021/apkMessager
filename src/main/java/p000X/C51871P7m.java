package p000X;

import com.facebook.common.dextricks.StringTreeSet;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.math.BigDecimal;
import java.math.BigInteger;
import java.nio.ByteBuffer;
import java.util.Arrays;
import java.util.HashMap;

/* renamed from: X.P7m, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C51871P7m extends C4N7 {
    public static final int[] A0F = new int[0];
    public int A00;
    public int A01;
    public int A02;
    public int A03;
    public C38561ld A04;
    public C51870P7l A05;
    public OutputStream A06;
    public HashMap A07;
    public boolean A08;
    public boolean A09;
    public byte[] A0A;
    public char[] A0B;
    public int[] A0C;
    public int A0D;
    public int A0E;

    public static int A00(int i, byte[] bArr, int i2, int i3) {
        int i4 = ((i - 55296) << 10) + 65536 + (i2 - 56320);
        int i5 = i3 + 1;
        int iA08 = AbstractC50863Ofy.A08((i4 >> 18) | 240, bArr, i3, i5);
        int iA082 = AbstractC50863Ofy.A08(((i4 >> 12) & 63) | 128, bArr, i5, iA08);
        int iA083 = AbstractC50863Ofy.A08(((i4 >> 6) & 63) | 128, bArr, iA08, iA082);
        bArr[iA082] = (byte) ((i4 & 63) | 128);
        return iA083;
    }

    public static int A01(C51871P7m c51871P7m, byte[] bArr, int i, int i2) {
        int i3 = i + 1;
        c51871P7m.A03 = i3;
        bArr[i] = (byte) (i2 >> 24);
        int i4 = i3 + 1;
        c51871P7m.A03 = i4;
        bArr[i3] = (byte) (i2 >> 16);
        int i5 = i4 + 1;
        c51871P7m.A03 = i5;
        bArr[i4] = (byte) (i2 >> 8);
        return i5;
    }

    private int A02(byte[] bArr, int i, int i2) throws C91924Qw {
        if ((PjG.LENIENT_UTF_ENCODING._mask & this.A01) == 0) {
            A0a(String.format(i <= 56319 ? "Unmatched surrogate pair, starts with valid high surrogate (0x%04X) but ends without low surrogate" : "Invalid surrogate pair, starts with invalid high surrogate (0x%04X), not in valid range [0xD800, 0xDBFF]", AnonymousClass001.A1Z(i)));
            throw C0RU.createAndThrow();
        }
        int i3 = i2 + 1;
        bArr[i2] = -17;
        int i4 = i3 + 1;
        bArr[i3] = -65;
        int i5 = i4 + 1;
        bArr[i4] = -67;
        return i5;
    }

    private final int A03(char[] cArr, int i, int i2) throws IOException {
        int iA04;
        byte[] bArr;
        int i3;
        int iA08;
        int i4;
        byte b;
        if (i2 <= 23) {
            A0J(71);
            iA04 = A04(cArr, this.A03 + 1, i, i2 + i);
            bArr = this.A0A;
            i4 = this.A03;
            if (iA04 <= 23) {
                iA08 = i4 + 1;
                b = (byte) (iA04 + 96);
                bArr[i4] = b;
            } else {
                System.arraycopy(bArr, i4 + 1, bArr, i4 + 2, iA04);
                i3 = i4 + 1;
                bArr[i4] = 120;
                iA08 = i3 + 1;
                bArr[i3] = (byte) iA04;
            }
        } else if (i2 <= 255) {
            A0J(768);
            iA04 = A04(cArr, this.A03 + 2, i, i2 + i);
            bArr = this.A0A;
            i4 = this.A03;
            if (iA04 > 255) {
                System.arraycopy(bArr, i4 + 2, bArr, i4 + 3, iA04);
                int i5 = i4 + 1;
                bArr[i4] = 121;
                i4 = i5 + 1;
                iA08 = AbstractC50863Ofy.A08(iA04 >> 8, bArr, i5, i4);
                b = (byte) iA04;
                bArr[i4] = b;
            }
            i3 = i4 + 1;
            bArr[i4] = 120;
            iA08 = i3 + 1;
            bArr[i3] = (byte) iA04;
        } else {
            if (i2 > 3996) {
                A0R(cArr, i, i2);
                return -1;
            }
            A0J(11991);
            int i6 = this.A03;
            iA04 = A04(cArr, i6 + 3, i, i2 + i);
            bArr = this.A0A;
            int i7 = i6 + 1;
            bArr[i6] = 121;
            i3 = i7 + 1;
            iA08 = AbstractC50863Ofy.A08(iA04 >> 8, bArr, i7, i3);
            bArr[i3] = (byte) iA04;
        }
        this.A03 = iA08 + iA04;
        return iA04;
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final int A04(char[] cArr, int i, int i2, int i3) throws C91924Qw {
        int iA08;
        int i4;
        byte b;
        byte[] bArr = this.A0A;
        int iA082 = i;
        while (true) {
            char c = cArr[i2];
            if (c > '\u007f') {
                loop1: while (true) {
                    iA08 = iA082;
                    while (i2 < i3) {
                        int i5 = i2 + 1;
                        char c2 = cArr[i2];
                        if (c2 <= 127) {
                            iA082 = iA08 + 1;
                        } else {
                            if (c2 < 2048) {
                                i4 = iA08 + 1;
                                iA08 = AbstractC50863Ofy.A08((c2 >> 6) | 192, bArr, iA08, i4);
                                b = (byte) ((c2 & 63) | 128);
                            } else if (c2 < 55296 || c2 > 57343) {
                                int i6 = iA08 + 1;
                                iA08 = AbstractC50863Ofy.A08((c2 >> 12) | 224, bArr, iA08, i6);
                                iA082 = AbstractC50863Ofy.A08(((c2 >> 6) & 63) | 128, bArr, i6, iA08);
                                c2 = (c2 & 63) | 128;
                            } else {
                                if (c2 > 56319 || i5 >= i3) {
                                    iA08 = A02(bArr, c2, iA08);
                                } else {
                                    char c3 = cArr[i5];
                                    if (c3 > '\udfff' || c3 < '\udc00') {
                                        PjG pjG = PjG.LENIENT_UTF_ENCODING;
                                        if ((pjG._mask & this.A01) == 0) {
                                            A0a(String.format("Invalid surrogate pair, starts with valid high surrogate (0x%04X) but ends with invalid low surrogate (0x%04X), not in valid range [0xDC00, 0xDFFF]", AbstractC44813L6s.A1b(c2, c3)));
                                            throw C0RU.createAndThrow();
                                        }
                                        int i7 = iA08 + 1;
                                        bArr[iA08] = -17;
                                        i4 = i7 + 1;
                                        bArr[i7] = -65;
                                        iA08 = i4 + 1;
                                        b = -67;
                                    } else {
                                        i5++;
                                        iA08 = A00(c2, bArr, c3, iA08);
                                    }
                                }
                                i2 = i5;
                            }
                            bArr[i4] = b;
                            i2 = i5;
                        }
                        bArr[iA08] = (byte) c2;
                        i2 = i5;
                    }
                    break loop1;
                }
            } else {
                iA08 = iA082 + 1;
                i2 = AbstractC50863Ofy.A08(c, bArr, iA082, i2);
                if (i2 >= i3) {
                    break;
                }
                iA082 = iA08;
            }
        }
        return iA08 - i;
    }

    private final void A05() throws IOException {
        int i = this.A03;
        if (i > 0) {
            this.A0D += i;
            this.A06.write(this.A0A, 0, i);
            this.A03 = 0;
        }
    }

    private final void A06() {
        int[] iArrCopyOf = this.A0C;
        int length = iArrCopyOf.length;
        if (length == this.A0E) {
            iArrCopyOf = Arrays.copyOf(iArrCopyOf, length + 10);
            this.A0C = iArrCopyOf;
        }
        int i = this.A0E;
        this.A0E = i + 1;
        iArrCopyOf[i] = this.A00;
    }

    private final void A07() throws IOException {
        int i = this.A00;
        int i2 = -2;
        if (i == -2) {
            A08((byte) -1);
        } else if (i != 0) {
            A0a(String.format("%s size mismatch: expected %d more elements", AnonymousClass001.A1a(this.A05.A04(), i)));
            throw C0RU.createAndThrow();
        }
        int i3 = this.A0E;
        if (i3 != 0) {
            int[] iArr = this.A0C;
            int i4 = i3 - 1;
            this.A0E = i4;
            i2 = iArr[i4];
        }
        this.A00 = i2;
    }

    private final void A08(byte b) throws IOException {
        if (this.A03 >= this.A02) {
            A05();
        }
        byte[] bArr = this.A0A;
        int i = this.A03;
        this.A03 = i + 1;
        bArr[i] = b;
    }

    private final void A09(double d) throws IOException {
        A0I(9);
        long jDoubleToRawLongBits = Double.doubleToRawLongBits(d);
        byte[] bArr = this.A0A;
        int i = this.A03;
        int i2 = i + 1;
        this.A03 = i2;
        bArr[i] = -5;
        int i3 = (int) (jDoubleToRawLongBits >> 32);
        int iA01 = A01(this, bArr, i2, i3);
        int i4 = iA01 + 1;
        this.A03 = i4;
        bArr[iA01] = (byte) i3;
        int i5 = (int) jDoubleToRawLongBits;
        int iA012 = A01(this, bArr, i4, i5);
        this.A03 = iA012 + 1;
        bArr[iA012] = (byte) i5;
    }

    private final void A0H(float f) throws IOException {
        A0I(5);
        int iFloatToRawIntBits = Float.floatToRawIntBits(f);
        byte[] bArr = this.A0A;
        int i = this.A03;
        int i2 = i + 1;
        this.A03 = i2;
        bArr[i] = -6;
        int iA01 = A01(this, bArr, i2, iFloatToRawIntBits);
        this.A03 = iA01 + 1;
        bArr[iA01] = (byte) iFloatToRawIntBits;
    }

    private final void A0I(int i) throws IOException {
        if (this.A03 + i >= this.A02) {
            A05();
        }
    }

    private final void A0J(int i) throws IOException {
        if (this.A03 + i + 3 > this.A02) {
            A05();
        }
    }

    private final void A0K(int i, int i2) throws IOException {
        byte b;
        int i3;
        byte[] bArr;
        int iA08;
        int iA082;
        int i4;
        byte[] bArr2;
        int i5;
        byte b2;
        A0I(5);
        if (i2 >= 0) {
            if (i2 < 24) {
                bArr2 = this.A0A;
                i5 = this.A03;
                this.A03 = i5 + 1;
                b2 = (byte) (i + i2);
            } else {
                if (i2 > 255) {
                    b = (byte) i2;
                    i3 = i2 >> 8;
                    if (i3 <= 255) {
                        bArr = this.A0A;
                        iA082 = this.A03;
                        iA08 = iA082 + 1;
                        this.A03 = iA08;
                        i4 = i + 25;
                    }
                    int iA083 = AbstractC50863Ofy.A08(i4, bArr, iA082, iA08);
                    this.A03 = iA083;
                    this.A03 = AbstractC50863Ofy.A08(i3, bArr, iA08, iA083);
                    bArr[iA083] = b;
                }
                bArr2 = this.A0A;
                int i6 = this.A03;
                i5 = i6 + 1;
                this.A03 = i5;
                this.A03 = AbstractC50863Ofy.A08(i + 24, bArr2, i6, i5);
                b2 = (byte) i2;
            }
            bArr2[i5] = b2;
            return;
        }
        b = (byte) i2;
        i3 = i2 >> 8;
        bArr = this.A0A;
        int i7 = this.A03;
        int i8 = i7 + 1;
        this.A03 = i8;
        iA082 = AbstractC50863Ofy.A08(i + 26, bArr, i7, i8);
        this.A03 = iA082;
        iA08 = AbstractC50863Ofy.A08(i3 >> 16, bArr, i8, iA082);
        this.A03 = iA08;
        i4 = i3 >> 8;
        int iA0832 = AbstractC50863Ofy.A08(i4, bArr, iA082, iA08);
        this.A03 = iA0832;
        this.A03 = AbstractC50863Ofy.A08(i3, bArr, iA08, iA0832);
        bArr[iA0832] = b;
    }

    private final void A0L(long j) throws IOException {
        byte[] bArr;
        int i;
        int i2;
        byte b;
        if (this.A09) {
            if (j >= 0) {
                if (j < 4294967296L) {
                    A0K(0, (int) j);
                    return;
                }
            } else if (j >= -4294967296L) {
                A0K(32, (int) ((-j) - 1));
                return;
            }
        }
        A0I(9);
        if (j < 0) {
            j = -(j + 1);
            bArr = this.A0A;
            i = this.A03;
            i2 = i + 1;
            this.A03 = i2;
            b = 59;
        } else {
            bArr = this.A0A;
            i = this.A03;
            i2 = i + 1;
            this.A03 = i2;
            b = 27;
        }
        bArr[i] = b;
        int i3 = (int) (j >> 32);
        int iA01 = A01(this, bArr, i2, i3);
        int i4 = iA01 + 1;
        this.A03 = i4;
        bArr[iA01] = (byte) i3;
        int i5 = (int) j;
        int iA012 = A01(this, bArr, i4, i5);
        this.A03 = iA012 + 1;
        bArr[iA012] = (byte) i5;
    }

    public static final void A0M(C51871P7m c51871P7m, int i, int i2) {
        int i3;
        byte[] bArr;
        int i4;
        byte b;
        c51871P7m.A0I(5);
        if (i2 < 24) {
            bArr = c51871P7m.A0A;
            i4 = c51871P7m.A03;
            c51871P7m.A03 = i4 + 1;
            b = (byte) (i + i2);
        } else {
            if (i2 > 255) {
                byte b2 = (byte) i2;
                int i5 = i2 >> 8;
                byte[] bArr2 = c51871P7m.A0A;
                int iA08 = c51871P7m.A03;
                int iA082 = iA08 + 1;
                c51871P7m.A03 = iA082;
                if (i5 <= 255) {
                    i3 = i + 25;
                } else {
                    iA08 = AbstractC50863Ofy.A08(i + 26, bArr2, iA08, iA082);
                    c51871P7m.A03 = iA08;
                    iA082 = AbstractC50863Ofy.A08(i5 >> 16, bArr2, iA082, iA08);
                    c51871P7m.A03 = iA082;
                    i3 = i5 >> 8;
                }
                int iA083 = AbstractC50863Ofy.A08(i3, bArr2, iA08, iA082);
                c51871P7m.A03 = iA083;
                c51871P7m.A03 = AbstractC50863Ofy.A08(i5, bArr2, iA082, iA083);
                bArr2[iA083] = b2;
                return;
            }
            bArr = c51871P7m.A0A;
            int i6 = c51871P7m.A03;
            i4 = i6 + 1;
            c51871P7m.A03 = i4;
            c51871P7m.A03 = AbstractC50863Ofy.A08(i + 24, bArr, i6, i4);
            b = (byte) i2;
        }
        bArr[i4] = b;
    }

    public static void A0N(C51871P7m c51871P7m, Number number) throws IOException {
        A0M(c51871P7m, 192, 25);
        c51871P7m.A0K(0, number.intValue());
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x0023  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private final void A0O(String str) throws IOException {
        int iA08;
        int i;
        byte b;
        int length = str.length();
        if (length == 0) {
            A08((byte) 96);
            return;
        }
        HashMap map = this.A07;
        if (map == null) {
            if (length <= 23) {
                A0J(71);
                int i2 = this.A03 + 1;
                byte[] bArr = this.A0A;
                int iA082 = i2;
                int iA083 = 0;
                while (true) {
                    if (iA083 >= length) {
                        break;
                    }
                    char cCharAt = str.charAt(iA083);
                    if (cCharAt > '\u007f') {
                        int i3 = iA083;
                        byte[] bArr2 = this.A0A;
                        while (iA083 < length) {
                            iA083++;
                            int iCharAt = str.charAt(i3);
                            if (iCharAt <= 127) {
                                iA08 = iA082 + 1;
                            } else {
                                if (iCharAt < 2048) {
                                    i = iA082 + 1;
                                    iA082 = AbstractC50863Ofy.A08((iCharAt >> 6) | 192, bArr2, iA082, i);
                                    b = (byte) ((iCharAt & 63) | 128);
                                } else if (iCharAt < 55296 || iCharAt > 57343) {
                                    int i4 = iA082 + 1;
                                    iA082 = AbstractC50863Ofy.A08((iCharAt >> 12) | 224, bArr2, iA082, i4);
                                    iA08 = AbstractC50863Ofy.A08(((iCharAt >> 6) & 63) | 128, bArr2, i4, iA082);
                                    iCharAt = (iCharAt & 63) | 128;
                                } else {
                                    if (iCharAt > 56319 || iA083 >= length) {
                                        iA082 = A02(bArr2, iCharAt, iA082);
                                    } else {
                                        char cCharAt2 = str.charAt(iA083);
                                        if (cCharAt2 > '\udfff' || cCharAt2 < '\udc00') {
                                            PjG pjG = PjG.LENIENT_UTF_ENCODING;
                                            if ((pjG._mask & this.A01) == 0) {
                                                A0a(String.format("Invalid surrogate pair, starts with valid high surrogate (0x%04X) but ends with invalid low surrogate (0x%04X), not in valid range [0xDC00, 0xDFFF]", AbstractC44813L6s.A1b(iCharAt, cCharAt2)));
                                                throw C0RU.createAndThrow();
                                            }
                                            int i5 = iA082 + 1;
                                            bArr2[iA082] = -17;
                                            i = i5 + 1;
                                            bArr2[i5] = -65;
                                            iA082 = i + 1;
                                            b = -67;
                                        } else {
                                            iA083++;
                                            iA082 = A00(iCharAt, bArr2, cCharAt2, iA082);
                                        }
                                    }
                                    i3 = iA083;
                                }
                                bArr2[i] = b;
                                i3 = iA083;
                            }
                            bArr2[iA082] = (byte) iCharAt;
                            i3 = iA083;
                            iA082 = iA08;
                        }
                    } else {
                        iA083 = AbstractC50863Ofy.A08(cCharAt, bArr, iA082, iA083);
                        iA082++;
                    }
                }
                int i6 = iA082 - i2;
                if (map != null && C157997b2.A00(map.size(), i6)) {
                    AnonymousClass001.A1E(str, map, map.size());
                }
                byte[] bArr3 = this.A0A;
                int i7 = this.A03;
                int i8 = i7 + 1;
                if (i6 <= 23) {
                    bArr3[i7] = (byte) (i6 + 96);
                } else {
                    System.arraycopy(bArr3, i8, bArr3, i7 + 2, i6);
                    int i9 = i7 + 1;
                    bArr3[i7] = 120;
                    i8 = i9 + 1;
                    bArr3[i9] = (byte) i6;
                }
                this.A03 = i8 + i6;
                return;
            }
        } else if (length <= 3996) {
            Number numberA0j = AbstractC50863Ofy.A0j(str, map);
            if (numberA0j != null) {
                A0N(this, numberA0j);
                return;
            }
            if (length <= 23) {
            }
        }
        char[] cArr = this.A0B;
        int length2 = cArr.length;
        if (length > length2) {
            cArr = new char[Math.max(length2 + 32, length)];
            this.A0B = cArr;
        }
        str.getChars(0, length, cArr, 0);
        int iA03 = A03(cArr, 0, length);
        if (iA03 < 0 || map == null || !C157997b2.A00(map.size(), iA03)) {
            return;
        }
        AnonymousClass001.A1E(str, map, map.size());
    }

    private void A0P(BigInteger bigInteger) throws IOException {
        if (bigInteger.signum() < 0) {
            A08((byte) -61);
            bigInteger = bigInteger.negate();
        } else {
            A08((byte) -62);
        }
        byte[] byteArray = bigInteger.toByteArray();
        int length = byteArray.length;
        HashMap map = this.A07;
        if (map == null) {
            A0M(this, 64, length);
            A0Q(byteArray, 0, length);
            return;
        }
        ByteBuffer byteBufferWrap = ByteBuffer.wrap(byteArray);
        Number numberA0j = AbstractC50863Ofy.A0j(byteBufferWrap, map);
        if (numberA0j != null) {
            A0N(this, numberA0j);
            return;
        }
        A0M(this, 64, length);
        A0Q(byteArray, 0, length);
        if (C157997b2.A00(map.size(), length)) {
            AnonymousClass001.A1E(byteBufferWrap, map, map.size());
        }
    }

    private final void A0Q(byte[] bArr, int i, int i2) throws IOException {
        if (i2 == 0) {
            return;
        }
        int i3 = this.A03;
        int i4 = i3 + i2;
        int i5 = this.A02;
        if (i4 < i5) {
            System.arraycopy(bArr, i, this.A0A, i3, i2);
            this.A03 += i2;
            return;
        }
        if (i3 >= i5) {
            A05();
        }
        while (true) {
            int i6 = this.A03;
            int iA07 = AbstractC50863Ofy.A07(i5, i6, i2);
            System.arraycopy(bArr, i, this.A0A, i6, iA07);
            this.A03 += iA07;
            i2 -= iA07;
            if (i2 == 0) {
                return;
            }
            i += iA07;
            A05();
        }
    }

    private final void A0R(char[] cArr, int i, int i2) throws IOException {
        A08((byte) 127);
        while (true) {
            int i3 = 3996;
            if (i2 <= 3996) {
                break;
            }
            A0J(11991);
            int i4 = this.A03;
            int i5 = i + 3996;
            char c = cArr[i5 - 1];
            if (c >= '\ud800' && c <= '\udbff') {
                i5--;
                i3 = 3995;
            }
            int iA04 = A04(cArr, i4 + 3, i, i5);
            byte[] bArr = this.A0A;
            int i6 = i4 + 1;
            bArr[i4] = 121;
            int i7 = i6 + 1;
            int iA08 = AbstractC50863Ofy.A08(iA04 >> 8, bArr, i6, i7);
            bArr[i7] = (byte) iA04;
            this.A03 = iA08 + iA04;
            i += i3;
            i2 -= i3;
        }
        if (i2 > 0) {
            A03(cArr, i, i2);
        }
        A08((byte) -1);
    }

    @Override // p000X.C4MK
    public C47o A0h() {
        return this.A05;
    }

    @Override // p000X.C4MK
    public final void A0i() throws IOException {
        C51870P7l c51870P7l = this.A05;
        if (((C47o) c51870P7l).A02 != 1) {
            A0a(AbstractC10760Rg.A0Z(AbstractC76793hO.A00(111), c51870P7l.A04()));
            throw C0RU.createAndThrow();
        }
        A07();
        this.A05 = this.A05.A06;
    }

    @Override // p000X.C4MK
    public final void A0j() throws IOException {
        C51870P7l c51870P7l = this.A05;
        if (((C47o) c51870P7l).A02 != 2) {
            A0a(AbstractC10760Rg.A0Z(AbstractC76793hO.A00(112), c51870P7l.A04()));
            throw C0RU.createAndThrow();
        }
        A07();
        this.A05 = this.A05.A06;
    }

    @Override // p000X.C4MK
    public void A0k() throws IOException {
        A1M("write null value");
        A08((byte) -10);
    }

    @Override // p000X.C4MK
    public final void A0l() throws IOException {
        A1M("start an array");
        C51870P7l c51870P7lA06 = this.A05.A06(null);
        this.A05 = c51870P7lA06;
        this.A04.A00(((C47o) c51870P7lA06).A01);
        if (this.A0E > 0) {
            A06();
        }
        this.A00 = -2;
        A08((byte) -97);
    }

    @Override // p000X.C4MK
    public final void A0m() throws IOException {
        A1M("start an object");
        C51870P7l c51870P7lA07 = this.A05.A07(null);
        this.A05 = c51870P7lA07;
        this.A04.A00(((C47o) c51870P7lA07).A01);
        if (this.A0E > 0) {
            A06();
        }
        this.A00 = -2;
        A08((byte) -65);
    }

    @Override // p000X.C4MK
    public void A0n(char c) {
        throw AnonymousClass001.A0p();
    }

    @Override // p000X.C4MK
    public void A0o(double d) throws IOException {
        A1M("write number");
        if (this.A08) {
            float f = (float) d;
            if (f == d) {
                A0H(f);
                return;
            }
        }
        A09(d);
    }

    @Override // p000X.C4MK
    public void A0p(float f) throws IOException {
        A1M("write number");
        A0H(f);
    }

    @Override // p000X.C4MK
    public void A0q(int i) throws IOException {
        byte b;
        int i2;
        byte[] bArr;
        int iA08;
        int iA082;
        int i3;
        byte[] bArr2;
        int i4;
        byte b2;
        A1M("write number");
        int i5 = 0;
        if (i < 0) {
            i = (-i) - 1;
            i5 = 32;
        }
        A0I(5);
        if (this.A09) {
            if (i < 24) {
                bArr2 = this.A0A;
                i4 = this.A03;
                this.A03 = i4 + 1;
                b2 = (byte) (i5 + i);
            } else {
                if (i > 255) {
                    b = (byte) i;
                    i2 = i >> 8;
                    if (i2 <= 255) {
                        bArr = this.A0A;
                        iA082 = this.A03;
                        iA08 = iA082 + 1;
                        this.A03 = iA08;
                        i3 = i5 + 25;
                    }
                    int iA083 = AbstractC50863Ofy.A08(i3, bArr, iA082, iA08);
                    this.A03 = iA083;
                    this.A03 = AbstractC50863Ofy.A08(i2, bArr, iA08, iA083);
                    bArr[iA083] = b;
                }
                bArr2 = this.A0A;
                int i6 = this.A03;
                i4 = i6 + 1;
                this.A03 = i4;
                this.A03 = AbstractC50863Ofy.A08(i5 + 24, bArr2, i6, i4);
                b2 = (byte) i;
            }
            bArr2[i4] = b2;
            return;
        }
        b = (byte) i;
        i2 = i >> 8;
        bArr = this.A0A;
        int i7 = this.A03;
        int i8 = i7 + 1;
        this.A03 = i8;
        iA082 = AbstractC50863Ofy.A08(i5 + 26, bArr, i7, i8);
        this.A03 = iA082;
        iA08 = AbstractC50863Ofy.A08(i2 >> 16, bArr, i8, iA082);
        this.A03 = iA08;
        i3 = i2 >> 8;
        int iA0832 = AbstractC50863Ofy.A08(i3, bArr, iA082, iA08);
        this.A03 = iA0832;
        this.A03 = AbstractC50863Ofy.A08(i2, bArr, iA08, iA0832);
        bArr[iA0832] = b;
    }

    @Override // p000X.C4MK
    public void A0r(int i, int i2) {
        int i3 = this.A01;
        int i4 = (i & i2) | ((i2 ^ (-1)) & i3);
        if (i3 != i4) {
            this.A01 = i4;
            this.A09 = PjG.WRITE_MINIMAL_INTS.AQn(i4);
            this.A08 = PjG.WRITE_MINIMAL_DOUBLES.AQn(i4);
        }
    }

    @Override // p000X.C4MK
    public void A0s(int i, int i2) {
        int i3 = ((C4N7) this).A00;
        int i4 = (i & i2) | ((i2 ^ (-1)) & i3);
        if (i3 != i4) {
            ((C4N7) this).A00 = i4;
        }
    }

    @Override // p000X.C4MK
    public final void A0t(long j) throws IOException {
        C51870P7l c51870P7l = this.A05;
        if (((C47o) c51870P7l).A02 != 2 || c51870P7l.A03) {
            A0a("Can not write a field id, expecting a value");
            throw C0RU.createAndThrow();
        }
        c51870P7l.A03 = true;
        c51870P7l.A00 = j;
        A0L(j);
    }

    @Override // p000X.C4MK
    public void A0u(long j) throws IOException {
        byte[] bArr;
        int i;
        int i2;
        byte b;
        A1M("write number");
        if (this.A09) {
            if (j >= 0) {
                if (j < 4294967296L) {
                    A0K(0, (int) j);
                    return;
                }
            } else if (j >= -4294967296L) {
                A0K(32, (int) ((-j) - 1));
                return;
            }
        }
        A0I(9);
        if (j < 0) {
            j = -(j + 1);
            bArr = this.A0A;
            i = this.A03;
            i2 = i + 1;
            this.A03 = i2;
            b = 59;
        } else {
            bArr = this.A0A;
            i = this.A03;
            i2 = i + 1;
            this.A03 = i2;
            b = 27;
        }
        bArr[i] = b;
        int i3 = (int) (j >> 32);
        int iA01 = A01(this, bArr, i2, i3);
        int i4 = iA01 + 1;
        this.A03 = i4;
        bArr[iA01] = (byte) i3;
        int i5 = (int) j;
        int iA012 = A01(this, bArr, i4, i5);
        this.A03 = iA012 + 1;
        bArr[iA012] = (byte) i5;
    }

    @Override // p000X.C4MK
    public void A0v(C38301lD c38301lD, InputStream inputStream, int i) {
        A10(inputStream, i);
    }

    @Override // p000X.C4MK
    public void A0w(C38301lD c38301lD, byte[] bArr, int i, int i2) throws IOException {
        ByteBuffer byteBufferWrap;
        if (bArr == null) {
            A0k();
            return;
        }
        A1M("write Binary value");
        HashMap map = this.A07;
        if (map != null) {
            byteBufferWrap = ByteBuffer.wrap(bArr, i, i2);
            Number numberA0j = AbstractC50863Ofy.A0j(byteBufferWrap, map);
            if (numberA0j != null) {
                A0M(this, 192, 25);
                A0K(0, numberA0j.intValue());
                return;
            }
        } else {
            byteBufferWrap = null;
        }
        A0M(this, 64, i2);
        A0Q(bArr, i, i2);
        if (byteBufferWrap == null || !C157997b2.A00(map.size(), i2)) {
            return;
        }
        AnonymousClass001.A1E(ByteBuffer.wrap(Arrays.copyOfRange(bArr, i, i2)), map, map.size());
    }

    @Override // p000X.C4MK
    public void A0x(C4MU c4mu) {
    }

    @Override // p000X.C4MK
    public final void A0y(AnonymousClass447 anonymousClass447) throws IOException {
        C38491lW c38491lW = (C38491lW) anonymousClass447;
        if (!this.A05.A08(c38491lW._value)) {
            A0a(AbstractC76793hO.A00(19));
            throw C0RU.createAndThrow();
        }
        byte[] bArrA01 = c38491lW._unquotedUTF8Ref;
        if (bArrA01 == null) {
            bArrA01 = C38501lX.A01(c38491lW._value);
            c38491lW._unquotedUTF8Ref = bArrA01;
        }
        int length = bArrA01.length;
        if (length == 0) {
            A08((byte) 96);
            return;
        }
        HashMap map = this.A07;
        if (map != null) {
            String str = c38491lW._value;
            Number numberA0j = AbstractC50863Ofy.A0j(str, map);
            if (numberA0j != null) {
                A0N(this, numberA0j);
                return;
            } else if (C157997b2.A00(map.size(), length)) {
                AnonymousClass001.A1E(str, map, map.size());
            }
        }
        A0M(this, 96, length);
        A0Q(bArrA01, 0, length);
    }

    @Override // p000X.C4MK
    public final void A0z(AnonymousClass447 anonymousClass447) throws IOException {
        A1M("write String value");
        C38491lW c38491lW = (C38491lW) anonymousClass447;
        byte[] bArrA01 = c38491lW._unquotedUTF8Ref;
        if (bArrA01 == null) {
            bArrA01 = C38501lX.A01(c38491lW._value);
            c38491lW._unquotedUTF8Ref = bArrA01;
        }
        int length = bArrA01.length;
        if (length == 0) {
            A08((byte) 96);
            return;
        }
        HashMap map = this.A07;
        if (map != null) {
            String str = c38491lW._value;
            Number numberA0j = AbstractC50863Ofy.A0j(str, map);
            if (numberA0j != null) {
                A0N(this, numberA0j);
                return;
            } else if (C157997b2.A00(map.size(), length)) {
                AnonymousClass001.A1E(str, map, map.size());
            }
        }
        A0M(this, 96, length);
        A0Q(bArrA01, 0, length);
    }

    @Override // p000X.C4MK
    public void A10(InputStream inputStream, int i) throws IOException {
        int i2;
        if (i < 0) {
            throw AnonymousClass001.A0q("Must pass actual length for CBOR encoded data");
        }
        A1M("write Binary value");
        HashMap map = this.A07;
        if (map == null) {
            A0M(this, 64, i);
            i2 = i;
            while (i2 > 0) {
                int i3 = this.A02;
                int i4 = this.A03;
                int i5 = i3 - i4;
                if (i5 <= 0) {
                    A05();
                    i4 = this.A03;
                    i5 = i3 - i4;
                }
                int i6 = inputStream.read(this.A0A, i4, i5);
                if (i6 >= 0) {
                    this.A03 += i6;
                    i2 -= i6;
                }
            }
            return;
        }
        byte[] bArr = new byte[i];
        i2 = i - inputStream.read(bArr);
        if (i2 == 0) {
            ByteBuffer byteBufferWrap = ByteBuffer.wrap(bArr);
            Number numberA0j = AbstractC50863Ofy.A0j(byteBufferWrap, map);
            if (numberA0j != null) {
                A0N(this, numberA0j);
                return;
            }
            A0M(this, 64, i);
            A0Q(bArr, 0, i);
            if (C157997b2.A00(map.size(), i)) {
                AnonymousClass001.A1E(byteBufferWrap, map, map.size());
                return;
            }
            return;
        }
        if (i2 <= 0) {
            return;
        }
        A0a(AbstractC10760Rg.A0q(AbstractC76793hO.A00(StringTreeSet.OFFSET_BASE_ENCODING), AbstractC76793hO.A00(105), ")", i2, i));
        throw C0RU.createAndThrow();
    }

    @Override // p000X.C4MK
    public void A11(Object obj) {
        this.A05.A02 = obj;
    }

    @Override // p000X.C4MK
    public void A12(Object obj) throws IOException {
        A1M("start an array");
        C51870P7l c51870P7lA06 = this.A05.A06(obj);
        this.A05 = c51870P7lA06;
        this.A04.A00(((C47o) c51870P7lA06).A01);
        if (this.A0E > 0) {
            A06();
        }
        this.A00 = -2;
        A08((byte) -97);
    }

    @Override // p000X.C4MK
    public final void A13(Object obj) throws IOException {
        A1M("start an object");
        C51870P7l c51870P7lA07 = this.A05.A07(obj);
        this.A04.A00(((C47o) c51870P7lA07).A01);
        this.A05 = c51870P7lA07;
        if (this.A0E > 0) {
            A06();
        }
        this.A00 = -2;
        A08((byte) -65);
    }

    @Override // p000X.C4MK
    public void A14(Object obj, int i) throws C91924Qw {
        A1M("start an array");
        C51870P7l c51870P7lA06 = this.A05.A06(obj);
        this.A05 = c51870P7lA06;
        this.A04.A00(((C47o) c51870P7lA06).A01);
        A06();
        this.A00 = i;
        A0M(this, 128, i);
    }

    @Override // p000X.C4MK
    public void A15(Object obj, int i) throws C91924Qw {
        A1M("start an object");
        C51870P7l c51870P7lA07 = this.A05.A07(obj);
        this.A05 = c51870P7lA07;
        this.A04.A00(((C47o) c51870P7lA07).A01);
        A06();
        this.A00 = i;
        A0M(this, 160, i);
    }

    @Override // p000X.C4MK
    public final void A16(String str) throws IOException {
        if (this.A05.A08(str)) {
            A0O(str);
        } else {
            A0a(AbstractC76793hO.A00(19));
            throw C0RU.createAndThrow();
        }
    }

    @Override // p000X.C4MK
    public void A17(String str) {
        A1A(str);
    }

    @Override // p000X.C4MK
    public void A18(String str) {
        throw AnonymousClass001.A0p();
    }

    @Override // p000X.C4MK
    public void A19(String str) {
        throw AnonymousClass001.A0p();
    }

    @Override // p000X.C4MK
    public void A1A(String str) throws IOException {
        if (str == null) {
            A0k();
        } else {
            A1M("write String value");
            A0O(str);
        }
    }

    @Override // p000X.C4MK
    public void A1B(BigDecimal bigDecimal) throws IOException {
        byte[] bArr;
        int i;
        int i2;
        byte b;
        if (bigDecimal == null) {
            A0k();
            return;
        }
        A1M("write number");
        A08((byte) -60);
        A08((byte) -126);
        int i3 = -bigDecimal.scale();
        int i4 = 0;
        if (i3 < 0) {
            i3 = (-i3) - 1;
            i4 = 32;
        }
        A0M(this, i4, i3);
        BigInteger bigIntegerUnscaledValue = bigDecimal.unscaledValue();
        int iBitLength = bigIntegerUnscaledValue.bitLength();
        if (iBitLength <= 31) {
            int iIntValue = bigIntegerUnscaledValue.intValue();
            int i5 = 0;
            if (iIntValue < 0) {
                iIntValue = (-iIntValue) - 1;
                i5 = 32;
            }
            A0M(this, i5, iIntValue);
            return;
        }
        if (iBitLength > 63) {
            A0P(bigIntegerUnscaledValue);
            return;
        }
        long jLongValue = bigIntegerUnscaledValue.longValue();
        A0I(9);
        if (jLongValue < 0) {
            jLongValue = -(jLongValue + 1);
            bArr = this.A0A;
            i = this.A03;
            i2 = i + 1;
            this.A03 = i2;
            b = 59;
        } else {
            bArr = this.A0A;
            i = this.A03;
            i2 = i + 1;
            this.A03 = i2;
            b = 27;
        }
        bArr[i] = b;
        int i6 = (int) (jLongValue >> 32);
        int iA01 = A01(this, bArr, i2, i6);
        int i7 = iA01 + 1;
        this.A03 = i7;
        bArr[iA01] = (byte) i6;
        int i8 = (int) jLongValue;
        int iA012 = A01(this, bArr, i7, i8);
        this.A03 = iA012 + 1;
        bArr[iA012] = (byte) i8;
    }

    @Override // p000X.C4MK
    public void A1C(BigInteger bigInteger) throws IOException {
        if (bigInteger == null) {
            A0k();
        } else {
            A1M("write number");
            A0P(bigInteger);
        }
    }

    @Override // p000X.C4MK
    public void A1D(boolean z) throws IOException {
        A1M("write boolean value");
        A08(z ? (byte) -11 : (byte) -12);
    }

    @Override // p000X.C4MK
    public void A1E(char[] cArr, int i) {
        throw AnonymousClass001.A0p();
    }

    @Override // p000X.C4MK
    public void A1F(char[] cArr, int i, int i2) throws IOException {
        String strA0J;
        A1M("write String value");
        if (i2 == 0) {
            A08((byte) 96);
            return;
        }
        HashMap map = this.A07;
        if (map == null || i2 > 3996) {
            strA0J = null;
        } else {
            strA0J = AbstractC76803hP.A0J(cArr, i, i2);
            Number numberA0j = AbstractC50863Ofy.A0j(strA0J, map);
            if (numberA0j != null) {
                A0M(this, 192, 25);
                A0K(0, numberA0j.intValue());
                return;
            }
        }
        int iA03 = A03(cArr, i, i2);
        if (strA0J == null || !C157997b2.A00(map.size(), iA03)) {
            return;
        }
        AnonymousClass001.A1E(strA0J, map, map.size());
    }

    @Override // p000X.C4MK
    public void A1G(double[] dArr, int i) throws IOException {
        int i2 = 0;
        C4MK.A0C(dArr.length, i);
        A1M("write int array");
        A0M(this, 128, i);
        if (!this.A08) {
            while (i2 < i) {
                A09(dArr[i2]);
                i2++;
            }
            return;
        }
        while (i2 < i) {
            double d = dArr[i2];
            float f = (float) d;
            if (f == d) {
                A0H(f);
            } else {
                A09(d);
            }
            i2++;
        }
    }

    @Override // p000X.C4MK
    public void A1H(int[] iArr, int i) throws IOException {
        byte[] bArr;
        int iA01;
        int i2 = 0;
        C4MK.A0C(iArr.length, i);
        A1M("write int array");
        A0M(this, 128, i);
        if (this.A09) {
            while (i2 < i) {
                int i3 = iArr[i2];
                if (i3 < 0) {
                    A0K(32, (-i3) - 1);
                } else {
                    A0K(0, i3);
                }
                i2++;
            }
            return;
        }
        while (i2 < i) {
            int i4 = iArr[i2];
            if (i4 < 0) {
                i4 = (-i4) - 1;
                A0I(5);
                bArr = this.A0A;
                int i5 = this.A03;
                int i6 = i5 + 1;
                this.A03 = i6;
                bArr[i5] = 58;
                iA01 = A01(this, bArr, i6, i4);
                this.A03 = iA01 + 1;
            } else {
                A0I(5);
                bArr = this.A0A;
                int i7 = this.A03;
                int i8 = i7 + 1;
                this.A03 = i8;
                bArr[i7] = 26;
                iA01 = A01(this, bArr, i8, i4);
                this.A03 = iA01 + 1;
            }
            bArr[iA01] = (byte) i4;
            i2++;
        }
    }

    @Override // p000X.C4MK
    public void A1I(long[] jArr, int i) throws IOException {
        C4MK.A0C(jArr.length, i);
        A1M("write int array");
        A0M(this, 128, i);
        for (int i2 = 0; i2 < i; i2++) {
            A0L(jArr[i2]);
        }
    }

    @Override // p000X.C4MK
    public boolean A1J() {
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0029  */
    /* JADX WARN: Removed duplicated region for block: B:17:? A[RETURN, SYNTHETIC] */
    @Override // p000X.C4N7
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void A1M(String str) throws C91924Qw {
        int i;
        String strA0k;
        C51870P7l c51870P7l = this.A05;
        if (((C47o) c51870P7l).A02 != 2) {
            ((C47o) c51870P7l).A00++;
            i = this.A00;
            if (i != -2) {
                return;
            }
            int i2 = i - 1;
            if (i2 >= 0) {
                this.A00 = i2;
                return;
            }
            strA0k = String.format("%s size mismatch: number of element encoded is not equal to reported array/map size.", c51870P7l.A04());
        } else if (c51870P7l.A03) {
            c51870P7l.A03 = false;
            ((C47o) c51870P7l).A00++;
            i = this.A00;
            if (i != -2) {
            }
        } else {
            strA0k = AbstractC10760Rg.A0k("Can not ", str, ", expecting field name/id");
        }
        A0a(strA0k);
        throw C0RU.createAndThrow();
    }

    @Override // p000X.C4N7, p000X.C4MK, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        if (super.A04) {
            return;
        }
        if (this.A0A != null && A0d(EnumC38481lV.AUTO_CLOSE_JSON_CONTENT)) {
            while (true) {
                int i = ((C47o) this.A05).A02;
                if (i != 1) {
                    if (i != 2) {
                        break;
                    } else {
                        A0j();
                    }
                } else {
                    A0i();
                }
            }
        }
        A05();
        C39321nI c39321nI = super.A05;
        if (c39321nI.A0E || A0d(EnumC38481lV.AUTO_CLOSE_TARGET)) {
            this.A06.close();
        } else if (A0d(EnumC38481lV.FLUSH_PASSED_TO_STREAM)) {
            this.A06.flush();
        }
        byte[] bArr = this.A0A;
        if (bArr != null) {
            this.A0A = null;
            c39321nI.A03(bArr);
        }
        char[] cArr = this.A0B;
        if (cArr != null) {
            this.A0B = null;
            c39321nI.A04(cArr);
        }
        super.close();
    }

    @Override // p000X.C4N7, p000X.C4MK, java.io.Flushable
    public final void flush() throws IOException {
        A05();
        if (A0d(EnumC38481lV.FLUSH_PASSED_TO_STREAM)) {
            this.A06.flush();
        }
    }
}
