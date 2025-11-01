package p000X;

/* loaded from: classes8.dex */
public final class KWG implements Runnable {
    public static final String __redex_internal_original_name = "JavaFDSText$Builder$onBuild$lambda$17$$inlined$tracePoint$4";
    public final /* synthetic */ C41797Jnk A00;
    public final /* synthetic */ I14 A01;
    public final /* synthetic */ C03G A02;

    public KWG(C41797Jnk c41797Jnk, I14 i14, C03G c03g) {
        this.A00 = c41797Jnk;
        this.A02 = c03g;
        this.A01 = i14;
    }

    @Override // java.lang.Runnable
    public final void run() {
        C41673JlX c41673JlX;
        EnumC41571rt enumC41571rt;
        try {
            C41797Jnk c41797Jnk = this.A00;
            AbstractC36438HSt.A1M(c41797Jnk, "fds_text_get_parent_content_type");
            C03G c03g = this.A02;
            I14 i14 = this.A01;
            AbstractC36438HSt.A1K(c41797Jnk, (!i14.A08 || (c41673JlX = i14.A05.A06) == null || (enumC41571rt = c41673JlX.A02) == null || !((enumC41571rt == EnumC41571rt.A0q || enumC41571rt == EnumC41571rt.A1E || enumC41571rt == EnumC41571rt.A1Z || enumC41571rt == EnumC41571rt.A22 || enumC41571rt == EnumC41571rt.A1W || enumC41571rt == EnumC41571rt.A1s) && i14.A03 == EnumC39830Ivb.A07)) ? i14.A03 : EnumC39830Ivb.A03, "fds_text_get_parent_content_type", c03g);
        } catch (Throwable th) {
            AbstractC36438HSt.A1L(this.A00, "fds_text_get_parent_content_type");
            throw th;
        }
    }
}
