package p000X;

/* renamed from: X.KXd, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class RunnableC43081KXd implements Runnable {
    public static final String __redex_internal_original_name = "FDSPressedStateExperimental$Builder$onBuild$lambda$4$$inlined$tracePoint$1";
    public final /* synthetic */ C41797Jnk A00;
    public final /* synthetic */ I1O A01;
    public final /* synthetic */ C03G A02;
    public final /* synthetic */ C03G A03;

    public RunnableC43081KXd(C41797Jnk c41797Jnk, I1O i1o, C03G c03g, C03G c03g2) {
        this.A00 = c41797Jnk;
        this.A03 = c03g;
        this.A02 = c03g2;
        this.A01 = i1o;
    }

    @Override // java.lang.Runnable
    public final void run() {
        try {
            C41797Jnk c41797Jnk = this.A00;
            AbstractC36438HSt.A1M(c41797Jnk, "fds_pressed_state_experimental_basic_setup");
            C03G c03g = this.A03;
            AbstractC88894Cm abstractC88894Cm = (AbstractC88894Cm) this.A02.element;
            I1O i1o = this.A01;
            abstractC88894Cm.A2L(i1o.A08);
            abstractC88894Cm.A2H(true);
            abstractC88894Cm.A28(i1o.A09);
            abstractC88894Cm.A2J(i1o.A0B);
            AbstractC36438HSt.A1K(c41797Jnk, abstractC88894Cm, "fds_pressed_state_experimental_basic_setup", c03g);
        } catch (Throwable th) {
            AbstractC36438HSt.A1L(this.A00, "fds_pressed_state_experimental_basic_setup");
            throw th;
        }
    }
}
