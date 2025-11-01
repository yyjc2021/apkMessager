package p000X;

/* loaded from: classes8.dex */
public final class KW7 implements Runnable {
    public static final String __redex_internal_original_name = "FDSThemeInternalApi$typography$lambda$3$$inlined$tracePoint$1";
    public final /* synthetic */ EnumC84963xC A00;
    public final /* synthetic */ C41797Jnk A01;
    public final /* synthetic */ C03G A02;

    public KW7(EnumC84963xC enumC84963xC, C41797Jnk c41797Jnk, C03G c03g) {
        this.A01 = c41797Jnk;
        this.A02 = c03g;
        this.A00 = enumC84963xC;
    }

    @Override // java.lang.Runnable
    public final void run() {
        try {
            C41797Jnk c41797Jnk = this.A01;
            AbstractC36438HSt.A1M(c41797Jnk, "fds_theme_object_lookup");
            AbstractC36438HSt.A1K(c41797Jnk, C41829JpK.A00(this.A00), "fds_theme_object_lookup", this.A02);
        } catch (Throwable th) {
            AbstractC36438HSt.A1L(this.A01, "fds_theme_object_lookup");
            throw th;
        }
    }
}
