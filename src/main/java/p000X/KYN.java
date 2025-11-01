package p000X;

/* loaded from: classes8.dex */
public final class KYN implements Runnable {
    public static final String __redex_internal_original_name = "FDSListCell$AbstractBuilder$onBuild$$inlined$tracePoint$1";
    public final /* synthetic */ I1F A00;
    public final /* synthetic */ C40334JAd A01;
    public final /* synthetic */ C41797Jnk A02;
    public final /* synthetic */ C41797Jnk A03;
    public final /* synthetic */ C03G A04;

    public KYN(I1F i1f, C40334JAd c40334JAd, C41797Jnk c41797Jnk, C41797Jnk c41797Jnk2, C03G c03g) {
        this.A03 = c41797Jnk;
        this.A04 = c03g;
        this.A02 = c41797Jnk2;
        this.A00 = i1f;
        this.A01 = c40334JAd;
    }

    @Override // java.lang.Runnable
    public final void run() {
        try {
            C41797Jnk c41797Jnk = this.A03;
            AbstractC36438HSt.A1M(c41797Jnk, "render_text_layout");
            C03G c03g = this.A04;
            C41797Jnk c41797Jnk2 = this.A02;
            C03G c03gA0x = AbstractC22352AkD.A0x();
            I1F i1f = this.A00;
            C40334JAd c40334JAd = this.A01;
            Object objA1H = AbstractC36435HSq.A1H(new KXU(i1f, c40334JAd, c41797Jnk2, c03gA0x), "render_body_text_addon", c03gA0x);
            C03G c03gA0x2 = AbstractC22352AkD.A0x();
            Object objA1H2 = AbstractC36435HSq.A1H(new KXV(i1f, c40334JAd, c41797Jnk2, c03gA0x2), "render_headline_text_addon", c03gA0x2);
            C03G c03gA0x3 = AbstractC22352AkD.A0x();
            AbstractC36438HSt.A1K(c41797Jnk, new C0MK(objA1H, objA1H2, AbstractC36435HSq.A1H(new KXW(i1f, c40334JAd, c41797Jnk2, c03gA0x3), "render_meta_text_addon", c03gA0x3)), "render_text_layout", c03g);
        } catch (Throwable th) {
            AbstractC36438HSt.A1L(this.A03, "render_text_layout");
            throw th;
        }
    }
}
