package p000X;

/* loaded from: classes8.dex */
public final class KWE implements Runnable {
    public static final String __redex_internal_original_name = "FDSProfilePhoto$AbstractBuilder$profilePhotoWithSizeVito2$lambda$11$lambda$10$$inlined$tracePoint$2";
    public final /* synthetic */ C41797Jnk A00;
    public final /* synthetic */ I18 A01;
    public final /* synthetic */ C03G A02;

    public KWE(C41797Jnk c41797Jnk, I18 i18, C03G c03g) {
        this.A00 = c41797Jnk;
        this.A02 = c03g;
        this.A01 = i18;
    }

    @Override // java.lang.Runnable
    public final void run() {
        try {
            C41797Jnk c41797Jnk = this.A00;
            AbstractC36438HSt.A1M(c41797Jnk, "profile_photo_image_source_creation");
            AbstractC36438HSt.A1K(c41797Jnk, C5LL.A01(this.A01.A04, null), "profile_photo_image_source_creation", this.A02);
        } catch (Throwable th) {
            AbstractC36438HSt.A1L(this.A00, "profile_photo_image_source_creation");
            throw th;
        }
    }
}
