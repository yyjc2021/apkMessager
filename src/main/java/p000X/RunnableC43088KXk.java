package p000X;

/* renamed from: X.KXk, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class RunnableC43088KXk implements Runnable {
    public static final String __redex_internal_original_name = "JavaFDSText$Builder$onBuild$lambda$17$$inlined$tracePoint$13";
    public final /* synthetic */ C41797Jnk A00;
    public final /* synthetic */ I14 A01;
    public final /* synthetic */ C2IM A02;
    public final /* synthetic */ C03G A03;

    public RunnableC43088KXk(C41797Jnk c41797Jnk, I14 i14, C2IM c2im, C03G c03g) {
        this.A00 = c41797Jnk;
        this.A03 = c03g;
        this.A01 = i14;
        this.A02 = c2im;
    }

    @Override // java.lang.Runnable
    public final void run() {
        try {
            C41797Jnk c41797Jnk = this.A00;
            AbstractC36438HSt.A1M(c41797Jnk, "fds_text_apply_background");
            AbstractC36438HSt.A1K(c41797Jnk, null, "fds_text_apply_background", this.A03);
        } catch (Throwable th) {
            AbstractC36438HSt.A1L(this.A00, "fds_text_apply_background");
            throw th;
        }
    }
}
