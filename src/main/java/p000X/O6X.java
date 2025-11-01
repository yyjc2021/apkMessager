package p000X;

/* loaded from: classes9.dex */
public final /* synthetic */ class O6X implements Runnable {
    public static final String __redex_internal_original_name = "zzq";
    public /* synthetic */ C48736NPk A00;
    public /* synthetic */ NEj A01;

    @Override // java.lang.Runnable
    public final void run() {
        C48736NPk c48736NPk = this.A00;
        NEj nEj = this.A01;
        if (c48736NPk.A0L.A01 != null) {
            c48736NPk.A0L.A01.CNS(nEj, null);
        } else {
            NQ8.A0A("BillingClient", "No valid listener is set in BroadcastManager");
        }
    }
}
