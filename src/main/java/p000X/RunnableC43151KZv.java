package p000X;

/* renamed from: X.KZv, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class RunnableC43151KZv implements Runnable {
    public static final String __redex_internal_original_name = "FDSListCell$AbstractBuilder$listCellLayout$$inlined$tracePoint$4";
    public final /* synthetic */ I1F A00;
    public final /* synthetic */ C41797Jnk A01;
    public final /* synthetic */ AbstractC88894Cm A02;
    public final /* synthetic */ AbstractC88894Cm A03;
    public final /* synthetic */ AbstractC88894Cm A04;
    public final /* synthetic */ AbstractC88894Cm A05;
    public final /* synthetic */ C03G A06;
    public final /* synthetic */ boolean A07;

    public RunnableC43151KZv(I1F i1f, C41797Jnk c41797Jnk, AbstractC88894Cm abstractC88894Cm, AbstractC88894Cm abstractC88894Cm2, AbstractC88894Cm abstractC88894Cm3, AbstractC88894Cm abstractC88894Cm4, C03G c03g, boolean z) {
        this.A01 = c41797Jnk;
        this.A06 = c03g;
        this.A00 = i1f;
        this.A04 = abstractC88894Cm;
        this.A07 = z;
        this.A02 = abstractC88894Cm2;
        this.A05 = abstractC88894Cm3;
        this.A03 = abstractC88894Cm4;
    }

    @Override // java.lang.Runnable
    public final void run() {
        C1GB c1gbA2N;
        AbstractC88894Cm abstractC88894Cm;
        AbstractC88894Cm abstractC88894Cm2;
        try {
            C41797Jnk c41797Jnk = this.A01;
            AbstractC36438HSt.A1M(c41797Jnk, "render_left_main_row");
            C03G c03g = this.A06;
            I1F i1f = this.A00;
            C41681s6 c41681s6 = ((AbstractC37931I1b) i1f).A04;
            AnonymousClass273 anonymousClass273A01 = AbstractC474926y.A01(c41681s6, "FDSListCell");
            anonymousClass273A01.A10(AbstractC41930Jrv.A01(EnumC40031Iyv.A0v, c41681s6));
            anonymousClass273A01.A0T();
            anonymousClass273A01.A0g(i1f.A00);
            anonymousClass273A01.A2H(true);
            anonymousClass273A01.A1B(0);
            anonymousClass273A01.A2Q(C28u.FLEX_START);
            AbstractC88894Cm abstractC88894Cm3 = this.A04;
            C1GB c1gbA2N2 = null;
            anonymousClass273A01.A2P(abstractC88894Cm3 != null ? abstractC88894Cm3.A2N() : null);
            if (i1f.A0F && this.A07) {
                AnonymousClass273 anonymousClass273A012 = AbstractC474926y.A01(c41681s6, null);
                anonymousClass273A012.A0T();
                AbstractC88894Cm abstractC88894Cm4 = this.A02;
                anonymousClass273A012.A2P(abstractC88894Cm4 != null ? abstractC88894Cm4.A2N() : null);
                AbstractC88894Cm abstractC88894Cm5 = this.A05;
                anonymousClass273A012.A2P(abstractC88894Cm5 != null ? abstractC88894Cm5.A2N() : null);
                AbstractC88894Cm abstractC88894Cm6 = this.A03;
                c1gbA2N = AbstractC22352AkD.A0S(abstractC88894Cm6 != null ? abstractC88894Cm6.A2N() : null, anonymousClass273A012);
            } else {
                AbstractC88894Cm abstractC88894Cm7 = this.A02;
                c1gbA2N = abstractC88894Cm7 != null ? abstractC88894Cm7.A2N() : null;
            }
            anonymousClass273A01.A2P(c1gbA2N);
            anonymousClass273A01.A2P(((i1f.A0F && this.A07) || (abstractC88894Cm = this.A05) == null) ? null : abstractC88894Cm.A2N());
            if ((!i1f.A0F || !this.A07) && (abstractC88894Cm2 = this.A03) != null) {
                c1gbA2N2 = abstractC88894Cm2.A2N();
            }
            anonymousClass273A01.A2P(c1gbA2N2);
            anonymousClass273A01.A1a(i1f.A0B);
            anonymousClass273A01.A2A("fds_list_cell");
            AbstractC36438HSt.A1K(c41797Jnk, anonymousClass273A01, "render_left_main_row", c03g);
        } catch (Throwable th) {
            AbstractC36438HSt.A1L(this.A01, "render_left_main_row");
            throw th;
        }
    }
}
