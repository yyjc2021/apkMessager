package p000X;

import android.graphics.drawable.Drawable;

/* loaded from: classes8.dex */
public final class KXS implements Runnable {
    public static final String __redex_internal_original_name = "FDSButton$AbstractBuilder$onBuild$$inlined$tracePoint$5";
    public final /* synthetic */ int A00;
    public final /* synthetic */ I1C A01;
    public final /* synthetic */ C41797Jnk A02;
    public final /* synthetic */ C03G A03;

    public KXS(I1C i1c, C41797Jnk c41797Jnk, C03G c03g, int i) {
        this.A02 = c41797Jnk;
        this.A03 = c03g;
        this.A01 = i1c;
        this.A00 = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        Drawable drawableA01;
        Drawable drawableA03;
        K4Z k4z;
        try {
            C41797Jnk c41797Jnk = this.A02;
            AbstractC36438HSt.A1M(c41797Jnk, "render_secondary_image");
            C03G c03g = this.A03;
            I1C i1c = this.A01;
            C41681s6 c41681s6 = ((AbstractC37931I1b) i1c).A04;
            if (i1c.A0B) {
                JWP jwpA0Q = i1c.A0Q(SY2.AKe);
                EnumC40081Izv enumC40081Izv = EnumC40081Izv.FILLED;
                EnumC40079Izt enumC40079Izt = i1c.A02.ordinal() == 0 ? EnumC40079Izt.SIZE_12 : EnumC40079Izt.SIZE_16;
                drawableA01 = null;
                if (jwpA0Q != null && (k4z = (K4Z) C273418w.A0D(i1c.A0R().A04)) != null) {
                    drawableA01 = k4z.A01(C41681s6.A00(c41681s6), jwpA0Q, enumC40079Izt, enumC40081Izv);
                }
            } else {
                drawableA01 = null;
            }
            int i = this.A00;
            C49312Fh c49312FhA0g = null;
            if (drawableA01 != null && (drawableA03 = C45801zo.A03.A03(AbstractC22358AkJ.A0E(c41681s6), drawableA01, i)) != null) {
                c49312FhA0g = AbstractC165607oQ.A0g(drawableA03, c41681s6, 0);
                c49312FhA0g.A0L();
                c49312FhA0g.A0C();
            }
            AbstractC36438HSt.A1K(c41797Jnk, c49312FhA0g, "render_secondary_image", c03g);
        } catch (Throwable th) {
            AbstractC36438HSt.A1L(this.A02, "render_secondary_image");
            throw th;
        }
    }
}
