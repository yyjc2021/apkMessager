package p000X;

import com.facebook.privacy.e2ee.KeyPairVersion;

/* renamed from: X.4VZ, reason: invalid class name */
/* loaded from: classes3.dex */
public final class C4VZ {
    public int A00;
    public final byte[] A01 = new byte[15];

    public static void A00(C4VZ c4vz, int i) {
        byte[] bArr = c4vz.A01;
        int i2 = c4vz.A00 + 1;
        c4vz.A00 = i2;
        bArr[i2] = (byte) i;
    }

    public static void A01(C4VZ c4vz, int i) {
        byte[] bArr = c4vz.A01;
        int i2 = c4vz.A00 + 1;
        c4vz.A00 = i2;
        bArr[i2] = (byte) (i + 48);
    }

    /* JADX WARN: Removed duplicated region for block: B:28:0x0099 A[LOOP:2: B:26:0x008f->B:28:0x0099, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:30:0x00a0  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x00ce A[LOOP:4: B:36:0x00c4->B:38:0x00ce, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:40:0x00d5  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x00e2  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x00ec  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x009e A[EDGE_INSN: B:51:0x009e->B:29:0x009e BREAK  A[LOOP:2: B:26:0x008f->B:28:0x0099], SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:55:0x00d3 A[EDGE_INSN: B:55:0x00d3->B:39:0x00d3 BREAK  A[LOOP:4: B:36:0x00c4->B:38:0x00ce], SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:58:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static void A02(C4VZ c4vz, int i, int i2) {
        byte b;
        int iA00;
        int i3;
        int i4;
        byte b2;
        int i5;
        int i6;
        byte b3;
        int iNumberOfLeadingZeros = (int) (((32 - Integer.numberOfLeadingZeros(i)) * 661971961083L) >> 41);
        long j = i;
        long[] jArr = C4VX.A01;
        if (j >= jArr[iNumberOfLeadingZeros]) {
            iNumberOfLeadingZeros++;
        }
        int i7 = (int) (j * jArr[9 - iNumberOfLeadingZeros]);
        int i8 = i2 + iNumberOfLeadingZeros;
        int i9 = (int) ((i7 * 1441151881) >>> 57);
        int i10 = i7 - (100000000 * i9);
        if (i8 <= 0) {
            if (-3 < i8) {
                int i11 = 0;
                A01(c4vz, 0);
                b = 46;
                A00(c4vz, 46);
                while (i8 < 0) {
                    A01(c4vz, 0);
                    i8++;
                }
                A01(c4vz, i9);
                int iA002 = AbstractC76803hP.A00(i10);
                do {
                    int i12 = iA002 * 10;
                    A01(c4vz, i12 >>> 28);
                    iA002 = i12 & 268435455;
                    i11++;
                } while (i11 < 8);
                while (true) {
                    byte[] bArr = c4vz.A01;
                    i6 = c4vz.A00;
                    b3 = bArr[i6];
                    if (b3 == 48) {
                    }
                    c4vz.A00 = i6 - 1;
                }
                if (b3 != b) {
                }
            }
            A01(c4vz, i9);
            A00(c4vz, 46);
            iA00 = AbstractC76803hP.A00(i10);
            i3 = 0;
            do {
                int i13 = iA00 * 10;
                A01(c4vz, i13 >>> 28);
                iA00 = i13 & 268435455;
                i3++;
            } while (i3 < 8);
            while (true) {
                byte[] bArr2 = c4vz.A01;
                i4 = c4vz.A00;
                b2 = bArr2[i4];
                if (b2 == 48) {
                }
                c4vz.A00 = i4 - 1;
            }
            if (b2 == 46) {
            }
            i5 = i8 - 1;
            A00(c4vz, 69);
            if (i5 < 0) {
            }
            if (i5 >= 10) {
            }
            A01(c4vz, i5);
        }
        if (i8 <= 7) {
            A01(c4vz, i9);
            int iA003 = AbstractC76803hP.A00(i10);
            int i14 = 1;
            while (i14 < i8) {
                int i15 = iA003 * 10;
                A01(c4vz, i15 >>> 28);
                iA003 = i15 & 268435455;
                i14++;
            }
            b = 46;
            A00(c4vz, 46);
            while (i14 <= 8) {
                int i16 = iA003 * 10;
                A01(c4vz, i16 >>> 28);
                iA003 = i16 & 268435455;
                i14++;
            }
            while (true) {
                byte[] bArr3 = c4vz.A01;
                i6 = c4vz.A00;
                b3 = bArr3[i6];
                if (b3 == 48) {
                    break;
                } else {
                    c4vz.A00 = i6 - 1;
                }
            }
            if (b3 != b) {
                c4vz.A00 = i6 + 1;
                return;
            }
            return;
        }
        A01(c4vz, i9);
        A00(c4vz, 46);
        iA00 = AbstractC76803hP.A00(i10);
        i3 = 0;
        do {
            int i132 = iA00 * 10;
            A01(c4vz, i132 >>> 28);
            iA00 = i132 & 268435455;
            i3++;
        } while (i3 < 8);
        while (true) {
            byte[] bArr22 = c4vz.A01;
            i4 = c4vz.A00;
            b2 = bArr22[i4];
            if (b2 == 48) {
                break;
            } else {
                c4vz.A00 = i4 - 1;
            }
        }
        if (b2 == 46) {
            c4vz.A00 = i4 + 1;
        }
        i5 = i8 - 1;
        A00(c4vz, 69);
        if (i5 < 0) {
            A00(c4vz, 45);
            i5 = -i5;
        }
        if (i5 >= 10) {
            int i17 = (i5 * 103) >>> 10;
            A01(c4vz, i17);
            i5 -= i17 * 10;
        }
        A01(c4vz, i5);
    }

    public static void A03(C4VZ c4vz, int i, int i2, int i3) {
        long j;
        long j2;
        int i4;
        int i5 = i2 & 1;
        long j3 = i2 << 2;
        long j4 = j3 + 2;
        if ((i2 != 8388608) || AnonymousClass001.A1P(i, -149)) {
            j = j3 - 2;
            j2 = i * 661971961083L;
        } else {
            j = j3 - 1;
            j2 = (i * 661971961083L) - 274743187321L;
        }
        int i6 = (int) (j2 >> 41);
        int i7 = i + ((int) (((-i6) * 913124641741L) >> 38)) + 33;
        long j5 = 1 + C4VX.A00[(i6 + 324) << 1];
        long jA00 = C4VX.A00(j5, j3 << i7);
        int i8 = (int) ((((jA00 & KeyPairVersion.UINT32MAX) + KeyPairVersion.UINT32MAX) >>> 32) | (jA00 >>> 31));
        long jA002 = C4VX.A00(j5, j << i7);
        int i9 = (int) ((((jA002 & KeyPairVersion.UINT32MAX) + KeyPairVersion.UINT32MAX) >>> 32) | (jA002 >>> 31));
        long jA003 = C4VX.A00(j5, j4 << i7);
        int i10 = (int) ((((jA003 & KeyPairVersion.UINT32MAX) + KeyPairVersion.UINT32MAX) >>> 32) | (jA003 >>> 31));
        int i11 = i8 >> 2;
        if (i11 >= 100) {
            int i12 = ((int) ((i11 * 1717986919) >>> 34)) * 10;
            int i13 = i12 + 10;
            boolean z = i9 + i5 <= (i12 << 2);
            if (z != ((i13 << 2) + i5 <= i10)) {
                if (!z) {
                    i12 = i13;
                }
                A02(c4vz, i12, i6);
                return;
            }
        }
        int i14 = i11 + 1;
        boolean z2 = i9 + i5 <= (i11 << 2);
        if (z2 == ((i14 << 2) + i5 <= i10) ? !((i4 = i8 - ((i11 + i14) << 1)) < 0 || (i4 == 0 && (i11 & 1) == 0)) : !z2) {
            i11 = i14;
        }
        A02(c4vz, i11, i6 + i3);
    }
}
