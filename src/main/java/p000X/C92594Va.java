package p000X;

/* renamed from: X.4Va, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C92594Va {
    public int A00;
    public final byte[] A01 = new byte[24];

    public static long A00(long j, long j2, long j3) {
        long jA00 = ((j * j3) >>> 1) + C4VX.A00(j2, j3);
        return (C4VX.A00(j, j3) + (jA00 >>> 63)) | (((jA00 & Long.MAX_VALUE) + Long.MAX_VALUE) >>> 63);
    }

    public static void A01(C92594Va c92594Va, int i) {
        byte[] bArr = c92594Va.A01;
        int i2 = c92594Va.A00 + 1;
        c92594Va.A00 = i2;
        bArr[i2] = (byte) i;
    }

    public static void A02(C92594Va c92594Va, int i) {
        int iA00 = AbstractC76803hP.A00(i);
        int i2 = 0;
        do {
            int i3 = iA00 * 10;
            A03(c92594Va, i3 >>> 28);
            iA00 = i3 & 268435455;
            i2++;
        } while (i2 < 8);
    }

    public static void A03(C92594Va c92594Va, int i) {
        byte[] bArr = c92594Va.A01;
        int i2 = c92594Va.A00 + 1;
        c92594Va.A00 = i2;
        bArr[i2] = (byte) (i + 48);
    }

    public static void A04(C92594Va c92594Va, int i) {
        int i2;
        byte b;
        if (i != 0) {
            A02(c92594Va, i);
        }
        while (true) {
            byte[] bArr = c92594Va.A01;
            i2 = c92594Va.A00;
            b = bArr[i2];
            if (b != 48) {
                break;
            } else {
                c92594Va.A00 = i2 - 1;
            }
        }
        if (b == 46) {
            c92594Va.A00 = i2 + 1;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x009c  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x00b7  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static void A05(C92594Va c92594Va, int i, int i2, long j) {
        long j2;
        long j3;
        long jA00;
        int i3 = ((int) j) & 1;
        long j4 = j << 2;
        long j5 = j4 + 2;
        boolean zA1N = AnonymousClass001.A1N((j > 4503599627370496L ? 1 : (j == 4503599627370496L ? 0 : -1)));
        if (i == -1074 || zA1N) {
            j2 = j4 - 2;
            j3 = i * 661971961083L;
        } else {
            j2 = j4 - 1;
            j3 = (i * 661971961083L) - 274743187321L;
        }
        int i4 = (int) (j3 >> 41);
        int i5 = i + ((int) (((-i4) * 913124641741L) >> 38)) + 2;
        long[] jArr = C4VX.A00;
        int i6 = (i4 + 324) << 1;
        long j6 = jArr[i6];
        long j7 = jArr[i6 | 1];
        long jA002 = A00(j6, j7, j4 << i5);
        long jA003 = A00(j6, j7, j2 << i5);
        long jA004 = A00(j6, j7, j5 << i5);
        long j8 = jA002 >> 2;
        if (j8 >= 100) {
            jA00 = C4VX.A00(j8, 1844674407370955168L) * 10;
            long j9 = jA00 + 10;
            long j10 = i3;
            boolean z = j10 + jA003 <= (jA00 << 2);
            if (z == ((j9 << 2) + j10 <= jA004)) {
                jA00 = j8 + 1;
                long j11 = i3;
                boolean z2 = jA003 + j11 <= (j8 << 2);
                if (z2 != ((jA00 << 2) + j11 <= jA004)) {
                    if (z2) {
                        jA00 = j8;
                    }
                    i4 += i2;
                } else {
                    long j12 = jA002 - ((j8 + jA00) << 1);
                    if (j12 < 0 || (j12 == 0 && (j8 & 1) == 0)) {
                    }
                    i4 += i2;
                }
            } else if (!z) {
                jA00 = j9;
            }
        }
        A06(c92594Va, i4, jA00);
    }

    /* JADX WARN: Removed duplicated region for block: B:27:0x00b4  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x00be  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static void A06(C92594Va c92594Va, int i, long j) {
        int i2;
        int iNumberOfLeadingZeros = (int) (((64 - Long.numberOfLeadingZeros(j)) * 661971961083L) >> 41);
        long[] jArr = C4VX.A01;
        if (j >= jArr[iNumberOfLeadingZeros]) {
            iNumberOfLeadingZeros++;
        }
        long j2 = j * jArr[17 - iNumberOfLeadingZeros];
        int i3 = i + iNumberOfLeadingZeros;
        long jA00 = C4VX.A00(j2, 193428131138340668L) >>> 20;
        int i4 = (int) (j2 - (100000000 * jA00));
        int i5 = (int) ((1441151881 * jA00) >>> 57);
        int i6 = (int) (jA00 - (100000000 * i5));
        if (i3 <= 0) {
            if (-3 < i3) {
                A03(c92594Va, 0);
                A01(c92594Va, 46);
                while (i3 < 0) {
                    A03(c92594Va, 0);
                    i3++;
                }
                A03(c92594Va, i5);
                A02(c92594Va, i6);
                A04(c92594Va, i4);
                return;
            }
            A03(c92594Va, i5);
            A01(c92594Va, 46);
            A02(c92594Va, i6);
            A04(c92594Va, i4);
            i2 = i3 - 1;
            A01(c92594Va, 69);
            if (i2 < 0) {
            }
            if (i2 >= 10) {
            }
            A03(c92594Va, i2);
        }
        if (i3 <= 7) {
            A03(c92594Va, i5);
            int iA00 = ((int) (C4VX.A00((i6 + 1) << 28, 193428131138340668L) >>> 20)) - 1;
            int i7 = 1;
            while (i7 < i3) {
                int i8 = iA00 * 10;
                A03(c92594Va, i8 >>> 28);
                iA00 = i8 & 268435455;
                i7++;
            }
            A01(c92594Va, 46);
            while (i7 <= 8) {
                int i9 = iA00 * 10;
                A03(c92594Va, i9 >>> 28);
                iA00 = i9 & 268435455;
                i7++;
            }
            A04(c92594Va, i4);
            return;
        }
        A03(c92594Va, i5);
        A01(c92594Va, 46);
        A02(c92594Va, i6);
        A04(c92594Va, i4);
        i2 = i3 - 1;
        A01(c92594Va, 69);
        if (i2 < 0) {
            A01(c92594Va, 45);
            i2 = -i2;
        }
        if (i2 >= 10) {
            if (i2 >= 100) {
                int i10 = (i2 * 1311) >>> 17;
                A03(c92594Va, i10);
                i2 -= i10 * 100;
            }
            int i11 = (i2 * 103) >>> 10;
            A03(c92594Va, i11);
            i2 -= i11 * 10;
        }
        A03(c92594Va, i2);
    }
}
