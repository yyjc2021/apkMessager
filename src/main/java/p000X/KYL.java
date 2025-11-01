package p000X;

/* loaded from: classes8.dex */
public final class KYL implements Runnable {
    public static final String __redex_internal_original_name = "FDSListCell$AbstractBuilder$listCellLayout$$inlined$tracePoint$3";
    public final /* synthetic */ I1F A00;
    public final /* synthetic */ C40334JAd A01;
    public final /* synthetic */ C41797Jnk A02;
    public final /* synthetic */ C41797Jnk A03;
    public final /* synthetic */ C03G A04;

    public KYL(I1F i1f, C40334JAd c40334JAd, C41797Jnk c41797Jnk, C41797Jnk c41797Jnk2, C03G c03g) {
        this.A03 = c41797Jnk;
        this.A04 = c03g;
        this.A00 = i1f;
        this.A02 = c41797Jnk2;
        this.A01 = c40334JAd;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v4, types: [X.26u, X.4Cm] */
    /* JADX WARN: Type inference failed for: r1v6, types: [X.26u] */
    @Override // java.lang.Runnable
    public final void run() {
        C1GB c1gbA00;
        InterfaceC44609KzT interfaceC44609KzT;
        try {
            C41797Jnk c41797Jnk = this.A03;
            AbstractC36438HSt.A1M(c41797Jnk, "render_left_add_on");
            C03G c03g = this.A04;
            I1F i1f = this.A00;
            C40601JKs c40601JKs = i1f.A01;
            String str = null;
            if (c40601JKs == null || (interfaceC44609KzT = c40601JKs.A00) == null) {
                str = "null_addon";
            } else if (interfaceC44609KzT instanceof I1Z) {
                str = "profile_photo";
            } else if (interfaceC44609KzT instanceof I1U) {
                str = "icon";
            } else if (interfaceC44609KzT instanceof I1Q) {
                str = "contained_icon";
            }
            this.A02.A05("list_cell_left_add_on_type", String.valueOf(str));
            C41681s6 c41681s6 = ((AbstractC37931I1b) i1f).A04;
            C40334JAd c40334JAd = this.A01;
            C40601JKs c40601JKs2 = i1f.A01;
            int i = i1f.A00;
            EnumC39860Iw5 enumC39860Iw5 = i1f.A02;
            if (c40601JKs2 != null) {
                boolean zA1S = AnonymousClass001.A1S(enumC39860Iw5.alignment);
                float fA01 = AbstractC41930Jrv.A01(EnumC40031Iyv.A1P, c41681s6);
                InterfaceC44609KzT interfaceC44609KzT2 = c40601JKs2.A00;
                if (interfaceC44609KzT2 != null) {
                    if (!zA1S) {
                        interfaceC44609KzT2.Bi7(AnonymousClass277.END, fA01);
                    }
                    AbstractC88894Cm abstractC88894CmACd = interfaceC44609KzT2.ACd(c40334JAd);
                    c1gbA2N = abstractC88894CmACd != null ? abstractC88894CmACd.A2N() : null;
                    if (zA1S) {
                        ?? A00 = C26D.A00(c41681s6);
                        A00.A0t(fA01);
                        A00.A2S(enumC39860Iw5.alignment);
                        AbstractC36438HSt.A1O(A00);
                        A00.A2P(c1gbA2N);
                        c1gbA00 = A00;
                    } else {
                        c1gbA00 = I1F.A00(c1gbA2N, c41681s6, i);
                    }
                    c1gbA2N = c1gbA00;
                }
            }
            AbstractC36438HSt.A1K(c41797Jnk, c1gbA2N, "render_left_add_on", c03g);
        } catch (Throwable th) {
            AbstractC36438HSt.A1L(this.A03, "render_left_add_on");
            throw th;
        }
    }
}
