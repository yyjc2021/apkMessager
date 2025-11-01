package p000X;

/* renamed from: X.KaI, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class RunnableC43174KaI implements Runnable {
    public static final String __redex_internal_original_name = "FDSButton$AbstractBuilder$onBuild$$inlined$tracePoint$7";
    public final /* synthetic */ float A00;
    public final /* synthetic */ int A01;
    public final /* synthetic */ I1C A02;
    public final /* synthetic */ C40334JAd A03;
    public final /* synthetic */ C41797Jnk A04;
    public final /* synthetic */ C41797Jnk A05;
    public final /* synthetic */ AbstractC88894Cm A06;
    public final /* synthetic */ C1GB A07;
    public final /* synthetic */ C03G A08;
    public final /* synthetic */ C03G A09;
    public final /* synthetic */ C03G A0A;

    public RunnableC43174KaI(I1C i1c, C40334JAd c40334JAd, C41797Jnk c41797Jnk, C41797Jnk c41797Jnk2, AbstractC88894Cm abstractC88894Cm, C1GB c1gb, C03G c03g, C03G c03g2, C03G c03g3, float f, int i) {
        this.A05 = c41797Jnk;
        this.A09 = c03g;
        this.A02 = i1c;
        this.A08 = c03g2;
        this.A07 = c1gb;
        this.A0A = c03g3;
        this.A06 = abstractC88894Cm;
        this.A04 = c41797Jnk2;
        this.A00 = f;
        this.A01 = i;
        this.A03 = c40334JAd;
    }

    @Override // java.lang.Runnable
    public final void run() {
        try {
            C41797Jnk c41797Jnk = this.A05;
            AbstractC36438HSt.A1M(c41797Jnk, "render_button_builder");
            C03G c03g = this.A09;
            I1C i1c = this.A02;
            C41681s6 c41681s6 = ((AbstractC37931I1b) i1c).A04;
            AnonymousClass273 anonymousClass273A01 = AbstractC474926y.A01(c41681s6, "FDSButton");
            anonymousClass273A01.A1o(i1c.A04.alignSelf);
            anonymousClass273A01.A2Q(C28u.FLEX_START);
            anonymousClass273A01.A2U();
            anonymousClass273A01.A2V();
            anonymousClass273A01.A2O((AbstractC88894Cm) this.A08.element);
            anonymousClass273A01.A2P(this.A07);
            anonymousClass273A01.A2O((AbstractC88894Cm) this.A0A.element);
            anonymousClass273A01.A2O(this.A06);
            C41797Jnk c41797Jnk2 = this.A04;
            C03G c03gA0x = AbstractC22352AkD.A0x();
            anonymousClass273A01.A1Q(AbstractC36436HSr.A0K(new KYK(i1c, this.A03, c41797Jnk2, c03gA0x, this.A01), "render_button_background_drawable", c03gA0x));
            anonymousClass273A01.A10(i1c.A08 == null ? AbstractC41930Jrv.A01(EnumC40031Iyv.A12, c41681s6) : AbstractC41930Jrv.A01(EnumC40031Iyv.A0B, c41681s6));
            float f = this.A00;
            anonymousClass273A01.A0c(f);
            anonymousClass273A01.A0a(f);
            anonymousClass273A01.A1x(AnonymousClass277.VERTICAL, Math.max(0.0f, AbstractC36436HSr.A00(44.0f, f)));
            anonymousClass273A01.A0Y(i1c.A04.flexGrow);
            anonymousClass273A01.A2M(i1c.A0A);
            anonymousClass273A01.A0Z(0.0f);
            anonymousClass273A01.A0E();
            AbstractC36438HSt.A1K(c41797Jnk, anonymousClass273A01, "render_button_builder", c03g);
        } catch (Throwable th) {
            AbstractC36438HSt.A1L(this.A05, "render_button_builder");
            throw th;
        }
    }
}
