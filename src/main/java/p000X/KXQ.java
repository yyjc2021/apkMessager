package p000X;

/* loaded from: classes8.dex */
public final class KXQ implements Runnable {
    public static final String __redex_internal_original_name = "FDSButton$AbstractBuilder$onBuild$$inlined$tracePoint$1";
    public final /* synthetic */ I1C A00;
    public final /* synthetic */ C40334JAd A01;
    public final /* synthetic */ C41797Jnk A02;
    public final /* synthetic */ C03G A03;

    public KXQ(I1C i1c, C40334JAd c40334JAd, C41797Jnk c41797Jnk, C03G c03g) {
        this.A02 = c41797Jnk;
        this.A03 = c03g;
        this.A01 = c40334JAd;
        this.A00 = i1c;
    }

    @Override // java.lang.Runnable
    public final void run() {
        try {
            C41797Jnk c41797Jnk = this.A02;
            AbstractC36438HSt.A1M(c41797Jnk, "render_text_color_calculation");
            C03G c03g = this.A03;
            C40334JAd c40334JAd = this.A01;
            I1C i1c = this.A00;
            AbstractC36438HSt.A1K(c41797Jnk, Integer.valueOf(c40334JAd.A00(!i1c.A0A ? EnumC41571rt.A0e : i1c.A03.textColor)), "render_text_color_calculation", c03g);
        } catch (Throwable th) {
            AbstractC36438HSt.A1L(this.A02, "render_text_color_calculation");
            throw th;
        }
    }
}
