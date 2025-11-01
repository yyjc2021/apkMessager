package p000X;

import java.nio.ByteBuffer;

/* loaded from: classes10.dex */
public final class PTP extends AbstractC51189OmH {
    public int A00 = Integer.MAX_VALUE;
    public int A01;
    public long A02;
    public long A03;
    public long A04;
    public int A05;
    public final long A06;
    public final ByteBuffer A07;

    public PTP(ByteBuffer byteBuffer) {
        this.A07 = byteBuffer;
        long jA07 = C51188OmG.A02.A07(byteBuffer, C51188OmG.A00);
        this.A06 = jA07;
        this.A02 = byteBuffer.limit() + jA07;
        long jPosition = jA07 + byteBuffer.position();
        this.A03 = jPosition;
        this.A04 = jPosition;
    }

    public static int A00(PTP ptp) throws Pd4 {
        long j = ptp.A03;
        if (ptp.A02 - j < 4) {
            throw Pd4.A01("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
        }
        ptp.A03 = 4 + j;
        AbstractC51184OmA abstractC51184OmA = C51188OmG.A02;
        return ((abstractC51184OmA.A01(j + 3) & 255) << 24) | (abstractC51184OmA.A01(j) & 255) | ((abstractC51184OmA.A01(1 + j) & 255) << 8) | ((abstractC51184OmA.A01(2 + j) & 255) << 16);
    }

    /* JADX WARN: Code restructure failed: missing block: B:55:0x004c, code lost:
    
        if (r6.A01(r3) < 0) goto L56;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static int A01(PTP ptp) {
        int i;
        long j = ptp.A03;
        if (ptp.A02 != j) {
            long j2 = j + 1;
            AbstractC51184OmA abstractC51184OmA = C51188OmG.A02;
            byte bA01 = abstractC51184OmA.A01(j);
            if (bA01 >= 0) {
                ptp.A03 = j2;
                return bA01;
            }
            if (ptp.A02 - j2 >= 9) {
                long j3 = j2 + 1;
                int iA01 = bA01 ^ (abstractC51184OmA.A01(j2) << 7);
                if (iA01 < 0) {
                    i = iA01 ^ (-128);
                } else {
                    long j4 = j3 + 1;
                    int iA012 = iA01 ^ (abstractC51184OmA.A01(j3) << 14);
                    if (iA012 >= 0) {
                        i = iA012 ^ 16256;
                    } else {
                        j3 = j4 + 1;
                        int iA013 = iA012 ^ (abstractC51184OmA.A01(j4) << 21);
                        if (iA013 < 0) {
                            i = iA013 ^ (-2080896);
                        } else {
                            j4 = j3 + 1;
                            byte bA012 = abstractC51184OmA.A01(j3);
                            i = (iA013 ^ (bA012 << 28)) ^ 266354560;
                            if (bA012 < 0) {
                                j3 = j4 + 1;
                                if (abstractC51184OmA.A01(j4) < 0) {
                                    j4 = j3 + 1;
                                    if (abstractC51184OmA.A01(j3) < 0) {
                                        j3 = j4 + 1;
                                        if (abstractC51184OmA.A01(j4) < 0) {
                                            j4 = j3 + 1;
                                            if (abstractC51184OmA.A01(j3) < 0) {
                                                j3 = j4 + 1;
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    }
                    j3 = j4;
                }
                ptp.A03 = j3;
                return i;
            }
        }
        return (int) ptp.A02();
    }

    private long A02() throws Pd4 {
        long j = 0;
        int i = 0;
        do {
            long j2 = this.A03;
            if (j2 == this.A02) {
                throw Pd4.A01("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
            }
            this.A03 = 1 + j2;
            j |= (r2 & 127) << i;
            if ((C51188OmG.A02.A01(j2) & 128) == 0) {
                return j;
            }
            i += 7;
        } while (i < 64);
        throw Pd4.A01("CodedInputStream encountered a malformed varint.");
    }

    public static long A03(PTP ptp) throws Pd4 {
        long j = ptp.A03;
        if (ptp.A02 - j < 8) {
            throw Pd4.A01("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
        }
        ptp.A03 = 8 + j;
        AbstractC51184OmA abstractC51184OmA = C51188OmG.A02;
        return ((abstractC51184OmA.A01(j + 7) & 255) << 56) | (abstractC51184OmA.A01(j) & 255) | ((abstractC51184OmA.A01(1 + j) & 255) << 8) | ((abstractC51184OmA.A01(2 + j) & 255) << 16) | ((abstractC51184OmA.A01(3 + j) & 255) << 24) | ((abstractC51184OmA.A01(4 + j) & 255) << 32) | ((abstractC51184OmA.A01(5 + j) & 255) << 40) | ((abstractC51184OmA.A01(6 + j) & 255) << 48);
    }

    /* JADX WARN: Code restructure failed: missing block: B:54:0x002f, code lost:
    
        if (r7.A01(r1) < 0) goto L55;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static long A04(PTP ptp) {
        int i;
        long jA0G;
        long j;
        long j2;
        long j3 = ptp.A03;
        if (ptp.A02 != j3) {
            long j4 = j3 + 1;
            AbstractC51184OmA abstractC51184OmA = C51188OmG.A02;
            byte bA01 = abstractC51184OmA.A01(j3);
            if (bA01 >= 0) {
                ptp.A03 = j4;
                return bA01;
            }
            if (ptp.A02 - j4 >= 9) {
                long j5 = j4 + 1;
                int iA01 = bA01 ^ (abstractC51184OmA.A01(j4) << 7);
                if (iA01 >= 0) {
                    long j6 = j5 + 1;
                    int iA012 = iA01 ^ (abstractC51184OmA.A01(j5) << 14);
                    if (iA012 >= 0) {
                        jA0G = iA012 ^ 16256;
                    } else {
                        j5 = j6 + 1;
                        int iA013 = iA012 ^ (abstractC51184OmA.A01(j6) << 21);
                        if (iA013 < 0) {
                            i = iA013 ^ (-2080896);
                        } else {
                            j6 = j5 + 1;
                            long jA01 = iA013 ^ (abstractC51184OmA.A01(j5) << 28);
                            if (jA01 < 0) {
                                j5 = j6 + 1;
                                long jA012 = jA01 ^ (abstractC51184OmA.A01(j6) << 35);
                                if (jA012 < 0) {
                                    j = -34093383808L;
                                } else {
                                    j6 = j5 + 1;
                                    jA01 = jA012 ^ (abstractC51184OmA.A01(j5) << 42);
                                    if (jA01 >= 0) {
                                        j2 = 4363953127296L;
                                    } else {
                                        j5 = j6 + 1;
                                        jA012 = jA01 ^ (abstractC51184OmA.A01(j6) << 49);
                                        if (jA012 >= 0) {
                                            j6 = j5 + 1;
                                            jA0G = AbstractC50865Og0.A0G(abstractC51184OmA.A01(j5), jA012);
                                            if (jA0G < 0) {
                                                j5 = 1 + j6;
                                            }
                                            ptp.A03 = j5;
                                            return jA0G;
                                        }
                                        j = -558586000294016L;
                                    }
                                }
                                jA0G = jA012 ^ j;
                                ptp.A03 = j5;
                                return jA0G;
                            }
                            j2 = 266354560;
                            jA0G = jA01 ^ j2;
                        }
                    }
                    j5 = j6;
                    ptp.A03 = j5;
                    return jA0G;
                }
                i = iA01 ^ (-128);
                jA0G = i;
                ptp.A03 = j5;
                return jA0G;
            }
        }
        return ptp.A02();
    }

    public static void A05(PTP ptp) {
        long j = ptp.A02 + ptp.A05;
        ptp.A02 = j;
        int i = (int) (j - ptp.A04);
        int i2 = ptp.A00;
        if (i <= i2) {
            ptp.A05 = 0;
            return;
        }
        int i3 = i - i2;
        ptp.A05 = i3;
        ptp.A02 = j - i3;
    }
}
