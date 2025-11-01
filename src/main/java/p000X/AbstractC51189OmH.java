package p000X;

import java.nio.ByteBuffer;

/* renamed from: X.OmH */
/* loaded from: classes10.dex */
public abstract class AbstractC51189OmH {
    public int A00;
    public C51187OmF A01;

    public static C51186OmE A06(byte[] bArr, int i, int i2) {
        C51186OmE c51186OmE = new C51186OmE(bArr, i, i2);
        try {
            c51186OmE.A0N(i2);
            return c51186OmE;
        } catch (Pd4 e) {
            throw new IllegalArgumentException(e);
        }
    }

    private void A0V() throws Pd4 {
        int iA0L;
        do {
            iA0L = A0L();
            if (iA0L == 0) {
                return;
            }
            int i = this.A00;
            if (i >= 100) {
                throw Pd4.A01("Protocol message had too many levels of nesting.  May be malicious.  Use setRecursionLimit() to increase the recursion depth limit.");
            }
            this.A00 = i + 1;
            this.A00--;
        } while (A0a(iA0L));
    }

    public double A0D() {
        return Double.longBitsToDouble(this instanceof PTP ? PTP.A03((PTP) this) : this instanceof PTQ ? PTQ.A03((PTQ) this) : C51186OmE.A03((C51186OmE) this));
    }

    public float A0E() {
        return Float.intBitsToFloat(this instanceof PTP ? PTP.A00((PTP) this) : this instanceof PTQ ? PTQ.A00((PTQ) this) : C51186OmE.A00((C51186OmE) this));
    }

    public int A0F() {
        if (this instanceof PTP) {
            PTP ptp = (PTP) this;
            return (int) (ptp.A03 - ptp.A04);
        }
        if (this instanceof PTQ) {
            PTQ ptq = (PTQ) this;
            return ptq.A04 + ptq.A03;
        }
        C51186OmE c51186OmE = (C51186OmE) this;
        return c51186OmE.A03 - c51186OmE.A04;
    }

    public int A0G() {
        return this instanceof C51186OmE ? C51186OmE.A01((C51186OmE) this) : this instanceof PTP ? PTP.A01((PTP) this) : PTQ.A01((PTQ) this);
    }

    public int A0H() {
        return this instanceof PTP ? PTP.A00((PTP) this) : this instanceof PTQ ? PTQ.A00((PTQ) this) : C51186OmE.A00((C51186OmE) this);
    }

    public int A0I() {
        return this instanceof C51186OmE ? C51186OmE.A01((C51186OmE) this) : this instanceof PTP ? PTP.A01((PTP) this) : PTQ.A01((PTQ) this);
    }

    public int A0J() {
        return this instanceof PTP ? PTP.A00((PTP) this) : this instanceof PTQ ? PTQ.A00((PTQ) this) : C51186OmE.A00((C51186OmE) this);
    }

    public int A0K() {
        return this instanceof PTP ? AbstractC50863Ofy.A05(PTP.A01((PTP) this)) : this instanceof PTQ ? AbstractC50863Ofy.A05(PTQ.A01((PTQ) this)) : AbstractC50863Ofy.A05(C51186OmE.A01((C51186OmE) this));
    }

    public int A0L() throws Pd4 {
        if (this instanceof C51186OmE) {
            C51186OmE c51186OmE = (C51186OmE) this;
            if (c51186OmE.A0Y()) {
                c51186OmE.A01 = 0;
                return 0;
            }
            int iA01 = C51186OmE.A01(c51186OmE);
            c51186OmE.A01 = iA01;
            if ((iA01 >>> 3) == 0) {
                throw Pd4.A01("Protocol message contained an invalid tag (zero).");
            }
            return iA01;
        }
        if (this instanceof PTP) {
            PTP ptp = (PTP) this;
            if (ptp.A0Y()) {
                ptp.A01 = 0;
                return 0;
            }
            int iA012 = PTP.A01(ptp);
            ptp.A01 = iA012;
            if ((iA012 >>> 3) == 0) {
                throw Pd4.A01("Protocol message contained an invalid tag (zero).");
            }
            return iA012;
        }
        PTQ ptq = (PTQ) this;
        if (ptq.A0Y()) {
            ptq.A02 = 0;
            return 0;
        }
        int iA013 = PTQ.A01(ptq);
        ptq.A02 = iA013;
        if ((iA013 >>> 3) == 0) {
            throw Pd4.A01("Protocol message contained an invalid tag (zero).");
        }
        return iA013;
    }

