package p000X;

/* renamed from: X.OBe, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public final class RunnableC50066OBe implements Runnable {
    public static final String __redex_internal_original_name = "TigonStreamUploadExecutorPool$1$1";
    public final /* synthetic */ ThreadFactoryC50216OHb A00;
    public final /* synthetic */ Runnable A01;

    public RunnableC50066OBe(ThreadFactoryC50216OHb threadFactoryC50216OHb, Runnable runnable) {
        this.A00 = threadFactoryC50216OHb;
        this.A01 = runnable;
    }

    @Override // java.lang.Runnable
    public void run() {
        try {
            AbstractC13400bm.A00(this.A00.A01, 895605524);
        } catch (IllegalArgumentException | SecurityException unused) {
        }
        this.A01.run();
    }
}
