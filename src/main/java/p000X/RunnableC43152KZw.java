package p000X;

import android.animation.Animator;
import android.animation.AnimatorSet;
import android.animation.TimeInterpolator;
import android.animation.ValueAnimator;
import android.graphics.Paint;
import android.graphics.RectF;
import java.util.Iterator;
import java.util.List;

/* renamed from: X.KZw, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class RunnableC43152KZw implements Runnable {
    public static final String __redex_internal_original_name = "FDSMainThreadGlimmerDrawable$prepareAnimator$lambda$6$$inlined$tracePoint$1";
    public final /* synthetic */ int A00;
    public final /* synthetic */ long A01;
    public final /* synthetic */ C41601rw A02;
    public final /* synthetic */ D50 A03;
    public final /* synthetic */ C37105Hic A04;
    public final /* synthetic */ EnumC25909CJh A05;
    public final /* synthetic */ C41797Jnk A06;
    public final /* synthetic */ C03G A07;

    public RunnableC43152KZw(C41601rw c41601rw, D50 d50, C37105Hic c37105Hic, EnumC25909CJh enumC25909CJh, C41797Jnk c41797Jnk, C03G c03g, int i, long j) {
        this.A06 = c41797Jnk;
        this.A07 = c03g;
        this.A04 = c37105Hic;
        this.A05 = enumC25909CJh;
        this.A00 = i;
        this.A03 = d50;
        this.A02 = c41601rw;
        this.A01 = j;
    }

    @Override // java.lang.Runnable
    public final void run() {
        AnimatorSet animatorSet;
        Animator[] animatorArr;
        List childAnimations;
        try {
            C41797Jnk c41797Jnk = this.A06;
            AbstractC36438HSt.A1M(c41797Jnk, "flat_tail_load_setup");
            C03G c03g = this.A07;
            C37105Hic c37105Hic = this.A04;
            TimeInterpolator timeInterpolator = C37105Hic.A0D;
            AnimatorSet animatorSet2 = c37105Hic.A03;
            if (animatorSet2 != null) {
                animatorSet2.cancel();
                AnimatorSet animatorSet3 = c37105Hic.A03;
                if (animatorSet3 == null || (childAnimations = animatorSet3.getChildAnimations()) == null) {
                    childAnimations = C17700kr.A00;
                }
                Iterator it = childAnimations.iterator();
                while (it.hasNext()) {
                    ((Animator) it.next()).removeAllListeners();
                }
                AnimatorSet animatorSet4 = c37105Hic.A03;
                if (animatorSet4 != null) {
                    animatorSet4.removeAllListeners();
                }
            }
            c37105Hic.A06 = this.A05;
            c37105Hic.A01 = this.A00;
            RectF rectF = c37105Hic.A0C;
            rectF.set(rectF);
            Paint paint = c37105Hic.A0B;
            paint.reset();
            AbstractC36437HSs.A1D(paint);
            D50 d50 = this.A03;
            paint.setColor(this.A02.A00(EnumC41571rt.A0m));
            int iRound = Math.round(178.5f);
            c37105Hic.setAlpha(iRound);
            AnimatorSet animatorSetA0Q = AbstractC36435HSq.A0Q();
            c37105Hic.A03 = animatorSetA0Q;
            animatorSetA0Q.setStartDelay((d50.A00 % 10) * d50.A01);
            if (this.A01 == 1) {
                animatorSet = c37105Hic.A03;
                if (animatorSet != null) {
                    ValueAnimator valueAnimatorOfInt = ValueAnimator.ofInt(iRound, Math.round(15.299999f), Math.round(30.599998f));
                    valueAnimatorOfInt.addUpdateListener(c37105Hic.A09);
                    valueAnimatorOfInt.setDuration(2000L);
                    animatorArr = new Animator[]{valueAnimatorOfInt, C37105Hic.A00(c37105Hic)};
                    animatorSet.playSequentially(animatorArr);
                }
            } else {
                animatorSet = c37105Hic.A03;
                if (animatorSet != null) {
                    ValueAnimator valueAnimatorOfInt2 = ValueAnimator.ofInt(iRound, Math.round(15.299999f), Math.round(89.25f), Math.round(12.75f), Math.round(30.599998f));
                    if (valueAnimatorOfInt2 != null) {
                        valueAnimatorOfInt2.addUpdateListener(c37105Hic.A09);
                        valueAnimatorOfInt2.setDuration(4000L);
                    }
                    C24750yX.A0F(valueAnimatorOfInt2);
                    animatorArr = new Animator[]{valueAnimatorOfInt2, C37105Hic.A00(c37105Hic)};
                    animatorSet.playSequentially(animatorArr);
                }
            }
            c37105Hic.A05 = d50;
            AbstractC36438HSt.A1K(c41797Jnk, C0Es.A00, "flat_tail_load_setup", c03g);
        } catch (Throwable th) {
            AbstractC36438HSt.A1L(this.A06, "flat_tail_load_setup");
            throw th;
        }
    }
}
