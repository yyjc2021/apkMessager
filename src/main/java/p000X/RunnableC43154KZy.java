package p000X;

/* renamed from: X.KZy, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class RunnableC43154KZy implements Runnable {
    public static final String __redex_internal_original_name = "FDSProfilePhoto$AbstractBuilder$onBuild$lambda$5$$inlined$tracePoint$4";
    public final /* synthetic */ float A00;
    public final /* synthetic */ C41797Jnk A01;
    public final /* synthetic */ I18 A02;
    public final /* synthetic */ AbstractC88894Cm A03;
    public final /* synthetic */ AbstractC88894Cm A04;
    public final /* synthetic */ C03G A05;
    public final /* synthetic */ C03G A06;
    public final /* synthetic */ boolean A07;

    public RunnableC43154KZy(C41797Jnk c41797Jnk, I18 i18, AbstractC88894Cm abstractC88894Cm, AbstractC88894Cm abstractC88894Cm2, C03G c03g, C03G c03g2, float f, boolean z) {
        this.A01 = c41797Jnk;
        this.A06 = c03g;
        this.A02 = i18;
        this.A04 = abstractC88894Cm;
        this.A00 = f;
        this.A07 = z;
        this.A03 = abstractC88894Cm2;
        this.A05 = c03g2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        AbstractC88894Cm abstractC88894CmA0r;
        try {
            C41797Jnk c41797Jnk = this.A01;
            AbstractC36438HSt.A1M(c41797Jnk, "profile_photo_pressed_state_setup");
            C03G c03g = this.A06;
            I18 i18 = this.A02;
            if (i18.A0C == null) {
                abstractC88894CmA0r = this.A04;
                abstractC88894CmA0r.A2L(I18.A00(i18));
            } else {
                C41681s6 c41681s6 = ((AbstractC37931I1b) i18).A04;
                I1N i1nA00 = AbstractC40391JCi.A00(c41681s6);
                AbstractC88894Cm abstractC88894Cm = this.A04;
                abstractC88894Cm.A1x(AnonymousClass277.ALL, 44 - i18.A02 > 0 ? r0 / 2 : 0);
                ((AbstractC37926I0w) i1nA00).A04 = abstractC88894Cm;
                i1nA00.A06 = i18.A0C;
                i1nA00.A08 = I18.A00(i18);
                C37911I0e c37911I0eA02 = AbstractC41931Jrw.A02(c41681s6);
                c37911I0eA02.A02 = EnumC39736Iu5.A03;
                c37911I0eA02.A0S(this.A00);
                i1nA00.A0s(c37911I0eA02);
                if (this.A07 || (abstractC88894Cm = this.A03) != null) {
                    ((AbstractC37926I0w) i1nA00).A03 = abstractC88894Cm;
                }
                i1nA00.A07 = null;
                abstractC88894CmA0r = i1nA00.A0r();
            }
            AbstractC36438HSt.A1K(c41797Jnk, abstractC88894CmA0r, "profile_photo_pressed_state_setup", c03g);
        } catch (Throwable th) {
            AbstractC36438HSt.A1L(this.A01, "profile_photo_pressed_state_setup");
            throw th;
        }
    }
}
