package p000X;

/* loaded from: classes8.dex */
public final class KYK implements Runnable {
    public static final String __redex_internal_original_name = "FDSButton$AbstractBuilder$onBuild$lambda$9$$inlined$tracePoint$1";
    public final /* synthetic */ int A00;
    public final /* synthetic */ I1C A01;
    public final /* synthetic */ C40334JAd A02;
    public final /* synthetic */ C41797Jnk A03;
    public final /* synthetic */ C03G A04;

    public KYK(I1C i1c, C40334JAd c40334JAd, C41797Jnk c41797Jnk, C03G c03g, int i) {
        this.A03 = c41797Jnk;
        this.A04 = c03g;
        this.A01 = i1c;
        this.A00 = i;
        this.A02 = c40334JAd;
    }

    @Override // java.lang.Runnable
    public final void run() {
        try {
            C41797Jnk c41797Jnk = this.A03;
            AbstractC36438HSt.A1M(c41797Jnk, "render_button_background_drawable");
            C03G c03g = this.A04;
            I1C i1c = this.A01;
            C41681s6 c41681s6 = ((AbstractC37931I1b) i1c).A04;
            int i = this.A00;
            float fA06 = this.A02.A04.A06(i1c.A02.cornerRadiusAttribute, c41681s6);
            C62O c62oA0j = AbstractC36438HSt.A0j();
            c62oA0j.setShape(0);
            c62oA0j.setCornerRadius(fA06);
            c62oA0j.setColor(i);
            AbstractC36438HSt.A1K(c41797Jnk, c62oA0j, "render_button_background_drawable", c03g);
        } catch (Throwable th) {
            AbstractC36438HSt.A1L(this.A03, "render_button_background_drawable");
            throw th;
        }
    }
}
