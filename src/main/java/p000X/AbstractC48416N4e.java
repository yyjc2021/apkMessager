package p000X;

/* renamed from: X.N4e, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public abstract class AbstractC48416N4e {
    public static final BSQ A00(C48213Mw2 c48213Mw2) {
        C24750yX.A0G(c48213Mw2, 0);
        BSQ bsq = c48213Mw2.A02.A01;
        if (bsq == null) {
            return null;
        }
        String str = bsq.A00;
        if (str != null) {
            bsq = new BSQ(AbstractC47056Mba.A00(str), bsq.A01, bsq.A03, bsq.A04, bsq.A02, 0);
        }
        c48213Mw2.A02.A01 = bsq;
        return bsq;
    }

    public static final void A01(C48213Mw2 c48213Mw2) {
        C24750yX.A0G(c48213Mw2, 0);
        String strA0e = C18O.A0e();
        C08540Fu c08540FuA0E = C05A.A0E();
        C18O.A1P(strA0e, 1, c08540FuA0E);
        C24750yX.A0G(c08540FuA0E, 10);
        C46100LqB c46100LqB = new C46100LqB();
        c46100LqB.A06 = strA0e;
        c46100LqB.A07 = null;
        c46100LqB.A01 = null;
        c46100LqB.A03 = null;
        c46100LqB.A02 = null;
        c46100LqB.A00 = null;
        c46100LqB.A09 = c08540FuA0E;
        c46100LqB.A04 = null;
        c46100LqB.A05 = null;
        c46100LqB.A08 = c08540FuA0E;
        c46100LqB.A0A = false;
        c48213Mw2.A02 = c46100LqB;
    }
}
