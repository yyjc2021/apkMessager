package p000X;

import android.animation.TimeInterpolator;
import android.animation.ValueAnimator;

/* renamed from: X.KXa, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class RunnableC43078KXa implements Runnable {
    public static final String __redex_internal_original_name = "FDSMainThreadGlimmerDrawable$prepareAnimator$lambda$6$$inlined$tracePoint$4";
    public final /* synthetic */ D50 A00;
    public final /* synthetic */ C37105Hic A01;
    public final /* synthetic */ C41797Jnk A02;
    public final /* synthetic */ C03G A03;

    public RunnableC43078KXa(D50 d50, C37105Hic c37105Hic, C41797Jnk c41797Jnk, C03G c03g) {
        this.A02 = c41797Jnk;
        this.A03 = c03g;
        this.A01 = c37105Hic;
        this.A00 = d50;
    }

    @Override // java.lang.Runnable
    public final void run() {
        try {
            C41797Jnk c41797Jnk = this.A02;
            AbstractC36438HSt.A1M(c41797Jnk, "animator_creation");
            C03G c03g = this.A03;
            C37105Hic c37105Hic = this.A01;
            ValueAnimator valueAnimator = new ValueAnimator();
            TimeInterpolator timeInterpolator = C37105Hic.A0D;
            c37105Hic.A04 = valueAnimator;
            valueAnimator.addUpdateListener(c37105Hic.A09);
            ValueAnimator valueAnimator2 = c37105Hic.A04;
            if (valueAnimator2 != null) {
                valueAnimator2.setRepeatCount(-1);
            }
            ValueAnimator valueAnimator3 = c37105Hic.A04;
            if (valueAnimator3 != null) {
                D50 d50 = this.A00;
                valueAnimator3.setStartDelay((d50.A00 % 10) * d50.A01);
            }
            ValueAnimator valueAnimator4 = c37105Hic.A04;
            if (valueAnimator4 != null) {
                valueAnimator4.setDuration(2000L);
            }
            ValueAnimator valueAnimator5 = c37105Hic.A04;
            if (valueAnimator5 != null) {
                valueAnimator5.setInterpolator(C37105Hic.A0D);
            }
            AbstractC36438HSt.A1K(c41797Jnk, C0Es.A00, "animator_creation", c03g);
        } catch (Throwable th) {
            AbstractC36438HSt.A1L(this.A02, "animator_creation");
            throw th;
        }
    }
}
