package p000X;

import android.app.Service;

/* renamed from: X.Tsj */
/* loaded from: classes11.dex */
public final /* synthetic */ class RunnableC59576Tsj implements Runnable {
    public static final String __redex_internal_original_name = "zzcr";
    public int A00;
    public C56681SRk A01;
    public TMD A02;

    @Override // java.lang.Runnable
    public final void run() {
        TMD tmd = this.A02;
        int i = this.A00;
        C56681SRk c56681SRk = this.A01;
        if (((Service) ((U8r) tmd.A00)).stopSelfResult(i)) {
            TVA.A0F(c56681SRk, "Local AnalyticsService processed last dispatch request", 2);
        }
    }
}
