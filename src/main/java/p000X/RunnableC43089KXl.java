package p000X;

/* renamed from: X.KXl, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class RunnableC43089KXl implements Runnable {
    public static final String __redex_internal_original_name = "JavaFDSText$Builder$onBuild$lambda$17$$inlined$tracePoint$2";
    public final /* synthetic */ float A00;
    public final /* synthetic */ C41797Jnk A01;
    public final /* synthetic */ I14 A02;
    public final /* synthetic */ C03G A03;

    public RunnableC43089KXl(C41797Jnk c41797Jnk, I14 i14, C03G c03g, float f) {
        this.A01 = c41797Jnk;
        this.A03 = c03g;
        this.A02 = i14;
        this.A00 = f;
    }

    @Override // java.lang.Runnable
    public final void run() {
        try {
            C41797Jnk c41797Jnk = this.A01;
            AbstractC36438HSt.A1M(c41797Jnk, "fds_text_size_to_pixels");
            AbstractC36438HSt.A1K(c41797Jnk, Integer.valueOf(this.A02.A09.A02(this.A00)), "fds_text_size_to_pixels", this.A03);
        } catch (Throwable th) {
            AbstractC36438HSt.A1L(this.A01, "fds_text_size_to_pixels");
            throw th;
        }
    }
}
