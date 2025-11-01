package p000X;

import java.util.List;

/* renamed from: X.QmH */
/* loaded from: classes10.dex */
public final class C54020QmH {
    public int A00;
    public int A01;
    public int A02;
    public C54071Qni A03;

    public static int A00(C54071Qni c54071Qni) {
        return (c54071Qni.A04 - c54071Qni.A05) + C54071Qni.A02(c54071Qni);
    }

    private void A01(int expectedPosition) throws Pd3 {
        if (C54071Qni.A00(this.A03) != expectedPosition) {
            throw Pd3.A01("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
        }
    }

    public static void A02(C54020QmH c54020QmH, int i) throws PTD {
        if ((c54020QmH.A02 & 7) != i) {
            throw Pd3.A00();
        }
    }

    public static void A03(C54020QmH c54020QmH, C53854QhO c53854QhO, InterfaceC55998Ru0 interfaceC55998Ru0, Object obj) {
        int i = c54020QmH.A00;
        c54020QmH.A00 = ((c54020QmH.A02 >>> 3) << 3) | 4;
        try {
            interfaceC55998Ru0.Bk2(c54020QmH, c53854QhO, obj);
            if (c54020QmH.A02 == c54020QmH.A00) {
            } else {
                throw Pd3.A01("Failed to parse the message.");
            }
        } finally {
            c54020QmH.A00 = i;
        }
    }

    public static void A04(C54020QmH c54020QmH, C53854QhO c53854QhO, InterfaceC55998Ru0 interfaceC55998Ru0, Object obj) throws Pd3 {
        C54071Qni c54071Qni = c54020QmH.A03;
        int iA02 = C54071Qni.A02(c54071Qni);
        int i = c54071Qni.A01;
        if (i >= 100) {
            throw Pd3.A01("Protocol message had too many levels of nesting.  May be malicious.  Use setRecursionLimit() to increase the recursion depth limit.");
        }
        int iA09 = c54071Qni.A09(iA02);
        c54071Qni.A01 = i + 1;
        interfaceC55998Ru0.Bk2(c54020QmH, c53854QhO, obj);
        if (c54071Qni.A02 != 0) {
            throw Pd3.A01("Protocol message end-group tag did not match expected tag.");
        }
        c54071Qni.A01--;
        c54071Qni.A00 = iA09;
        C54071Qni.A07(c54071Qni);
    }

    public RKS A05() throws Pd3 {
        A02(this, 2);
        C54071Qni c54071Qni = this.A03;
        int iA02 = C54071Qni.A02(c54071Qni);
        if (iA02 <= 0) {
            if (iA02 == 0) {
                return RKS.A00;
            }
            throw Pd3.A01("CodedInputStream encountered an embedded string or message which claimed to have negative size.");
        }
        int i = c54071Qni.A03;
        int i2 = c54071Qni.A04;
        if (iA02 > i - i2) {
            throw Pd3.A01("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
        }
        C51997PRm c51997PRmA01 = RKS.A01(c54071Qni.A07, i2, iA02);
        c54071Qni.A04 += iA02;
        return c51997PRmA01;
    }

    public String A06() throws Pd3 {
        A02(this, 2);
        C54071Qni c54071Qni = this.A03;
        int iA02 = C54071Qni.A02(c54071Qni);
        if (iA02 <= 0) {
            if (iA02 == 0) {
                return "";
            }
            throw Pd3.A01("CodedInputStream encountered an embedded string or message which claimed to have negative size.");
        }
        int i = c54071Qni.A03;
        int i2 = c54071Qni.A04;
        if (iA02 > i - i2) {
            throw Pd3.A01("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
        }
        String strA0v = AbstractC50863Ofy.A0v(AbstractC53354QDk.A04, c54071Qni.A07, i2, iA02);
        c54071Qni.A04 += iA02;
        return strA0v;
    }

    public String A07() throws Pd3 {
        A02(this, 2);
        C54071Qni c54071Qni = this.A03;
        int iA02 = C54071Qni.A02(c54071Qni);
        if (iA02 <= 0) {
            if (iA02 == 0) {
                return "";
            }
            throw Pd3.A01("CodedInputStream encountered an embedded string or message which claimed to have negative size.");
        }
        int i = c54071Qni.A03;
        int i2 = c54071Qni.A04;
        if (iA02 > i - i2) {
            throw Pd3.A01("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
        }
        String strA02 = AbstractC53649QUt.A00.A02(c54071Qni.A07, i2, iA02);
        c54071Qni.A04 += iA02;
        return strA02;
    }

    public void A08(List target) throws Pd3 {
        int iA08;
        int i = this.A02 & 7;
        if (i != 0) {
            if (i != 2) {
                throw Pd3.A00();
            }
            C54071Qni c54071Qni = this.A03;
            int iA00 = A00(c54071Qni);
            do {
                target.add(Boolean.valueOf(AnonymousClass001.A1N((C54071Qni.A05(c54071Qni) > 0L ? 1 : (C54071Qni.A05(c54071Qni) == 0L ? 0 : -1)))));
            } while (C54071Qni.A00(c54071Qni) < iA00);
            A01(iA00);
            return;
        }
        do {
            C54071Qni c54071Qni2 = this.A03;
            target.add(Boolean.valueOf(AnonymousClass001.A1N((C54071Qni.A05(c54071Qni2) > 0L ? 1 : (C54071Qni.A05(c54071Qni2) == 0L ? 0 : -1)))));
            if (c54071Qni2.A0A()) {
                return;
            } else {
                iA08 = c54071Qni2.A08();
            }
        } while (iA08 == this.A02);
        this.A01 = iA08;
    }

    public void A09(List target) throws Pd3 {
        int iA08;
        int i = this.A02 & 7;
        if (i == 1) {
            do {
                C54071Qni c54071Qni = this.A03;
                target.add(Double.valueOf(Double.longBitsToDouble(C54071Qni.A04(c54071Qni))));
                if (c54071Qni.A0A()) {
                    return;
                } else {
                    iA08 = c54071Qni.A08();
                }
            } while (iA08 == this.A02);
            this.A01 = iA08;
            return;
        }
        if (i != 2) {
            throw Pd3.A00();
        }
        C54071Qni c54071Qni2 = this.A03;
        int iA02 = C54071Qni.A02(c54071Qni2);
        if ((iA02 & 7) != 0) {
            throw Pd3.A01("Failed to parse the message.");
        }
        int iA00 = C54071Qni.A00(c54071Qni2) + iA02;
        do {
            target.add(Double.valueOf(Double.longBitsToDouble(C54071Qni.A04(c54071Qni2))));
        } while (C54071Qni.A00(c54071Qni2) < iA00);
    }

    public void A0A(List target) throws Pd3 {
        int iA08;
        int i = this.A02 & 7;
        if (i != 0) {
            if (i != 2) {
                throw Pd3.A00();
            }
            C54071Qni c54071Qni = this.A03;
            int iA00 = A00(c54071Qni);
            do {
                C18N.A1S(target, C54071Qni.A02(c54071Qni));
            } while (C54071Qni.A00(c54071Qni) < iA00);
            A01(iA00);
            return;
        }
        do {
            C54071Qni c54071Qni2 = this.A03;
            C18N.A1S(target, C54071Qni.A02(c54071Qni2));
            if (c54071Qni2.A0A()) {
                return;
            } else {
                iA08 = c54071Qni2.A08();
            }
        } while (iA08 == this.A02);
        this.A01 = iA08;
    }

    public void A0B(List target) throws Pd3 {
        int iA08;
        int i = this.A02 & 7;
        if (i == 2) {
            C54071Qni c54071Qni = this.A03;
            int iA02 = C54071Qni.A02(c54071Qni);
            if ((iA02 & 3) != 0) {
                throw Pd3.A01("Failed to parse the message.");
            }
            int iA00 = C54071Qni.A00(c54071Qni) + iA02;
            do {
                C18N.A1S(target, C54071Qni.A01(c54071Qni));
            } while (C54071Qni.A00(c54071Qni) < iA00);
            return;
        }
        if (i != 5) {
            throw Pd3.A00();
        }
        do {
            C54071Qni c54071Qni2 = this.A03;
            C18N.A1S(target, C54071Qni.A01(c54071Qni2));
            if (c54071Qni2.A0A()) {
                return;
            } else {
                iA08 = c54071Qni2.A08();
            }
        } while (iA08 == this.A02);
        this.A01 = iA08;
    }

    public void A0C(List target) throws Pd3 {
        int iA08;
        int i = this.A02 & 7;
        if (i == 1) {
            do {
                C54071Qni c54071Qni = this.A03;
                AbstractC50863Ofy.A1E(C54071Qni.A04(c54071Qni), target);
                if (c54071Qni.A0A()) {
                    return;
                } else {
                    iA08 = c54071Qni.A08();
                }
            } while (iA08 == this.A02);
            this.A01 = iA08;
            return;
        }
        if (i != 2) {
            throw Pd3.A00();
        }
        C54071Qni c54071Qni2 = this.A03;
        int iA02 = C54071Qni.A02(c54071Qni2);
        if ((iA02 & 7) != 0) {
            throw Pd3.A01("Failed to parse the message.");
        }
        int iA00 = C54071Qni.A00(c54071Qni2) + iA02;
        do {
            AbstractC50863Ofy.A1E(C54071Qni.A04(c54071Qni2), target);
        } while (C54071Qni.A00(c54071Qni2) < iA00);
    }

    public void A0D(List target) throws Pd3 {
        int iA08;
        int i = this.A02 & 7;
        if (i == 2) {
            C54071Qni c54071Qni = this.A03;
            int iA02 = C54071Qni.A02(c54071Qni);
            if ((iA02 & 3) != 0) {
                throw Pd3.A01("Failed to parse the message.");
            }
            int iA00 = C54071Qni.A00(c54071Qni) + iA02;
            do {
                target.add(Float.valueOf(Float.intBitsToFloat(C54071Qni.A01(c54071Qni))));
            } while (C54071Qni.A00(c54071Qni) < iA00);
            return;
        }
        if (i != 5) {
            throw Pd3.A00();
        }
        do {
            C54071Qni c54071Qni2 = this.A03;
            target.add(Float.valueOf(Float.intBitsToFloat(C54071Qni.A01(c54071Qni2))));
            if (c54071Qni2.A0A()) {
                return;
            } else {
                iA08 = c54071Qni2.A08();
            }
        } while (iA08 == this.A02);
        this.A01 = iA08;
    }

    public void A0E(List target) throws Pd3 {
        int iA08;
        int i = this.A02 & 7;
        if (i != 0) {
            if (i != 2) {
                throw Pd3.A00();
            }
            C54071Qni c54071Qni = this.A03;
            int iA00 = A00(c54071Qni);
            do {
                C18N.A1S(target, C54071Qni.A02(c54071Qni));
            } while (C54071Qni.A00(c54071Qni) < iA00);
            A01(iA00);
            return;
        }
        do {
            C54071Qni c54071Qni2 = this.A03;
            C18N.A1S(target, C54071Qni.A02(c54071Qni2));
            if (c54071Qni2.A0A()) {
                return;
            } else {
                iA08 = c54071Qni2.A08();
            }
        } while (iA08 == this.A02);
        this.A01 = iA08;
    }

    public void A0F(List target) throws Pd3 {
        int iA08;
        int i = this.A02 & 7;
        if (i != 0) {
            if (i != 2) {
                throw Pd3.A00();
            }
            C54071Qni c54071Qni = this.A03;
            int iA00 = A00(c54071Qni);
            do {
                AbstractC50863Ofy.A1E(C54071Qni.A05(c54071Qni), target);
            } while (C54071Qni.A00(c54071Qni) < iA00);
            A01(iA00);
            return;
        }
        do {
            C54071Qni c54071Qni2 = this.A03;
            AbstractC50863Ofy.A1E(C54071Qni.A05(c54071Qni2), target);
            if (c54071Qni2.A0A()) {
                return;
            } else {
                iA08 = c54071Qni2.A08();
            }
        } while (iA08 == this.A02);
        this.A01 = iA08;
    }

    public void A0G(List target) throws Pd3 {
        int iA08;
        int i = this.A02 & 7;
        if (i == 2) {
            C54071Qni c54071Qni = this.A03;
            int iA02 = C54071Qni.A02(c54071Qni);
            if ((iA02 & 3) != 0) {
                throw Pd3.A01("Failed to parse the message.");
            }
            int iA00 = C54071Qni.A00(c54071Qni) + iA02;
            do {
                C18N.A1S(target, C54071Qni.A01(c54071Qni));
            } while (C54071Qni.A00(c54071Qni) < iA00);
            return;
        }
        if (i != 5) {
            throw Pd3.A00();
        }
        do {
            C54071Qni c54071Qni2 = this.A03;
            C18N.A1S(target, C54071Qni.A01(c54071Qni2));
            if (c54071Qni2.A0A()) {
                return;
            } else {
                iA08 = c54071Qni2.A08();
            }
        } while (iA08 == this.A02);
        this.A01 = iA08;
    }

    public void A0H(List target) throws Pd3 {
        int iA08;
        int i = this.A02 & 7;
        if (i == 1) {
            do {
                C54071Qni c54071Qni = this.A03;
                AbstractC50863Ofy.A1E(C54071Qni.A04(c54071Qni), target);
                if (c54071Qni.A0A()) {
                    return;
                } else {
                    iA08 = c54071Qni.A08();
                }
            } while (iA08 == this.A02);
            this.A01 = iA08;
            return;
        }
        if (i != 2) {
            throw Pd3.A00();
        }
        C54071Qni c54071Qni2 = this.A03;
        int iA02 = C54071Qni.A02(c54071Qni2);
        if ((iA02 & 7) != 0) {
            throw Pd3.A01("Failed to parse the message.");
        }
        int iA00 = C54071Qni.A00(c54071Qni2) + iA02;
        do {
            AbstractC50863Ofy.A1E(C54071Qni.A04(c54071Qni2), target);
        } while (C54071Qni.A00(c54071Qni2) < iA00);
    }

    public void A0I(List target) throws Pd3 {
        int iA08;
        int i = this.A02 & 7;
        if (i != 0) {
            if (i != 2) {
                throw Pd3.A00();
            }
            C54071Qni c54071Qni = this.A03;
            int iA00 = A00(c54071Qni);
            do {
                C18N.A1S(target, AbstractC50863Ofy.A05(C54071Qni.A02(c54071Qni)));
            } while (C54071Qni.A00(c54071Qni) < iA00);
            A01(iA00);
            return;
        }
        do {
            C54071Qni c54071Qni2 = this.A03;
            C18N.A1S(target, AbstractC50863Ofy.A05(C54071Qni.A02(c54071Qni2)));
            if (c54071Qni2.A0A()) {
                return;
            } else {
                iA08 = c54071Qni2.A08();
            }
        } while (iA08 == this.A02);
        this.A01 = iA08;
    }

    public void A0J(List target) throws Pd3 {
        int iA08;
        int i = this.A02 & 7;
        if (i != 0) {
            if (i != 2) {
                throw Pd3.A00();
            }
            C54071Qni c54071Qni = this.A03;
            int iA00 = A00(c54071Qni);
            do {
                AbstractC50863Ofy.A1E(AbstractC50865Og0.A0H(C54071Qni.A05(c54071Qni)), target);
            } while (C54071Qni.A00(c54071Qni) < iA00);
            A01(iA00);
            return;
        }
        do {
            C54071Qni c54071Qni2 = this.A03;
            AbstractC50863Ofy.A1E(AbstractC50865Og0.A0H(C54071Qni.A05(c54071Qni2)), target);
            if (c54071Qni2.A0A()) {
                return;
            } else {
                iA08 = c54071Qni2.A08();
            }
        } while (iA08 == this.A02);
        this.A01 = iA08;
    }

    public void A0K(List target) throws Pd3 {
        int iA08;
        int i = this.A02 & 7;
        if (i != 0) {
            if (i != 2) {
                throw Pd3.A00();
            }
            C54071Qni c54071Qni = this.A03;
            int iA00 = A00(c54071Qni);
            do {
                C18N.A1S(target, C54071Qni.A02(c54071Qni));
            } while (C54071Qni.A00(c54071Qni) < iA00);
            A01(iA00);
            return;
        }
        do {
            C54071Qni c54071Qni2 = this.A03;
            C18N.A1S(target, C54071Qni.A02(c54071Qni2));
            if (c54071Qni2.A0A()) {
                return;
            } else {
                iA08 = c54071Qni2.A08();
            }
        } while (iA08 == this.A02);
        this.A01 = iA08;
    }

    public void A0L(List target) throws Pd3 {
        int iA08;
        int i = this.A02 & 7;
        if (i != 0) {
            if (i != 2) {
                throw Pd3.A00();
            }
            C54071Qni c54071Qni = this.A03;
            int iA00 = A00(c54071Qni);
            do {
                AbstractC50863Ofy.A1E(C54071Qni.A05(c54071Qni), target);
            } while (C54071Qni.A00(c54071Qni) < iA00);
            A01(iA00);
            return;
        }
        do {
            C54071Qni c54071Qni2 = this.A03;
            AbstractC50863Ofy.A1E(C54071Qni.A05(c54071Qni2), target);
            if (c54071Qni2.A0A()) {
                return;
            } else {
                iA08 = c54071Qni2.A08();
            }
        } while (iA08 == this.A02);
        this.A01 = iA08;
    }
}
