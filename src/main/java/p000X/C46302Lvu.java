package p000X;

/* renamed from: X.Lvu */
/* loaded from: classes9.dex */
public final class C46302Lvu extends AbstractRunnableC50869Og6 {
    public static final String __redex_internal_original_name = "TigonNetworkSessionListenerManager$6$1";
    public final /* synthetic */ long A00;
    public final /* synthetic */ long A01;
    public final /* synthetic */ C49435NoC A02;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C46302Lvu(C49435NoC c49435NoC, long j, long j2) {
        super("TigonNetworkSessionListenerManager.UploadProgress");
        this.A02 = c49435NoC;
        this.A00 = j;
        this.A01 = j2;
    }

    @Override // java.lang.Runnable
    public void run() {
        C02M.A05("HTTP.handleDataTask.callback", 1255172211);
        C49435NoC c49435NoC = this.A02;
        c49435NoC.A04.updateDataTaskUploadProgress(c49435NoC.A05, this.A00, this.A01, c49435NoC.A01);
        C02M.A00(-1374882100);
    }
}
