package p000X;

/* renamed from: X.OBo, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public final class RunnableC50076OBo implements Runnable {
    public static final String __redex_internal_original_name = "MediaTranscoderExecutorManager$1$1";
    public final /* synthetic */ ThreadFactoryC50215OHa A00;
    public final /* synthetic */ Runnable A01;

    public RunnableC50076OBo(ThreadFactoryC50215OHa threadFactoryC50215OHa, Runnable runnable) {
        this.A00 = threadFactoryC50215OHa;
        this.A01 = runnable;
    }

    @Override // java.lang.Runnable
    public void run() {
        try {
            AbstractC13400bm.A00(-5, 2073422617);
        } catch (IllegalArgumentException | SecurityException unused) {
        }
        this.A01.run();
    }
}
