package p000X;

import java.io.IOException;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.Iterator;

/* loaded from: classes10.dex */
public final class PTQ extends AbstractC51189OmH {
    public int A00;
    public int A01;
    public int A02;
    public int A03;
    public int A04;
    public InputStream A05;
    public byte[] A06;
    public int A07;

    public static int A00(PTQ ptq) {
        int i = ptq.A03;
        if (ptq.A00 - i < 4) {
            A08(ptq, 4);
            i = ptq.A03;
        }
        byte[] bArr = ptq.A06;
        ptq.A03 = i + 4;
        return AbstractC50867Og2.A0D(bArr, i);
    }

    /* JADX WARN: Code restructure failed: missing block: B:55:0x003a, code lost:
    
        if (r4[r2] < 0) goto L56;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static int A01(PTQ ptq) {
        int i;
        int i2 = ptq.A03;
        int i3 = ptq.A00;
        if (i3 != i2) {
            byte[] bArr = ptq.A06;
            int i4 = i2 + 1;
            byte b = bArr[i2];
            if (b >= 0) {
                ptq.A03 = i4;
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
                ptq.A03 = i5;
                return i;
            }
        }
        return (int) ptq.A02();
    }

    private long A02() throws Pd4 {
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
        throw Pd4.A01("CodedInputStream encountered a malformed varint.");
    }

    public static long A03(PTQ ptq) {
        int i = ptq.A03;
        if (ptq.A00 - i < 8) {
            A08(ptq, 8);
            i = ptq.A03;
        }
        byte[] bArr = ptq.A06;
        ptq.A03 = i + 8;
        return AbstractC50865Og0.A0K(bArr, i);
    }

    /* JADX WARN: Code restructure failed: missing block: B:54:0x0025, code lost:
    
        if (r5[r9] < 0) goto L55;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static long A04(PTQ ptq) {
        int i;
        long jA0G;
        long j;
        long j2;
        int i2 = ptq.A03;
        int i3 = ptq.A00;
        if (i3 != i2) {
            byte[] bArr = ptq.A06;
            int i4 = i2 + 1;
            byte b = bArr[i2];
            if (b >= 0) {
                ptq.A03 = i4;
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
                                            ptq.A03 = i5;
                                            return jA0G;
                                        }
                                        j = -558586000294016L;
                                    }
                                }
                                jA0G = j4 ^ j;
                                ptq.A03 = i5;
                                return jA0G;
                            }
                            j2 = 266354560;
                            jA0G = j2 ^ j3;
                        }
                    }
                    i5 = i7;
                    ptq.A03 = i5;
                    return jA0G;
                }
                i = i6 ^ (-128);
                jA0G = i;
                ptq.A03 = i5;
                return jA0G;
            }
        }
        return ptq.A02();
    }

    public static ArrayList A05(PTQ ptq, int i) throws IOException {
        ArrayList arrayListA0t = AnonymousClass001.A0t();
        while (i > 0) {
            byte[] bArr = new byte[Math.min(i, 4096)];
            int i2 = 0;
            while (i2 < bArr.length) {
                int i3 = ptq.A05.read(bArr, i2, bArr.length - i2);
                if (i3 == -1) {
                    throw Pd4.A01("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
                }
                ptq.A04 += i3;
                i2 += i3;
            }
            i -= bArr.length;
            arrayListA0t.add(bArr);
        }
        return arrayListA0t;
    }

    public static void A07(PTQ ptq) {
        int i = ptq.A00 + ptq.A07;
        ptq.A00 = i;
        int i2 = ptq.A04 + i;
        int i3 = ptq.A01;
        if (i2 <= i3) {
            ptq.A07 = 0;
            return;
        }
        int i4 = i2 - i3;
        ptq.A07 = i4;
        ptq.A00 = i - i4;
    }

    public static void A08(PTQ ptq, int i) {
        if (A0A(ptq, i)) {
            return;
        }
        if (i <= (Integer.MAX_VALUE - ptq.A04) - ptq.A03) {
            throw Pd4.A01("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
        }
        throw Pd4.A01("Protocol message was too large.  May be malicious.  Use CodedInputStream.setSizeLimit() to increase the size limit.");
    }

    public static void A09(PTQ ptq, int i) {
        int i2;
        int i3 = ptq.A00;
        int i4 = ptq.A03;
        int i5 = i3 - i4;
        if (i <= i5) {
            if (i >= 0) {
                i2 = i4 + i;
                ptq.A03 = i2;
                return;
            }
            throw Pd4.A01("CodedInputStream encountered an embedded string or message which claimed to have negative size.");
        }
        if (i >= 0) {
            int i6 = ptq.A04;
            int i7 = i6 + i4;
            int i8 = i7 + i;
            int i9 = ptq.A01;
            if (i8 > i9) {
                A09(ptq, (i9 - i6) - i4);
                throw Pd4.A01("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
            }
            ptq.A04 = i7;
            ptq.A00 = 0;
            ptq.A03 = 0;
            while (i5 < i) {
                int i10 = i - i5;
                try {
                    InputStream inputStream = ptq.A05;
                    try {
                        long jSkip = inputStream.skip(i10);
                        if (jSkip >= 0 && jSkip <= i10) {
                            if (jSkip == 0) {
                                break;
                            } else {
                                i5 += (int) jSkip;
                            }
                        } else {
                            StringBuilder sbA0k = AnonymousClass001.A0k();
                            sbA0k.append(inputStream.getClass());
                            sbA0k.append("#skip returned invalid result: ");
                            sbA0k.append(jSkip);
                            throw AnonymousClass001.A0Q("\nThe InputStream implementation is buggy.", sbA0k);
                        }
                    } catch (Pd4 e) {
                        e.wasThrownFromInputStream = true;
                        throw e;
                    }
                } finally {
                    ptq.A04 += i5;
                    A07(ptq);
                }
            }
            if (i5 < i) {
                int i11 = ptq.A00;
                int i12 = i11 - ptq.A03;
                ptq.A03 = i11;
                while (true) {
                    A08(ptq, 1);
                    i2 = i - i12;
                    int i13 = ptq.A00;
                    if (i2 <= i13) {
                        break;
                    }
                    i12 += i13;
                    ptq.A03 = i13;
                }
                ptq.A03 = i2;
                return;
            }
            return;
        }
        throw Pd4.A01("CodedInputStream encountered an embedded string or message which claimed to have negative size.");
    }

    public static boolean A0A(PTQ ptq, int i) throws IOException {
        int i2 = ptq.A03;
        int i3 = i2 + i;
        int i4 = ptq.A00;
        if (i3 <= i4) {
            throw AnonymousClass001.A0P(AbstractC10760Rg.A0i("refillBuffer() called when ", " bytes were already available in buffer", i));
        }
        int i5 = ptq.A04;
        if (i <= (Integer.MAX_VALUE - i5) - i2 && i5 + i2 + i <= ptq.A01) {
            if (i2 > 0) {
                if (i4 > i2) {
                    byte[] bArr = ptq.A06;
                    System.arraycopy(bArr, i2, bArr, 0, i4 - i2);
                }
                i5 = ptq.A04 + i2;
                ptq.A04 = i5;
                i4 = ptq.A00 - i2;
                ptq.A00 = i4;
                ptq.A03 = 0;
            }
            InputStream inputStream = ptq.A05;
            byte[] bArr2 = ptq.A06;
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
                    ptq.A00 += i6;
                    A07(ptq);
                    if (ptq.A00 >= i) {
                        return true;
                    }
                    return A0A(ptq, i);
                }
            } catch (Pd4 e) {
                e.wasThrownFromInputStream = true;
                throw e;
            }
        }
        return false;
    }

    public static byte[] A0B(final PTQ size, int ensureNoLeakedReferences) {
        byte[] bArrA0C = A0C(size, ensureNoLeakedReferences);
        if (bArrA0C == null) {
            int i = size.A03;
            int i2 = size.A00;
            int i3 = i2 - i;
            size.A04 += i2;
            size.A03 = 0;
            size.A00 = 0;
            ArrayList arrayListA05 = A05(size, ensureNoLeakedReferences - i3);
            bArrA0C = new byte[ensureNoLeakedReferences];
            System.arraycopy(size.A06, i, bArrA0C, 0, i3);
            Iterator it = arrayListA05.iterator();
            while (it.hasNext()) {
                byte[] bArr = (byte[]) it.next();
                int length = bArr.length;
                System.arraycopy(bArr, 0, bArrA0C, i3, length);
                i3 += length;
            }
        }
        return bArrA0C;
    }

    public static byte[] A0C(PTQ ptq, int i) throws IOException {
        int i2 = ptq.A04;
        int i3 = ptq.A03;
        int i4 = i2 + i3 + i;
        if (i4 - Integer.MAX_VALUE > 0) {
            throw Pd4.A01("Protocol message was too large.  May be malicious.  Use CodedInputStream.setSizeLimit() to increase the size limit.");
        }
        int i5 = ptq.A01;
        if (i4 <= i5) {
            int i6 = ptq.A00 - i3;
            int i7 = i - i6;
            if (i7 >= 4096) {
                try {
                    if (i7 > ptq.A05.available()) {
                        return null;
                    }
                } catch (Pd4 e) {
                    e.wasThrownFromInputStream = true;
                    throw e;
                }
            }
            byte[] bArr = new byte[i];
            System.arraycopy(ptq.A06, ptq.A03, bArr, 0, i6);
            ptq.A04 += ptq.A00;
            ptq.A03 = 0;
            ptq.A00 = 0;
            while (i6 < i) {
                int i8 = ptq.A05.read(bArr, i6, i - i6);
                if (i8 != -1) {
                    ptq.A04 += i8;
                    i6 += i8;
                }
            }
            return bArr;
        }
        A09(ptq, (i5 - i2) - i3);
        throw Pd4.A01("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
    }
}
