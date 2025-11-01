package p000X;

/* loaded from: classes8.dex */
public final class KW6 implements Runnable {
    public static final String __redex_internal_original_name = "FDSListCell$AbstractBuilder$onBuild$$inlined$tracePoint$4";
    public final /* synthetic */ I1F A00;
    public final /* synthetic */ C41797Jnk A01;
    public final /* synthetic */ C03G A02;

    public KW6(I1F i1f, C41797Jnk c41797Jnk, C03G c03g) {
        this.A01 = c41797Jnk;
        this.A02 = c03g;
        this.A00 = i1f;
    }

    @Override // java.lang.Runnable
    public final void run() {
        Object objA00;
        try {
            C41797Jnk c41797Jnk = this.A01;
            AbstractC36438HSt.A1M(c41797Jnk, "render_pressed_state");
            C03G c03g = this.A02;
            I1F i1f = this.A00;
            if (((AbstractC37931I1b) i1f).A01) {
                C41681s6 c41681s6 = ((AbstractC37931I1b) i1f).A04;
                C24750yX.A0G(c41681s6, 0);
                objA00 = new I1O(c41681s6);
            } else {
                objA00 = AbstractC40391JCi.A00(((AbstractC37931I1b) i1f).A04);
            }
            AbstractC36438HSt.A1K(c41797Jnk, objA00, "render_pressed_state", c03g);
        } catch (Throwable th) {
            AbstractC36438HSt.A1L(this.A01, "render_pressed_state");
            throw th;
        }
    }
}
