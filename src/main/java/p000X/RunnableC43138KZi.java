package p000X;

/* renamed from: X.KZi, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class RunnableC43138KZi implements Runnable {
    public static final String __redex_internal_original_name = "FDSProfilePhoto$AbstractBuilder$onBuild$lambda$5$$inlined$tracePoint$1";
    public final /* synthetic */ float A00;
    public final /* synthetic */ float A01;
    public final /* synthetic */ C41797Jnk A02;
    public final /* synthetic */ C41797Jnk A03;
    public final /* synthetic */ I18 A04;
    public final /* synthetic */ C03G A05;
    public final /* synthetic */ C03G A06;

    public RunnableC43138KZi(C41797Jnk c41797Jnk, C41797Jnk c41797Jnk2, I18 i18, C03G c03g, C03G c03g2, float f, float f2) {
        this.A03 = c41797Jnk;
        this.A06 = c03g;
        this.A04 = i18;
        this.A05 = c03g2;
        this.A00 = f;
        this.A01 = f2;
        this.A02 = c41797Jnk2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        try {
            C41797Jnk c41797Jnk = this.A03;
            AbstractC36438HSt.A1M(c41797Jnk, "profile_photo_vito_creation");
            C03G c03g = this.A06;
            I18 i18 = this.A04;
            C40334JAd c40334JAd = (C40334JAd) this.A05.element;
            float f = this.A00;
            float f2 = this.A01;
            C41797Jnk c41797Jnk2 = this.A02;
            C03G c03gA0x = AbstractC22352AkD.A0x();
            Object objA1H = AbstractC36435HSq.A1H(new RunnableC43140KZk(c40334JAd, c41797Jnk2, c41797Jnk2, i18, c03gA0x, f, f2), "profile_photo_vito2_creation", c03gA0x);
            C24750yX.A0B(objA1H);
            AbstractC36438HSt.A1K(c41797Jnk, (AbstractC88894Cm) objA1H, "profile_photo_vito_creation", c03g);
        } catch (Throwable th) {
            AbstractC36438HSt.A1L(this.A03, "profile_photo_vito_creation");
            throw th;
        }
    }
}
