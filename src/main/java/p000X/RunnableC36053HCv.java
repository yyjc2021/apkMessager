package p000X;

/* renamed from: X.HCv, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public final class RunnableC36053HCv implements Runnable {
    public static final String __redex_internal_original_name = "ExponentialBackoffRetryManager$1";
    public final /* synthetic */ C32970FgM A00;
    public final /* synthetic */ Runnable A01;

    public RunnableC36053HCv(C32970FgM c32970FgM, Runnable runnable) {
        this.A00 = c32970FgM;
        this.A01 = runnable;
    }

    @Override // java.lang.Runnable
    public void run() {
        C32970FgM c32970FgM = this.A00;
        this.A01.run();
        c32970FgM.A01 = null;
    }
}
