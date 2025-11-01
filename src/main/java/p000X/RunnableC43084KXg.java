package p000X;

/* renamed from: X.KXg, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class RunnableC43084KXg implements Runnable {
    public static final String __redex_internal_original_name = "FDSSubNavigationBarKComponent$tabColors$$inlined$tracePoint$1";
    public final /* synthetic */ C41797Jnk A00;
    public final /* synthetic */ C38569IQk A01;
    public final /* synthetic */ C03G A02;
    public final /* synthetic */ boolean A03;

    public RunnableC43084KXg(C41797Jnk c41797Jnk, C38569IQk c38569IQk, C03G c03g, boolean z) {
        this.A00 = c41797Jnk;
        this.A02 = c03g;
        this.A01 = c38569IQk;
        this.A03 = z;
    }

    @Override // java.lang.Runnable
    public final void run() {
        BTQ btq;
        try {
            C41797Jnk c41797Jnk = this.A00;
            AbstractC36438HSt.A1M(c41797Jnk, "sub_navigation_bar_tab_colors");
            C03G c03g = this.A02;
            int iIntValue = this.A01.A01.intValue();
            if (iIntValue != 0) {
                if (iIntValue != 1) {
                    if (iIntValue != 2) {
                        throw C18N.A16();
                    }
                    if (this.A03) {
                        btq = new BTQ(EnumC41571rt.A1I, EnumC41571rt.A1L, EnumC41571rt.A1P);
                    } else {
                        btq = new BTQ(EnumC41571rt.A2S, EnumC41571rt.A1V, EnumC41571rt.A1Y);
                    }
                } else if (this.A03) {
                    btq = new BTQ(EnumC41571rt.A1J, EnumC41571rt.A1M, EnumC41571rt.A1Q);
                } else {
                    btq = new BTQ(EnumC41571rt.A2S, EnumC41571rt.A1W, EnumC41571rt.A1Z);
                }
            } else if (this.A03) {
                btq = new BTQ(EnumC41571rt.A1R, EnumC41571rt.A1S, EnumC41571rt.A1T);
            } else {
                btq = new BTQ(EnumC41571rt.A2S, EnumC41571rt.A1q, EnumC41571rt.A1u);
            }
            AbstractC36438HSt.A1K(c41797Jnk, btq, "sub_navigation_bar_tab_colors", c03g);
        } catch (Throwable th) {
            AbstractC36438HSt.A1L(this.A00, "sub_navigation_bar_tab_colors");
            throw th;
        }
    }
}
