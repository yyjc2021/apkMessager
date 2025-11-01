package p000X;

import com.facebook.common.dextricks.OdexSchemeArtXdex;
import com.facebook.profilo.provider.qpl.QplEventsProvider;
import java.io.EOFException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.nio.channels.ByteChannel;
import java.nio.charset.Charset;
import redex.C$StoreFenceHelper;

/* renamed from: X.5MX */
/* loaded from: classes4.dex */
public final class C5MX implements InterfaceC56221RyP, InterfaceC56220RyO, Cloneable, ByteChannel {
    public static final byte[] A02 = {48, 49, 50, 51, 52, 53, 54, 55, 56, 57, 97, 98, 99, 100, 101, 102};
    public long A00;
    public C111835Ma A01;

    public static String A00(Charset charset, C5MX c5mx, long j) {
        AbstractC111845Mb.A00(c5mx.A00, 0L, j);
        if (charset == null) {
            throw AnonymousClass001.A0L("charset == null");
        }
        if (j > 2147483647L) {
            throw AbstractC93754aD.A0k("byteCount > Integer.MAX_VALUE: ", j);
        }
        if (j == 0) {
            return "";
        }
        C111835Ma c111835Ma = c5mx.A01;
        int i = c111835Ma.A01;
        if (i + j > c111835Ma.A00) {
            return new String(c5mx.Ckp(j), charset);
        }
        String str = new String(c111835Ma.A06, i, (int) j, charset);
        int i2 = (int) (c111835Ma.A01 + j);
        c111835Ma.A01 = i2;
        c5mx.A00 -= j;
        if (i2 != c111835Ma.A00) {
            return str;
        }
        C5MZ.A01(c5mx, c111835Ma);
        return str;
    }

    public final byte A01(long j) {
        int i;
        byte[] bArr;
        long j2 = j;
        AbstractC111845Mb.A00(this.A00, j2, 1L);
        long j3 = this.A00;
        if (j3 - j > j) {
            C111835Ma c111835Ma = this.A01;
            while (true) {
                int i2 = c111835Ma.A00;
                i = c111835Ma.A01;
                int i3 = i2 - i;
                if (j2 < i3) {
                    break;
                }
                j2 -= i3;
                c111835Ma = c111835Ma.A02;
            }
            bArr = c111835Ma.A06;
        } else {
            j2 = j - j3;
            C111835Ma c111835Ma2 = this.A01;
            do {
                c111835Ma2 = c111835Ma2.A03;
                int i4 = c111835Ma2.A00;
                i = c111835Ma2.A01;
                j2 += i4 - i;
            } while (j2 < 0);
            bArr = c111835Ma2.A06;
        }
        return bArr[i + ((int) j2)];
    }