    public int A0M() {
        return this instanceof C51186OmE ? C51186OmE.A01((C51186OmE) this) : this instanceof PTP ? PTP.A01((PTP) this) : PTQ.A01((PTQ) this);
    }

    public int A0N(int byteLimit) throws Pd4 {
        if (this instanceof C51186OmE) {
            C51186OmE c51186OmE = (C51186OmE) this;
            if (byteLimit < 0) {
                throw Pd4.A01("CodedInputStream encountered an embedded string or message which claimed to have negative size.");
            }
            int i = byteLimit + (c51186OmE.A03 - c51186OmE.A04);
            if (i < 0) {
                throw Pd4.A01("Failed to parse the message.");
            }
            int i2 = c51186OmE.A00;
            if (i > i2) {
                throw Pd4.A01("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
            }
            c51186OmE.A00 = i;
            C51186OmE.A05(c51186OmE);
            return i2;
        }
        if (this instanceof PTP) {
            PTP ptp = (PTP) this;
            if (byteLimit < 0) {
                throw Pd4.A01("CodedInputStream encountered an embedded string or message which claimed to have negative size.");
            }
            int i3 = byteLimit + ((int) (ptp.A03 - ptp.A04));
            int i4 = ptp.A00;
            if (i3 > i4) {
                throw Pd4.A01("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
            }
            ptp.A00 = i3;
            PTP.A05(ptp);
            return i4;
        }
        PTQ ptq = (PTQ) this;
        if (byteLimit < 0) {
            throw Pd4.A01("CodedInputStream encountered an embedded string or message which claimed to have negative size.");
        }
        int i5 = byteLimit + ptq.A04 + ptq.A03;
        int i6 = ptq.A01;
        if (i5 > i6) {
            throw Pd4.A01("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
        }
        ptq.A01 = i5;
        PTQ.A07(ptq);
        return i6;
    }

    public long A0O() {
        return this instanceof C51186OmE ? C51186OmE.A03((C51186OmE) this) : this instanceof PTP ? PTP.A03((PTP) this) : PTQ.A03((PTQ) this);
    }

    public long A0P() {
        return this instanceof C51186OmE ? C51186OmE.A04((C51186OmE) this) : this instanceof PTP ? PTP.A04((PTP) this) : PTQ.A04((PTQ) this);
    }

    public long A0Q() {
        return this instanceof PTP ? PTP.A03((PTP) this) : this instanceof PTQ ? PTQ.A03((PTQ) this) : C51186OmE.A03((C51186OmE) this);
    }

    public long A0R() {
        return this instanceof PTP ? AbstractC50865Og0.A0H(PTP.A04((PTP) this)) : this instanceof PTQ ? AbstractC50865Og0.A0H(PTQ.A04((PTQ) this)) : AbstractC50865Og0.A0H(C51186OmE.A04((C51186OmE) this));
    }

    public long A0S() {
        return this instanceof C51186OmE ? C51186OmE.A04((C51186OmE) this) : this instanceof PTP ? PTP.A04((PTP) this) : PTQ.A04((PTQ) this);
    }

    public String A0T() throws Pd4 {
        String strA0v;
        if (this instanceof PTP) {
            PTP ptp = (PTP) this;
            int iA01 = PTP.A01(ptp);
            if (iA01 <= 0) {
                if (iA01 != 0) {
                    throw Pd4.A01("CodedInputStream encountered an embedded string or message which claimed to have negative size.");
                }
                return "";
            }
            long j = ptp.A02;
            long j2 = ptp.A03;
            if (iA01 > ((int) (j - j2))) {
                throw Pd4.A01("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
            }
            byte[] bArr = new byte[iA01];
            long j3 = iA01;
            C51188OmG.A02.A0I(bArr, j2, j3);
            String str = new String(bArr, AbstractC53355QDl.A04);
            ptp.A03 += j3;
            return str;
        }
        if (!(this instanceof PTQ)) {
            C51186OmE c51186OmE = (C51186OmE) this;
            int iA012 = C51186OmE.A01(c51186OmE);
            if (iA012 <= 0) {
                if (iA012 != 0) {
                    throw Pd4.A01("CodedInputStream encountered an embedded string or message which claimed to have negative size.");
                }
                return "";
            }
            int i = c51186OmE.A02;
            int i2 = c51186OmE.A03;
            if (iA012 > i - i2) {
                throw Pd4.A01("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
            }
            String strA0v2 = AbstractC50863Ofy.A0v(AbstractC53355QDl.A04, c51186OmE.A06, i2, iA012);
            c51186OmE.A03 += iA012;
            return strA0v2;
        }
        PTQ ptq = (PTQ) this;
        int iA013 = PTQ.A01(ptq);
        if (iA013 <= 0) {
            if (iA013 != 0) {
                throw Pd4.A01("CodedInputStream encountered an embedded string or message which claimed to have negative size.");
            }
            return "";
        }
        int i3 = ptq.A00;
        int i4 = ptq.A03;
        if (iA013 <= i3 - i4) {
            strA0v = AbstractC50863Ofy.A0v(AbstractC53355QDl.A04, ptq.A06, i4, iA013);
        } else {
            if (iA013 > i3) {
                return new String(PTQ.A0B(ptq, iA013), AbstractC53355QDl.A04);
            }
            PTQ.A08(ptq, iA013);
            strA0v = AbstractC50863Ofy.A0v(AbstractC53355QDl.A04, ptq.A06, ptq.A03, iA013);
        }
        ptq.A03 += iA013;
        return strA0v;
    }

    public String A0U() throws Pd4 {
        byte[] bArrA0B;
        String strA00;
        byte bA01;
        byte bA012;
        if (this instanceof C51186OmE) {
            C51186OmE c51186OmE = (C51186OmE) this;
            int iA01 = C51186OmE.A01(c51186OmE);
            if (iA01 <= 0) {
                if (iA01 != 0) {
                    throw Pd4.A01("CodedInputStream encountered an embedded string or message which claimed to have negative size.");
                }
                return "";
            }
            int i = c51186OmE.A02;
            int i2 = c51186OmE.A03;
            if (iA01 > i - i2) {
                throw Pd4.A01("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
            }
            String strA03 = AbstractC51203Omc.A00.A03(c51186OmE.A06, i2, iA01);
            c51186OmE.A03 += iA01;
            return strA03;
        }
        if (!(this instanceof PTP)) {
            PTQ ptq = (PTQ) this;
            int iA012 = PTQ.A01(ptq);
            int i3 = ptq.A03;
            int i4 = ptq.A00;
            if (iA012 <= i4 - i3 && iA012 > 0) {
                bArrA0B = ptq.A06;
                ptq.A03 = i3 + iA012;
            } else {
                if (iA012 == 0) {
                    return "";
                }
                if (iA012 < 0) {
                    throw Pd4.A01("CodedInputStream encountered an embedded string or message which claimed to have negative size.");
                }
                i3 = 0;
                if (iA012 <= i4) {
                    PTQ.A08(ptq, iA012);
                    bArrA0B = ptq.A06;
                    ptq.A03 = iA012;
                } else {
                    bArrA0B = PTQ.A0B(ptq, iA012);
                }
            }
            return AbstractC51203Omc.A00.A03(bArrA0B, i3, iA012);
        }
        PTP ptp = (PTP) this;
        int iA013 = PTP.A01(ptp);
        if (iA013 <= 0) {
            if (iA013 != 0) {
                throw Pd4.A01("CodedInputStream encountered an embedded string or message which claimed to have negative size.");
            }
            return "";
        }
        long j = ptp.A02;
        long j2 = ptp.A03;
        if (iA013 > ((int) (j - j2))) {
            throw Pd4.A01("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
        }
        int i5 = (int) (j2 - ptp.A06);
        ByteBuffer byteBuffer = ptp.A07;
        QQO qqo = AbstractC51203Omc.A00;
        if (byteBuffer.hasArray()) {
            strA00 = qqo.A03(byteBuffer.array(), byteBuffer.arrayOffset() + i5, iA013);
        } else {
            if (byteBuffer.isDirect() && (qqo instanceof PaA)) {
                if ((i5 | iA013 | ((byteBuffer.limit() - i5) - iA013)) < 0) {
                    throw AbstractC50866Og1.A0g("buffer limit=%d, index=%d, limit=%d", AbstractC44815L6u.A1Z(Integer.valueOf(byteBuffer.limit()), i5, iA013));
                }
                AbstractC51184OmA abstractC51184OmA = C51188OmG.A02;
                long jA07 = abstractC51184OmA.A07(byteBuffer, C51188OmG.A00) + i5;
                long j3 = iA013 + jA07;
                char[] cArr = new char[iA013];
                int i6 = 0;
                while (jA07 < j3 && (bA012 = abstractC51184OmA.A01(jA07)) >= 0) {
                    jA07++;
                    cArr[i6] = (char) bA012;
                    i6++;
                }
                loop1: while (true) {
                    int i7 = i6;
                    while (jA07 < j3) {
                        long j4 = jA07 + 1;
                        byte bA013 = abstractC51184OmA.A01(jA07);
                        if (bA013 < 0) {
                            if (bA013 >= -32) {
                                if (bA013 >= -16) {
                                    if (j4 >= j3 - 2) {
                                        break;
                                    }
                                    long j5 = j4 + 1;
                                    byte bA014 = abstractC51184OmA.A01(j4);
                                    long j6 = j5 + 1;
                                    byte bA015 = abstractC51184OmA.A01(j5);
                                    jA07 = j6 + 1;
                                    AbstractC53807Qbe.A00(cArr, bA013, bA014, bA015, abstractC51184OmA.A01(j6), i6);
                                    i6 = i6 + 1 + 1;
                                } else {
                                    if (j4 >= j3 - 1) {
                                        break;
                                    }
                                    long j7 = j4 + 1;
                                    jA07 = j7 + 1;
                                    i6++;
                                    AbstractC53807Qbe.A01(cArr, bA013, abstractC51184OmA.A01(j4), abstractC51184OmA.A01(j7), i7);
                                }
                            } else {
                                if (j4 >= j3) {
                                    break;
                                }
                                jA07 = j4 + 1;
                                i6++;
                                AbstractC53807Qbe.A02(cArr, bA013, abstractC51184OmA.A01(j4), i7);
                            }
                        } else {
                            i6++;
                            cArr[i7] = (char) bA013;
                            while (j4 < j3 && (bA01 = abstractC51184OmA.A01(j4)) >= 0) {
                                j4++;
                                cArr[i6] = (char) bA01;
                                i6++;
                            }
                            i7 = i6;
                            jA07 = j4;
                        }
                    }
                    strA00 = AbstractC76803hP.A0J(cArr, 0, i6);
                    break loop1;
                }
                throw Pd4.A01("Protocol message had invalid UTF-8.");
            }
            strA00 = QQO.A00(byteBuffer, i5, iA013);
        }
        ptp.A03 += iA013;
        return strA00;
    }

    public void A0W(final int value) {
        if (this instanceof C51186OmE) {
            if (((C51186OmE) this).A01 != value) {
                throw Pd4.A01("Protocol message end-group tag did not match expected tag.");
            }
        } else if (this instanceof PTP) {
            if (((PTP) this).A01 != value) {
                throw Pd4.A01("Protocol message end-group tag did not match expected tag.");
            }
        } else if (((PTQ) this).A02 != value) {
            throw Pd4.A01("Protocol message end-group tag did not match expected tag.");
        }
    }

    public void A0X(final int oldLimit) {
        if (this instanceof C51186OmE) {
            C51186OmE c51186OmE = (C51186OmE) this;
            c51186OmE.A00 = oldLimit;
            C51186OmE.A05(c51186OmE);
        } else if (this instanceof PTP) {
            PTP ptp = (PTP) this;
            ptp.A00 = oldLimit;
            PTP.A05(ptp);
        } else {
            PTQ ptq = (PTQ) this;
            ptq.A01 = oldLimit;
            PTQ.A07(ptq);
        }
    }

    public boolean A0Y() {
        if (this instanceof C51186OmE) {
            C51186OmE c51186OmE = (C51186OmE) this;
            return AnonymousClass001.A1P(c51186OmE.A03, c51186OmE.A02);
        }
        if (this instanceof PTP) {
            PTP ptp = (PTP) this;
            return AnonymousClass001.A1O((ptp.A03 > ptp.A02 ? 1 : (ptp.A03 == ptp.A02 ? 0 : -1)));
        }
        PTQ ptq = (PTQ) this;
        return ptq.A03 == ptq.A00 && !PTQ.A0A(ptq, 1);
    }

    public boolean A0Z() {
        return this instanceof C51186OmE ? AnonymousClass001.A1N((C51186OmE.A04((C51186OmE) this) > 0L ? 1 : (C51186OmE.A04((C51186OmE) this) == 0L ? 0 : -1))) : this instanceof PTP ? AnonymousClass001.A1N((PTP.A04((PTP) this) > 0L ? 1 : (PTP.A04((PTP) this) == 0L ? 0 : -1))) : AnonymousClass001.A1N((PTQ.A04((PTQ) this) > 0L ? 1 : (PTQ.A04((PTQ) this) == 0L ? 0 : -1)));
    }

    /* JADX WARN: Code restructure failed: missing block: B:156:0x0018, code lost:
    
        if (r2 == 5) goto L157;
     */
    /* JADX WARN: Code restructure failed: missing block: B:222:0x00ee, code lost:
    
        if (r1 == 5) goto L223;
     */
    /* JADX WARN: Code restructure failed: missing block: B:257:0x0168, code lost:
    
        throw p000X.Pd4.A00();
     */
    /* JADX WARN: Multi-variable type inference failed */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public boolean A0a(int i) throws Pd4 {
        boolean z;
        int iA01;
        int iA012;
        PTQ ptq;
        int iA013;
        if (this instanceof PTP) {
            PTP ptp = (PTP) this;
            int i2 = i & 7;
            z = true;
            if (i2 == 0) {
                int i3 = 0;
                if (((int) (ptp.A02 - ptp.A03)) >= 10) {
                    do {
                        long j = ptp.A03;
                        ptp.A03 = 1 + j;
                        if (C51188OmG.A02.A01(j) < 0) {
                            i3++;
                        }
                    } while (i3 < 10);
                    throw Pd4.A01("CodedInputStream encountered a malformed varint.");
                }
                do {
                    long j2 = ptp.A03;
                    if (j2 == ptp.A02) {
                        throw Pd4.A01("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
                    }
                    ptp.A03 = 1 + j2;
                    if (C51188OmG.A02.A01(j2) < 0) {
                        i3++;
                    }
                } while (i3 < 10);
                throw Pd4.A01("CodedInputStream encountered a malformed varint.");
                return z;
            }
            if (i2 == 1) {
                iA013 = 8;
            } else {
                if (i2 != 2) {
                    iA013 = 4;
                    ptq = ptp;
                    if (i2 != 3) {
                        if (i2 == 4) {
                            return false;
                        }
                    }
                    ptq.A0V();
                    ptq.A0W(((i >>> 3) << 3) | 4);
                    return z;
                }
                iA013 = PTP.A01(ptp);
                if (iA013 < 0) {
                    throw Pd4.A01("CodedInputStream encountered an embedded string or message which claimed to have negative size.");
                }
            }
            long j3 = ptp.A02;
            long j4 = ptp.A03;
            if (iA013 <= ((int) (j3 - j4))) {
                ptp.A03 = j4 + iA013;
                return z;
            }
            throw Pd4.A01("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
        }
        if (this instanceof PTQ) {
            PTQ ptq2 = (PTQ) this;
            int i4 = i & 7;
            z = true;
            if (i4 != 0) {
                if (i4 == 1) {
                    iA012 = 8;
                } else {
                    if (i4 != 2) {
                        iA012 = 4;
                        ptq = ptq2;
                        if (i4 != 3) {
                            if (i4 == 4) {
                                return false;
                            }
                            if (i4 != 5) {
                                throw Pd4.A00();
                            }
                        }
                        ptq.A0V();
                        ptq.A0W(((i >>> 3) << 3) | 4);
                        return z;
                    }
                    iA012 = PTQ.A01(ptq2);
                }
                PTQ.A09(ptq2, iA012);
                return true;
            }
            int i5 = ptq2.A00;
            int i6 = ptq2.A03;
            int i7 = i6;
            int i8 = 0;
            if (i5 - i6 >= 10) {
                do {
                    byte[] bArr = ptq2.A06;
                    int i9 = i7;
                    i7++;
                    ptq2.A03 = i7;
                    if (bArr[i9] < 0) {
                        i8++;
                    }
                } while (i8 < 10);
                throw Pd4.A01("CodedInputStream encountered a malformed varint.");
            }
            do {
                if (i6 == ptq2.A00) {
                    PTQ.A08(ptq2, 1);
                }
                byte[] bArr2 = ptq2.A06;
                int i10 = ptq2.A03;
                i6 = i10 + 1;
                ptq2.A03 = i6;
                if (bArr2[i10] < 0) {
                    i8++;
                }
            } while (i8 < 10);
            throw Pd4.A01("CodedInputStream encountered a malformed varint.");
        }
        C51186OmE c51186OmE = (C51186OmE) this;
        int i11 = i & 7;
        z = true;
        if (i11 == 0) {
            int i12 = c51186OmE.A02;
            int i13 = c51186OmE.A03;
            int i14 = i13;
            int i15 = 0;
            if (i12 - i13 >= 10) {
                do {
                    byte[] bArr3 = c51186OmE.A06;
                    int i16 = i14;
                    i14++;
                    c51186OmE.A03 = i14;
                    if (bArr3[i16] < 0) {
                        i15++;
                    }
                } while (i15 < 10);
                throw Pd4.A01("CodedInputStream encountered a malformed varint.");
            }
            do {
                int i17 = i13;
                if (i13 != i12) {
                    byte[] bArr4 = c51186OmE.A06;
                    i13++;
                    c51186OmE.A03 = i13;
                    if (bArr4[i17] < 0) {
                        i15++;
                    }
                }
            } while (i15 < 10);
            throw Pd4.A01("CodedInputStream encountered a malformed varint.");
        }
        if (i11 == 1) {
            iA01 = 8;
        } else if (i11 != 2) {
            iA01 = 4;
            if (i11 == 3) {
                c51186OmE.A0V();
                c51186OmE.A0W(((i >>> 3) << 3) | 4);
                return true;
            }
            if (i11 == 4) {
                return false;
            }
        } else {
            iA01 = C51186OmE.A01(c51186OmE);
            if (iA01 < 0) {
                throw Pd4.A01("CodedInputStream encountered an embedded string or message which claimed to have negative size.");
            }
        }
        int i18 = c51186OmE.A02;
        int i19 = c51186OmE.A03;
        if (iA01 <= i18 - i19) {
            c51186OmE.A03 = i19 + iA01;
            return true;
        }
        throw Pd4.A01("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
        return z;
    }
}
