package p000X;

/* renamed from: X.KXj, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class RunnableC43087KXj implements Runnable {
    public static final String __redex_internal_original_name = "JavaFDSText$Builder$onBuild$lambda$17$$inlined$tracePoint$10";
    public final /* synthetic */ C41797Jnk A00;
    public final /* synthetic */ I14 A01;
    public final /* synthetic */ C2IM A02;
    public final /* synthetic */ C03G A03;

    public RunnableC43087KXj(C41797Jnk c41797Jnk, I14 i14, C2IM c2im, C03G c03g) {
        this.A00 = c41797Jnk;
        this.A03 = c03g;
        this.A01 = i14;
        this.A02 = c2im;
    }

    @Override // java.lang.Runnable
    public final void run() {
        try {
            C41797Jnk c41797Jnk = this.A00;
            AbstractC36438HSt.A1M(c41797Jnk, "fds_text_apply_touch_options");
            C03G c03g = this.A03;
            C40831JUi c40831JUi = this.A01.A05;
            InterfaceC44335Kuv interfaceC44335Kuv = c40831JUi.A09;
            if (interfaceC44335Kuv != null) {
                this.A02.A33(interfaceC44335Kuv);
            }
            InterfaceC90634Ku interfaceC90634Ku = c40831JUi.A05;
            if (interfaceC90634Ku != null) {
                this.A02.A2y(interfaceC90634Ku);
            }
            AbstractC36438HSt.A1K(c41797Jnk, C0Es.A00, "fds_text_apply_touch_options", c03g);
        } catch (Throwable th) {
            AbstractC36438HSt.A1L(this.A00, "fds_text_apply_touch_options");
            throw th;
        }
    }
}
