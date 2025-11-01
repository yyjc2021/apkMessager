package p000X;

/* loaded from: classes9.dex */
public final class OCF implements Runnable {
    public static final String __redex_internal_original_name = "QuicksilverWebviewLoggingManager$logAndScheduleHearbeat$1";
    public final /* synthetic */ int A00;
    public final /* synthetic */ C46952MXu A01;

    public OCF(C46952MXu c46952MXu, int i) {
        this.A01 = c46952MXu;
        this.A00 = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.A01.A00(this.A00);
    }
}
