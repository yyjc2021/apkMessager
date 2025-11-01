package p000X;

/* loaded from: classes10.dex */
public final class PPR extends QSU {
    public int A00;
    public int A01;
    public int A02;
    public int A03;
    public int A04;
    public byte[] A05;
    public int A06;

    public static int A00(PPR ppr) throws Pd2 {
        int i = ppr.A03;
        if (ppr.A02 - i < 4) {
            throw Pd2.A01("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
        }
        byte[] bArr = ppr.A05;
        ppr.A03 = i + 4;
        return AbstractC50867Og2.A0D(bArr, i);
    }

    /* JADX WARN: Code restructure failed: missing block: B:19:0x003a, code lost:
    
        if (r4[r2] < 0) goto L20;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static int A01(PPR ppr) {
        int i;
        int i2 = ppr.A03;
        int i3 = ppr.A02;
        if (i3 != i2) {
            byte[] bArr = ppr.A05;
            int i4 = i2 + 1;
            byte b = bArr[i2];
            if (b >= 0) {
                ppr.A03 = i4;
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
                ppr.A03 = i5;
                return i;
            }
        }
        return (int) ppr.A02();
    }

    private long A02() throws Pd2 {
        long j = 0;
        int i = 0;
        do {
            int i2 = this.A03;
            if (i2 == this.A02) {
                throw Pd2.A01("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
            }
            byte[] bArr = this.A05;
            this.A03 = i2 + 1;
            j |= (r2 & 127) << i;
            if ((bArr[i2] & 128) == 0) {
                return j;
            }
            i += 7;
        } while (i < 64);
        throw Pd2.A01("CodedInputStream encountered a malformed varint.");
    }

    public static long A03(PPR ppr) throws Pd2 {
        int i = ppr.A03;
        if (ppr.A02 - i < 8) {
            throw Pd2.A01("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
        }
        byte[] bArr = ppr.A05;
        ppr.A03 = i + 8;
        return AbstractC50865Og0.A0K(bArr, i);
    }

    /* JADX WARN: Code restructure failed: missing block: B:11:0x0025, code lost:
    
        if (r5[r9] < 0) goto L12;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static long A04(PPR ppr) {
        int i;
        long jA0G;
        long j;
        long j2;
        int i2 = ppr.A03;
        int i3 = ppr.A02;
        if (i3 != i2) {
            byte[] bArr = ppr.A05;
            int i4 = i2 + 1;
            byte b = bArr[i2];
            if (b >= 0) {
                ppr.A03 = i4;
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
                                            ppr.A03 = i5;
                                            return jA0G;
                                        }
                                        j = -558586000294016L;
                                    }
                                }
                                jA0G = j4 ^ j;
                                ppr.A03 = i5;
                                return jA0G;
                            }
                            j2 = 266354560;
                            jA0G = j2 ^ j3;
                        }
                    }
                    i5 = i7;
                    ppr.A03 = i5;
                    return jA0G;
                }
                i = i6 ^ (-128);
                jA0G = i;
                ppr.A03 = i5;
                return jA0G;
            }
        }
        return ppr.A02();
    }

    public static void A05(PPR ppr) {
        int i = ppr.A02 + ppr.A06;
        ppr.A02 = i;
        int i2 = i - ppr.A04;
        int i3 = ppr.A00;
        if (i2 <= i3) {
            ppr.A06 = 0;
            return;
        }
        int i4 = i2 - i3;
        ppr.A06 = i4;
        ppr.A02 = i - i4;
    }
}
