package p000X;

/* loaded from: classes8.dex */
public final class KXX implements Runnable {
    public static final String __redex_internal_original_name = "FDSThemeInternalApi$typography$lambda$3$$inlined$tracePoint$2";
    public final /* synthetic */ InterfaceC44605KzP A00;
    public final /* synthetic */ EnumC39850Ivv A01;
    public final /* synthetic */ C41797Jnk A02;
    public final /* synthetic */ C03G A03;

    public KXX(InterfaceC44605KzP interfaceC44605KzP, EnumC39850Ivv enumC39850Ivv, C41797Jnk c41797Jnk, C03G c03g) {
        this.A02 = c41797Jnk;
        this.A03 = c03g;
        this.A00 = interfaceC44605KzP;
        this.A01 = enumC39850Ivv;
    }

    @Override // java.lang.Runnable
    public final void run() {
        try {
            C41797Jnk c41797Jnk = this.A02;
            AbstractC36438HSt.A1M(c41797Jnk, "fds_theme_typography_lookup");
            AbstractC36438HSt.A1K(c41797Jnk, this.A00.DGE(this.A01), "fds_theme_typography_lookup", this.A03);
        } catch (Throwable th) {
            AbstractC36438HSt.A1L(this.A02, "fds_theme_typography_lookup");
            throw th;
        }
    }
}
