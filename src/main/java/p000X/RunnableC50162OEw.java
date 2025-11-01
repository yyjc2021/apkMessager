package p000X;

import java.util.concurrent.Callable;

/* renamed from: X.OEw */
/* loaded from: classes9.dex */
public final class RunnableC50162OEw implements Runnable {
    public static final String __redex_internal_original_name = "InstantGamePaymentsQueryHelper$fetchCatalog$1";
    public final /* synthetic */ C45I A00;
    public final /* synthetic */ MUZ A01;
    public final /* synthetic */ C48353Mzr A02;
    public final /* synthetic */ Callable A03;

    public RunnableC50162OEw(C45I c45i, MUZ muz, C48353Mzr c48353Mzr, Callable callable) {
        this.A01 = muz;
        this.A03 = callable;
        this.A00 = c45i;
        this.A02 = c48353Mzr;
    }

    @Override // java.lang.Runnable
    public final void run() {
        "ONE_TIME_PAYMENT".equals("SUBSCRIBABLE");
        if (ECH.A0d(this.A01.A03).A08(this.A00, "quicksilver_fetch_catalog_query", this.A03)) {
            return;
        }
        C48353Mzr c48353Mzr = this.A02;
        c48353Mzr.A01.A07.C4g(c48353Mzr.A02, "Existing request pending", C0RG.A01, "PENDING_REQUEST");
    }
}