    /* JADX WARN: Code restructure failed: missing block: B:80:0x004f, code lost:
    
        r0 = r7[r1];
     */
    /* JADX WARN: Code restructure failed: missing block: B:97:0x007f, code lost:
    
        if (r17 != false) goto L99;
     */
    /* JADX WARN: Code restructure failed: missing block: B:98:0x0081, code lost:
    
        return r13;
     */
    /* JADX WARN: Removed duplicated region for block: B:81:0x0052 A[PHI: r3 r4 r5 r8
      0x0052: PHI (r3v5 byte[]) = (r3v4 byte[]), (r3v7 byte[]) binds: [B:75:0x0040, B:77:0x004a] A[DONT_GENERATE, DONT_INLINE]
      0x0052: PHI (r4v4 int) = (r4v3 int), (r4v6 int) binds: [B:75:0x0040, B:77:0x004a] A[DONT_GENERATE, DONT_INLINE]
      0x0052: PHI (r5v6 X.5Ma) = (r5v5 X.5Ma), (r5v8 X.5Ma) binds: [B:75:0x0040, B:77:0x004a] A[DONT_GENERATE, DONT_INLINE]
      0x0052: PHI (r8v5 int) = (r8v4 int), (r8v7 int) binds: [B:75:0x0040, B:77:0x004a] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public int A02(C111915Mi c111915Mi, boolean z) {
        int i;
        int i2;
        C111835Ma c111835Ma = this.A01;
        if (c111835Ma != null) {
            byte[] bArr = c111835Ma.A06;
            int i3 = c111835Ma.A01;
            int i4 = c111835Ma.A00;
            int[] iArr = c111915Mi.A00;
            C111835Ma c111835Ma2 = c111835Ma;
            int i5 = 0;
            int i6 = -1;
            while (true) {
                int i7 = i5 + 1;
                int i8 = iArr[i5];
                int i9 = i7 + 1;
                int i10 = iArr[i7];
                if (i10 != -1) {
                    i6 = i10;
                }
                if (c111835Ma2 == null) {
                    break;
                }
                if (i8 >= 0) {
                    i = i3 + 1;
                    int i11 = bArr[i3] & 255;
                    int i12 = i9 + i8;
                    while (i9 != i12) {
                        if (i11 == iArr[i9]) {
                            i2 = iArr[i9 + i8];
                            if (i == i4) {
                                c111835Ma2 = c111835Ma2.A02;
                                i = c111835Ma2.A01;
                                bArr = c111835Ma2.A06;
                                i4 = c111835Ma2.A00;
                                if (c111835Ma2 == c111835Ma) {
                                    c111835Ma2 = null;
                                }
                            }
                        } else {
                            i9++;
                        }
                    }
                    return i6;
                }
                int i13 = i9 + (-i8);
                while (true) {
                    i = i3 + 1;
                    int i14 = i9 + 1;
                    if ((bArr[i3] & 255) != iArr[i9]) {
                        return i6;
                    }
                    boolean z2 = i14 == i13;
                    if (i == i4) {
                        c111835Ma2 = c111835Ma2.A02;
                        i = c111835Ma2.A01;
                        bArr = c111835Ma2.A06;
                        i4 = c111835Ma2.A00;
                        if (c111835Ma2 != c111835Ma) {
                            if (z2) {
                                break;
                            }
                            i3 = i;
                            i9 = i14;
                        } else {
                            if (!z2) {
                                break;
                            }
                            c111835Ma2 = null;
                        }
                    }
                }
                if (i2 >= 0) {
                    return i2;
                }
                i5 = -i2;
                i3 = i;
            }
        } else if (!z) {
            return c111915Mi.indexOf(C111865Md.A02);
        }
        return -2;
    }

    public int A03(byte[] bArr, int i, int i2) {
        AbstractC111845Mb.A00(bArr.length, i, i2);
        C111835Ma c111835Ma = this.A01;
        if (c111835Ma == null) {
            return -1;
        }
        int i3 = c111835Ma.A00;
        int i4 = c111835Ma.A01;
        int iMin = Math.min(i2, i3 - i4);
        System.arraycopy(c111835Ma.A06, i4, bArr, i, iMin);
        int i5 = c111835Ma.A01 + iMin;
        c111835Ma.A01 = i5;
        this.A00 -= iMin;
        if (i5 != c111835Ma.A00) {
            return iMin;
        }
        this.A01 = c111835Ma.A00();
        C5MZ.A02(c111835Ma);
        return iMin;
    }

    public long A04(byte b, long j, long j2) {
        C111835Ma c111835Ma;
        long j3 = 0;
        if (j < 0 || j2 < j) {
            throw C18O.A0T("size=%s fromIndex=%s toIndex=%s", new Object[]{Long.valueOf(this.A00), Long.valueOf(j), Long.valueOf(j2)});
        }
        long j4 = this.A00;
        if (j2 > j4) {
            j2 = j4;
        }
        if (j != j2 && (c111835Ma = this.A01) != null) {
            if (j4 - j < j) {
                while (j4 > j) {
                    c111835Ma = c111835Ma.A03;
                    j4 -= c111835Ma.A00 - c111835Ma.A01;
                }
            } else {
                while (true) {
                    long j5 = (c111835Ma.A00 - c111835Ma.A01) + j3;
                    if (j5 >= j) {
                        break;
                    }
                    c111835Ma = c111835Ma.A02;
                    j3 = j5;
                }
                j4 = j3;
            }
            while (j4 < j2) {
                byte[] bArr = c111835Ma.A06;
                int i = c111835Ma.A00;
                long j6 = c111835Ma.A01;
                int iMin = (int) Math.min(i, (j6 + j2) - j4);
                for (int i2 = (int) ((j6 + j) - j4); i2 < iMin; i2++) {
                    if (bArr[i2] == b) {
                        return (i2 - r6) + j4;
                    }
                }
                j4 += i - r6;
                c111835Ma = c111835Ma.A02;
                j = j4;
            }
        }
        return -1L;
    }

    public long A05(C111865Md c111865Md, long j) {
        int i;
        int i2;
        long j2 = 0;
        if (j < 0) {
            throw AnonymousClass001.A0L("fromIndex < 0");
        }
        C111835Ma c111835Ma = this.A01;
        if (c111835Ma != null) {
            long j3 = this.A00;
            if (j3 - j < j) {
                while (j3 > j) {
                    c111835Ma = c111835Ma.A03;
                    j3 -= c111835Ma.A00 - c111835Ma.A01;
                }
            } else {
                while (true) {
                    long j4 = (c111835Ma.A00 - c111835Ma.A01) + j2;
                    if (j4 >= j) {
                        break;
                    }
                    c111835Ma = c111835Ma.A02;
                    j2 = j4;
                }
                j3 = j2;
            }
            if (c111865Md.A06() == 2) {
                byte bA05 = c111865Md.A05(0);
                byte bA052 = c111865Md.A05(1);
                while (j3 < this.A00) {
                    byte[] bArr = c111835Ma.A06;
                    i = c111835Ma.A01;
                    i2 = (int) ((i + j) - j3);
                    int i3 = c111835Ma.A00;
                    while (i2 < i3) {
                        byte b = bArr[i2];
                        if (b == bA05 || b == bA052) {
                            return (i2 - i) + j3;
                        }
                        i2++;
                    }
                    j3 += i3 - i;
                    c111835Ma = c111835Ma.A02;
                    j = j3;
                }
            } else {
                byte[] bArr2 = c111865Md.data;
                while (j3 < this.A00) {
                    byte[] bArr3 = c111835Ma.A06;
                    i = c111835Ma.A01;
                    i2 = (int) ((i + j) - j3);
                    int i4 = c111835Ma.A00;
                    while (i2 < i4) {
                        byte b2 = bArr3[i2];
                        for (byte b3 : bArr2) {
                            if (b2 == b3) {
                                return (i2 - i) + j3;
                            }
                        }
                        i2++;
                    }
                    j3 += i4 - i;
                    c111835Ma = c111835Ma.A02;
                    j = j3;
                }
            }
        }
        return -1L;
    }

    public String A06() {
        try {
            return A00(AbstractC111845Mb.A00, this, this.A00);
        } catch (EOFException e) {
            throw new AssertionError(e);
        }
    }

    public String A07(long j) throws EOFException {
        if (j > 0) {
            long j2 = j - 1;
            if (A01(j2) == 13) {
                String strA00 = A00(AbstractC111845Mb.A00, this, j2);
                DB2(2L);
                return strA00;
            }
        }
        String strA002 = A00(AbstractC111845Mb.A00, this, j);
        DB2(1L);
        return strA002;
    }

    public C111865Md A08() {
        try {
            return new C111865Md(Ckp(this.A00));
        } catch (EOFException e) {
            throw new AssertionError(e);
        }
    }

    public C111835Ma A09(int i) {
        if (i < 1 || i > 8192) {
            throw new IllegalArgumentException();
        }
        C111835Ma c111835Ma = this.A01;
        if (c111835Ma == null) {
            C111835Ma c111835MaA00 = C5MZ.A00();
            this.A01 = c111835MaA00;
            c111835MaA00.A03 = c111835MaA00;
            c111835MaA00.A02 = c111835MaA00;
            return c111835MaA00;
        }
        C111835Ma c111835Ma2 = c111835Ma.A03;
        if (c111835Ma2.A00 + i <= 8192 && c111835Ma2.A04) {
            return c111835Ma2;
        }
        C111835Ma c111835MaA002 = C5MZ.A00();
        c111835Ma2.A02(c111835MaA002);
        return c111835MaA002;
    }

    public final void A0A() {
        try {
            DB2(this.A00);
        } catch (EOFException e) {
            throw new AssertionError(e);
        }
    }

    @Override // p000X.InterfaceC56220RyO
    /* renamed from: A0B */
    public void DME(int i) {
        C111835Ma c111835MaA09 = A09(1);
        byte[] bArr = c111835MaA09.A06;
        int i2 = c111835MaA09.A00;
        c111835MaA09.A00 = i2 + 1;
        bArr[i2] = (byte) i;
        this.A00++;
    }

