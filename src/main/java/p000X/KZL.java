package p000X;

import android.graphics.Typeface;

/* loaded from: classes8.dex */
public final class KZL implements Runnable {
    public static final String __redex_internal_original_name = "JavaFDSText$Builder$onBuild$lambda$17$$inlined$tracePoint$12";
    public final /* synthetic */ int A00;
    public final /* synthetic */ Typeface A01;
    public final /* synthetic */ C41797Jnk A02;
    public final /* synthetic */ I14 A03;
    public final /* synthetic */ C2IM A04;
    public final /* synthetic */ C03G A05;

    public KZL(Typeface typeface, C41797Jnk c41797Jnk, I14 i14, C2IM c2im, C03G c03g, int i) {
        this.A02 = c41797Jnk;
        this.A05 = c03g;
        this.A01 = typeface;
        this.A00 = i;
        this.A03 = i14;
        this.A04 = c2im;
    }

    @Override // java.lang.Runnable
    public final void run() {
        try {
            C41797Jnk c41797Jnk = this.A02;
            AbstractC36438HSt.A1M(c41797Jnk, "fds_text_apply_cap_height_spacing");
            C03G c03g = this.A05;
            Typeface typeface = this.A01;
            if (typeface != null) {
                int i = this.A00;
                I14 i14 = this.A03;
                int i2 = i14.A01;
                int i3 = i14.A00;
                C2IM c2im = this.A04;
                C24750yX.A0F(c2im);
                AbstractC41836JqG.A00(typeface, c2im, i, i2, i3);
            }
            AbstractC36438HSt.A1K(c41797Jnk, C0Es.A00, "fds_text_apply_cap_height_spacing", c03g);
        } catch (Throwable th) {
            AbstractC36438HSt.A1L(this.A02, "fds_text_apply_cap_height_spacing");
            throw th;
        }
    }
}
