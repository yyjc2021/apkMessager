package p000X;

/* renamed from: X.KYf, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class RunnableC43109KYf implements Runnable {
    public static final String __redex_internal_original_name = "JavaFDSText$Builder$onBuild$lambda$17$$inlined$tracePoint$9";
    public final /* synthetic */ float A00;
    public final /* synthetic */ C41797Jnk A01;
    public final /* synthetic */ I14 A02;
    public final /* synthetic */ C2IM A03;
    public final /* synthetic */ C03G A04;

    public RunnableC43109KYf(C41797Jnk c41797Jnk, I14 i14, C2IM c2im, C03G c03g, float f) {
        this.A01 = c41797Jnk;
        this.A04 = c03g;
        this.A02 = i14;
        this.A03 = c2im;
        this.A00 = f;
    }

    @Override // java.lang.Runnable
    public final void run() {
        try {
            C41797Jnk c41797Jnk = this.A01;
            AbstractC36438HSt.A1M(c41797Jnk, "fds_text_apply_line_height");
            C03G c03g = this.A04;
            C2IM c2im = this.A03;
            c2im.A2a(this.A00);
            AbstractC36438HSt.A1K(c41797Jnk, c2im, "fds_text_apply_line_height", c03g);
        } catch (Throwable th) {
            AbstractC36438HSt.A1L(this.A01, "fds_text_apply_line_height");
            throw th;
        }
    }
}
