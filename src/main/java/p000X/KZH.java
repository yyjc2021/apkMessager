package p000X;

/* loaded from: classes8.dex */
public final class KZH implements Runnable {
    public static final String __redex_internal_original_name = "FDSProfilePhoto$AbstractBuilder$profilePhotoWithSizeVito2$lambda$11$lambda$10$$inlined$tracePoint$1";
    public final /* synthetic */ float A00;
    public final /* synthetic */ C40334JAd A01;
    public final /* synthetic */ EnumC41571rt A02;
    public final /* synthetic */ C41797Jnk A03;
    public final /* synthetic */ I18 A04;
    public final /* synthetic */ C03G A05;

    public KZH(C40334JAd c40334JAd, EnumC41571rt enumC41571rt, C41797Jnk c41797Jnk, I18 i18, C03G c03g, float f) {
        this.A03 = c41797Jnk;
        this.A05 = c03g;
        this.A04 = i18;
        this.A01 = c40334JAd;
        this.A02 = enumC41571rt;
        this.A00 = f;
    }

    @Override // java.lang.Runnable
    public final void run() {
        try {
            C41797Jnk c41797Jnk = this.A03;
            AbstractC36438HSt.A1M(c41797Jnk, "profile_photo_border_creation");
            C03G c03g = this.A05;
            C1287564u c1287564uA0K = AbstractC22356AkH.A0K(((AbstractC37931I1b) this.A04).A04, 0);
            AnonymousClass277 anonymousClass277 = AnonymousClass277.ALL;
            c1287564uA0K.A08(anonymousClass277, this.A01.A00(this.A02));
            c1287564uA0K.A07(anonymousClass277, r7.A07.borderWidth);
            c1287564uA0K.A02(this.A00);
            AbstractC36438HSt.A1K(c41797Jnk, c1287564uA0K.A01(), "profile_photo_border_creation", c03g);
        } catch (Throwable th) {
            AbstractC36438HSt.A1L(this.A03, "profile_photo_border_creation");
            throw th;
        }
    }
}
