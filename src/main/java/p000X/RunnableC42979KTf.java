package p000X;

import android.animation.AnimatorSet;
import android.animation.ValueAnimator;
import android.view.ViewGroup;

/* renamed from: X.KTf */
/* loaded from: classes8.dex */
public final class RunnableC42979KTf implements Runnable {
    public static final String __redex_internal_original_name = "BaseTransientBottomBar$10";
    public final /* synthetic */ AbstractC41920Jrl A00;

    public RunnableC42979KTf(AbstractC41920Jrl abstractC41920Jrl) {
        this.A00 = abstractC41920Jrl;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // java.lang.Runnable
    public void run() {
        ValueAnimator valueAnimator;
        AbstractC41920Jrl abstractC41920Jrl = this.A00;
        AbstractC37304Hmt abstractC37304Hmt = abstractC41920Jrl.A0C;
        if (abstractC37304Hmt != null) {
            if (abstractC37304Hmt.getParent() != null) {
                abstractC37304Hmt.setVisibility(0);
            }
            if (abstractC37304Hmt.A00 == 1) {
                ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                valueAnimatorOfFloat.setInterpolator(JK0.A03);
                valueAnimatorOfFloat.addUpdateListener(new C36458HTw(abstractC41920Jrl, 55));
                ValueAnimator valueAnimatorOfFloat2 = ValueAnimator.ofFloat(0.8f, 1.0f);
                valueAnimatorOfFloat2.setInterpolator(JK0.A04);
                valueAnimatorOfFloat2.addUpdateListener(new C36458HTw(abstractC41920Jrl, 56));
                AnimatorSet animatorSetA0Q = AbstractC36435HSq.A0Q();
                AbstractC36436HSr.A0v(valueAnimatorOfFloat, valueAnimatorOfFloat2, animatorSetA0Q);
                animatorSetA0Q.setDuration(150L);
                C36896Hf6.A00(animatorSetA0Q, abstractC41920Jrl, 32);
                valueAnimator = animatorSetA0Q;
            } else {
                AbstractC37304Hmt abstractC37304Hmt2 = abstractC41920Jrl.A0C;
                int height = abstractC37304Hmt2.getHeight();
                ViewGroup.LayoutParams layoutParams = abstractC37304Hmt2.getLayoutParams();
                if (layoutParams instanceof ViewGroup.MarginLayoutParams) {
                    height += ((ViewGroup.MarginLayoutParams) layoutParams).bottomMargin;
                }
                abstractC41920Jrl.A0C.setTranslationY(height);
                ValueAnimator valueAnimator2 = new ValueAnimator();
                valueAnimator2.setIntValues(height, 0);
                valueAnimator2.setInterpolator(JK0.A02);
                valueAnimator2.setDuration(250L);
                C36896Hf6.A00(valueAnimator2, abstractC41920Jrl, 33);
                valueAnimator2.addUpdateListener(new C36458HTw(abstractC41920Jrl, 57));
                valueAnimator = valueAnimator2;
            }
            C0ID.A00(valueAnimator);
        }
    }
}
