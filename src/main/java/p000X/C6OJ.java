package p000X;

import androidx.media3.common.util.Util;
import com.google.common.base.Preconditions;
import com.google.common.collect.ImmutableSet;
import java.nio.ByteOrder;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.Arrays;

/* renamed from: X.6OJ */
/* loaded from: classes4.dex */
public final class C6OJ {
    public static final char[] A03 = {'\r', '\n'};
    public static final char[] A04 = {'\n'};
    public static final ImmutableSet A05 = ImmutableSet.A06(StandardCharsets.US_ASCII, StandardCharsets.UTF_8, StandardCharsets.UTF_16, StandardCharsets.UTF_16BE, StandardCharsets.UTF_16LE);
    public int A00;
    public int A01;
    public byte[] A02;

    public C6OJ(int i) {
        this.A02 = new byte[i];
        this.A00 = i;
    }

    private char A00(Charset charset, char[] cArr) {
        int iA02;
        if (A05() >= A03(charset) && (iA02 = A02(charset)) != 0) {
            long j = iA02 >>> 8;
            Preconditions.checkArgument(AnonymousClass001.A1O(((j >> 32) > 0L ? 1 : ((j >> 32) == 0L ? 0 : -1))), "out of range: %s", j);
            int i = (int) j;
            if (!Character.isSupplementaryCodePoint(i)) {
                long j2 = i;
                char c = (char) j2;
                Preconditions.checkArgument(AnonymousClass001.A1O((c > j2 ? 1 : (c == j2 ? 0 : -1))), "Out of range: %s", j2);
                for (char c2 : cArr) {
                    if (c2 == c) {
                        this.A01 += C1TD.A00(iA02 & 255);
                        return c;
                    }
                }
            }
        }
        return (char) 0;
    }

    public static int A01(int i, int i2, int i3, int i4) {
        long j = ((i & 7) << 2) | ((i2 & 48) >> 4);
        Preconditions.checkArgument(AnonymousClass001.A1O(((j >> 8) > 0L ? 1 : ((j >> 8) == 0L ? 0 : -1))), "out of range: %s", j);
        byte b = (byte) j;
        byte b2 = (byte) i3;
        long j2 = ((((byte) i2) & 15) << 4) | ((b2 & 60) >> 2);
        Preconditions.checkArgument(AnonymousClass001.A1O(((j2 >> 8) > 0L ? 1 : ((j2 >> 8) == 0L ? 0 : -1))), "out of range: %s", j2);
        byte b3 = (byte) j2;
        long j3 = ((b2 & 3) << 6) | (((byte) i4) & 63);
        Preconditions.checkArgument(AnonymousClass001.A1O(((j3 >> 8) > 0L ? 1 : ((j3 >> 8) == 0L ? 0 : -1))), "out of range: %s", j3);
        return 0 | ((b & 255) << 16) | ((b3 & 255) << 8) | (((byte) j3) & 255);
    }

