package p000X;

import android.animation.ValueAnimator;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.AlphaAnimation;

/* renamed from: X.JcC */
/* loaded from: classes8.dex */
public abstract class AbstractC41103JcC {
    public static final ValueAnimator A00(View view, int i, int i2, long j) {
        C24750yX.A0G(view, 0);
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        layoutParams.height = i;
        ValueAnimator valueAnimatorA0R = AbstractC36437HSs.A0R(i, i2);
        valueAnimatorA0R.setDuration(j);
        valueAnimatorA0R.addUpdateListener(new C42061Jum(layoutParams, view, 1));
        return valueAnimatorA0R;
    }

    public static final AlphaAnimation A01(boolean z) {
        float f = 0.0f;
        float f2 = 1.0f;
        if (!z) {
            f = 1.0f;
            f2 = 0.0f;
        }
        AlphaAnimation alphaAnimation = new AlphaAnimation(f, f2);
        alphaAnimation.setDuration(500L);
        return alphaAnimation;
    }
}
