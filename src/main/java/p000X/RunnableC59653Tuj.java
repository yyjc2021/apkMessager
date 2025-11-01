package p000X;

/* renamed from: X.Tuj */
/* loaded from: classes11.dex */
public final class RunnableC59653Tuj implements Runnable {
    public static final String __redex_internal_original_name = "PostCompletableListener$2";
    public final /* synthetic */ C58785Tcd A00;
    public final /* synthetic */ Throwable A01;

    public RunnableC59653Tuj(C58785Tcd c58785Tcd, Throwable th) {
        this.A00 = c58785Tcd;
        this.A01 = th;
    }

    @Override // java.lang.Runnable
    public void run() {
        this.A00.A00.onError(this.A01);
    }
}
