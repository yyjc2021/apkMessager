package p000X;

/* renamed from: X.KZj, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class RunnableC43139KZj implements Runnable {
    public static final String __redex_internal_original_name = "FDSProfilePhoto$AbstractBuilder$onBuild$lambda$5$$inlined$tracePoint$2";
    public final /* synthetic */ int A00;
    public final /* synthetic */ C41797Jnk A01;
    public final /* synthetic */ C41797Jnk A02;
    public final /* synthetic */ I18 A03;
    public final /* synthetic */ AbstractC88894Cm A04;
    public final /* synthetic */ C23950we A05;
    public final /* synthetic */ C03G A06;

    public RunnableC43139KZj(C41797Jnk c41797Jnk, C41797Jnk c41797Jnk2, I18 i18, AbstractC88894Cm abstractC88894Cm, C23950we c23950we, C03G c03g, int i) {
        this.A02 = c41797Jnk;
        this.A06 = c03g;
        this.A03 = i18;
        this.A00 = i;
        this.A04 = abstractC88894Cm;
        this.A05 = c23950we;
        this.A01 = c41797Jnk2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        try {
            C41797Jnk c41797Jnk = this.A02;
            AbstractC36438HSt.A1M(c41797Jnk, "profile_photo_ring_addition");
            C03G c03g = this.A06;
            I18 i18 = this.A03;
            C41681s6 c41681s6 = ((AbstractC37931I1b) i18).A04;
            int i = this.A00;
            AbstractC88894Cm abstractC88894Cm = this.A04;
            EnumC39932IxF enumC39932IxF = i18.A07;
            int i2 = i18.A02;
            float f = this.A05.element;
            C41797Jnk c41797Jnk2 = this.A01;
            C03G c03gA0x = AbstractC22352AkD.A0x();
            AbstractC36438HSt.A1K(c41797Jnk, AbstractC36436HSr.A0i(new RunnableC43166KaA(c41797Jnk2, c41797Jnk2, enumC39932IxF, abstractC88894Cm, c41681s6, c03gA0x, f, i2, i), "profile_photo_maybe_add_ring", c03gA0x), "profile_photo_ring_addition", c03g);
        } catch (Throwable th) {
            AbstractC36438HSt.A1L(this.A02, "profile_photo_ring_addition");
            throw th;
        }
    }
}
