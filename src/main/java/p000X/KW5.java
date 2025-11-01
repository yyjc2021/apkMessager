package p000X;

/* loaded from: classes8.dex */
public final class KW5 implements Runnable {
    public static final String __redex_internal_original_name = "FDSListCell$AbstractBuilder$content$lambda$14$$inlined$tracePoint$2";
    public final /* synthetic */ C40334JAd A00;
    public final /* synthetic */ C41797Jnk A01;
    public final /* synthetic */ C03G A02;

    public KW5(C40334JAd c40334JAd, C41797Jnk c41797Jnk, C03G c03g) {
        this.A01 = c41797Jnk;
        this.A02 = c03g;
        this.A00 = c40334JAd;
    }

    @Override // java.lang.Runnable
    public final void run() {
        try {
            C41797Jnk c41797Jnk = this.A01;
            AbstractC36438HSt.A1M(c41797Jnk, "render_content_additional_bottom_addon");
            AbstractC36438HSt.A1K(c41797Jnk, null, "render_content_additional_bottom_addon", this.A02);
        } catch (Throwable th) {
            AbstractC36438HSt.A1L(this.A01, "render_content_additional_bottom_addon");
            throw th;
        }
    }
}
