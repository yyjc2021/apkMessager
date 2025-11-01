package p000X;

import android.animation.TimeInterpolator;
import android.animation.ValueAnimator;
import android.graphics.RectF;

/* renamed from: X.KZf, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class RunnableC43135KZf implements Runnable {
    public static final String __redex_internal_original_name = "FDSMainThreadGlimmerDrawable$prepareAnimator$lambda$6$$inlined$tracePoint$2";
    public final /* synthetic */ int A00;
    public final /* synthetic */ long A01;
    public final /* synthetic */ C37105Hic A02;
    public final /* synthetic */ EnumC25909CJh A03;
    public final /* synthetic */ C41797Jnk A04;
    public final /* synthetic */ C03G A05;
    public final /* synthetic */ boolean A06;

    public RunnableC43135KZf(C37105Hic c37105Hic, EnumC25909CJh enumC25909CJh, C41797Jnk c41797Jnk, C03G c03g, int i, long j, boolean z) {
        this.A04 = c41797Jnk;
        this.A05 = c03g;
        this.A02 = c37105Hic;
        this.A06 = z;
        this.A01 = j;
        this.A03 = enumC25909CJh;
        this.A00 = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        try {
            C41797Jnk c41797Jnk = this.A04;
            AbstractC36438HSt.A1M(c41797Jnk, "standard_animation_setup");
            C03G c03g = this.A05;
            C37105Hic c37105Hic = this.A02;
            boolean z = this.A06;
            TimeInterpolator timeInterpolator = C37105Hic.A0D;
            c37105Hic.A08 = z;
            c37105Hic.A02 = this.A01 * 2000;
            ValueAnimator valueAnimator = c37105Hic.A04;
            if (valueAnimator != null) {
                valueAnimator.cancel();
                ValueAnimator valueAnimator2 = c37105Hic.A04;
                if (valueAnimator2 != null) {
                    valueAnimator2.removeAllUpdateListeners();
                }
                ValueAnimator valueAnimator3 = c37105Hic.A04;
                if (valueAnimator3 != null) {
                    valueAnimator3.removeAllListeners();
                }
            }
            c37105Hic.A06 = this.A03;
            c37105Hic.A01 = this.A00;
            RectF rectF = c37105Hic.A0C;
            rectF.set(rectF);
            AbstractC36438HSt.A1K(c41797Jnk, C0Es.A00, "standard_animation_setup", c03g);
        } catch (Throwable th) {
            AbstractC36438HSt.A1L(this.A04, "standard_animation_setup");
            throw th;
        }
    }
}
