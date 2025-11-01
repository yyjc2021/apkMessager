package p000X;

/* loaded from: classes8.dex */
public final class KXT implements Runnable {
    public static final String __redex_internal_original_name = "FDSListCell$AbstractBuilder$listCellLayout$$inlined$tracePoint$2";
    public final /* synthetic */ I1F A00;
    public final /* synthetic */ C40334JAd A01;
    public final /* synthetic */ C41797Jnk A02;
    public final /* synthetic */ C03G A03;

    public KXT(I1F i1f, C40334JAd c40334JAd, C41797Jnk c41797Jnk, C03G c03g) {
        this.A02 = c41797Jnk;
        this.A03 = c03g;
        this.A00 = i1f;
        this.A01 = c40334JAd;
    }

    @Override // java.lang.Runnable
    public final void run() {
        InterfaceC44609KzT interfaceC44609KzT;
        try {
            C41797Jnk c41797Jnk = this.A02;
            AbstractC36438HSt.A1M(c41797Jnk, "render_right_add_on");
            C03G c03g = this.A03;
            I1F i1f = this.A00;
            C41681s6 c41681s6 = ((AbstractC37931I1b) i1f).A04;
            C40334JAd c40334JAd = this.A01;
            C40602JKt c40602JKt = i1f.A05;
            C26u c26uA00 = null;
            int i = i1f.A00;
            EnumC39861Iw6 enumC39861Iw6 = i1f.A03;
            if (c40602JKt != null && (interfaceC44609KzT = c40602JKt.A00) != null) {
                float fA01 = AbstractC41930Jrv.A01(EnumC40031Iyv.A1P, c41681s6);
                float f = enumC39861Iw6.alignment == null ? fA01 : 0.0f;
                AnonymousClass277 anonymousClass277 = AnonymousClass277.START;
                interfaceC44609KzT.Bi7(anonymousClass277, f);
                AbstractC88894Cm abstractC88894CmACd = interfaceC44609KzT.ACd(c40334JAd);
                C1GB c1gbA2N = abstractC88894CmACd != null ? abstractC88894CmACd.A2N() : null;
                if (enumC39861Iw6.alignment == null) {
                    c26uA00 = I1F.A00(c1gbA2N, c41681s6, i);
                } else {
                    c26uA00 = C26D.A00(c41681s6);
                    c26uA00.A1s(anonymousClass277, fA01);
                    c26uA00.A2S(enumC39861Iw6.alignment);
                    c26uA00.A0Y(0.0f);
                    c26uA00.A0Z(0.0f);
                    c26uA00.A2P(c1gbA2N);
                }
            }
            AbstractC36438HSt.A1K(c41797Jnk, c26uA00, "render_right_add_on", c03g);
        } catch (Throwable th) {
            AbstractC36438HSt.A1L(this.A02, "render_right_add_on");
            throw th;
        }
    }
}
