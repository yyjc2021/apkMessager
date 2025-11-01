package p000X;

/* loaded from: classes8.dex */
public final class KYX implements Runnable {
    public static final String __redex_internal_original_name = "FDSProfilePhoto$AbstractBuilder$Companion$maybeAddRing$lambda$6$lambda$4$$inlined$tracePoint$4";
    public final /* synthetic */ float A00;
    public final /* synthetic */ int A01;
    public final /* synthetic */ C41797Jnk A02;
    public final /* synthetic */ C41681s6 A03;
    public final /* synthetic */ C03G A04;

    public KYX(C41797Jnk c41797Jnk, C41681s6 c41681s6, C03G c03g, float f, int i) {
        this.A02 = c41797Jnk;
        this.A04 = c03g;
        this.A03 = c41681s6;
        this.A00 = f;
        this.A01 = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        try {
            C41797Jnk c41797Jnk = this.A02;
            AbstractC36438HSt.A1M(c41797Jnk, "profile_photo_default_ring_creation");
            AbstractC36438HSt.A1K(c41797Jnk, new C37095HiS(0, this.A03.A0E.A01(this.A00), this.A01), "profile_photo_default_ring_creation", this.A04);
        } catch (Throwable th) {
            AbstractC36438HSt.A1L(this.A02, "profile_photo_default_ring_creation");
            throw th;
        }
    }
}
