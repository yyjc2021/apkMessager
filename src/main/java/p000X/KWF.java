package p000X;

/* loaded from: classes8.dex */
public final class KWF implements Runnable {
    public static final String __redex_internal_original_name = "FDSSubNavigationBarKComponent$linkColors$$inlined$tracePoint$1";
    public final /* synthetic */ C41797Jnk A00;
    public final /* synthetic */ C38569IQk A01;
    public final /* synthetic */ C03G A02;

    public KWF(C41797Jnk c41797Jnk, C38569IQk c38569IQk, C03G c03g) {
        this.A00 = c41797Jnk;
        this.A02 = c03g;
        this.A01 = c38569IQk;
    }

    @Override // java.lang.Runnable
    public final void run() {
        BTQ btq;
        try {
            C41797Jnk c41797Jnk = this.A00;
            AbstractC36438HSt.A1M(c41797Jnk, "sub_navigation_bar_link_colors");
            C03G c03g = this.A02;
            int iIntValue = this.A01.A01.intValue();
            if (iIntValue == 0) {
                btq = new BTQ(EnumC41571rt.A1m, EnumC41571rt.A1q, EnumC41571rt.A1u);
            } else if (iIntValue == 1) {
                btq = new BTQ(EnumC41571rt.A1p, EnumC41571rt.A1s, EnumC41571rt.A1w);
            } else {
                if (iIntValue != 2) {
                    throw C18N.A16();
                }
                btq = new BTQ(EnumC41571rt.A1n, EnumC41571rt.A1r, EnumC41571rt.A1v);
            }
            AbstractC36438HSt.A1K(c41797Jnk, btq, "sub_navigation_bar_link_colors", c03g);
        } catch (Throwable th) {
            AbstractC36438HSt.A1L(this.A00, "sub_navigation_bar_link_colors");
            throw th;
        }
    }
}
