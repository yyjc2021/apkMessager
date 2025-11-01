package p000X;

/* renamed from: X.OmE */
/* loaded from: classes10.dex */
public final class C51186OmE extends AbstractC51189OmH {
    public int A00 = Integer.MAX_VALUE;
    public int A01;
    public int A02;
    public int A03;
    public int A04;
    public int A05;
    public final byte[] A06;

    public C51186OmE(byte[] bArr, int i, int i2) {
        this.A06 = bArr;
        this.A02 = i2 + i;
        this.A03 = i;
        this.A04 = i;
    }

    public static int A00(C51186OmE c51186OmE) throws Pd4 {
        int i = c51186OmE.A03;
        if (c51186OmE.A02 - i < 4) {
            throw Pd4.A01("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
        }
        byte[] bArr = c51186OmE.A06;
        c51186OmE.A03 = i + 4;
        return AbstractC50867Og2.A0D(bArr, i);
    }

    /* JADX WARN: Code restructure failed: missing block: B:55:0x003a, code lost:
    
        if (r4[r2] < 0) goto L56;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static int A01(C51186OmE c51186OmE) {
        int i;
        int i2 = c51186OmE.A03;
        int i3 = c51186OmE.A02;
        if (i3 != i2) {
            byte[] bArr = c51186OmE.A06;
            int i4 = i2 + 1;
            byte b = bArr[i2];
            if (b >= 0) {
                c51186OmE.A03 = i4;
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
                c51186OmE.A03 = i5;
                return i;
            }
        }
        return (int) c51186OmE.A02();
    }

    private long A02() throws Pd4 {
        long j = 0;
        int i = 0;
        do {
            int i2 = this.A03;
            if (i2 == this.A02) {
                throw Pd4.A01("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
            }
            byte[] bArr = this.A06;
            this.A03 = i2 + 1;
            j |= (r2 & 127) << i;
            if ((bArr[i2] & 128) == 0) {
                return j;
            }
            i += 7;
        } while (i < 64);
        throw Pd4.A01("CodedInputStream encountered a malformed varint.");
    }

    public static long A03(C51186OmE c51186OmE) throws Pd4 {
        int i = c51186OmE.A03;
        if (c51186OmE.A02 - i < 8) {
            throw Pd4.A01("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
        }
        byte[] bArr = c51186OmE.A06;
        c51186OmE.A03 = i + 8;
        return AbstractC50865Og0.A0K(bArr, i);
    }

    /* JADX WARN: Code restructure failed: missing block: B:54:0x0025, code lost:
    
        if (r5[r9] < 0) goto L55;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static long A04(C51186OmE c51186OmE) {
        int i;
        long jA0G;
        long j;
        long j2;
        int i2 = c51186OmE.A03;
        int i3 = c51186OmE.A02;
        if (i3 != i2) {
            byte[] bArr = c51186OmE.A06;
            int i4 = i2 + 1;
            byte b = bArr[i2];
            if (b >= 0) {
                c51186OmE.A03 = i4;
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
                                            c51186OmE.A03 = i5;
                                            return jA0G;
                                        }
                                        j = -558586000294016L;
                                    }
                                }
                                jA0G = j4 ^ j;
                                c51186OmE.A03 = i5;
                                return jA0G;
                            }
                            j2 = 266354560;
                            jA0G = j2 ^ j3;
                        }
                    }
                    i5 = i7;
                    c51186OmE.A03 = i5;
                    return jA0G;
                }
                i = i6 ^ (-128);
                jA0G = i;
                c51186OmE.A03 = i5;
                return jA0G;
            }
        }
        return c51186OmE.A02();
    }

    public static void A05(C51186OmE c51186OmE) {
        int i = c51186OmE.A02 + c51186OmE.A05;
        c51186OmE.A02 = i;
        int i2 = i - c51186OmE.A04;
        int i3 = c51186OmE.A00;
        if (i2 <= i3) {
            c51186OmE.A05 = 0;
            return;
        }
        int i4 = i2 - i3;
        c51186OmE.A05 = i4;
        c51186OmE.A02 = i - i4;
    }
}
