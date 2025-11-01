package p000X;

import android.animation.AnimatorSet;
import android.animation.ValueAnimator;
import android.view.View;
import android.widget.TextView;

/* loaded from: classes8.dex */
public final class JYJ {
    public float A00;
    public float A01;
    public int A02;
    public int A03;
    public View A04;
    public View A05;
    public View A06;
    public TextView A07;
    public TextView A08;

    public static final AnimatorSet.Builder A00(AnimatorSet animatorSet, JYJ jyj, boolean z) {
        int i = 0;
        int i2 = jyj.A03;
        int i3 = jyj.A02;
        int i4 = 0;
        if (z) {
            i4 = i2;
            i = i3;
            i2 = 0;
            i3 = 0;
        }
        View view = jyj.A06;
        C24750yX.A0F(view);
        AnimatorSet.Builder builderPlay = animatorSet.play(AbstractC41103JcC.A00(view, i4, i2, 500L));
        View view2 = jyj.A04;
        C24750yX.A0F(view2);
        AnimatorSet.Builder builderWith = builderPlay.with(AbstractC41103JcC.A00(view2, i, i3, 500L));
        boolean z2 = !z;
        view.startAnimation(AbstractC41103JcC.A01(z2));
        view2.startAnimation(AbstractC41103JcC.A01(z2));
        C24750yX.A0F(builderWith);
        return builderWith;
    }

    public final void A01(boolean z) {
        float f;
        float f2;
        View view = this.A06;
        if (view != null) {
            view.setVisibility(0);
        }
        View view2 = this.A04;
        if (view2 != null) {
            view2.setVisibility(0);
        }
        View view3 = this.A05;
        if (view3 != null) {
            view3.setClickable(false);
        }
        if (z) {
            f = this.A01;
            f2 = this.A00;
        } else {
            f = this.A00;
            f2 = this.A01;
        }
        AnimatorSet animatorSetA0Q = AbstractC36435HSq.A0Q();
        AnimatorSet.Builder builderA00 = A00(animatorSetA0Q, this, z);
        TextView textView = this.A07;
        if (textView != null) {
            float[] fArrA1Y = AbstractC36435HSq.A1Y();
            AbstractC36436HSr.A1X(fArrA1Y, f, f2);
            ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(fArrA1Y);
            valueAnimatorOfFloat.setDuration(500L);
            C36458HTw.A03(valueAnimatorOfFloat, textView, 27);
            builderA00.with(valueAnimatorOfFloat);
        }
        animatorSetA0Q.addListener(new C37014Hh9(this, 1, z));
        C0ID.A00(animatorSetA0Q);
    }

    public final void A02(boolean z) {
        View view = this.A06;
        if (z) {
            C24750yX.A0F(view);
            view.setVisibility(0);
            AbstractC36438HSt.A1B(view, this.A03);
            View view2 = this.A04;
            C24750yX.A0F(view2);
            view2.setVisibility(0);
            AbstractC36438HSt.A1B(view2, this.A02);
            TextView textView = this.A07;
            C24750yX.A0F(textView);
            textView.setTextSize(this.A00);
            textView.setVisibility(4);
            TextView textView2 = this.A08;
            if (textView2 != null) {
                textView2.setTextSize(this.A01);
                textView2.setVisibility(0);
                return;
            }
            return;
        }
        C24750yX.A0F(view);
        view.setVisibility(8);
        AbstractC36438HSt.A1B(view, 0);
        View view3 = this.A04;
        C24750yX.A0F(view3);
        view3.setVisibility(8);
        AbstractC36438HSt.A1B(view3, 0);
        TextView textView3 = this.A07;
        C24750yX.A0F(textView3);
        textView3.setTextSize(this.A00);
        textView3.setVisibility(0);
        TextView textView4 = this.A08;
        if (textView4 != null) {
            textView4.setTextSize(this.A01);
            textView4.setVisibility(4);
        }
    }
}
