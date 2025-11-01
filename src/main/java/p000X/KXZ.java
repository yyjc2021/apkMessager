package p000X;

/* loaded from: classes8.dex */
public final class KXZ implements Runnable {
    public static final String __redex_internal_original_name = "FDSGlimmerShapeComponent$render$lambda$4$$inlined$tracePoint$1";
    public final /* synthetic */ C38590IRg A00;
    public final /* synthetic */ C41797Jnk A01;
    public final /* synthetic */ C49352Fl A02;
    public final /* synthetic */ C03G A03;

    public KXZ(C38590IRg c38590IRg, C41797Jnk c41797Jnk, C49352Fl c49352Fl, C03G c03g) {
        this.A01 = c41797Jnk;
        this.A03 = c03g;
        this.A02 = c49352Fl;
        this.A00 = c38590IRg;
    }

    @Override // java.lang.Runnable
    public final void run() {
        try {
            C41797Jnk c41797Jnk = this.A01;
            AbstractC36438HSt.A1M(c41797Jnk, "theme_calculation");
            C03G c03g = this.A03;
            C49352Fl c49352Fl = this.A02;
            C38590IRg c38590IRg = this.A00;
            AbstractC36438HSt.A1K(c41797Jnk, (C41601rw) C2J4.A00(c49352Fl, new HTR(19, c49352Fl, c38590IRg), new Object[]{c38590IRg.A02}), "theme_calculation", c03g);
        } catch (Throwable th) {
            AbstractC36438HSt.A1L(this.A01, "theme_calculation");
            throw th;
        }
    }
}
