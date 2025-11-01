package p000X;

import java.util.ArrayList;
import java.util.Iterator;
import redex.C$StoreFenceHelper;

/* loaded from: classes10.dex */
public abstract class QSU {
    public int A00;
    public C54019QmG A01;

    public static PPR A0C(byte[] bArr, int i, int i2) {
        PPR ppr = new PPR();
        ppr.A00 = Integer.MAX_VALUE;
        ppr.A05 = bArr;
        ppr.A02 = i2 + i;
        ppr.A03 = i;
        ppr.A04 = i;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        try {
            ppr.A0N(i2);
            return ppr;
        } catch (Pd2 e) {
            throw new IllegalArgumentException(e);
        }
    }

    public double A0D() {
        return Double.longBitsToDouble(this instanceof PPS ? PPS.A03((PPS) this) : PPR.A03((PPR) this));
    }

    public float A0E() {
        return Float.intBitsToFloat(this instanceof PPS ? PPS.A00((PPS) this) : PPR.A00((PPR) this));
    }

    public int A0F() {
        if (this instanceof PPS) {
            PPS pps = (PPS) this;
            return pps.A04 + pps.A03;
        }
        PPR ppr = (PPR) this;
        return ppr.A03 - ppr.A04;
    }

    public int A0G() {
        return this instanceof PPS ? PPS.A01((PPS) this) : PPR.A01((PPR) this);
    }

    public int A0H() {
        return this instanceof PPS ? PPS.A00((PPS) this) : PPR.A00((PPR) this);
    }

    public int A0I() {
        return this instanceof PPS ? PPS.A01((PPS) this) : PPR.A01((PPR) this);
    }

    public int A0J() {
        return this instanceof PPS ? PPS.A00((PPS) this) : PPR.A00((PPR) this);
    }

    public int A0K() {
        return this instanceof PPS ? AbstractC50863Ofy.A05(PPS.A01((PPS) this)) : AbstractC50863Ofy.A05(PPR.A01((PPR) this));
    }

    public int A0L() throws Pd2 {
        if (this instanceof PPR) {
            PPR ppr = (PPR) this;
            if (ppr.A0X()) {
                ppr.A01 = 0;
                return 0;
            }
            int iA01 = PPR.A01(ppr);
            ppr.A01 = iA01;
            if ((iA01 >>> 3) == 0) {
                throw Pd2.A01("Protocol message contained an invalid tag (zero).");
            }
            return iA01;
        }
        PPS pps = (PPS) this;
        if (pps.A0X()) {
            pps.A02 = 0;
            return 0;
        }
        int iA012 = PPS.A01(pps);
        pps.A02 = iA012;
        if ((iA012 >>> 3) == 0) {
            throw Pd2.A01("Protocol message contained an invalid tag (zero).");
        }
        return iA012;
    }

    public int A0M() {
        return this instanceof PPR ? PPR.A01((PPR) this) : PPS.A01((PPS) this);
    }

