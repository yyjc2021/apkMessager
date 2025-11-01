package p000X;

import android.animation.AnimatorSet;
import android.animation.TimeInterpolator;

/* loaded from: classes8.dex */
public final class KWB implements Runnable {
    public static final String __redex_internal_original_name = "FDSMainThreadGlimmerDrawable$start$lambda$10$$inlined$tracePoint$1";
    public final /* synthetic */ C37105Hic A00;
    public final /* synthetic */ C41797Jnk A01;
    public final /* synthetic */ C03G A02;

    public KWB(C37105Hic c37105Hic, C41797Jnk c41797Jnk, C03G c03g) {
        this.A01 = c41797Jnk;
        this.A02 = c03g;
        this.A00 = c37105Hic;
    }

    @Override // java.lang.Runnable
    public final void run() {
        try {
            C41797Jnk c41797Jnk = this.A01;
            AbstractC36438HSt.A1M(c41797Jnk, "animatorset_start");
            C03G c03g = this.A02;
            if (!AnonymousClass050.isEndToEndTestRun) {
                C37105Hic c37105Hic = this.A00;
                TimeInterpolator timeInterpolator = C37105Hic.A0D;
                AnimatorSet animatorSet = c37105Hic.A03;
                if (animatorSet != null) {
                    C0ID.A00(animatorSet);
                }
            }
            AbstractC36438HSt.A1K(c41797Jnk, C0Es.A00, "animatorset_start", c03g);
        } catch (Throwable th) {
            AbstractC36438HSt.A1L(this.A01, "animatorset_start");
            throw th;
        }
    }
}
