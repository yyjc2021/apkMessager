package p000X;

/* renamed from: X.Tvk, reason: case insensitive filesystem */
/* loaded from: classes11.dex */
public final /* synthetic */ class RunnableC59698Tvk implements Runnable {
    public static final String __redex_internal_original_name = "DirectInstallAgentManagerBase$$ExternalSyntheticLambda1";
    public final /* synthetic */ int A00;
    public final /* synthetic */ AbstractC58451TGp A01;
    public final /* synthetic */ SUG A02;

    public /* synthetic */ RunnableC59698Tvk(AbstractC58451TGp abstractC58451TGp, SUG sug, int i) {
        this.A01 = abstractC58451TGp;
        this.A02 = sug;
        this.A00 = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.A01.A04(this.A02, SUS.A06, "FAILED_INSTALL", String.valueOf(this.A00));
    }
}