    public int A0N(int byteLimit) throws Pd2 {
        if (!(this instanceof PPR)) {
            PPS pps = (PPS) this;
            if (byteLimit < 0) {
                throw Pd2.A01("CodedInputStream encountered an embedded string or message which claimed to have negative size.");
            }
            int i = byteLimit + pps.A04 + pps.A03;
            int i2 = pps.A01;
            if (i > i2) {
                throw Pd2.A01("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
            }
            pps.A01 = i;
            PPS.A07(pps);
            return i2;
        }
        PPR ppr = (PPR) this;
        if (byteLimit < 0) {
            throw Pd2.A01("CodedInputStream encountered an embedded string or message which claimed to have negative size.");
        }
        int i3 = byteLimit + (ppr.A03 - ppr.A04);
        if (i3 < 0) {
            throw Pd2.A01("Failed to parse the message.");
        }
        int i4 = ppr.A00;
        if (i3 > i4) {
            throw Pd2.A01("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
        }
        ppr.A00 = i3;
        PPR.A05(ppr);
        return i4;
    }

    public long A0O() {
        return this instanceof PPS ? PPS.A03((PPS) this) : PPR.A03((PPR) this);
    }

    public long A0P() {
        return this instanceof PPS ? PPS.A04((PPS) this) : PPR.A04((PPR) this);
    }

    public long A0Q() {
        return this instanceof PPS ? PPS.A03((PPS) this) : PPR.A03((PPR) this);
    }

    public long A0R() {
        return this instanceof PPS ? AbstractC50865Og0.A0H(PPS.A04((PPS) this)) : AbstractC50865Og0.A0H(PPR.A04((PPR) this));
    }

    public long A0S() {
        return this instanceof PPS ? PPS.A04((PPS) this) : PPR.A04((PPR) this);
    }

    public RKR A0T() throws Pd2 {
        if (this instanceof PPR) {
            PPR ppr = (PPR) this;
            int iA01 = PPR.A01(ppr);
            if (iA01 > 0) {
                int i = ppr.A02;
                int i2 = ppr.A03;
                if (iA01 > i - i2) {
                    throw Pd2.A01("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
                }
                PPP pppA01 = RKR.A01(ppr.A05, i2, iA01);
                ppr.A03 += iA01;
                return pppA01;
            }
            if (iA01 != 0) {
                throw Pd2.A01("CodedInputStream encountered an embedded string or message which claimed to have negative size.");
            }
        } else {
            PPS pps = (PPS) this;
            int iA012 = PPS.A01(pps);
            int i3 = pps.A00;
            int i4 = pps.A03;
            if (iA012 <= i3 - i4 && iA012 > 0) {
                PPP pppA012 = RKR.A01(pps.A06, i4, iA012);
                pps.A03 += iA012;
                return pppA012;
            }
            if (iA012 != 0) {
                byte[] bArrA0B = PPS.A0B(pps, iA012);
                if (bArrA0B != null) {
                    return RKR.A01(bArrA0B, 0, bArrA0B.length);
                }
                int i5 = pps.A03;
                int i6 = pps.A00;
                int i7 = i6 - i5;
                pps.A04 += i6;
                pps.A03 = 0;
                pps.A00 = 0;
                ArrayList arrayListA05 = PPS.A05(pps, iA012 - i7);
                byte[] bArr = new byte[iA012];
                System.arraycopy(pps.A06, i5, bArr, 0, i7);
                Iterator it = arrayListA05.iterator();
                while (it.hasNext()) {
                    byte[] bArr2 = (byte[]) it.next();
                    int length = bArr2.length;
                    System.arraycopy(bArr2, 0, bArr, i7, length);
                    i7 += length;
                }
                return new PPP(bArr);
            }
        }
        return RKR.A00;
    }

    public String A0U() throws Pd2 {
        String strA0v;
        if (!(this instanceof PPS)) {
            PPR ppr = (PPR) this;
            int iA01 = PPR.A01(ppr);
            if (iA01 <= 0) {
                if (iA01 != 0) {
                    throw Pd2.A01("CodedInputStream encountered an embedded string or message which claimed to have negative size.");
                }
                return "";
            }
            int i = ppr.A02;
            int i2 = ppr.A03;
            if (iA01 > i - i2) {
                throw Pd2.A01("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
            }
            String strA0v2 = AbstractC50863Ofy.A0v(AbstractC53353QDj.A04, ppr.A05, i2, iA01);
            ppr.A03 += iA01;
            return strA0v2;
        }
        PPS pps = (PPS) this;
        int iA012 = PPS.A01(pps);
        if (iA012 > 0) {
            int i3 = pps.A00;
            int i4 = pps.A03;
            if (iA012 <= i3 - i4) {
                strA0v = AbstractC50863Ofy.A0v(AbstractC53353QDj.A04, pps.A06, i4, iA012);
            }
            pps.A03 += iA012;
            return strA0v;
        }
        if (iA012 == 0) {
            return "";
        }
        if (iA012 > pps.A00) {
            return new String(PPS.A0A(pps, iA012), AbstractC53353QDj.A04);
        }
        PPS.A08(pps, iA012);
        strA0v = AbstractC50863Ofy.A0v(AbstractC53353QDj.A04, pps.A06, pps.A03, iA012);
        pps.A03 += iA012;
        return strA0v;
    }

    public String A0V() throws Pd2 {
        byte[] bArrA0A;
        if (!(this instanceof PPS)) {
            PPR ppr = (PPR) this;
            int iA01 = PPR.A01(ppr);
            if (iA01 <= 0) {
                if (iA01 != 0) {
                    throw Pd2.A01("CodedInputStream encountered an embedded string or message which claimed to have negative size.");
                }
                return "";
            }
            int i = ppr.A02;
            int i2 = ppr.A03;
            if (iA01 > i - i2) {
                throw Pd2.A01("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
            }
            String strA02 = AbstractC53647QUr.A00.A02(ppr.A05, i2, iA01);
            ppr.A03 += iA01;
            return strA02;
        }
        PPS pps = (PPS) this;
        int iA012 = PPS.A01(pps);
        int i3 = pps.A03;
        int i4 = pps.A00;
        if (iA012 <= i4 - i3 && iA012 > 0) {
            bArrA0A = pps.A06;
            pps.A03 = i3 + iA012;
        } else {
            if (iA012 == 0) {
                return "";
            }
            i3 = 0;
            if (iA012 <= i4) {
                PPS.A08(pps, iA012);
                bArrA0A = pps.A06;
                pps.A03 = iA012;
            } else {
                bArrA0A = PPS.A0A(pps, iA012);
            }
        }
        return AbstractC53647QUr.A00.A02(bArrA0A, i3, iA012);
    }

    public void A0W() throws Pd2 {
        if (this instanceof PPR) {
            if (((PPR) this).A01 != 0) {
                throw Pd2.A01("Protocol message end-group tag did not match expected tag.");
            }
        } else if (((PPS) this).A02 != 0) {
            throw Pd2.A01("Protocol message end-group tag did not match expected tag.");
        }
    }

    public boolean A0X() {
        if (this instanceof PPR) {
            PPR ppr = (PPR) this;
            return AnonymousClass001.A1P(ppr.A03, ppr.A02);
        }
        PPS pps = (PPS) this;
        return pps.A03 == pps.A00 && !PPS.A09(pps, 1);
    }

    public boolean A0Y() {
        return this instanceof PPS ? AnonymousClass001.A1N((PPS.A04((PPS) this) > 0L ? 1 : (PPS.A04((PPS) this) == 0L ? 0 : -1))) : AnonymousClass001.A1N((PPR.A04((PPR) this) > 0L ? 1 : (PPR.A04((PPR) this) == 0L ? 0 : -1)));
    }
}
