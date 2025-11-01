package p000X;

import java.util.Iterator;
import redex.C$StoreFenceHelper;

/* loaded from: classes6.dex */
public final class D9k {
    public final C273418w A00;
    public final C28051Cd A01;
    public final Object A02;
    public final BQ5 A03;

    public D9k(BQ5 bq5, String str, String str2) {
        C24750yX.A0J(str2, bq5);
        this.A03 = bq5;
        this.A00 = C18N.A0L();
        this.A01 = C1DM.A7k.A06(str).A06(str2);
        this.A02 = new Object();
    }

    private final BQ1 A00(String str, int i, long j, long j2) {
        C4JC c4jcA06 = this.A01.A06("bucket").A06(str);
        C24750yX.A0C(c4jcA06);
        C28051Cd c28051CdA0K = C18O.A0K(c4jcA06, "tokens");
        C4JC c4jcA062 = this.A01.A06("bucket").A06(str);
        C24750yX.A0C(c4jcA062);
        C28051Cd c28051CdA0K2 = C18O.A0K(c4jcA062, "last_refill");
        C4JC c4jcA063 = this.A01.A06("bucket").A06(str);
        C24750yX.A0C(c4jcA063);
        C28051Cd c28051CdA0K3 = C18O.A0K(c4jcA063, "last_consumption");
        C0M4 c0m4 = this.A00.A00;
        int iAtr = C18N.A0R(c0m4).Atr(c28051CdA0K, i);
        long jAxM = C18N.A0R(c0m4).AxM(c28051CdA0K2, j2);
        long jA06 = C18O.A06(C18N.A0R(c0m4), c28051CdA0K3);
        long j3 = j2 - jAxM;
        if (j3 < j) {
            i = Math.min(((int) ((j3 / j) * i)) + iAtr, i);
        }
        if (i <= iAtr) {
            j2 = jAxM;
        }
        BQ1 bq1 = new BQ1();
        bq1.A00 = i;
        bq1.A02 = j2;
        bq1.A01 = jA06;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return bq1;
    }

    private final void A01(C48c c48c, String str, int i, long j, long j2) {
        long j3 = j2;
        BQ1 bq1A00 = A00(str, i, j, j3);
        int i2 = bq1A00.A00;
        int iMax = Math.max(0, i2 - 1);
        C4JC c4jcA06 = this.A01.A06("bucket").A06(str);
        C24750yX.A0C(c4jcA06);
        C28051Cd c28051CdA0K = C18O.A0K(c4jcA06, "tokens");
        C4JC c4jcA062 = this.A01.A06("bucket").A06(str);
        C24750yX.A0C(c4jcA062);
        C28051Cd c28051CdA0K2 = C18O.A0K(c4jcA062, "last_refill");
        C4JC c4jcA063 = this.A01.A06("bucket").A06(str);
        C24750yX.A0C(c4jcA063);
        C28051Cd c28051CdA0K3 = C18O.A0K(c4jcA063, "last_consumption");
        if (iMax >= i2) {
            j3 = bq1A00.A01;
        }
        c48c.Ck8(c28051CdA0K, iMax);
        c48c.CkB(c28051CdA0K2, bq1A00.A02);
        c48c.CkB(c28051CdA0K3, j3);
        this.A01.A01();
    }

    public static final boolean A02(D9k d9k) {
        long jCurrentTimeMillis = System.currentTimeMillis();
        C28051Cd c28051Cd = d9k.A01;
        C28051Cd c28051CdA0K = C18O.A0K(c28051Cd, "cooldown");
        C0M4 c0m4 = d9k.A00.A00;
        long j = 0;
        long jAxM = C18N.A0R(c0m4).AxM(c28051CdA0K, 0L);
        if (jCurrentTimeMillis < jAxM) {
            C48c c48cA0U = C18P.A0U(c0m4);
            Iterator itA0z = AbstractC22356AkH.A0z(new String[]{"DAY_KEY", "HOUR_KEY", "MINUTE_KEY"});
            while (itA0z.hasNext()) {
                String strA0h = AnonymousClass001.A0h(itA0z);
                C4JC c4jcA06 = d9k.A01.A06("bucket").A06(strA0h);
                C24750yX.A0C(c4jcA06);
                C28051Cd c28051CdA0K2 = C18O.A0K(c4jcA06, "tokens");
                C4JC c4jcA062 = d9k.A01.A06("bucket").A06(strA0h);
                C24750yX.A0C(c4jcA062);
                C28051Cd c28051CdA0K3 = C18O.A0K(c4jcA062, "last_refill");
                C4JC c4jcA063 = d9k.A01.A06("bucket").A06(strA0h);
                C24750yX.A0C(c4jcA063);
                C28051Cd c28051CdA0K4 = C18O.A0K(c4jcA063, "last_consumption");
                c48cA0U.Co4(c28051CdA0K2);
                c48cA0U.Co4(c28051CdA0K3);
                c48cA0U.Co4(c28051CdA0K4);
            }
            c48cA0U.Co4(C18O.A0K(c28051Cd, "cooldown"));
            c48cA0U.commit();
        } else {
            j = jAxM;
        }
        long j2 = jCurrentTimeMillis - j;
        BQ5 bq5 = d9k.A03;
        boolean z = false;
        if (j2 >= bq5.A03) {
            BQ1 bq1A00 = d9k.A00("DAY_KEY", bq5.A00, 86400000L, jCurrentTimeMillis);
            int i = bq5.A01;
            BQ1 bq1A002 = d9k.A00("HOUR_KEY", i, 3600000L, jCurrentTimeMillis);
            int i2 = bq5.A02;
            BQ1 bq1A003 = d9k.A00("MINUTE_KEY", i2, 60000L, jCurrentTimeMillis);
            if (bq1A00.A00 > 0 && ((i == 0 || bq1A002.A00 > 0) && (i2 == 0 || bq1A003.A00 > 0))) {
                z = true;
            }
        }
        c28051Cd.A01();
        return z;
    }

    public final boolean A03() {
        boolean z;
        synchronized (this.A02) {
            if (A02(this)) {
                long jCurrentTimeMillis = System.currentTimeMillis();
                C48c c48cA0A = C273418w.A0A(this.A00);
                BQ5 bq5 = this.A03;
                A01(c48cA0A, "DAY_KEY", bq5.A00, 86400000L, jCurrentTimeMillis);
                int i = bq5.A01;
                if (i > 0) {
                    A01(c48cA0A, "HOUR_KEY", i, 3600000L, jCurrentTimeMillis);
                }
                int i2 = bq5.A02;
                if (i2 > 0) {
                    A01(c48cA0A, "MINUTE_KEY", i2, 60000L, jCurrentTimeMillis);
                }
                C28051Cd c28051Cd = this.A01;
                c48cA0A.CkB(C18O.A0K(c28051Cd, "cooldown"), jCurrentTimeMillis);
                c48cA0A.commit();
                c48cA0A.commit();
                c28051Cd.A01();
                z = true;
            } else {
                z = false;
            }
        }
        return z;
    }
}
