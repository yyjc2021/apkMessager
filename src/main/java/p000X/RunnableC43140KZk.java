package p000X;

/* renamed from: X.KZk, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class RunnableC43140KZk implements Runnable {
    public static final String __redex_internal_original_name = "FDSProfilePhoto$AbstractBuilder$profilePhotoWithSizeVito2$$inlined$tracePoint$1";
    public final /* synthetic */ float A00;
    public final /* synthetic */ float A01;
    public final /* synthetic */ C40334JAd A02;
    public final /* synthetic */ C41797Jnk A03;
    public final /* synthetic */ C41797Jnk A04;
    public final /* synthetic */ I18 A05;
    public final /* synthetic */ C03G A06;

    public RunnableC43140KZk(C40334JAd c40334JAd, C41797Jnk c41797Jnk, C41797Jnk c41797Jnk2, I18 i18, C03G c03g, float f, float f2) {
        this.A04 = c41797Jnk;
        this.A06 = c03g;
        this.A05 = i18;
        this.A03 = c41797Jnk2;
        this.A00 = f;
        this.A01 = f2;
        this.A02 = c40334JAd;
    }

    @Override // java.lang.Runnable
    public final void run() {
        try {
            C41797Jnk c41797Jnk = this.A04;
            AbstractC36438HSt.A1M(c41797Jnk, "profile_photo_vito2_creation");
            C03G c03g = this.A06;
            I18 i18 = this.A05;
            if (i18.A07 == null) {
                throw AnonymousClass001.A0O();
            }
            EnumC41571rt enumC41571rt = i18.A0A != null ? EnumC41571rt.A06 : EnumC41571rt.A0u;
            C41797Jnk c41797Jnk2 = this.A03;
            c41797Jnk2.A05("enable_cached_image_options", String.valueOf(false));
            C03G c03gA0x = AbstractC22352AkD.A0x();
            Object objA1H = AbstractC36435HSq.A1H(new RunnableC43155KZz(this.A02, enumC41571rt, c41797Jnk2, c41797Jnk2, i18, c03gA0x, this.A01, this.A00), "profile_photo_fresco_vito_creation", c03gA0x);
            C24750yX.A0B(objA1H);
            C24750yX.A0F(i18.A09);
            AbstractC36438HSt.A1K(c41797Jnk, (AbstractC88894Cm) objA1H, "profile_photo_vito2_creation", c03g);
        } catch (Throwable th) {
            AbstractC36438HSt.A1L(this.A04, "profile_photo_vito2_creation");
            throw th;
        }
    }
}
