package p000X;

import redex.C$StoreFenceHelper;

/* renamed from: X.Qni, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C54071Qni {
    public int A00;
    public int A01;
    public int A02;
    public int A03;
    public int A04;
    public int A05;
    public C54020QmH A06;
    public byte[] A07;
    public int A08;

    public C54071Qni() {
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
    }

    public static int A00(C54071Qni c54071Qni) {
        return c54071Qni.A04 - c54071Qni.A05;
    }

    public static int A01(C54071Qni c54071Qni) throws Pd3 {
        int i = c54071Qni.A04;
        if (c54071Qni.A03 - i < 4) {
            throw Pd3.A01("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
        }
        byte[] bArr = c54071Qni.A07;
        c54071Qni.A04 = i + 4;
        return AbstractC50867Og2.A0D(bArr, i);
    }

    /* JADX WARN: Code restructure failed: missing block: B:19:0x003a, code lost:
    
        if (r4[r2] < 0) goto L20;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static int A02(C54071Qni c54071Qni) {
        int i;
        int i2 = c54071Qni.A04;
        int i3 = c54071Qni.A03;
        if (i3 != i2) {
            byte[] bArr = c54071Qni.A07;
            int i4 = i2 + 1;
            byte b = bArr[i2];
            if (b >= 0) {
                c54071Qni.A04 = i4;
                return b;
            }
            if (i3 - i4 >= 9) {
                int i5 = i4 + 1;
                int i6 = b ^ (bArr[i4] << 7);
                if (i6 < 0) {
                    i = i6 ^ (-128);
                } else {
                    int i7 = i5 + 1;
                    int i8 = i6 ^ (bArr[i5] << 14);
                    if (i8 >= 0) {
                        i = i8 ^ 16256;
                    } else {
                        i5 = i7 + 1;
                        int i9 = i8 ^ (bArr[i7] << 21);
                        if (i9 < 0) {
                            i = i9 ^ (-2080896);
                        } else {
                            i7 = i5 + 1;
                            byte b2 = bArr[i5];
                            i = (i9 ^ (b2 << 28)) ^ 266354560;
                            if (b2 < 0) {
                                i5 = i7 + 1;
                                if (bArr[i7] < 0) {
                                    i7 = i5 + 1;
                                    if (bArr[i5] < 0) {
                                        i5 = i7 + 1;
                                        if (bArr[i7] < 0) {
                                            i7 = i5 + 1;
                                            if (bArr[i5] < 0) {
                                                i5 = i7 + 1;
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    }
                    i5 = i7;
                }
                c54071Qni.A04 = i5;
                return i;
            }
        }
        return (int) c54071Qni.A03();
    }

    private long A03() throws Pd3 {
        long j = 0;
        int i = 0;
        do {
            int i2 = this.A04;
            if (i2 == this.A03) {
                throw Pd3.A01("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
            }
            byte[] bArr = this.A07;
            this.A04 = i2 + 1;
            j |= (r2 & 127) << i;
            if ((bArr[i2] & 128) == 0) {
                return j;
            }
            i += 7;
        } while (i < 64);
        throw Pd3.A01("CodedInputStream encountered a malformed varint.");
    }

    public static long A04(C54071Qni c54071Qni) throws Pd3 {
        int i = c54071Qni.A04;
        if (c54071Qni.A03 - i < 8) {
            throw Pd3.A01("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
        }
        byte[] bArr = c54071Qni.A07;
        c54071Qni.A04 = i + 8;
        return AbstractC50865Og0.A0K(bArr, i);
    }

    /* JADX WARN: Code restructure failed: missing block: B:11:0x0025, code lost:
    
        if (r5[r9] < 0) goto L12;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static long A05(C54071Qni c54071Qni) {
        int i;
        long jA0G;
        long j;
        long j2;
        int i2 = c54071Qni.A04;
        int i3 = c54071Qni.A03;
        if (i3 != i2) {
            byte[] bArr = c54071Qni.A07;
            int i4 = i2 + 1;
            byte b = bArr[i2];
            if (b >= 0) {
                c54071Qni.A04 = i4;
                return b;
            }
            if (i3 - i4 >= 9) {
                int i5 = i4 + 1;
                int i6 = b ^ (bArr[i4] << 7);
                if (i6 >= 0) {
                    int i7 = i5 + 1;
                    int i8 = i6 ^ (bArr[i5] << 14);
                    if (i8 >= 0) {
                        jA0G = i8 ^ 16256;
                    } else {
                        i5 = i7 + 1;
                        int i9 = i8 ^ (bArr[i7] << 21);
                        if (i9 < 0) {
                            i = i9 ^ (-2080896);
                        } else {
                            i7 = i5 + 1;
                            long j3 = i9 ^ (bArr[i5] << 28);
                            if (j3 < 0) {
                                i5 = i7 + 1;
                                long j4 = j3 ^ (bArr[i7] << 35);
                                if (j4 < 0) {
                                    j = -34093383808L;
                                } else {
                                    i7 = i5 + 1;
                                    j3 = j4 ^ (bArr[i5] << 42);
                                    if (j3 >= 0) {
                                        j2 = 4363953127296L;
                                    } else {
                                        i5 = i7 + 1;
                                        j4 = j3 ^ (bArr[i7] << 49);
                                        if (j4 >= 0) {
                                            i7 = i5 + 1;
                                            jA0G = AbstractC50865Og0.A0G(bArr[i5], j4);
                                            if (jA0G < 0) {
                                                i5 = i7 + 1;
                                            }
                                            c54071Qni.A04 = i5;
                                            return jA0G;
                                        }
                                        j = -558586000294016L;
                                    }
                                }
                                jA0G = j4 ^ j;
                                c54071Qni.A04 = i5;
                                return jA0G;
                            }
                            j2 = 266354560;
                            jA0G = j2 ^ j3;
                        }
                    }
                    i5 = i7;
                    c54071Qni.A04 = i5;
                    return jA0G;
                }
                i = i6 ^ (-128);
                jA0G = i;
                c54071Qni.A04 = i5;
                return jA0G;
            }
        }
        return c54071Qni.A03();
    }

    public static C54071Qni A06(byte[] bArr, int i, int i2) {
        C54071Qni c54071Qni = new C54071Qni();
        c54071Qni.A00 = Integer.MAX_VALUE;
        c54071Qni.A07 = bArr;
        c54071Qni.A03 = i2 + i;
        c54071Qni.A04 = i;
        c54071Qni.A05 = i;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        try {
            c54071Qni.A09(i2);
            return c54071Qni;
        } catch (Pd3 e) {
            throw new IllegalArgumentException(e);
        }
    }

    public static void A07(C54071Qni c54071Qni) {
        int i = c54071Qni.A03 + c54071Qni.A08;
        c54071Qni.A03 = i;
        int i2 = i - c54071Qni.A05;
        int i3 = c54071Qni.A00;
        if (i2 <= i3) {
            c54071Qni.A08 = 0;
            return;
        }
        int i4 = i2 - i3;
        c54071Qni.A08 = i4;
        c54071Qni.A03 = i - i4;
    }

    public int A08() {
        if (A0A()) {
            this.A02 = 0;
            return 0;
        }
        int iA02 = A02(this);
        this.A02 = iA02;
        if ((iA02 >>> 3) == 0) {
            throw Pd3.A01("Protocol message contained an invalid tag (zero).");
        }
        return iA02;
    }

    public int A09(int byteLimit) {
        if (byteLimit < 0) {
            throw Pd3.A01("CodedInputStream encountered an embedded string or message which claimed to have negative size.");
        }
        int iA00 = byteLimit + A00(this);
        if (iA00 < 0) {
            throw Pd3.A01("Failed to parse the message.");
        }
        int i = this.A00;
        if (iA00 > i) {
            throw Pd3.A01("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
        }
        this.A00 = iA00;
        A07(this);
        return i;
    }

    public boolean A0A() {
        return this.A04 == this.A03;
    }
}
