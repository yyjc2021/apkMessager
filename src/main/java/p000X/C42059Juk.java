package p000X;

import android.animation.ValueAnimator;
import android.view.View;
import android.view.ViewGroup;
import dalvik.annotation.optimization.NeverInline;

/* renamed from: X.Juk, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C42059Juk implements ValueAnimator.AnimatorUpdateListener {

    /* renamed from: $t */
    public final int f2277$t;
    public final Object A00;
    public final Object A01;

    @NeverInline
    public C42059Juk(Object obj, Object obj2, int i) {
        this.f2277$t = i;
        this.A00 = obj2;
        this.A01 = obj;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public void onAnimationUpdate(ValueAnimator valueAnimator) {
        switch (this.f2277$t) {
            case 0:
                ((C6Z1) this.A00).A00 = AbstractC36438HSt.A04(valueAnimator);
                ((View) this.A01).invalidate();
                break;
            case 1:
                C24750yX.A0G(valueAnimator, 0);
                Object animatedValue = valueAnimator.getAnimatedValue();
                C24750yX.A0K(animatedValue, "null cannot be cast to non-null type kotlin.Int");
                Number number = (Number) animatedValue;
                int iIntValue = number.intValue();
                View view = ((C1514772y) this.A01).A00;
                ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
                if (layoutParams != null) {
                    layoutParams.height = iIntValue;
                    view.setLayoutParams(layoutParams);
                    view.requestLayout();
                }
                AbstractC22352AkD.A1V(this.A00, number);
                break;
            default:
                ((C125895wF) this.A01).A08(AbstractC36438HSt.A04(valueAnimator));
                break;
        }
    }
}
