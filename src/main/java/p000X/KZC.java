package p000X;

/* loaded from: classes8.dex */
public final class KZC implements Runnable {
    public static final String __redex_internal_original_name = "FDSListCell$AbstractBuilder$listCellLayout$$inlined$tracePoint$1";
    public final /* synthetic */ I1F A00;
    public final /* synthetic */ C40334JAd A01;
    public final /* synthetic */ C41797Jnk A02;
    public final /* synthetic */ C41797Jnk A03;
    public final /* synthetic */ I1A A04;
    public final /* synthetic */ C03G A05;

    public KZC(I1F i1f, C40334JAd c40334JAd, C41797Jnk c41797Jnk, C41797Jnk c41797Jnk2, I1A i1a, C03G c03g) {
        this.A03 = c41797Jnk;
        this.A05 = c03g;
        this.A00 = i1f;
        this.A01 = c40334JAd;
        this.A04 = i1a;
        this.A02 = c41797Jnk2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        try {
            C41797Jnk c41797Jnk = this.A03;
            AbstractC36438HSt.A1M(c41797Jnk, "render_content");
            C03G c03g = this.A05;
            C41681s6 c41681s6 = ((AbstractC37931I1b) this.A00).A04;
            C40334JAd c40334JAd = this.A01;
            I1A i1a = this.A04;
            C41797Jnk c41797Jnk2 = this.A02;
            float fA01 = AbstractC41930Jrv.A01(EnumC40031Iyv.A1Q, c41681s6);
            C03G c03gA0x = AbstractC22352AkD.A0x();
            AbstractC36438HSt.A1K(c41797Jnk, AbstractC36436HSr.A0i(new KZB(c40334JAd, c41797Jnk2, c41797Jnk2, i1a, c03gA0x, fA01), "render_content_text_layout", c03gA0x), "render_content", c03g);
        } catch (Throwable th) {
            AbstractC36438HSt.A1L(this.A03, "render_content");
            throw th;
        }
    }
}
