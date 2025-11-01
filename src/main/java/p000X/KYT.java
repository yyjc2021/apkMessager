package p000X;

/* loaded from: classes8.dex */
public final class KYT implements Runnable {
    public static final String __redex_internal_original_name = "FDSPressedStateExperimental$Builder$onBuild$lambda$4$$inlined$tracePoint$2";
    public final /* synthetic */ C41797Jnk A00;
    public final /* synthetic */ I1O A01;
    public final /* synthetic */ JXI A02;
    public final /* synthetic */ C03G A03;
    public final /* synthetic */ C03G A04;

    public KYT(C41797Jnk c41797Jnk, I1O i1o, JXI jxi, C03G c03g, C03G c03g2) {
        this.A00 = c41797Jnk;
        this.A04 = c03g;
        this.A03 = c03g2;
        this.A01 = i1o;
        this.A02 = jxi;
    }

    @Override // java.lang.Runnable
    public final void run() {
        try {
            C41797Jnk c41797Jnk = this.A00;
            AbstractC36438HSt.A1M(c41797Jnk, "fds_pressed_state_experimental_shadow_creation");
            C03G c03g = this.A04;
            C03G c03g2 = this.A03;
            C41681s6 c41681s6 = ((AbstractC37926I0w) this.A01).A05;
            C24750yX.A0G(c41681s6, 0);
            AbstractC88894Cm abstractC88894Cm = (AbstractC88894Cm) c03g2.element;
            C24750yX.A0G(abstractC88894Cm, 0);
            float f = this.A02.A02;
            Integer num = JXI.A09;
            C24750yX.A0G(num, 0);
            AbstractC49322Fi.A00(abstractC88894Cm, AbstractC40395JCm.A00(C41966Jsb.A02(c41681s6), c41681s6, C29X.A02, num, f));
            c03g2.element = abstractC88894Cm;
            AbstractC36438HSt.A1K(c41797Jnk, C0Es.A00, "fds_pressed_state_experimental_shadow_creation", c03g);
        } catch (Throwable th) {
            AbstractC36438HSt.A1L(this.A00, "fds_pressed_state_experimental_shadow_creation");
            throw th;
        }
    }
}
