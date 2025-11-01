package p000X;

/* renamed from: X.TvU */
/* loaded from: classes11.dex */
public final class RunnableC59683TvU implements Runnable {
    public static final String __redex_internal_original_name = "ConnectionControllerImpl$6";
    public final /* synthetic */ TeX A00;
    public final /* synthetic */ C4LW A01;
    public final /* synthetic */ Throwable A02;

    public RunnableC59683TvU(TeX teX, C4LW c4lw, Throwable th) {
        this.A00 = teX;
        this.A01 = c4lw;
        this.A02 = th;
    }

    @Override // java.lang.Runnable
    public void run() {
        this.A01.onFailure(this.A02);
    }
}
