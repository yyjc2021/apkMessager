package p000X;

import android.graphics.drawable.Drawable;

/* loaded from: classes8.dex */
public final class KYJ implements Runnable {
    public static final String __redex_internal_original_name = "FDSButton$AbstractBuilder$onBuild$lambda$4$$inlined$tracePoint$2";
    public final /* synthetic */ int A00;
    public final /* synthetic */ Drawable A01;
    public final /* synthetic */ I1C A02;
    public final /* synthetic */ C41797Jnk A03;
    public final /* synthetic */ C03G A04;

    public KYJ(Drawable drawable, I1C i1c, C41797Jnk c41797Jnk, C03G c03g, int i) {
        this.A03 = c41797Jnk;
        this.A04 = c03g;
        this.A02 = i1c;
        this.A01 = drawable;
        this.A00 = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        Drawable drawableA03;
        try {
            C41797Jnk c41797Jnk = this.A03;
            AbstractC36438HSt.A1M(c41797Jnk, "render_left_image_builder");
            C03G c03g = this.A04;
            C41681s6 c41681s6 = ((AbstractC37931I1b) this.A02).A04;
            Drawable drawable = this.A01;
            int i = this.A00;
            C49312Fh c49312FhA0g = null;
            if (drawable != null && (drawableA03 = C45801zo.A03.A03(AbstractC22358AkJ.A0E(c41681s6), drawable, i)) != null) {
                c49312FhA0g = AbstractC165607oQ.A0g(drawableA03, c41681s6, 0);
                c49312FhA0g.A0L();
                c49312FhA0g.A0C();
            }
            AbstractC36438HSt.A1K(c41797Jnk, c49312FhA0g, "render_left_image_builder", c03g);
        } catch (Throwable th) {
            AbstractC36438HSt.A1L(this.A03, "render_left_image_builder");
            throw th;
        }
    }
}
