package p000X;

import java.util.concurrent.ScheduledFuture;

/* renamed from: X.2m9, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C59292m9 {
    public C59282m8 A00;
    public final C0M4 A02 = new C271818c(16427);
    public ScheduledFuture A01 = null;
    public final Runnable A03 = new Runnable() { // from class: X.2mA
        public static final String __redex_internal_original_name = "UnknownStateTimer$$ExternalSyntheticLambda0";

        @Override // java.lang.Runnable
        public final void run() {
            C85613ym c85613ym;
            C59292m9 c59292m9 = this.A00;
            synchronized (c59292m9) {
                c59292m9.A01 = null;
            }
            C59282m8 c59282m8 = c59292m9.A00;
            if (c59282m8 != null) {
                if (((C57422hk) c59282m8.A02.get()).A02().equals("none") && (c85613ym = c59282m8.A0B) != null) {
                    c85613ym.A01();
                }
                if (((C1GO) c59282m8.A00.get()).A0J()) {
                    ((C41771sF) c59282m8.A01.get()).A0K(C1BN.A01(), "unknown_state_timeout");
                }
            }
        }
    };

    public C59292m9(C59282m8 c59282m8) {
        this.A00 = c59282m8;
    }
}
