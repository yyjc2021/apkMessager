package p000X;

import android.animation.TimeInterpolator;
import android.animation.ValueAnimator;

/* loaded from: classes8.dex */
public final class KWC implements Runnable {
    public static final String __redex_internal_original_name = "FDSMainThreadGlimmerDrawable$start$lambda$10$$inlined$tracePoint$2";
    public final /* synthetic */ C37105Hic A00;
    public final /* synthetic */ C41797Jnk A01;
    public final /* synthetic */ C03G A02;

    public KWC(C37105Hic c37105Hic, C41797Jnk c41797Jnk, C03G c03g) {
        this.A01 = c41797Jnk;
        this.A02 = c03g;
        this.A00 = c37105Hic;
    }

    @Override // java.lang.Runnable
    public final void run() {
        try {
            C41797Jnk c41797Jnk = this.A01;
            AbstractC36438HSt.A1M(c41797Jnk, "animator");
            C03G c03g = this.A02;
            if (!AnonymousClass050.isEndToEndTestRun) {
                C37105Hic c37105Hic = this.A00;
                TimeInterpolator timeInterpolator = C37105Hic.A0D;
                ValueAnimator valueAnimator = c37105Hic.A04;
                if (valueAnimator != null) {
                    C0ID.A00(valueAnimator);
                }
            }
            AbstractC36438HSt.A1K(c41797Jnk, C0Es.A00, "animator", c03g);
        } catch (Throwable th) {
            AbstractC36438HSt.A1L(this.A01, "animator");
            throw th;
        }
    }
}