    /* JADX WARN: Code restructure failed: missing block: B:101:0x0095, code lost:
    
        if ((r5[r7 + 2] & 192) == 128) goto L90;
     */
    /* JADX WARN: Removed duplicated region for block: B:113:0x00bd A[PHI: r3
      0x00bd: PHI (r3v4 int) = (r3v3 int), (r3v8 int) binds: [B:83:0x004a, B:112:0x00bb] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:94:0x0078  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private int A02(Charset charset) {
        byte b;
        byte b2;
        int iA01;
        byte b3;
        int i;
        AbstractC116205dI.A07(A05.contains(charset), AnonymousClass001.A0Z(charset, "Unsupported charset: ", AnonymousClass001.A0k()));
        if (A05() < A03(charset)) {
            throw new IndexOutOfBoundsException(AbstractC10760Rg.A0C(this.A01, this.A00, "position=", ", limit="));
        }
        int i2 = 1;
        if (charset.equals(StandardCharsets.US_ASCII)) {
            byte b4 = this.A02[this.A01];
            if ((b4 & 128) == 0) {
                i = b4 & 255;
                return (i << 8) | i2;
            }
            return 0;
        }
        if (charset.equals(StandardCharsets.UTF_8)) {
            byte[] bArr = this.A02;
            int i3 = this.A01;
            byte b5 = bArr[i3];
            int i4 = 1;
            if ((b5 & 128) != 0) {
                i4 = 2;
                if ((b5 & 224) != 192 || A05() < 2) {
                    i4 = 3;
                    if ((b5 & 240) == 224 && A05() >= 3) {
                        b3 = bArr[i3 + 1];
                        if ((b3 & 192) == 128) {
                        }
                    }
                    if ((b5 & 248) == 240) {
                        i4 = 4;
                        if (A05() >= 4 && (bArr[i3 + 1] & 192) == 128 && (bArr[i3 + 2] & 192) == 128 && (bArr[i3 + 3] & 192) == 128) {
                            if (i4 == 1) {
                                iA01 = b5 & 255;
                            } else if (i4 == 4) {
                                iA01 = A01(b5, bArr[i3 + 1], bArr[i3 + 2], bArr[i3 + 3]);
                            }
                            i2 = i4;
                            i = iA01;
                        }
                    }
                    return 0;
                }
                b3 = bArr[i3 + 1];
                if ((b3 & 192) != 128) {
                }
                iA01 = i4 != 2 ? A01(0, b5 & 15, b3, bArr[i3 + 2]) : A01(0, 0, b5, b3);
                i2 = i4;
                i = iA01;
            }
        } else {
            ByteOrder byteOrder = charset.equals(StandardCharsets.UTF_16LE) ? ByteOrder.LITTLE_ENDIAN : ByteOrder.BIG_ENDIAN;
            ByteOrder byteOrder2 = ByteOrder.BIG_ENDIAN;
            byte[] bArr2 = this.A02;
            int i5 = this.A01;
            if (byteOrder == byteOrder2) {
                b = bArr2[i5];
                i5++;
            } else {
                b = bArr2[i5 + 1];
            }
            char c = (char) ((b << 8) | (bArr2[i5] & 255));
            if (!Character.isHighSurrogate(c) || A05() < 4) {
                i2 = 2;
                i = c;
            } else {
                byte[] bArr3 = this.A02;
                int i6 = this.A01 + 2;
                if (byteOrder == byteOrder2) {
                    b2 = bArr3[i6];
                    i6++;
                } else {
                    b2 = bArr3[i6 + 1];
                }
                int codePoint = Character.toCodePoint(c, (char) ((b2 << 8) | (bArr3[i6] & 255)));
                i2 = 4;
                i = codePoint;
            }
        }
        return (i << 8) | i2;
    }

    public static int A03(Charset charset) {
        AbstractC116205dI.A07(A05.contains(charset), AnonymousClass001.A0Z(charset, "Unsupported charset: ", AnonymousClass001.A0k()));
        return (charset.equals(StandardCharsets.UTF_8) || charset.equals(StandardCharsets.US_ASCII)) ? 1 : 2;
    }

    public static String A04(C6OJ c6oj) {
        if (c6oj.A05() == 0) {
            return null;
        }
        int i = c6oj.A01;
        while (i < c6oj.A00 && c6oj.A02[i] != 0) {
            i++;
        }
        String str = new String(c6oj.A02, i, i - i, StandardCharsets.UTF_8);
        c6oj.A01 = i;
        if (i >= c6oj.A00) {
            return str;
        }
        c6oj.A01 = i + 1;
        return str;
    }

    public int A05() {
        return Math.max(this.A00 - this.A01, 0);
    }

    public int A06() {
        byte[] bArr = this.A02;
        int i = this.A01;
        int i2 = i + 1;
        this.A01 = i2;
        int i3 = (bArr[i] & 255) << 24;
        int i4 = i2 + 1;
        this.A01 = i4;
        int i5 = i3 | ((bArr[i2] & 255) << 16);
        int i6 = i4 + 1;
        this.A01 = i6;
        int i7 = i5 | ((bArr[i4] & 255) << 8);
        this.A01 = i6 + 1;
        return (bArr[i6] & 255) | i7;
    }

    public int A07() {
        byte[] bArr = this.A02;
        int i = this.A01;
        int i2 = i + 1;
        this.A01 = i2;
        int i3 = bArr[i] & 255;
        int i4 = i2 + 1;
        this.A01 = i4;
        int i5 = i3 | ((bArr[i2] & 255) << 8);
        int i6 = i4 + 1;
        this.A01 = i6;
        int i7 = i5 | ((bArr[i4] & 255) << 16);
        this.A01 = i6 + 1;
        return ((bArr[i6] & 255) << 24) | i7;
    }

    public int A08() {
        int iA07 = A07();
        if (iA07 >= 0) {
            return iA07;
        }
        throw C18O.A0V("Top bit not zero: ", iA07);
    }

    public int A09() {
        byte[] bArr = this.A02;
        int i = this.A01;
        int i2 = i + 1;
        this.A01 = i2;
        int i3 = bArr[i] & 255;
        this.A01 = i2 + 1;
        return ((bArr[i2] & 255) << 8) | i3;
    }

    public int A0A() {
        return (A0B() << 21) | (A0B() << 14) | (A0B() << 7) | A0B();
    }

    public int A0B() {
        byte[] bArr = this.A02;
        int i = this.A01;
        this.A01 = i + 1;
        return bArr[i] & 255;
    }

    public int A0C() {
        byte[] bArr = this.A02;
        int i = this.A01;
        int i2 = i + 1;
        this.A01 = i2;
        int i3 = (bArr[i] & 255) << 8;
        int i4 = i2 + 1;
        this.A01 = i4;
        int i5 = (bArr[i2] & 255) | i3;
        this.A01 = i4 + 2;
        return i5;
    }

    public int A0D() {
        byte[] bArr = this.A02;
        int i = this.A01;
        int i2 = i + 1;
        this.A01 = i2;
        int i3 = (bArr[i] & 255) << 16;
        int i4 = i2 + 1;
        this.A01 = i4;
        int i5 = i3 | ((bArr[i2] & 255) << 8);
        this.A01 = i4 + 1;
        return (bArr[i4] & 255) | i5;
    }

    public int A0E() {
        int iA06 = A06();
        if (iA06 >= 0) {
            return iA06;
        }
        throw C18O.A0V("Top bit not zero: ", iA06);
    }

    public int A0F() {
        int i = 0;
        long j = 0;
        while (this.A01 != this.A00) {
            long jA0B = A0B();
            j |= (127 & jA0B) << (i * 7);
            if ((jA0B & 128) == 0 || (i = i + 1) >= 9) {
                return C1TD.A00(j);
            }
        }
        throw AnonymousClass001.A0P("Attempting to read a byte over the limit.");
    }

    public int A0G() {
        byte[] bArr = this.A02;
        int i = this.A01;
        int i2 = i + 1;
        this.A01 = i2;
        int i3 = (bArr[i] & 255) << 8;
        this.A01 = i2 + 1;
        return (bArr[i2] & 255) | i3;
    }

    public int A0H(Charset charset) {
        if (A02(charset) != 0) {
            return C1TD.A00(r0 >>> 8);
        }
        return 1114112;
    }

    public long A0I() {
        byte[] bArr = this.A02;
        int i = this.A01 + 1;
        this.A01 = i;
        int i2 = i + 1;
        this.A01 = i2;
        int i3 = i2 + 1;
        this.A01 = i3;
        long j = (bArr[r0] & 255) | ((bArr[i] & 255) << 8) | ((bArr[i2] & 255) << 16);
        int i4 = i3 + 1;
        this.A01 = i4;
        long j2 = j | ((bArr[i3] & 255) << 24);
        int i5 = i4 + 1;
        this.A01 = i5;
        long j3 = j2 | ((bArr[i4] & 255) << 32);
        int i6 = i5 + 1;
        this.A01 = i6;
        long j4 = j3 | ((bArr[i5] & 255) << 40);
        int i7 = i6 + 1;
        this.A01 = i7;
        long j5 = j4 | ((bArr[i6] & 255) << 48);
        this.A01 = i7 + 1;
        return ((bArr[i7] & 255) << 56) | j5;
    }

    public long A0J() {
        byte[] bArr = this.A02;
        int i = this.A01 + 1;
        this.A01 = i;
        int i2 = i + 1;
        this.A01 = i2;
        int i3 = i2 + 1;
        this.A01 = i3;
        long j = (bArr[r0] & 255) | ((bArr[i] & 255) << 8) | ((bArr[i2] & 255) << 16);
        this.A01 = i3 + 1;
        return ((bArr[i3] & 255) << 24) | j;
    }

    public long A0K() {
        byte[] bArr = this.A02;
        int i = this.A01 + 1;
        this.A01 = i;
        int i2 = i + 1;
        this.A01 = i2;
        long j = ((bArr[r0] & 255) << 56) | ((bArr[i] & 255) << 48);
        int i3 = i2 + 1;
        this.A01 = i3;
        long j2 = j | ((bArr[i2] & 255) << 40);
        int i4 = i3 + 1;
        this.A01 = i4;
        long j3 = j2 | ((bArr[i3] & 255) << 32);
        int i5 = i4 + 1;
        this.A01 = i5;
        long j4 = j3 | ((bArr[i4] & 255) << 24);
        int i6 = i5 + 1;
        this.A01 = i6;
        long j5 = j4 | ((bArr[i5] & 255) << 16);
        int i7 = i6 + 1;
        this.A01 = i7;
        long j6 = j5 | ((bArr[i6] & 255) << 8);
        this.A01 = i7 + 1;
        return (bArr[i7] & 255) | j6;
    }

    public long A0L() {
        byte[] bArr = this.A02;
        int i = this.A01 + 1;
        this.A01 = i;
        int i2 = i + 1;
        this.A01 = i2;
        long j = ((bArr[r0] & 255) << 24) | ((bArr[i] & 255) << 16);
        int i3 = i2 + 1;
        this.A01 = i3;
        long j2 = j | ((bArr[i2] & 255) << 8);
        this.A01 = i3 + 1;
        return (bArr[i3] & 255) | j2;
    }

    public long A0M() {
        long jA0K = A0K();
        if (jA0K >= 0) {
            return jA0K;
        }
        throw AnonymousClass001.A0P(AbstractC10760Rg.A0W("Top bit not zero: ", jA0K));
    }

    public long A0N() {
        int i;
        byte[] bArr = this.A02;
        int i2 = this.A01;
        long j = bArr[i2];
        int i3 = 7;
        while (true) {
            if (i3 < 0) {
                break;
            }
            if (((1 << i3) & j) != 0) {
                i3--;
            } else if (i3 < 6) {
                j &= r13 - 1;
                i = 7 - i3;
                if (i != 0) {
                    for (int i4 = 1; i4 < i; i4++) {
                        if ((bArr[i2 + i4] & 192) != 128) {
                            throw new NumberFormatException(AbstractC10760Rg.A0W("Invalid UTF-8 sequence continuation byte: ", j));
                        }
                        j = (j << 6) | (r9 & 63);
                    }
                    this.A01 = i2 + i;
                    return j;
                }
            } else if (i3 == 7) {
                i = 1;
                this.A01 = i2 + i;
                return j;
            }
        }
        throw new NumberFormatException(AbstractC10760Rg.A0W("Invalid UTF-8 sequence first byte: ", j));
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x0017  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public String A0O(int i) {
        int i2;
        if (i == 0) {
            return "";
        }
        int i3 = this.A01;
        int i4 = (i3 + i) - 1;
        if (i4 < this.A00) {
            i2 = i - 1;
            if (this.A02[i4] != 0) {
                i2 = i;
            }
        }
        String str = new String(this.A02, i3, i2, StandardCharsets.UTF_8);
        this.A01 += i;
        return str;
    }

    /* JADX WARN: Removed duplicated region for block: B:125:0x00bc  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public String A0P(Charset charset) {
        int i;
        byte b;
        byte b2;
        byte b3;
        AbstractC116205dI.A07(A05.contains(charset), AnonymousClass001.A0Z(charset, "Unsupported charset: ", AnonymousClass001.A0k()));
        if (A05() == 0) {
            return null;
        }
        Charset charset2 = StandardCharsets.US_ASCII;
        if (!charset.equals(charset2)) {
            A0R();
        }
        if (charset.equals(StandardCharsets.UTF_8) || charset.equals(charset2)) {
            i = 1;
        } else {
            if (!charset.equals(StandardCharsets.UTF_16) && !charset.equals(StandardCharsets.UTF_16LE) && !charset.equals(StandardCharsets.UTF_16BE)) {
                throw AnonymousClass002.A05(charset, "Unsupported charset: ", AnonymousClass001.A0k());
            }
            i = 2;
        }
        int i2 = this.A01;
        while (true) {
            int i3 = this.A00;
            if (i2 >= i3 - (i - 1)) {
                i2 = i3;
                break;
            }
            if ((charset.equals(StandardCharsets.UTF_8) || charset.equals(charset2)) && ((b = this.A02[i2]) == 10 || b == 13)) {
                break;
            }
            if (charset.equals(StandardCharsets.UTF_16) || charset.equals(StandardCharsets.UTF_16BE)) {
                byte[] bArr = this.A02;
                if (bArr[i2] == 0 && ((b2 = bArr[i2 + 1]) == 10 || b2 == 13)) {
                    break;
                }
                if (charset.equals(StandardCharsets.UTF_16LE)) {
                    byte[] bArr2 = this.A02;
                    if (bArr2[i2 + 1] == 0 && ((b3 = bArr2[i2]) == 10 || b3 == 13)) {
                        break;
                    }
                }
                i2 += i;
            }
        }
        String strA0Q = A0Q(charset, i2 - this.A01);
        if (this.A01 == this.A00 || A00(charset, A03) != '\r') {
            return strA0Q;
        }
        A00(charset, A04);
        return strA0Q;
    }

    public String A0Q(Charset charset, int i) {
        String str = new String(this.A02, this.A01, i, charset);
        this.A01 += i;
        return str;
    }

    public Charset A0R() {
        int iA05 = A05();
        if (iA05 >= 3) {
            byte[] bArr = this.A02;
            int i = this.A01;
            if (bArr[i] == -17 && bArr[i + 1] == -69 && bArr[i + 2] == -65) {
                this.A01 = i + 3;
                return StandardCharsets.UTF_8;
            }
        } else if (iA05 < 2) {
            return null;
        }
        byte[] bArr2 = this.A02;
        int i2 = this.A01;
        byte b = bArr2[i2];
        if (b == -2) {
            if (bArr2[i2 + 1] != -1) {
                return null;
            }
            this.A01 = i2 + 2;
            return StandardCharsets.UTF_16BE;
        }
        if (b != -1 || bArr2[i2 + 1] != -2) {
            return null;
        }
        this.A01 = i2 + 2;
        return StandardCharsets.UTF_16LE;
    }

    public short A0S() {
        byte[] bArr = this.A02;
        int i = this.A01;
        int i2 = i + 1;
        this.A01 = i2;
        int i3 = bArr[i] & 255;
        this.A01 = i2 + 1;
        return (short) (((bArr[i2] & 255) << 8) | i3);
    }

    public short A0T() {
        byte[] bArr = this.A02;
        int i = this.A01;
        int i2 = i + 1;
        this.A01 = i2;
        int i3 = (bArr[i] & 255) << 8;
        this.A01 = i2 + 1;
        return (short) ((bArr[i2] & 255) | i3);
    }

    public void A0U(int i) {
        byte[] bArr = this.A02;
        if (i > bArr.length) {
            this.A02 = Arrays.copyOf(bArr, i);
        }
    }

    public void A0V(int i) {
        byte[] bArr = this.A02;
        if (bArr.length < i) {
            bArr = new byte[i];
        }
        A0Z(bArr, i);
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0008  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void A0W(int i) {
        boolean z;
        if (i >= 0) {
            z = i <= this.A02.length;
        }
        AbstractC116205dI.A05(z);
        this.A00 = i;
    }

    public void A0X(int i) {
        if (i < 0 || i > this.A00) {
            AbstractC116205dI.A05(false);
            throw C0RU.createAndThrow();
        }
        this.A01 = i;
    }

    public void A0Y(int i) {
        A0X(this.A01 + i);
    }

    public void A0Z(byte[] bArr, int i) {
        this.A02 = bArr;
        this.A00 = i;
        this.A01 = 0;
    }

    public void A0a(byte[] bArr, int i, int i2) {
        System.arraycopy(this.A02, this.A01, bArr, i, i2);
        this.A01 += i2;
    }

    public C6OJ(byte[] bArr) {
        this.A02 = bArr;
        this.A00 = bArr.length;
    }

    public C6OJ(byte[] bArr, int i) {
        this.A02 = bArr;
        this.A00 = i;
    }

    public C6OJ() {
        this.A02 = Util.A07;
    }
}
