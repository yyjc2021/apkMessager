package p000X;

import android.animation.Animator;
import android.animation.ValueAnimator;
import android.view.View;
import android.view.ViewGroup;
import kotlin.jvm.functions.Function1;

/* renamed from: X.72y */
/* loaded from: classes4.dex */
public final class C1514772y {
    public final View A00;
    public final long A01;

    public C1514772y(View view, long j) {
        this.A00 = view;
        this.A01 = j;
    }

    public final void A00(Animator.AnimatorListener animatorListener, Function1 function1, int i) {
        int i2 = i;
        ViewGroup.LayoutParams layoutParams = this.A00.getLayoutParams();
        if (layoutParams != null) {
            i2 = layoutParams.height;
        }
        ValueAnimator valueAnimatorOfInt = ValueAnimator.ofInt(i2, i);
        valueAnimatorOfInt.setDuration(this.A01);
        valueAnimatorOfInt.addUpdateListener(new C42059Juk(this, function1, 1));
        if (animatorListener != null) {
            valueAnimatorOfInt.addListener(animatorListener);
        }
        C0ID.A00(valueAnimatorOfInt);
    }
}