    @Override // p000X.InterfaceC56220RyO
    /* renamed from: A0C */
    public void DMP(int i) {
        C111835Ma c111835MaA09 = A09(4);
        byte[] bArr = c111835MaA09.A06;
        int i2 = c111835MaA09.A00;
        int i3 = i2 + 1;
        bArr[i2] = (byte) ((i >>> 24) & 255);
        int i4 = i3 + 1;
        bArr[i3] = (byte) ((i >>> 16) & 255);
        int i5 = i4 + 1;
        bArr[i4] = (byte) ((i >>> 8) & 255);
        bArr[i5] = (byte) (i & 255);
        c111835MaA09.A00 = i5 + 1;
        this.A00 += 4;
    }

    @Override // p000X.InterfaceC56220RyO
    /* renamed from: A0D */
    public void DMY(int i) {
        C111835Ma c111835MaA09 = A09(2);
        byte[] bArr = c111835MaA09.A06;
        int i2 = c111835MaA09.A00;
        int i3 = i2 + 1;
        bArr[i2] = (byte) ((i >>> 8) & 255);
        bArr[i3] = (byte) (i & 255);
        c111835MaA09.A00 = i3 + 1;
        this.A00 += 2;
    }

    public void A0E(int i) {
        int i2;
        int i3;
        if (i >= 128) {
            if (i < 2048) {
                i3 = (i >> 6) | 192;
            } else {
                if (i < 65536) {
                    if (i >= 55296 && i <= 57343) {
                        DME(63);
                        return;
                    }
                    i2 = (i >> 12) | 224;
                } else {
                    if (i > 1114111) {
                        throw AbstractC10760Rg.A04("Unexpected code point: ", Integer.toHexString(i));
                    }
                    DME((i >> 18) | 240);
                    i2 = ((i >> 12) & 63) | 128;
                }
                DME(i2);
                i3 = ((i >> 6) & 63) | 128;
            }
            DME(i3);
            i = (i & 63) | 128;
        }
        DME(i);
    }

