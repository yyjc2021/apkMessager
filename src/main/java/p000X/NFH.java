package p000X;

import java.util.concurrent.atomic.AtomicBoolean;

/* loaded from: classes9.dex */
public final class NFH {
    public static final C28051Cd A05;
    public static final C28051Cd A06;
    public static final C28051Cd A07;
    public String A00;
    public final C0M4 A02 = AbstractC36436HSr.A0X();
    public final C0M4 A03 = AbstractC93744aC.A0F();
    public final C0M4 A01 = C271818c.A00(66262);
    public final AtomicBoolean A04 = AbstractC93744aC.A10();

    static {
        C28051Cd c28051CdA0S = C18N.A0S(AbstractC28041Cc.A00, "bigfoot_reporter");
        A07 = c28051CdA0S;
        A05 = C18N.A0S(c28051CdA0S, "last_measurement");
        A06 = C18N.A0S(c28051CdA0S, "last_measurement_day");
    }

    public void A00() {
        try {
            C28051Cd c28051Cd = A05;
            String str = this.A00;
            C28051Cd c28051CdA0S = str == null ? null : C18N.A0S(c28051Cd, str);
            C28051Cd c28051Cd2 = A06;
            String str2 = this.A00;
            C28051Cd c28051CdA0S2 = str2 == null ? null : C18N.A0S(c28051Cd2, str2);
            if (c28051CdA0S != null && c28051CdA0S2 != null) {
                C48c c48cA0V = C18P.A0V(this.A03);
                c48cA0V.CkB(c28051CdA0S, System.currentTimeMillis());
                c48cA0V.CkB(c28051CdA0S2, System.currentTimeMillis() / 86400000);
                c48cA0V.commit();
            }
        } finally {
            this.A04.set(false);
        }
    }
}
