package p000X;

import android.graphics.drawable.Drawable;

/* loaded from: classes8.dex */
public final class KW3 implements Runnable {
    public static final String __redex_internal_original_name = "FDSButton$AbstractBuilder$onBuild$lambda$4$$inlined$tracePoint$1";
    public final /* synthetic */ I1C A00;
    public final /* synthetic */ C41797Jnk A01;
    public final /* synthetic */ C03G A02;

    public KW3(I1C i1c, C41797Jnk c41797Jnk, C03G c03g) {
        this.A01 = c41797Jnk;
        this.A02 = c03g;
        this.A00 = i1c;
    }

    @Override // java.lang.Runnable
    public final void run() {
        K4Z k4z;
        try {
            C41797Jnk c41797Jnk = this.A01;
            AbstractC36438HSt.A1M(c41797Jnk, "render_left_icon_drawable");
            C03G c03g = this.A02;
            I1C i1c = this.A00;
            C41681s6 c41681s6 = ((AbstractC37931I1b) i1c).A04;
            JWP jwp = i1c.A00;
            EnumC40081Izv enumC40081Izv = i1c.A01;
            EnumC40079Izt enumC40079Izt = i1c.A02.ordinal() == 0 ? EnumC40079Izt.SIZE_12 : EnumC40079Izt.SIZE_16;
            Drawable drawableA01 = null;
            if (jwp != null && (k4z = (K4Z) C273418w.A0D(i1c.A0R().A04)) != null) {
                drawableA01 = k4z.A01(C41681s6.A00(c41681s6), jwp, enumC40079Izt, enumC40081Izv);
            }
            AbstractC36438HSt.A1K(c41797Jnk, drawableA01, "render_left_icon_drawable", c03g);
        } catch (Throwable th) {
            AbstractC36438HSt.A1L(this.A01, "render_left_icon_drawable");
            throw th;
        }
    }
}