    @Override // p000X.InterfaceC56220RyO
    /* renamed from: A0F */
    public void DMN(long j) {
        if (j == 0) {
            DME(48);
            return;
        }
        int iNumberOfTrailingZeros = (Long.numberOfTrailingZeros(Long.highestOneBit(j)) / 4) + 1;
        C111835Ma c111835MaA09 = A09(iNumberOfTrailingZeros);
        byte[] bArr = c111835MaA09.A06;
        int i = c111835MaA09.A00;
        int i2 = i + iNumberOfTrailingZeros;
        while (true) {
            i2--;
            if (i2 < i) {
                c111835MaA09.A00 = i2;
                this.A00 += iNumberOfTrailingZeros;
                return;
            } else {
                bArr[i2] = A02[(int) (15 & j)];
                j >>>= 4;
            }
        }
    }

    public void A0G(String str, int i, int i2) {
        int i3;
        if (i < 0) {
            throw AbstractC10760Rg.A03("beginIndex < 0: ", i);
        }
        if (i2 < i) {
            throw AnonymousClass001.A0L(AbstractC10760Rg.A0C(i2, i, "endIndex < beginIndex: ", " < "));
        }
        int length = str.length();
        if (i2 > length) {
            throw AnonymousClass001.A0L(AbstractC10760Rg.A0C(i2, length, "endIndex > string.length: ", " > "));
        }
        while (i < i2) {
            char cCharAt = str.charAt(i);
            if (cCharAt < '\u0080') {
                C111835Ma c111835MaA09 = A09(1);
                byte[] bArr = c111835MaA09.A06;
                int i4 = c111835MaA09.A00 - i;
                int iMin = Math.min(i2, 8192 - i4);
                int i5 = i + 1;
                bArr[i + i4] = (byte) cCharAt;
                while (i5 < iMin) {
                    char cCharAt2 = str.charAt(i5);
                    if (cCharAt2 >= '\u0080') {
                        break;
                    }
                    bArr[i5 + i4] = (byte) cCharAt2;
                    i5++;
                }
                int i6 = c111835MaA09.A00;
                int i7 = (i4 + i5) - i6;
                c111835MaA09.A00 = i6 + i7;
                this.A00 += i7;
                i = i5;
            } else {
                if (cCharAt < '\u0800') {
                    i3 = (cCharAt >> 6) | 192;
                } else if (cCharAt < '\ud800' || cCharAt > '\udfff') {
                    DME((cCharAt >> '\f') | 224);
                    i3 = ((cCharAt >> 6) & 63) | 128;
                } else {
                    char cCharAt3 = i + 1 < i2 ? str.charAt(i + 1) : (char) 0;
                    if (cCharAt > '\udbff' || cCharAt3 < '\udc00' || cCharAt3 > '\udfff') {
                        DME(63);
                        i++;
                    } else {
                        int i8 = (((cCharAt & '\u27ff') << 10) | ('\u23ff' & cCharAt3)) + 65536;
                        DME((i8 >> 18) | 240);
                        DME(((i8 >> 12) & 63) | 128);
                        DME(((i8 >> 6) & 63) | 128);
                        DME((i8 & 63) | 128);
                        i += 2;
                    }
                }
                DME(i3);
                DME((cCharAt & '?') | 128);
                i++;
            }
        }
    }

    public final void A0H(C5MX c5mx, long j, long j2) {
        long j3 = j2;
        long j4 = j;
        if (c5mx == null) {
            throw AnonymousClass001.A0L("out == null");
        }
        AbstractC111845Mb.A00(this.A00, j4, j3);
        if (j2 != 0) {
            c5mx.A00 += j2;
            C111835Ma c111835Ma = this.A01;
            while (j4 >= c111835Ma.A00 - c111835Ma.A01) {
                j4 -= c111835Ma.A00 - c111835Ma.A01;
                c111835Ma = c111835Ma.A02;
            }
            while (j3 > 0) {
                C111835Ma c111835MaA01 = c111835Ma.A01();
                int i = (int) (c111835MaA01.A01 + j4);
                c111835MaA01.A01 = i;
                c111835MaA01.A00 = Math.min(i + ((int) j3), c111835MaA01.A00);
                C111835Ma c111835Ma2 = c5mx.A01;
                if (c111835Ma2 == null) {
                    c111835MaA01.A03 = c111835MaA01;
                    c111835MaA01.A02 = c111835MaA01;
                    c5mx.A01 = c111835MaA01;
                } else {
                    c111835Ma2.A03.A02(c111835MaA01);
                }
                j3 -= c111835MaA01.A00 - c111835MaA01.A01;
                c111835Ma = c111835Ma.A02;
                j4 = 0;
            }
        }
    }

