package p000X;

import java.util.List;

/* renamed from: X.QmG, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C54019QmG {
    public int A00;
    public int A01;
    public int A02;
    public QSU A03;

    public static int A00(QSU qsu) {
        return qsu.A0F() + qsu.A0M();
    }

    private void A01(int expectedPosition) throws Pd2 {
        if (this.A03.A0F() != expectedPosition) {
            throw Pd2.A01("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
        }
    }

    public static void A02(C54019QmG c54019QmG, int i) throws C51970PQf {
        if ((c54019QmG.A02 & 7) != i) {
            throw Pd2.A00();
        }
    }

    public static void A03(C54019QmG c54019QmG, C53853QhN c53853QhN, InterfaceC55997Rtz interfaceC55997Rtz, Object obj) {
        int i = c54019QmG.A00;
        c54019QmG.A00 = ((c54019QmG.A02 >>> 3) << 3) | 4;
        try {
            interfaceC55997Rtz.Bk0(c54019QmG, c53853QhN, obj);
            if (c54019QmG.A02 == c54019QmG.A00) {
            } else {
                throw Pd2.A01("Failed to parse the message.");
            }
        } finally {
            c54019QmG.A00 = i;
        }
    }

    public static void A04(C54019QmG c54019QmG, C53853QhN c53853QhN, InterfaceC55997Rtz interfaceC55997Rtz, Object obj) throws Pd2 {
        QSU qsu = c54019QmG.A03;
        int iA0M = qsu.A0M();
        int i = qsu.A00;
        if (i >= 100) {
            throw Pd2.A01("Protocol message had too many levels of nesting.  May be malicious.  Use CodedInputStream.setRecursionLimit() to increase the depth limit.");
        }
        int iA0N = qsu.A0N(iA0M);
        qsu.A00 = i + 1;
        interfaceC55997Rtz.Bk0(c54019QmG, c53853QhN, obj);
        qsu.A0W();
        qsu.A00--;
        if (qsu instanceof PPS) {
            PPS pps = (PPS) qsu;
            pps.A01 = iA0N;
            PPS.A07(pps);
        } else {
            PPR ppr = (PPR) qsu;
            ppr.A00 = iA0N;
            PPR.A05(ppr);
        }
    }

    public void A05(List target) throws Pd2 {
        int iA0L;
        int i = this.A02 & 7;
        if (i != 0) {
            if (i != 2) {
                throw Pd2.A00();
            }
            QSU qsu = this.A03;
            int iA00 = A00(qsu);
            do {
                target.add(Boolean.valueOf(qsu.A0Y()));
            } while (qsu.A0F() < iA00);
            A01(iA00);
            return;
        }
        do {
            QSU qsu2 = this.A03;
            target.add(Boolean.valueOf(qsu2.A0Y()));
            if (qsu2.A0X()) {
                return;
            } else {
                iA0L = qsu2.A0L();
            }
        } while (iA0L == this.A02);
        this.A01 = iA0L;
    }

    public void A06(List target) throws Pd2 {
        int iA0L;
        int i = this.A02 & 7;
        if (i == 1) {
            do {
                QSU qsu = this.A03;
                target.add(Double.valueOf(qsu.A0D()));
                if (qsu.A0X()) {
                    return;
                } else {
                    iA0L = qsu.A0L();
                }
            } while (iA0L == this.A02);
            this.A01 = iA0L;
            return;
        }
        if (i != 2) {
            throw Pd2.A00();
        }
        QSU qsu2 = this.A03;
        int iA0M = qsu2.A0M();
        if ((iA0M & 7) != 0) {
            throw Pd2.A01("Failed to parse the message.");
        }
        int iA0F = qsu2.A0F() + iA0M;
        do {
            target.add(Double.valueOf(qsu2.A0D()));
        } while (qsu2.A0F() < iA0F);
    }

    public void A07(List target) throws Pd2 {
        int iA0L;
        int i = this.A02 & 7;
        if (i != 0) {
            if (i != 2) {
                throw Pd2.A00();
            }
            QSU qsu = this.A03;
            int iA00 = A00(qsu);
            do {
                C18N.A1S(target, qsu.A0G());
            } while (qsu.A0F() < iA00);
            A01(iA00);
            return;
        }
        do {
            QSU qsu2 = this.A03;
            C18N.A1S(target, qsu2.A0G());
            if (qsu2.A0X()) {
                return;
            } else {
                iA0L = qsu2.A0L();
            }
        } while (iA0L == this.A02);
        this.A01 = iA0L;
    }

    public void A08(List target) throws Pd2 {
        int iA0L;
        int i = this.A02 & 7;
        if (i == 2) {
            QSU qsu = this.A03;
            int iA0M = qsu.A0M();
            if ((iA0M & 3) != 0) {
                throw Pd2.A01("Failed to parse the message.");
            }
            int iA0F = qsu.A0F() + iA0M;
            do {
                C18N.A1S(target, qsu.A0H());
            } while (qsu.A0F() < iA0F);
            return;
        }
        if (i != 5) {
            throw Pd2.A00();
        }
        do {
            QSU qsu2 = this.A03;
            C18N.A1S(target, qsu2.A0H());
            if (qsu2.A0X()) {
                return;
            } else {
                iA0L = qsu2.A0L();
            }
        } while (iA0L == this.A02);
        this.A01 = iA0L;
    }

    public void A09(List target) throws Pd2 {
        int iA0L;
        int i = this.A02 & 7;
        if (i == 1) {
            do {
                QSU qsu = this.A03;
                AbstractC50863Ofy.A1E(qsu.A0O(), target);
                if (qsu.A0X()) {
                    return;
                } else {
                    iA0L = qsu.A0L();
                }
            } while (iA0L == this.A02);
            this.A01 = iA0L;
            return;
        }
        if (i != 2) {
            throw Pd2.A00();
        }
        QSU qsu2 = this.A03;
        int iA0M = qsu2.A0M();
        if ((iA0M & 7) != 0) {
            throw Pd2.A01("Failed to parse the message.");
        }
        int iA0F = qsu2.A0F() + iA0M;
        do {
            AbstractC50863Ofy.A1E(qsu2.A0O(), target);
        } while (qsu2.A0F() < iA0F);
    }

    public void A0A(List target) throws Pd2 {
        int iA0L;
        int i = this.A02 & 7;
        if (i == 2) {
            QSU qsu = this.A03;
            int iA0M = qsu.A0M();
            if ((iA0M & 3) != 0) {
                throw Pd2.A01("Failed to parse the message.");
            }
            int iA0F = qsu.A0F() + iA0M;
            do {
                target.add(Float.valueOf(qsu.A0E()));
            } while (qsu.A0F() < iA0F);
            return;
        }
        if (i != 5) {
            throw Pd2.A00();
        }
        do {
            QSU qsu2 = this.A03;
            target.add(Float.valueOf(qsu2.A0E()));
            if (qsu2.A0X()) {
                return;
            } else {
                iA0L = qsu2.A0L();
            }
        } while (iA0L == this.A02);
        this.A01 = iA0L;
    }

    public void A0B(List target) throws Pd2 {
        int iA0L;
        int i = this.A02 & 7;
        if (i != 0) {
            if (i != 2) {
                throw Pd2.A00();
            }
            QSU qsu = this.A03;
            int iA00 = A00(qsu);
            do {
                C18N.A1S(target, qsu.A0I());
            } while (qsu.A0F() < iA00);
            A01(iA00);
            return;
        }
        do {
            QSU qsu2 = this.A03;
            C18N.A1S(target, qsu2.A0I());
            if (qsu2.A0X()) {
                return;
            } else {
                iA0L = qsu2.A0L();
            }
        } while (iA0L == this.A02);
        this.A01 = iA0L;
    }

    public void A0C(List target) throws Pd2 {
        int iA0L;
        int i = this.A02 & 7;
        if (i != 0) {
            if (i != 2) {
                throw Pd2.A00();
            }
            QSU qsu = this.A03;
            int iA00 = A00(qsu);
            do {
                AbstractC50863Ofy.A1E(qsu.A0P(), target);
            } while (qsu.A0F() < iA00);
            A01(iA00);
            return;
        }
        do {
            QSU qsu2 = this.A03;
            AbstractC50863Ofy.A1E(qsu2.A0P(), target);
            if (qsu2.A0X()) {
                return;
            } else {
                iA0L = qsu2.A0L();
            }
        } while (iA0L == this.A02);
        this.A01 = iA0L;
    }

    public void A0D(List target) throws Pd2 {
        int iA0L;
        int i = this.A02 & 7;
        if (i == 2) {
            QSU qsu = this.A03;
            int iA0M = qsu.A0M();
            if ((iA0M & 3) != 0) {
                throw Pd2.A01("Failed to parse the message.");
            }
            int iA0F = qsu.A0F() + iA0M;
            do {
                C18N.A1S(target, qsu.A0J());
            } while (qsu.A0F() < iA0F);
            return;
        }
        if (i != 5) {
            throw Pd2.A00();
        }
        do {
            QSU qsu2 = this.A03;
            C18N.A1S(target, qsu2.A0J());
            if (qsu2.A0X()) {
                return;
            } else {
                iA0L = qsu2.A0L();
            }
        } while (iA0L == this.A02);
        this.A01 = iA0L;
    }

    public void A0E(List target) throws Pd2 {
        int iA0L;
        int i = this.A02 & 7;
        if (i == 1) {
            do {
                QSU qsu = this.A03;
                AbstractC50863Ofy.A1E(qsu.A0Q(), target);
                if (qsu.A0X()) {
                    return;
                } else {
                    iA0L = qsu.A0L();
                }
            } while (iA0L == this.A02);
            this.A01 = iA0L;
            return;
        }
        if (i != 2) {
            throw Pd2.A00();
        }
        QSU qsu2 = this.A03;
        int iA0M = qsu2.A0M();
        if ((iA0M & 7) != 0) {
            throw Pd2.A01("Failed to parse the message.");
        }
        int iA0F = qsu2.A0F() + iA0M;
        do {
            AbstractC50863Ofy.A1E(qsu2.A0Q(), target);
        } while (qsu2.A0F() < iA0F);
    }

    public void A0F(List target) throws Pd2 {
        int iA0L;
        int i = this.A02 & 7;
        if (i != 0) {
            if (i != 2) {
                throw Pd2.A00();
            }
            QSU qsu = this.A03;
            int iA00 = A00(qsu);
            do {
                C18N.A1S(target, qsu.A0K());
            } while (qsu.A0F() < iA00);
            A01(iA00);
            return;
        }
        do {
            QSU qsu2 = this.A03;
            C18N.A1S(target, qsu2.A0K());
            if (qsu2.A0X()) {
                return;
            } else {
                iA0L = qsu2.A0L();
            }
        } while (iA0L == this.A02);
        this.A01 = iA0L;
    }

    public void A0G(List target) throws Pd2 {
        int iA0L;
        int i = this.A02 & 7;
        if (i != 0) {
            if (i != 2) {
                throw Pd2.A00();
            }
            QSU qsu = this.A03;
            int iA00 = A00(qsu);
            do {
                AbstractC50863Ofy.A1E(qsu.A0R(), target);
            } while (qsu.A0F() < iA00);
            A01(iA00);
            return;
        }
        do {
            QSU qsu2 = this.A03;
            AbstractC50863Ofy.A1E(qsu2.A0R(), target);
            if (qsu2.A0X()) {
                return;
            } else {
                iA0L = qsu2.A0L();
            }
        } while (iA0L == this.A02);
        this.A01 = iA0L;
    }

    public void A0H(List target) throws Pd2 {
        int iA0L;
        int i = this.A02 & 7;
        if (i != 0) {
            if (i != 2) {
                throw Pd2.A00();
            }
            QSU qsu = this.A03;
            int iA00 = A00(qsu);
            do {
                C18N.A1S(target, qsu.A0M());
            } while (qsu.A0F() < iA00);
            A01(iA00);
            return;
        }
        do {
            QSU qsu2 = this.A03;
            C18N.A1S(target, qsu2.A0M());
            if (qsu2.A0X()) {
                return;
            } else {
                iA0L = qsu2.A0L();
            }
        } while (iA0L == this.A02);
        this.A01 = iA0L;
    }

    public void A0I(List target) throws Pd2 {
        int iA0L;
        int i = this.A02 & 7;
        if (i != 0) {
            if (i != 2) {
                throw Pd2.A00();
            }
            QSU qsu = this.A03;
            int iA00 = A00(qsu);
            do {
                AbstractC50863Ofy.A1E(qsu.A0S(), target);
            } while (qsu.A0F() < iA00);
            A01(iA00);
            return;
        }
        do {
            QSU qsu2 = this.A03;
            AbstractC50863Ofy.A1E(qsu2.A0S(), target);
            if (qsu2.A0X()) {
                return;
            } else {
                iA0L = qsu2.A0L();
            }
        } while (iA0L == this.A02);
        this.A01 = iA0L;
    }
}
