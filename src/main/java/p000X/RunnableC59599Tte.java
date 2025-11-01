package p000X;

/* renamed from: X.Tte, reason: case insensitive filesystem */
/* loaded from: classes11.dex */
public final class RunnableC59599Tte implements Runnable {
    public static final String __redex_internal_original_name = "SamsungDirectInstallAgentManager$processStatusChange$1";
    public final /* synthetic */ SKI A00;

    public RunnableC59599Tte(SKI ski) {
        this.A00 = ski;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.A00.A04(null, SUS.A0C, "SUCCESS_INSTALL", null);
    }
}