    public void A0I(byte[] bArr, int i) {
        int i2 = 0;
        if (bArr == null) {
            throw AnonymousClass001.A0L("source == null");
        }
        long j = i;
        AbstractC111845Mb.A00(bArr.length, 0L, j);
        while (i2 < i) {
            C111835Ma c111835MaA09 = A09(1);
            int i3 = c111835MaA09.A00;
            int iMin = Math.min(i - i2, 8192 - i3);
            System.arraycopy(bArr, i2, c111835MaA09.A06, i3, iMin);
            i2 += iMin;
            c111835MaA09.A00 += iMin;
        }
        this.A00 += j;
    }

    @Override // p000X.InterfaceC56221RyP
    public C5MX ACN() {
        return this;
    }

    @Override // p000X.InterfaceC56221RyP
    public boolean ASh() {
        return this.A00 == 0;
    }

    @Override // p000X.InterfaceC56221RyP
    public C5MX AcY() {
        return this;
    }

    @Override // p000X.InterfaceC56221RyP
    public long BT9() {
        return A04((byte) 0, 0L, Long.MAX_VALUE);
    }

    @Override // p000X.InterfaceC56221RyP
    public long BTA(C111865Md c111865Md) {
        return A05(c111865Md, 0L);
    }

    @Override // p000X.InterfaceC56221RyP
    public InputStream BUD() {
        return new PdB(this);
    }

    @Override // p000X.InterfaceC56221RyP
    public InterfaceC56221RyP Cgp() {
        throw C0RU.createAndThrow();
    }

    @Override // p000X.InterfaceC56200Ry1
    public long Ckm(C5MX c5mx, long j) {
        if (c5mx == null) {
            throw AnonymousClass001.A0L("sink == null");
        }
        if (j < 0) {
            throw AbstractC93754aD.A0k("byteCount < 0: ", j);
        }
        long j2 = this.A00;
        if (j2 == 0) {
            return -1L;
        }
        if (j > j2) {
            j = j2;
        }
        c5mx.DM8(this, j);
        return j;
    }

    @Override // p000X.InterfaceC56221RyP
    public byte[] Ckp(long j) throws EOFException {
        AbstractC111845Mb.A00(this.A00, 0L, j);
        if (j > 2147483647L) {
            throw AbstractC93754aD.A0k("byteCount > Integer.MAX_VALUE: ", j);
        }
        int i = (int) j;
        byte[] bArr = new byte[i];
        int i2 = 0;
        while (i2 < i) {
            int iA03 = A03(bArr, i2, i - i2);
            if (iA03 == -1) {
                throw new EOFException();
            }
            i2 += iA03;
        }
        return bArr;
    }

    @Override // p000X.InterfaceC56221RyP
    public C111865Md Ckq(long j) {
        return new C111865Md(Ckp(j));
    }

    /* JADX WARN: Removed duplicated region for block: B:81:0x004f  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x0054  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x005f  */
    /* JADX WARN: Removed duplicated region for block: B:96:0x0058 A[EDGE_INSN: B:96:0x0058->B:85:0x0058 BREAK  A[LOOP:0: B:57:0x000c->B:98:?], SYNTHETIC] */
    @Override // p000X.InterfaceC56221RyP
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public long Ckw() {
        int i;
        int i2;
        if (this.A00 == 0) {
            throw AnonymousClass001.A0P("size == 0");
        }
        int i3 = 0;
        long j = 0;
        boolean z = false;
        do {
            C111835Ma c111835Ma = this.A01;
            byte[] bArr = c111835Ma.A06;
            int i4 = c111835Ma.A01;
            int i5 = c111835Ma.A00;
            while (i4 < i5) {
                byte b = bArr[i4];
                if (b >= 48) {
                    if (b <= 57) {
                        i2 = b - 48;
                    } else if (b >= 97) {
                        if (b <= 102) {
                            i = b - 97;
                            i2 = i + 10;
                        }
                    } else if (b >= 65 && b <= 70) {
                        i = b - 65;
                        i2 = i + 10;
                    }
                    if ((QplEventsProvider.EVENT_LEVEL_MASK & j) != 0) {
                        C5MX c5mx = new C5MX();
                        c5mx.DMN(j);
                        c5mx.DME(b);
                        throw new NumberFormatException(AbstractC10760Rg.A0Z("Number too large: ", c5mx.A06()));
                    }
                    j = (j << 4) | i2;
                    i4++;
                    i3++;
                }
                if (i3 == 0) {
                    throw new NumberFormatException(AbstractC10760Rg.A0Z("Expected leading [0-9a-fA-F] character but was 0x", Integer.toHexString(b)));
                }
                z = true;
                if (i4 != i5) {
                    C5MZ.A01(this, c111835Ma);
                } else {
                    c111835Ma.A01 = i4;
                }
                if (!z) {
                    break;
                }
            }
            if (i4 != i5) {
            }
            if (!z) {
            }
        } while (this.A01 != null);
        this.A00 -= i3;
        return j;
    }

