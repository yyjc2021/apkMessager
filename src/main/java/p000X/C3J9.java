package p000X;

import android.animation.ValueAnimator;
import android.view.View;

/* renamed from: X.3J9 */
/* loaded from: classes2.dex */
public final class C3J9 {
    public ValueAnimator A00;

    public final void A00(View view, C44001wZ c44001wZ) {
        ValueAnimator valueAnimator = this.A00;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(-1.0f, 0.0f);
        this.A00 = valueAnimatorOfFloat;
        if (valueAnimatorOfFloat != null) {
            valueAnimatorOfFloat.setDuration(300L);
        }
        ValueAnimator valueAnimator2 = this.A00;
        if (valueAnimator2 != null) {
            valueAnimator2.addUpdateListener(new DBJ(c44001wZ, view, 3));
        }
        ValueAnimator valueAnimator3 = this.A00;
        if (valueAnimator3 != null) {
            C0ID.A00(valueAnimator3);
        }
    }
}
