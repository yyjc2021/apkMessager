package p000X;

import java.util.concurrent.Callable;

/* renamed from: X.OEv */
/* loaded from: classes9.dex */
public final class RunnableC50161OEv implements Runnable {
    public static final String __redex_internal_original_name = "InstantGamePaymentsQueryHelper$consumePurchase$1";
    public final /* synthetic */ C45I A00;
    public final /* synthetic */ MUZ A01;
    public final /* synthetic */ N0L A02;
    public final /* synthetic */ Callable A03;

    public RunnableC50161OEv(C45I c45i, MUZ muz, N0L n0l, Callable callable) {
        this.A01 = muz;
        this.A03 = callable;
        this.A00 = c45i;
        this.A02 = n0l;
    }

    @Override // java.lang.Runnable
    public final void run() {
        if (ECH.A0d(this.A01.A03).A08(this.A00, "quicksilver_consume_purchase_mutation", this.A03)) {
            return;
        }
        N0L n0l = this.A02;
        C48407N3n c48407N3n = n0l.A01;
        c48407N3n.A03.get();
        c48407N3n.A07.C4g(n0l.A02, "Existing request pending", C0RG.A0j, "PENDING_REQUEST");
    }
}
