package p000X;

import java.util.List;

/* loaded from: classes8.dex */
public final class KYQ implements Runnable {
    public static final String __redex_internal_original_name = "FDSThemeUtil$getLineHeightPt$lambda$2$$inlined$tracePoint$1";
    public final /* synthetic */ C41922Jrn A00;
    public final /* synthetic */ EnumC39850Ivv A01;
    public final /* synthetic */ C41797Jnk A02;
    public final /* synthetic */ C41797Jnk A03;
    public final /* synthetic */ C03G A04;

    public KYQ(C41922Jrn c41922Jrn, EnumC39850Ivv enumC39850Ivv, C41797Jnk c41797Jnk, C41797Jnk c41797Jnk2, C03G c03g) {
        this.A03 = c41797Jnk;
        this.A04 = c03g;
        this.A00 = c41922Jrn;
        this.A01 = enumC39850Ivv;
        this.A02 = c41797Jnk2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        try {
            C41797Jnk c41797Jnk = this.A03;
            AbstractC36438HSt.A1M(c41797Jnk, "fds_theme_internal_api_typography_call");
            C03G c03g = this.A04;
            List list = this.A00.A01;
            EnumC39850Ivv enumC39850Ivv = this.A01;
            C41797Jnk c41797Jnk2 = this.A02;
            C24750yX.A0G(list, 0);
            C03G c03gA0x = AbstractC22352AkD.A0x();
            AbstractC36438HSt.A1K(c41797Jnk, (C2I2) AbstractC36435HSq.A1H(new KYR(enumC39850Ivv, c41797Jnk2, c41797Jnk2, list, c03gA0x), "fds_theme_internal_api_typography", c03gA0x), "fds_theme_internal_api_typography_call", c03g);
        } catch (Throwable th) {
            AbstractC36438HSt.A1L(this.A03, "fds_theme_internal_api_typography_call");
            throw th;
        }
    }
}
