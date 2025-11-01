package p000X;

import java.io.IOException;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.Iterator;

/* loaded from: classes10.dex */
public final class PPS extends QSU {
    public int A00;
    public int A01;
    public int A02;
    public int A03;
    public int A04;
    public InputStream A05;
    public byte[] A06;
    public int A07;

    public static int A00(PPS pps) {
        int i = pps.A03;
        if (pps.A00 - i < 4) {
            A08(pps, 4);
            i = pps.A03;
        }
        byte[] bArr = pps.A06;
        pps.A03 = i + 4;
        return AbstractC50867Og2.A0D(bArr, i);
    }

    /* JADX WARN: Code restructure failed: missing block: B:55:0x003a, code lost:
    
        if (r4[r2] < 0) goto L56;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static int A01(PPS pps) {
        int i;
        int i2 = pps.A03;
        int i3 = pps.A00;
        if (i3 != i2) {
            byte[] bArr = pps.A06;
            int i4 = i2 + 1;
            byte b = bArr[i2];
            if (b >= 0) {
                pps.A03 = i4;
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
                pps.A03 = i5;
                return i;
            }
        }
        return (int) pps.A02();
    }

    private long A02() throws Pd2 {
        long j = 0;
        int i = 0;
        do {
            if (this.A03 == this.A00) {
                A08(this, 1);
            }
            byte[] bArr = this.A06;
            int i2 = this.A03;
            this.A03 = i2 + 1;
            j |= (r2 & 127) << i;
            if ((bArr[i2] & 128) == 0) {
                return j;
            }
            i += 7;
        } while (i < 64);
        throw Pd2.A01("CodedInputStream encountered a malformed varint.");
    }

    public static long A03(PPS pps) {
        int i = pps.A03;
        if (pps.A00 - i < 8) {
            A08(pps, 8);
            i = pps.A03;
        }
        byte[] bArr = pps.A06;
        pps.A03 = i + 8;
        return AbstractC50865Og0.A0K(bArr, i);
    }

    /* JADX WARN: Code restructure failed: missing block: B:54:0x0025, code lost:
    
        if (r5[r9] < 0) goto L55;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static long A04(PPS pps) {
        int i;
        long jA0G;
        long j;
        long j2;
        int i2 = pps.A03;
        int i3 = pps.A00;
        if (i3 != i2) {
            byte[] bArr = pps.A06;
            int i4 = i2 + 1;
            byte b = bArr[i2];
            if (b >= 0) {
                pps.A03 = i4;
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
                                            pps.A03 = i5;
                                            return jA0G;
                                        }
                                        j = -558586000294016L;
                                    }
                                }
                                jA0G = j4 ^ j;
                                pps.A03 = i5;
                                return jA0G;
                            }
                            j2 = 266354560;
                            jA0G = j2 ^ j3;
                        }
                    }
                    i5 = i7;
                    pps.A03 = i5;
                    return jA0G;
                }
                i = i6 ^ (-128);
                jA0G = i;
                pps.A03 = i5;
                return jA0G;
            }
        }
        return pps.A02();
    }

    public static ArrayList A05(PPS pps, int i) {
        ArrayList arrayListA0t = AnonymousClass001.A0t();
        while (i > 0) {
            byte[] bArr = new byte[Math.min(i, 4096)];
            int i2 = 0;
            while (i2 < bArr.length) {
                int i3 = pps.A05.read(bArr, i2, bArr.length - i2);
                if (i3 == -1) {
                    throw Pd2.A01("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
                }
                pps.A04 += i3;
                i2 += i3;
            }
            i -= bArr.length;
            arrayListA0t.add(bArr);
        }
        return arrayListA0t;
    }

    private void A06(final int size) throws Pd2 {
        int i;
        int i2 = this.A00;
        int i3 = this.A03;
        int i4 = i2 - i3;
        if (size <= i4) {
            if (size >= 0) {
                i = i3 + size;
                this.A03 = i;
                return;
            }
            throw Pd2.A01("CodedInputStream encountered an embedded string or message which claimed to have negative size.");
        }
        if (size >= 0) {
            int i5 = this.A04;
            int i6 = i5 + i3;
            int i7 = i6 + size;
            int i8 = this.A01;
            if (i7 > i8) {
                A06((i8 - i5) - i3);
                throw Pd2.A01("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
            }
            this.A04 = i6;
            this.A00 = 0;
            this.A03 = 0;
            while (i4 < size) {
                int i9 = size - i4;
                try {
                    InputStream inputStream = this.A05;
                    try {
                        long jSkip = inputStream.skip(i9);
                        if (jSkip >= 0 && jSkip <= i9) {
                            if (jSkip == 0) {
                                break;
                            } else {
                                i4 += (int) jSkip;
                            }
                        } else {
                            StringBuilder sbA0k = AnonymousClass001.A0k();
                            sbA0k.append(inputStream.getClass());
                            sbA0k.append("#skip returned invalid result: ");
                            sbA0k.append(jSkip);
                            throw AnonymousClass001.A0Q("\nThe InputStream implementation is buggy.", sbA0k);
                        }
                    } catch (Pd2 e) {
                        e.wasThrownFromInputStream = true;
                        throw e;
                    }
                } finally {
                    this.A04 += i4;
                    A07(this);
                }
            }
            if (i4 < size) {
                int i10 = this.A00;
                int i11 = i10 - this.A03;
                this.A03 = i10;
                while (true) {
                    A08(this, 1);
                    i = size - i11;
                    int i12 = this.A00;
                    if (i <= i12) {
                        break;
                    }
                    i11 += i12;
                    this.A03 = i12;
                }
                this.A03 = i;
                return;
            }
            return;
        }
        throw Pd2.A01("CodedInputStream encountered an embedded string or message which claimed to have negative size.");
    }

    public static void A07(PPS pps) {
        int i = pps.A00 + pps.A07;
        pps.A00 = i;
        int i2 = pps.A04 + i;
        int i3 = pps.A01;
        if (i2 <= i3) {
            pps.A07 = 0;
            return;
        }
        int i4 = i2 - i3;
        pps.A07 = i4;
        pps.A00 = i - i4;
    }

    public static void A08(PPS pps, int i) {
        if (A09(pps, i)) {
            return;
        }
        if (i <= (Integer.MAX_VALUE - pps.A04) - pps.A03) {
            throw Pd2.A01("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
        }
        throw Pd2.A01("Protocol message was too large.  May be malicious.  Use CodedInputStream.setSizeLimit() to increase the size limit.");
    }

    public static boolean A09(PPS pps, int i) throws IOException {
        int i2 = pps.A03;
        int i3 = i2 + i;
        int i4 = pps.A00;
        if (i3 <= i4) {
            throw AnonymousClass001.A0P(AbstractC10760Rg.A0i("refillBuffer() called when ", " bytes were already available in buffer", i));
        }
        int i5 = pps.A04;
        if (i <= (Integer.MAX_VALUE - i5) - i2 && i5 + i2 + i <= pps.A01) {
            if (i2 > 0) {
                if (i4 > i2) {
                    byte[] bArr = pps.A06;
                    System.arraycopy(bArr, i2, bArr, 0, i4 - i2);
                }
                i5 = pps.A04 + i2;
                pps.A04 = i5;
                i4 = pps.A00 - i2;
                pps.A00 = i4;
                pps.A03 = 0;
            }
            InputStream inputStream = pps.A05;
            byte[] bArr2 = pps.A06;
            int length = bArr2.length;
            try {
                int i6 = inputStream.read(bArr2, i4, AbstractC50863Ofy.A07(Integer.MAX_VALUE - i5, i4, length - i4));
                if (i6 == 0 || i6 < -1 || i6 > length) {
                    StringBuilder sbA0k = AnonymousClass001.A0k();
                    sbA0k.append(inputStream.getClass());
                    sbA0k.append("#read(byte[]) returned invalid result: ");
                    sbA0k.append(i6);
                    throw AnonymousClass001.A0Q("\nThe InputStream implementation is buggy.", sbA0k);
                }
                if (i6 > 0) {
                    pps.A00 += i6;
                    A07(pps);
                    if (pps.A00 >= i) {
                        return true;
                    }
                    return A09(pps, i);
                }
            } catch (Pd2 e) {
                e.wasThrownFromInputStream = true;
                throw e;
            }
        }
        return false;
    }

    public static byte[] A0A(final PPS size, int ensureNoLeakedReferences) {
        byte[] bArrA0B = A0B(size, ensureNoLeakedReferences);
        if (bArrA0B == null) {
            int i = size.A03;
            int i2 = size.A00;
            int i3 = i2 - i;
            size.A04 += i2;
            size.A03 = 0;
            size.A00 = 0;
            ArrayList arrayListA05 = A05(size, ensureNoLeakedReferences - i3);
            bArrA0B = new byte[ensureNoLeakedReferences];
            System.arraycopy(size.A06, i, bArrA0B, 0, i3);
            Iterator it = arrayListA05.iterator();
            while (it.hasNext()) {
                byte[] bArr = (byte[]) it.next();
                int length = bArr.length;
                System.arraycopy(bArr, 0, bArrA0B, i3, length);
                i3 += length;
            }
        }
        return bArrA0B;
    }

    public static byte[] A0B(PPS pps, int i) {
        if (i < 0) {
            throw Pd2.A01("CodedInputStream encountered an embedded string or message which claimed to have negative size.");
        }
        int i2 = pps.A04;
        int i3 = pps.A03;
        int i4 = i2 + i3 + i;
        if (i4 - Integer.MAX_VALUE > 0) {
            throw Pd2.A01("Protocol message was too large.  May be malicious.  Use CodedInputStream.setSizeLimit() to increase the size limit.");
        }
        int i5 = pps.A01;
        if (i4 <= i5) {
            int i6 = pps.A00 - i3;
            int i7 = i - i6;
            if (i7 >= 4096) {
                try {
                    if (i7 > pps.A05.available()) {
                        return null;
                    }
                } catch (Pd2 e) {
                    e.wasThrownFromInputStream = true;
                    throw e;
                }
            }
            byte[] bArr = new byte[i];
            System.arraycopy(pps.A06, pps.A03, bArr, 0, i6);
            pps.A04 += pps.A00;
            pps.A03 = 0;
            pps.A00 = 0;
            while (i6 < i) {
                int i8 = pps.A05.read(bArr, i6, i - i6);
                if (i8 != -1) {
                    pps.A04 += i8;
                    i6 += i8;
                }
            }
            return bArr;
        }
        pps.A06((i5 - i2) - i3);
        throw Pd2.A01("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
    }
}
