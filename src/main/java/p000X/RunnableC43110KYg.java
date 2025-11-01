package p000X;

/* renamed from: X.KYg, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class RunnableC43110KYg implements Runnable {
    public static final String __redex_internal_original_name = "TextThemeHelperKt$lineHeightPt$$inlined$tracePoint$1";
    public final /* synthetic */ C41922Jrn A00;
    public final /* synthetic */ C41797Jnk A01;
    public final /* synthetic */ C41797Jnk A02;
    public final /* synthetic */ EnumC40022Iym A03;
    public final /* synthetic */ C03G A04;

    public RunnableC43110KYg(C41922Jrn c41922Jrn, C41797Jnk c41797Jnk, C41797Jnk c41797Jnk2, EnumC40022Iym enumC40022Iym, C03G c03g) {
        this.A02 = c41797Jnk;
        this.A04 = c03g;
        this.A00 = c41922Jrn;
        this.A03 = enumC40022Iym;
        this.A01 = c41797Jnk2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        try {
            C41797Jnk c41797Jnk = this.A02;
            AbstractC36438HSt.A1M(c41797Jnk, "fds_text_line_height_pt");
            C03G c03g = this.A04;
            C41922Jrn c41922Jrn = this.A00;
            EnumC39850Ivv enumC39850IvvA02 = AbstractC41982JtD.A02(this.A03);
            C41797Jnk c41797Jnk2 = this.A01;
            C24750yX.A0I(enumC39850IvvA02, c41797Jnk2);
            C03G c03gA0x = AbstractC22352AkD.A0x();
            AbstractC36438HSt.A1K(c41797Jnk, Float.valueOf(C18N.A00(AbstractC36435HSq.A1H(new KYP(c41922Jrn, enumC39850IvvA02, c41797Jnk2, c41797Jnk2, c03gA0x), "fds_theme_util_line_height", c03gA0x))), "fds_text_line_height_pt", c03g);
        } catch (Throwable th) {
            AbstractC36438HSt.A1L(this.A02, "fds_text_line_height_pt");
            throw th;
        }
    }
}
