package p000X;

import java.io.IOException;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* renamed from: X.OmF, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C51187OmF {
    public int A00;
    public int A01 = 0;
    public int A02;
    public final AbstractC51189OmH A03;

    public C51187OmF(AbstractC51189OmH input) {
        Charset charset = AbstractC53355QDl.A04;
        this.A03 = input;
        input.A01 = this;
    }

    public static int A00(AbstractC51189OmH abstractC51189OmH) throws Pd4 {
        int iA0M = abstractC51189OmH.A0M();
        A06(iA0M);
        return abstractC51189OmH.A0F() + iA0M;
    }

    public static int A01(AbstractC51189OmH abstractC51189OmH) {
        return abstractC51189OmH.A0F() + abstractC51189OmH.A0M();
    }

    public static AbstractC51189OmH A02(C51187OmF c51187OmF) throws Pa2 {
        A08(c51187OmF, 1);
        return c51187OmF.A03;
    }

    public static AbstractC51189OmH A03(C51187OmF c51187OmF) throws Pa2 {
        A08(c51187OmF, 5);
        return c51187OmF.A03;
    }

    public static Object A04(C51187OmF c51187OmF, C51185OmD c51185OmD, EnumC52207Pfw enumC52207Pfw, Class cls) throws Pd4 {
        int iA0G;
        switch (QCK.A00[enumC52207Pfw.ordinal()]) {
            case 1:
                A07(c51187OmF, 0);
                return Boolean.valueOf(c51187OmF.A03.A0Z());
            case 2:
                return c51187OmF.A0C();
            case 3:
                return Double.valueOf(A02(c51187OmF).A0D());
            case 4:
                A07(c51187OmF, 0);
                iA0G = c51187OmF.A03.A0G();
                break;
            case 5:
                return Integer.valueOf(A03(c51187OmF).A0H());
            case 6:
                return Long.valueOf(A02(c51187OmF).A0O());
            case 7:
                return Float.valueOf(A03(c51187OmF).A0E());
            case 8:
                A07(c51187OmF, 0);
                iA0G = c51187OmF.A03.A0I();
                break;
            case 9:
                A07(c51187OmF, 0);
                return Long.valueOf(c51187OmF.A03.A0P());
            case 10:
                A08(c51187OmF, 2);
                InterfaceC55989Rtq interfaceC55989RtqA00 = C51182Om8.A02.A00(cls);
                AbstractC51181Om7 abstractC51181Om7BlI = interfaceC55989RtqA00.BlI();
                A0A(c51187OmF, c51185OmD, interfaceC55989RtqA00, abstractC51181Om7BlI);
                interfaceC55989RtqA00.Bi4(abstractC51181Om7BlI);
                return abstractC51181Om7BlI;
            case 11:
                return Integer.valueOf(A03(c51187OmF).A0J());
            case 12:
                return Long.valueOf(A02(c51187OmF).A0Q());
            case 13:
                A08(c51187OmF, 0);
                return Integer.valueOf(c51187OmF.A03.A0K());
            case 14:
                A08(c51187OmF, 0);
                return Long.valueOf(c51187OmF.A03.A0R());
            case 15:
                A07(c51187OmF, 2);
                return c51187OmF.A03.A0U();
            case 16:
                A08(c51187OmF, 0);
                return Integer.valueOf(c51187OmF.A03.A0M());
            case 17:
                A07(c51187OmF, 0);
                return Long.valueOf(c51187OmF.A03.A0S());
            default:
                throw AnonymousClass001.A0L("unsupported field type.");
        }
        return Integer.valueOf(iA0G);
    }

    private void A05(int expectedPosition) throws Pd4 {
        if (this.A03.A0F() != expectedPosition) {
            throw Pd4.A01("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
        }
    }

    public static void A06(int bytes) throws Pd4 {
        if ((bytes & 3) != 0) {
            throw Pd4.A01("Failed to parse the message.");
        }
    }

    public static void A07(C51187OmF c51187OmF, int i) throws Pa2 {
        if ((c51187OmF.A02 & 7) != i) {
            A08(c51187OmF, i);
        }
    }

    public static void A08(C51187OmF c51187OmF, int i) throws Pa2 {
        if ((c51187OmF.A02 & 7) != i) {
            throw Pd4.A00();
        }
    }

    public static void A09(C51187OmF c51187OmF, C51185OmD c51185OmD, InterfaceC55989Rtq interfaceC55989Rtq, Object obj) {
        int i = c51187OmF.A00;
        c51187OmF.A00 = ((c51187OmF.A02 >>> 3) << 3) | 4;
        try {
            interfaceC55989Rtq.Bk4(c51187OmF, c51185OmD, obj);
            if (c51187OmF.A02 == c51187OmF.A00) {
            } else {
                throw Pd4.A01("Failed to parse the message.");
            }
        } finally {
            c51187OmF.A00 = i;
        }
    }

    public static void A0A(C51187OmF c51187OmF, C51185OmD c51185OmD, InterfaceC55989Rtq interfaceC55989Rtq, Object obj) throws Pd4 {
        AbstractC51189OmH abstractC51189OmH = c51187OmF.A03;
        int iA0M = abstractC51189OmH.A0M();
        int i = abstractC51189OmH.A00;
        if (i >= 100) {
            throw Pd4.A01("Protocol message had too many levels of nesting.  May be malicious.  Use setRecursionLimit() to increase the recursion depth limit.");
        }
        int iA0N = abstractC51189OmH.A0N(iA0M);
        abstractC51189OmH.A00 = i + 1;
        interfaceC55989Rtq.Bk4(c51187OmF, c51185OmD, obj);
        abstractC51189OmH.A0W(0);
        abstractC51189OmH.A00--;
        abstractC51189OmH.A0X(iA0N);
    }

    public int A0B() throws Pd4 {
        int iA0L = this.A01;
        if (iA0L != 0) {
            this.A02 = iA0L;
            this.A01 = 0;
        } else {
            iA0L = this.A03.A0L();
            this.A02 = iA0L;
            if (iA0L == 0) {
                return Integer.MAX_VALUE;
            }
        }
        if (iA0L != this.A00) {
            return iA0L >>> 3;
        }
        return Integer.MAX_VALUE;
    }

    public AbstractC51192OmL A0C() throws IOException {
        byte[] bArr;
        A07(this, 2);
        AbstractC51189OmH abstractC51189OmH = this.A03;
        if (abstractC51189OmH instanceof C51186OmE) {
            C51186OmE c51186OmE = (C51186OmE) abstractC51189OmH;
            int iA01 = C51186OmE.A01(c51186OmE);
            if (iA01 > 0) {
                int i = c51186OmE.A02;
                int i2 = c51186OmE.A03;
                if (iA01 > i - i2) {
                    throw Pd4.A01("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
                }
                C51193OmM c51193OmMA01 = AbstractC51192OmL.A01(c51186OmE.A06, i2, iA01);
                c51186OmE.A03 += iA01;
                return c51193OmMA01;
            }
            if (iA01 != 0) {
                throw Pd4.A01("CodedInputStream encountered an embedded string or message which claimed to have negative size.");
            }
        } else if (abstractC51189OmH instanceof PTP) {
            PTP ptp = (PTP) abstractC51189OmH;
            int iA012 = PTP.A01(ptp);
            if (iA012 > 0) {
                long j = ptp.A02;
                long j2 = ptp.A03;
                if (iA012 > ((int) (j - j2))) {
                    throw Pd4.A01("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
                }
                bArr = new byte[iA012];
                long j3 = iA012;
                C51188OmG.A02.A0I(bArr, j2, j3);
                ptp.A03 += j3;
                return new C51193OmM(bArr);
            }
            if (iA012 != 0) {
                throw Pd4.A01("CodedInputStream encountered an embedded string or message which claimed to have negative size.");
            }
        } else {
            PTQ ptq = (PTQ) abstractC51189OmH;
            int iA013 = PTQ.A01(ptq);
            int i3 = ptq.A00;
            int i4 = ptq.A03;
            if (iA013 <= i3 - i4 && iA013 > 0) {
                C51193OmM c51193OmMA012 = AbstractC51192OmL.A01(ptq.A06, i4, iA013);
                ptq.A03 += iA013;
                return c51193OmMA012;
            }
            if (iA013 != 0) {
                if (iA013 < 0) {
                    throw Pd4.A01("CodedInputStream encountered an embedded string or message which claimed to have negative size.");
                }
                byte[] bArrA0C = PTQ.A0C(ptq, iA013);
                if (bArrA0C != null) {
                    return AbstractC51192OmL.A01(bArrA0C, 0, bArrA0C.length);
                }
                int i5 = ptq.A03;
                int i6 = ptq.A00;
                int i7 = i6 - i5;
                ptq.A04 += i6;
                ptq.A03 = 0;
                ptq.A00 = 0;
                ArrayList arrayListA05 = PTQ.A05(ptq, iA013 - i7);
                bArr = new byte[iA013];
                System.arraycopy(ptq.A06, i5, bArr, 0, i7);
                Iterator it = arrayListA05.iterator();
                while (it.hasNext()) {
                    byte[] bArr2 = (byte[]) it.next();
                    int length = bArr2.length;
                    System.arraycopy(bArr2, 0, bArr, i7, length);
                    i7 += length;
                }
                return new C51193OmM(bArr);
            }
        }
        return AbstractC51192OmL.A00;
    }

    public void A0D(List target) throws Pd4 {
        int iA0L;
        int i = this.A02 & 7;
        if (i != 0) {
            if (i != 2) {
                throw Pd4.A00();
            }
            AbstractC51189OmH abstractC51189OmH = this.A03;
            int iA01 = A01(abstractC51189OmH);
            do {
                target.add(Boolean.valueOf(abstractC51189OmH.A0Z()));
            } while (abstractC51189OmH.A0F() < iA01);
            A05(iA01);
            return;
        }
        do {
            AbstractC51189OmH abstractC51189OmH2 = this.A03;
            target.add(Boolean.valueOf(abstractC51189OmH2.A0Z()));
            if (abstractC51189OmH2.A0Y()) {
                return;
            } else {
                iA0L = abstractC51189OmH2.A0L();
            }
        } while (iA0L == this.A02);
        this.A01 = iA0L;
    }

    public void A0E(List target) throws Pd4 {
        int iA0L;
        int i = this.A02 & 7;
        if (i == 1) {
            do {
                AbstractC51189OmH abstractC51189OmH = this.A03;
                target.add(Double.valueOf(abstractC51189OmH.A0D()));
                if (abstractC51189OmH.A0Y()) {
                    return;
                } else {
                    iA0L = abstractC51189OmH.A0L();
                }
            } while (iA0L == this.A02);
            this.A01 = iA0L;
            return;
        }
        if (i != 2) {
            throw Pd4.A00();
        }
        AbstractC51189OmH abstractC51189OmH2 = this.A03;
        int iA0M = abstractC51189OmH2.A0M();
        if ((iA0M & 7) != 0) {
            throw Pd4.A01("Failed to parse the message.");
        }
        int iA0F = abstractC51189OmH2.A0F() + iA0M;
        do {
            target.add(Double.valueOf(abstractC51189OmH2.A0D()));
        } while (abstractC51189OmH2.A0F() < iA0F);
    }

    public void A0F(List target) throws Pd4 {
        int iA0L;
        int iA01;
        if (!(target instanceof PTL)) {
            int i = this.A02 & 7;
            if (i != 0) {
                if (i == 2) {
                    AbstractC51189OmH abstractC51189OmH = this.A03;
                    iA01 = A01(abstractC51189OmH);
                    do {
                        C18N.A1S(target, abstractC51189OmH.A0G());
                    } while (abstractC51189OmH.A0F() < iA01);
                    A05(iA01);
                    return;
                }
                throw Pd4.A00();
            }
            do {
                AbstractC51189OmH abstractC51189OmH2 = this.A03;
                C18N.A1S(target, abstractC51189OmH2.A0G());
                if (abstractC51189OmH2.A0Y()) {
                    return;
                } else {
                    iA0L = abstractC51189OmH2.A0L();
                }
            } while (iA0L == this.A02);
            this.A01 = iA0L;
        }
        PTL ptl = (PTL) target;
        int i2 = this.A02 & 7;
        if (i2 != 0) {
            if (i2 == 2) {
                AbstractC51189OmH abstractC51189OmH3 = this.A03;
                iA01 = A01(abstractC51189OmH3);
                do {
                    ptl.A02(abstractC51189OmH3.A0G());
                } while (abstractC51189OmH3.A0F() < iA01);
                A05(iA01);
                return;
            }
            throw Pd4.A00();
        }
        do {
            AbstractC51189OmH abstractC51189OmH4 = this.A03;
            ptl.A02(abstractC51189OmH4.A0G());
            if (abstractC51189OmH4.A0Y()) {
                return;
            } else {
                iA0L = abstractC51189OmH4.A0L();
            }
        } while (iA0L == this.A02);
        this.A01 = iA0L;
    }

    public void A0G(List target) throws Pd4 {
        int iA0L;
        if (!(target instanceof PTL)) {
            int i = this.A02 & 7;
            if (i == 2) {
                AbstractC51189OmH abstractC51189OmH = this.A03;
                int iA00 = A00(abstractC51189OmH);
                do {
                    C18N.A1S(target, abstractC51189OmH.A0H());
                } while (abstractC51189OmH.A0F() < iA00);
                return;
            }
            if (i == 5) {
                do {
                    AbstractC51189OmH abstractC51189OmH2 = this.A03;
                    C18N.A1S(target, abstractC51189OmH2.A0H());
                    if (abstractC51189OmH2.A0Y()) {
                        return;
                    } else {
                        iA0L = abstractC51189OmH2.A0L();
                    }
                } while (iA0L == this.A02);
                this.A01 = iA0L;
                return;
            }
            throw Pd4.A00();
        }
        PTL ptl = (PTL) target;
        int i2 = this.A02 & 7;
        if (i2 == 2) {
            AbstractC51189OmH abstractC51189OmH3 = this.A03;
            int iA002 = A00(abstractC51189OmH3);
            do {
                ptl.A02(abstractC51189OmH3.A0H());
            } while (abstractC51189OmH3.A0F() < iA002);
            return;
        }
        if (i2 == 5) {
            do {
                AbstractC51189OmH abstractC51189OmH4 = this.A03;
                ptl.A02(abstractC51189OmH4.A0H());
                if (abstractC51189OmH4.A0Y()) {
                    return;
                } else {
                    iA0L = abstractC51189OmH4.A0L();
                }
            } while (iA0L == this.A02);
            this.A01 = iA0L;
            return;
        }
        throw Pd4.A00();
    }

    public void A0H(List target) throws Pd4 {
        int iA0L;
        int i = this.A02 & 7;
        if (i == 1) {
            do {
                AbstractC51189OmH abstractC51189OmH = this.A03;
                AbstractC50863Ofy.A1E(abstractC51189OmH.A0O(), target);
                if (abstractC51189OmH.A0Y()) {
                    return;
                } else {
                    iA0L = abstractC51189OmH.A0L();
                }
            } while (iA0L == this.A02);
            this.A01 = iA0L;
            return;
        }
        if (i != 2) {
            throw Pd4.A00();
        }
        AbstractC51189OmH abstractC51189OmH2 = this.A03;
        int iA0M = abstractC51189OmH2.A0M();
        if ((iA0M & 7) != 0) {
            throw Pd4.A01("Failed to parse the message.");
        }
        int iA0F = abstractC51189OmH2.A0F() + iA0M;
        do {
            AbstractC50863Ofy.A1E(abstractC51189OmH2.A0O(), target);
        } while (abstractC51189OmH2.A0F() < iA0F);
    }

    public void A0I(List target) throws Pd4 {
        int iA0L;
        int i = this.A02 & 7;
        if (i == 2) {
            AbstractC51189OmH abstractC51189OmH = this.A03;
            int iA00 = A00(abstractC51189OmH);
            do {
                target.add(Float.valueOf(abstractC51189OmH.A0E()));
            } while (abstractC51189OmH.A0F() < iA00);
            return;
        }
        if (i != 5) {
            throw Pd4.A00();
        }
        do {
            AbstractC51189OmH abstractC51189OmH2 = this.A03;
            target.add(Float.valueOf(abstractC51189OmH2.A0E()));
            if (abstractC51189OmH2.A0Y()) {
                return;
            } else {
                iA0L = abstractC51189OmH2.A0L();
            }
        } while (iA0L == this.A02);
        this.A01 = iA0L;
    }

    public void A0J(List target) throws Pd4 {
        int iA0L;
        int iA01;
        if (!(target instanceof PTL)) {
            int i = this.A02 & 7;
            if (i != 0) {
                if (i == 2) {
                    AbstractC51189OmH abstractC51189OmH = this.A03;
                    iA01 = A01(abstractC51189OmH);
                    do {
                        C18N.A1S(target, abstractC51189OmH.A0I());
                    } while (abstractC51189OmH.A0F() < iA01);
                    A05(iA01);
                    return;
                }
                throw Pd4.A00();
            }
            do {
                AbstractC51189OmH abstractC51189OmH2 = this.A03;
                C18N.A1S(target, abstractC51189OmH2.A0I());
                if (abstractC51189OmH2.A0Y()) {
                    return;
                } else {
                    iA0L = abstractC51189OmH2.A0L();
                }
            } while (iA0L == this.A02);
            this.A01 = iA0L;
        }
        PTL ptl = (PTL) target;
        int i2 = this.A02 & 7;
        if (i2 != 0) {
            if (i2 == 2) {
                AbstractC51189OmH abstractC51189OmH3 = this.A03;
                iA01 = A01(abstractC51189OmH3);
                do {
                    ptl.A02(abstractC51189OmH3.A0I());
                } while (abstractC51189OmH3.A0F() < iA01);
                A05(iA01);
                return;
            }
            throw Pd4.A00();
        }
        do {
            AbstractC51189OmH abstractC51189OmH4 = this.A03;
            ptl.A02(abstractC51189OmH4.A0I());
            if (abstractC51189OmH4.A0Y()) {
                return;
            } else {
                iA0L = abstractC51189OmH4.A0L();
            }
        } while (iA0L == this.A02);
        this.A01 = iA0L;
    }

    public void A0K(List target) throws Pd4 {
        int iA0L;
        int i = this.A02 & 7;
        if (i != 0) {
            if (i != 2) {
                throw Pd4.A00();
            }
            AbstractC51189OmH abstractC51189OmH = this.A03;
            int iA01 = A01(abstractC51189OmH);
            do {
                AbstractC50863Ofy.A1E(abstractC51189OmH.A0P(), target);
            } while (abstractC51189OmH.A0F() < iA01);
            A05(iA01);
            return;
        }
        do {
            AbstractC51189OmH abstractC51189OmH2 = this.A03;
            AbstractC50863Ofy.A1E(abstractC51189OmH2.A0P(), target);
            if (abstractC51189OmH2.A0Y()) {
                return;
            } else {
                iA0L = abstractC51189OmH2.A0L();
            }
        } while (iA0L == this.A02);
        this.A01 = iA0L;
    }

    public void A0L(List target) throws Pd4 {
        int iA0L;
        if (!(target instanceof PTL)) {
            int i = this.A02 & 7;
            if (i == 2) {
                AbstractC51189OmH abstractC51189OmH = this.A03;
                int iA00 = A00(abstractC51189OmH);
                do {
                    C18N.A1S(target, abstractC51189OmH.A0J());
                } while (abstractC51189OmH.A0F() < iA00);
                return;
            }
            if (i == 5) {
                do {
                    AbstractC51189OmH abstractC51189OmH2 = this.A03;
                    C18N.A1S(target, abstractC51189OmH2.A0J());
                    if (abstractC51189OmH2.A0Y()) {
                        return;
                    } else {
                        iA0L = abstractC51189OmH2.A0L();
                    }
                } while (iA0L == this.A02);
                this.A01 = iA0L;
                return;
            }
            throw Pd4.A00();
        }
        PTL ptl = (PTL) target;
        int i2 = this.A02 & 7;
        if (i2 == 2) {
            AbstractC51189OmH abstractC51189OmH3 = this.A03;
            int iA002 = A00(abstractC51189OmH3);
            do {
                ptl.A02(abstractC51189OmH3.A0J());
            } while (abstractC51189OmH3.A0F() < iA002);
            return;
        }
        if (i2 == 5) {
            do {
                AbstractC51189OmH abstractC51189OmH4 = this.A03;
                ptl.A02(abstractC51189OmH4.A0J());
                if (abstractC51189OmH4.A0Y()) {
                    return;
                } else {
                    iA0L = abstractC51189OmH4.A0L();
                }
            } while (iA0L == this.A02);
            this.A01 = iA0L;
            return;
        }
        throw Pd4.A00();
    }

    public void A0M(List target) throws Pd4 {
        int iA0L;
        int i = this.A02 & 7;
        if (i == 1) {
            do {
                AbstractC51189OmH abstractC51189OmH = this.A03;
                AbstractC50863Ofy.A1E(abstractC51189OmH.A0Q(), target);
                if (abstractC51189OmH.A0Y()) {
                    return;
                } else {
                    iA0L = abstractC51189OmH.A0L();
                }
            } while (iA0L == this.A02);
            this.A01 = iA0L;
            return;
        }
        if (i != 2) {
            throw Pd4.A00();
        }
        AbstractC51189OmH abstractC51189OmH2 = this.A03;
        int iA0M = abstractC51189OmH2.A0M();
        if ((iA0M & 7) != 0) {
            throw Pd4.A01("Failed to parse the message.");
        }
        int iA0F = abstractC51189OmH2.A0F() + iA0M;
        do {
            AbstractC50863Ofy.A1E(abstractC51189OmH2.A0Q(), target);
        } while (abstractC51189OmH2.A0F() < iA0F);
    }

    public void A0N(List target) throws Pd4 {
        int iA0L;
        int iA01;
        if (!(target instanceof PTL)) {
            int i = this.A02 & 7;
            if (i != 0) {
                if (i == 2) {
                    AbstractC51189OmH abstractC51189OmH = this.A03;
                    iA01 = A01(abstractC51189OmH);
                    do {
                        C18N.A1S(target, abstractC51189OmH.A0K());
                    } while (abstractC51189OmH.A0F() < iA01);
                    A05(iA01);
                    return;
                }
                throw Pd4.A00();
            }
            do {
                AbstractC51189OmH abstractC51189OmH2 = this.A03;
                C18N.A1S(target, abstractC51189OmH2.A0K());
                if (abstractC51189OmH2.A0Y()) {
                    return;
                } else {
                    iA0L = abstractC51189OmH2.A0L();
                }
            } while (iA0L == this.A02);
            this.A01 = iA0L;
        }
        PTL ptl = (PTL) target;
        int i2 = this.A02 & 7;
        if (i2 != 0) {
            if (i2 == 2) {
                AbstractC51189OmH abstractC51189OmH3 = this.A03;
                iA01 = A01(abstractC51189OmH3);
                do {
                    ptl.A02(abstractC51189OmH3.A0K());
                } while (abstractC51189OmH3.A0F() < iA01);
                A05(iA01);
                return;
            }
            throw Pd4.A00();
        }
        do {
            AbstractC51189OmH abstractC51189OmH4 = this.A03;
            ptl.A02(abstractC51189OmH4.A0K());
            if (abstractC51189OmH4.A0Y()) {
                return;
            } else {
                iA0L = abstractC51189OmH4.A0L();
            }
        } while (iA0L == this.A02);
        this.A01 = iA0L;
    }

    public void A0O(List target) throws Pd4 {
        int iA0L;
        int i = this.A02 & 7;
        if (i != 0) {
            if (i != 2) {
                throw Pd4.A00();
            }
            AbstractC51189OmH abstractC51189OmH = this.A03;
            int iA01 = A01(abstractC51189OmH);
            do {
                AbstractC50863Ofy.A1E(abstractC51189OmH.A0R(), target);
            } while (abstractC51189OmH.A0F() < iA01);
            A05(iA01);
            return;
        }
        do {
            AbstractC51189OmH abstractC51189OmH2 = this.A03;
            AbstractC50863Ofy.A1E(abstractC51189OmH2.A0R(), target);
            if (abstractC51189OmH2.A0Y()) {
                return;
            } else {
                iA0L = abstractC51189OmH2.A0L();
            }
        } while (iA0L == this.A02);
        this.A01 = iA0L;
    }

    public void A0P(List target) throws Pd4 {
        int iA0L;
        int iA01;
        if (!(target instanceof PTL)) {
            int i = this.A02 & 7;
            if (i != 0) {
                if (i == 2) {
                    AbstractC51189OmH abstractC51189OmH = this.A03;
                    iA01 = A01(abstractC51189OmH);
                    do {
                        C18N.A1S(target, abstractC51189OmH.A0M());
                    } while (abstractC51189OmH.A0F() < iA01);
                    A05(iA01);
                    return;
                }
                throw Pd4.A00();
            }
            do {
                AbstractC51189OmH abstractC51189OmH2 = this.A03;
                C18N.A1S(target, abstractC51189OmH2.A0M());
                if (abstractC51189OmH2.A0Y()) {
                    return;
                } else {
                    iA0L = abstractC51189OmH2.A0L();
                }
            } while (iA0L == this.A02);
            this.A01 = iA0L;
        }
        PTL ptl = (PTL) target;
        int i2 = this.A02 & 7;
        if (i2 != 0) {
            if (i2 == 2) {
                AbstractC51189OmH abstractC51189OmH3 = this.A03;
                iA01 = A01(abstractC51189OmH3);
                do {
                    ptl.A02(abstractC51189OmH3.A0M());
                } while (abstractC51189OmH3.A0F() < iA01);
                A05(iA01);
                return;
            }
            throw Pd4.A00();
        }
        do {
            AbstractC51189OmH abstractC51189OmH4 = this.A03;
            ptl.A02(abstractC51189OmH4.A0M());
            if (abstractC51189OmH4.A0Y()) {
                return;
            } else {
                iA0L = abstractC51189OmH4.A0L();
            }
        } while (iA0L == this.A02);
        this.A01 = iA0L;
    }

    public void A0Q(List target) throws Pd4 {
        int iA0L;
        int i = this.A02 & 7;
        if (i != 0) {
            if (i != 2) {
                throw Pd4.A00();
            }
            AbstractC51189OmH abstractC51189OmH = this.A03;
            int iA01 = A01(abstractC51189OmH);
            do {
                AbstractC50863Ofy.A1E(abstractC51189OmH.A0S(), target);
            } while (abstractC51189OmH.A0F() < iA01);
            A05(iA01);
            return;
        }
        do {
            AbstractC51189OmH abstractC51189OmH2 = this.A03;
            AbstractC50863Ofy.A1E(abstractC51189OmH2.A0S(), target);
            if (abstractC51189OmH2.A0Y()) {
                return;
            } else {
                iA0L = abstractC51189OmH2.A0L();
            }
        } while (iA0L == this.A02);
        this.A01 = iA0L;
    }
}
