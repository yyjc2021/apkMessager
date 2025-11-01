package p000X;

import android.os.SystemClock;

/* loaded from: classes9.dex */
public final class NLO {
    public final C0M4 A00 = AbstractC93744aC.A0F();
    public final C0M4 A01 = AbstractC44811L6q.A0F();
    public final String A02 = C18O.A0e();

    public static final NLO A00() {
        return new NLO();
    }

    public static void A01(long j, long j2, String str) {
        C62112rg c62112rgA0A = C18O.A0A(AbstractC93754aD.A0K(), "fos_headwind_side_effects_result");
        if (c62112rgA0A.isSampled()) {
            c62112rgA0A.A6X(AbstractC76793hO.A00(16), Long.valueOf(j2));
            c62112rgA0A.A6X("carrier_id", Long.valueOf(j));
            c62112rgA0A.A7f("extra", str);
            c62112rgA0A.Beo();
        }
    }

    public void A02(String str) {
        String strBGI = C18N.A0Q(this.A00).BGI(C18N.A0T(C28991He.A13), "");
        C62112rg c62112rgA0A = C18O.A0A(AbstractC93754aD.A0K(), "fos_headwind_loganon");
        if (c62112rgA0A.isSampled()) {
            c62112rgA0A.A7f("log", str);
            AbstractC93734aB.A1L(c62112rgA0A, this.A02);
            c62112rgA0A.A6X(AbstractC93724aA.A00(133), Long.valueOf(SystemClock.elapsedRealtime()));
            c62112rgA0A.A7f("dogfood_id", strBGI);
            c62112rgA0A.A7f("device_id", AbstractC44812L6r.A12(this.A01));
            c62112rgA0A.Beo();
        }
    }
}
