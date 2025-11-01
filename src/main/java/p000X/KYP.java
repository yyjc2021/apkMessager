package p000X;

/* loaded from: classes8.dex */
public final class KYP implements Runnable {
    public static final String __redex_internal_original_name = "FDSThemeUtil$getLineHeightPt$$inlined$tracePoint$1";
    public final /* synthetic */ C41922Jrn A00;
    public final /* synthetic */ EnumC39850Ivv A01;
    public final /* synthetic */ C41797Jnk A02;
    public final /* synthetic */ C41797Jnk A03;
    public final /* synthetic */ C03G A04;

    public KYP(C41922Jrn c41922Jrn, EnumC39850Ivv enumC39850Ivv, C41797Jnk c41797Jnk, C41797Jnk c41797Jnk2, C03G c03g) {
        this.A03 = c41797Jnk;
        this.A04 = c03g;
        this.A02 = c41797Jnk2;
        this.A00 = c41922Jrn;
        this.A01 = enumC39850Ivv;
    }

    @Override // java.lang.Runnable
    public final void run() {
        float f;
        try {
            C41797Jnk c41797Jnk = this.A03;
            AbstractC36438HSt.A1M(c41797Jnk, "fds_theme_util_line_height");
            C03G c03g = this.A04;
            C41797Jnk c41797Jnk2 = this.A02;
            C03G c03gA0x = AbstractC22352AkD.A0x();
            C2I2 c2i2 = (C2I2) AbstractC36435HSq.A1H(new KYQ(this.A00, this.A01, c41797Jnk2, c41797Jnk2, c03gA0x), "fds_theme_internal_api_typography_call", c03gA0x);
            C4J2 c4j2 = c2i2.A02;
            if (c4j2 instanceof C49932Hw) {
                f = ((C49932Hw) c4j2).A00;
            } else {
                if (!(c4j2 instanceof C36996Hgl)) {
                    throw C18N.A16();
                }
                f = c2i2.A00 * ((C36996Hgl) c4j2).A00;
            }
            AbstractC36438HSt.A1K(c41797Jnk, Float.valueOf(f), "fds_theme_util_line_height", c03g);
        } catch (Throwable th) {
            AbstractC36438HSt.A1L(this.A03, "fds_theme_util_line_height");
            throw th;
        }
    }
}
