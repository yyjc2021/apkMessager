package p000X;

/* loaded from: classes9.dex */
public final class O7X implements Runnable {
    public static final String __redex_internal_original_name = "BugReportSender$5";
    public final /* synthetic */ N19 A00;

    public O7X(N19 n19) {
        this.A00 = n19;
    }

    @Override // java.lang.Runnable
    public void run() {
        ECF.A10(this.A00.A0G).A02(new C152387Av("failed to finalize bug report"));
    }
}