    @Override // p000X.InterfaceC56221RyP
    public int Ckx() {
        int i = readInt();
        return ((i & 255) << 24) | (((-16777216) & i) >>> 24) | ((16711680 & i) >>> 8) | ((65280 & i) << 8);
    }

    @Override // p000X.InterfaceC56221RyP
    public short Cl4() {
        int i = readShort() & 65535;
        return (short) (((i & 255) << 8) | ((65280 & i) >>> 8));
    }

    @Override // p000X.InterfaceC56221RyP
    public String Cl5() {
        return Cl6(Long.MAX_VALUE);
    }

    @Override // p000X.InterfaceC56221RyP
    public String Cl6(long j) throws EOFException {
        if (j < 0) {
            throw AbstractC93754aD.A0k("limit < 0: ", j);
        }
        long j2 = j != Long.MAX_VALUE ? j + 1 : Long.MAX_VALUE;
        long jA04 = A04((byte) 10, 0L, j2);
        if (jA04 != -1) {
            return A07(jA04);
        }
        if (j2 < this.A00 && A01(j2 - 1) == 13 && A01(j2) == 10) {
            return A07(j2);
        }
        C5MX c5mx = new C5MX();
        A0H(c5mx, 0L, Math.min(32L, this.A00));
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("\\n not found: limit=");
        sbA0k.append(Math.min(this.A00, j));
        sbA0k.append(" content=");
        sbA0k.append(c5mx.A08().A08());
        throw new EOFException(AnonymousClass001.A0g(sbA0k, '\u2026'));
    }

    @Override // p000X.InterfaceC56221RyP
    public boolean Cr7(long j) {
        return this.A00 >= j;
    }

    @Override // p000X.InterfaceC56221RyP
    public void Crg(long j) throws EOFException {
        if (this.A00 < j) {
            throw new EOFException();
        }
    }

    @Override // p000X.InterfaceC56221RyP
    public int Cuh(C111915Mi c111915Mi) {
        int iA02 = A02(c111915Mi, false);
        if (iA02 == -1) {
            return -1;
        }
        try {
            DB2(c111915Mi.A01[iA02].A06());
            return iA02;
        } catch (EOFException unused) {
            throw new AssertionError();
        }
    }

    @Override // p000X.InterfaceC56221RyP
    public void DB2(long j) throws EOFException {
        while (j > 0) {
            C111835Ma c111835Ma = this.A01;
            if (c111835Ma == null) {
                throw new EOFException();
            }
            int i = c111835Ma.A00;
            int i2 = c111835Ma.A01;
            int iMin = (int) Math.min(j, i - i2);
            long j2 = iMin;
            this.A00 -= j2;
            j -= j2;
            int i3 = i2 + iMin;
            c111835Ma.A01 = i3;
            if (i3 == i) {
                C5MZ.A01(this, c111835Ma);
            }
        }
    }

    @Override // p000X.InterfaceC56200Ry1
    public C5MT DEx() {
        return C5MT.A03;
    }

    @Override // p000X.InterfaceC56201Ry2
    public void DM8(C5MX c5mx, long j) {
        C111835Ma c111835MaA00;
        C111835Ma c111835Ma;
        long j2 = j;
        if (c5mx == null) {
            throw AnonymousClass001.A0L("source == null");
        }
        if (c5mx == this) {
            throw AnonymousClass001.A0L("source == this");
        }
        AbstractC111845Mb.A00(c5mx.A00, 0L, j2);
        while (j2 > 0) {
            C111835Ma c111835Ma2 = c5mx.A01;
            int i = c111835Ma2.A00 - c111835Ma2.A01;
            if (j2 < i) {
                C111835Ma c111835Ma3 = this.A01;
                if (c111835Ma3 != null && (c111835Ma = c111835Ma3.A03) != null && c111835Ma.A04) {
                    if ((c111835Ma.A00 + j2) - (c111835Ma.A05 ? 0 : c111835Ma.A01) <= OdexSchemeArtXdex.STATE_PGO_ATTEMPTED) {
                        c111835Ma2.A03(c111835Ma, (int) j2);
                        c5mx.A00 -= j2;
                        this.A00 += j2;
                        return;
                    }
                }
                int i2 = (int) j2;
                if (i2 <= 0 || i2 > i) {
                    throw new IllegalArgumentException();
                }
                if (i2 >= 1024) {
                    c111835MaA00 = c111835Ma2.A01();
                } else {
                    c111835MaA00 = C5MZ.A00();
                    System.arraycopy(c111835Ma2.A06, c111835Ma2.A01, c111835MaA00.A06, 0, i2);
                }
                c111835MaA00.A00 = c111835MaA00.A01 + i2;
                c111835Ma2.A01 += i2;
                c111835Ma2.A03.A02(c111835MaA00);
                c5mx.A01 = c111835MaA00;
                c111835Ma2 = c111835MaA00;
            }
            int i3 = c111835Ma2.A00 - c111835Ma2.A01;
            long j3 = i3;
            c5mx.A01 = c111835Ma2.A00();
            C111835Ma c111835Ma4 = this.A01;
            if (c111835Ma4 == null) {
                this.A01 = c111835Ma2;
                c111835Ma2.A03 = c111835Ma2;
                c111835Ma2.A02 = c111835Ma2;
            } else {
                c111835Ma4.A03.A02(c111835Ma2);
                C111835Ma c111835Ma5 = c111835Ma2.A03;
                if (c111835Ma5 == c111835Ma2) {
                    throw new IllegalStateException();
                }
                if (c111835Ma5.A04) {
                    if (i3 <= (8192 - c111835Ma5.A00) + (c111835Ma5.A05 ? 0 : c111835Ma5.A01)) {
                        c111835Ma2.A03(c111835Ma5, i3);
                        c111835Ma2.A00();
                        C5MZ.A02(c111835Ma2);
                    }
                }
            }
            c5mx.A00 -= j3;
            this.A00 += j3;
            j2 -= j3;
        }
    }

