package p000X;

/* loaded from: classes8.dex */
public final class KXV implements Runnable {
    public static final String __redex_internal_original_name = "FDSListCell$AbstractBuilder$onBuild$lambda$3$$inlined$tracePoint$2";
    public final /* synthetic */ I1F A00;
    public final /* synthetic */ C40334JAd A01;
    public final /* synthetic */ C41797Jnk A02;
    public final /* synthetic */ C03G A03;

    public KXV(I1F i1f, C40334JAd c40334JAd, C41797Jnk c41797Jnk, C03G c03g) {
        this.A02 = c41797Jnk;
        this.A03 = c03g;
        this.A00 = i1f;
        this.A01 = c40334JAd;
    }

    @Override // java.lang.Runnable
    public final void run() {
        try {
            C41797Jnk c41797Jnk = this.A02;
            AbstractC36438HSt.A1M(c41797Jnk, "render_headline_text_addon");
            AbstractC36438HSt.A1K(c41797Jnk, null, "render_headline_text_addon", this.A03);
        } catch (Throwable th) {
            AbstractC36438HSt.A1L(this.A02, "render_headline_text_addon");
            throw th;
        }
    }
}
