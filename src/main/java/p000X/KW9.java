package p000X;

import android.animation.TimeInterpolator;
import android.graphics.Paint;

/* loaded from: classes8.dex */
public final class KW9 implements Runnable {
    public static final String __redex_internal_original_name = "FDSMainThreadGlimmerDrawable$prepareAnimator$lambda$6$$inlined$tracePoint$3";
    public final /* synthetic */ C37105Hic A00;
    public final /* synthetic */ C41797Jnk A01;
    public final /* synthetic */ C03G A02;

    public KW9(C37105Hic c37105Hic, C41797Jnk c41797Jnk, C03G c03g) {
        this.A01 = c41797Jnk;
        this.A02 = c03g;
        this.A00 = c37105Hic;
    }

    @Override // java.lang.Runnable
    public final void run() {
        try {
            C41797Jnk c41797Jnk = this.A01;
            AbstractC36438HSt.A1M(c41797Jnk, "paint_setup");
            C03G c03g = this.A02;
            C37105Hic c37105Hic = this.A00;
            TimeInterpolator timeInterpolator = C37105Hic.A0D;
            Paint paint = c37105Hic.A0B;
            paint.reset();
            AbstractC36437HSs.A1D(paint);
            AbstractC36438HSt.A1K(c41797Jnk, C0Es.A00, "paint_setup", c03g);
        } catch (Throwable th) {
            AbstractC36438HSt.A1L(this.A01, "paint_setup");
            throw th;
        }
    }
}