    @Override // p000X.InterfaceC56220RyO
    public /* bridge */ /* synthetic */ void DM9(byte[] bArr) {
        if (bArr == null) {
            throw AnonymousClass001.A0L("source == null");
        }
        A0I(bArr, bArr.length);
    }

    @Override // p000X.InterfaceC56220RyO
    public /* bridge */ /* synthetic */ void DMf(String str) {
        A0G(str, 0, str.length());
    }

    public /* bridge */ /* synthetic */ Object clone() {
        C5MX c5mx = new C5MX();
        long j = this.A00;
        if (j != 0) {
            C111835Ma c111835MaA01 = this.A01.A01();
            c5mx.A01 = c111835MaA01;
            c111835MaA01.A03 = c111835MaA01;
            c111835MaA01.A02 = c111835MaA01;
            C111835Ma c111835Ma = this.A01;
            while (true) {
                c111835Ma = c111835Ma.A02;
                if (c111835Ma == c111835Ma) {
                    break;
                }
                c111835MaA01.A03.A02(c111835Ma.A01());
            }
            c5mx.A00 = j;
        }
        return c5mx;
    }

    @Override // p000X.InterfaceC56200Ry1, java.io.Closeable, java.lang.AutoCloseable
    public void close() {
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C5MX) {
                C5MX c5mx = (C5MX) obj;
                long j = this.A00;
                if (j == c5mx.A00) {
                    long j2 = 0;
                    if (j != 0) {
                        C111835Ma c111835Ma = this.A01;
                        C111835Ma c111835Ma2 = c5mx.A01;
                        int i = c111835Ma.A01;
                        int i2 = c111835Ma2.A01;
                        while (j2 < j) {
                            long jMin = Math.min(c111835Ma.A00 - i, c111835Ma2.A00 - i2);
                            int i3 = 0;
                            while (i3 < jMin) {
                                int i4 = i + 1;
                                int i5 = i2 + 1;
                                if (c111835Ma.A06[i] == c111835Ma2.A06[i2]) {
                                    i3++;
                                    i = i4;
                                    i2 = i5;
                                }
                            }
                            if (i == c111835Ma.A00) {
                                c111835Ma = c111835Ma.A02;
                                i = c111835Ma.A01;
                            }
                            if (i2 == c111835Ma2.A00) {
                                c111835Ma2 = c111835Ma2.A02;
                                i2 = c111835Ma2.A01;
                            }
                            j2 += jMin;
                        }
                    }
                }
            }
            return false;
        }
        return true;
    }

    @Override // p000X.InterfaceC56220RyO, p000X.InterfaceC56201Ry2, java.io.Flushable
    public void flush() {
    }

    public int hashCode() {
        C111835Ma c111835Ma = this.A01;
        int i = 1;
        if (c111835Ma == null) {
            return 0;
        }
        do {
            int i2 = c111835Ma.A00;
            for (int i3 = c111835Ma.A01; i3 < i2; i3++) {
                i = (i * 31) + c111835Ma.A06[i3];
            }
            c111835Ma = c111835Ma.A02;
        } while (c111835Ma != c111835Ma);
        return i;
    }

    @Override // java.nio.channels.Channel
    public boolean isOpen() {
        return true;
    }

    @Override // java.nio.channels.ReadableByteChannel
    public int read(ByteBuffer byteBuffer) {
        C111835Ma c111835Ma = this.A01;
        if (c111835Ma == null) {
            return -1;
        }
        int iRemaining = byteBuffer.remaining();
        int i = c111835Ma.A00;
        int i2 = c111835Ma.A01;
        int iMin = Math.min(iRemaining, i - i2);
        byteBuffer.put(c111835Ma.A06, i2, iMin);
        int i3 = c111835Ma.A01 + iMin;
        c111835Ma.A01 = i3;
        this.A00 -= iMin;
        if (i3 != c111835Ma.A00) {
            return iMin;
        }
        C5MZ.A01(this, c111835Ma);
        return iMin;
    }

    @Override // p000X.InterfaceC56221RyP
    public byte readByte() {
        long j = this.A00;
        if (j == 0) {
            throw AnonymousClass001.A0P("size == 0");
        }
        C111835Ma c111835Ma = this.A01;
        int i = c111835Ma.A01;
        int i2 = c111835Ma.A00;
        int i3 = i + 1;
        byte b = c111835Ma.A06[i];
        this.A00 = j - 1;
        if (i3 != i2) {
            c111835Ma.A01 = i3;
            return b;
        }
        this.A01 = c111835Ma.A00();
        C5MZ.A02(c111835Ma);
        return b;
    }

    @Override // p000X.InterfaceC56221RyP
    public int readInt() {
        long j = this.A00;
        if (j < 4) {
            throw AnonymousClass001.A0P(AbstractC10760Rg.A0W("size < 4: ", j));
        }
        C111835Ma c111835Ma = this.A01;
        int i = c111835Ma.A01;
        int i2 = c111835Ma.A00;
        if (i2 - i < 4) {
            return ((readByte() & 255) << 24) | ((readByte() & 255) << 16) | ((readByte() & 255) << 8) | (readByte() & 255);
        }
        byte[] bArr = c111835Ma.A06;
        int i3 = i + 1;
        int i4 = i3 + 1;
        int i5 = ((bArr[i] & 255) << 24) | ((bArr[i3] & 255) << 16);
        int i6 = i4 + 1;
        int i7 = i5 | ((bArr[i4] & 255) << 8);
        int i8 = i6 + 1;
        int i9 = i7 | (bArr[i6] & 255);
        this.A00 = j - 4;
        if (i8 == i2) {
            C5MZ.A01(this, c111835Ma);
            return i9;
        }
        c111835Ma.A01 = i8;
        return i9;
    }

    @Override // p000X.InterfaceC56221RyP
    public short readShort() {
        int i;
        long j = this.A00;
        if (j < 2) {
            throw AnonymousClass001.A0P(AbstractC10760Rg.A0W("size < 2: ", j));
        }
        C111835Ma c111835Ma = this.A01;
        int i2 = c111835Ma.A01;
        int i3 = c111835Ma.A00;
        if (i3 - i2 < 2) {
            i = ((readByte() & 255) << 8) | (readByte() & 255);
        } else {
            byte[] bArr = c111835Ma.A06;
            int i4 = i2 + 1;
            int i5 = i4 + 1;
            i = ((bArr[i2] & 255) << 8) | (bArr[i4] & 255);
            this.A00 = j - 2;
            if (i5 == i3) {
                C5MZ.A01(this, c111835Ma);
            } else {
                c111835Ma.A01 = i5;
            }
        }
        return (short) i;
    }

    public String toString() {
        Object obj;
        long j = this.A00;
        if (j > 2147483647L) {
            throw AbstractC93754aD.A0k("size > Integer.MAX_VALUE: ", j);
        }
        int i = (int) j;
        if (i == 0) {
            obj = C111865Md.A02;
        } else {
            C111925Mj c111925Mj = new C111925Mj(null);
            AbstractC111845Mb.A00(j, 0L, i);
            C111835Ma c111835Ma = this.A01;
            C111835Ma c111835Ma2 = c111835Ma;
            int i2 = 0;
            int i3 = 0;
            int i4 = 0;
            while (i3 < i) {
                if (c111835Ma.A00 == c111835Ma.A01) {
                    throw new AssertionError("s.limit == s.pos");
                }
                i3 += c111835Ma.A00 - c111835Ma.A01;
                i4++;
                c111835Ma = c111835Ma.A02;
            }
            byte[][] bArr = new byte[i4][];
            c111925Mj.A01 = bArr;
            int[] iArr = new int[i4 * 2];
            c111925Mj.A00 = iArr;
            int i5 = 0;
            while (i2 < i) {
                bArr[i5] = c111835Ma2.A06;
                i2 += c111835Ma2.A00 - c111835Ma2.A01;
                if (i2 > i) {
                    i2 = i;
                }
                iArr[i5] = i2;
                iArr[i4 + i5] = c111835Ma2.A01;
                c111835Ma2.A05 = true;
                i5++;
                c111835Ma2 = c111835Ma2.A02;
            }
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            obj = c111925Mj;
        }
        return obj.toString();
    }

    @Override // java.nio.channels.WritableByteChannel
    public int write(ByteBuffer byteBuffer) {
        if (byteBuffer == null) {
            throw AnonymousClass001.A0L("source == null");
        }
        int iRemaining = byteBuffer.remaining();
        int i = iRemaining;
        while (i > 0) {
            C111835Ma c111835MaA09 = A09(1);
            int i2 = c111835MaA09.A00;
            int iMin = Math.min(i, 8192 - i2);
            byteBuffer.get(c111835MaA09.A06, i2, iMin);
            i -= iMin;
            c111835MaA09.A00 += iMin;
        }
        this.A00 += iRemaining;
        return iRemaining;
    }
}
