package p000X;

import android.provider.Settings;

/* loaded from: classes8.dex */
public final class KXY implements Runnable {
    public static final String __redex_internal_original_name = "FDSGlimmerShapeComponent$render$$inlined$traceRender$1";
    public final /* synthetic */ C38590IRg A00;
    public final /* synthetic */ C41797Jnk A01;
    public final /* synthetic */ C49352Fl A02;
    public final /* synthetic */ C03G A03;

    public KXY(C38590IRg c38590IRg, C41797Jnk c41797Jnk, C49352Fl c49352Fl, C03G c03g) {
        this.A01 = c41797Jnk;
        this.A03 = c03g;
        this.A00 = c38590IRg;
        this.A02 = c49352Fl;
    }

    @Override // java.lang.Runnable
    public final void run() {
        try {
            C41797Jnk c41797Jnk = this.A01;
            int i = c41797Jnk.A00;
            c41797Jnk.A03(i);
            c41797Jnk.A05("component", "FDSGlimmerShapeComponent");
            c41797Jnk.A00();
            C03G c03g = this.A03;
            C03G c03gA0x = AbstractC22352AkD.A0x();
            C49352Fl c49352Fl = this.A02;
            C38590IRg c38590IRg = this.A00;
            C41601rw c41601rw = (C41601rw) AbstractC36435HSq.A1H(new KXZ(c38590IRg, c41797Jnk, c49352Fl, c03gA0x), "theme_calculation", c03gA0x);
            C56272fF c56272fF = (C56272fF) C272118f.A01(67648);
            boolean z = Settings.Secure.getInt(c49352Fl.A06.A0C.getContentResolver(), "high_text_contrast_enabled", 0) != 0;
            boolean z2 = C18N.A1X(C41868Jqo.A01(), 72340129873465645L);
            boolean zA1X = C18N.A1X(C41868Jqo.A01(), 72340129873465645L);
            if (c38590IRg.A00 < 0) {
                throw AnonymousClass001.A0P("cornerRadius must be >= 0");
            }
            C03G c03gA0x2 = AbstractC22352AkD.A0x();
            c03g.element = (C2G1) AbstractC36435HSq.A1H(new RunnableC43164Ka8(c56272fF, c41601rw, c38590IRg, c41797Jnk, c49352Fl, c03gA0x2, z, z2, zA1X), "render_litho_primitive", c03gA0x2);
            c41797Jnk.A02(i);
        } catch (Throwable th) {
            AbstractC36435HSq.A1U(this.A01);
            throw th;
        }
    }
}
