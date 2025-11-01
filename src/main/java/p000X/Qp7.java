package p000X;

import android.animation.ValueAnimator;
import android.widget.ImageView;

/* loaded from: classes10.dex */
public final class Qp7 implements ValueAnimator.AnimatorUpdateListener {

    /* renamed from: $t */
    public final int f3129$t;
    public final Object A00;

    public Qp7(C52799PtZ c52799PtZ, int i) {
        this.f3129$t = i;
        this.A00 = c52799PtZ;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        ImageView imageView;
        int i = this.f3129$t;
        C24750yX.A0G(valueAnimator, 0);
        C52799PtZ c52799PtZ = (C52799PtZ) this.A00;
        switch (i) {
            case 0:
            case 1:
                imageView = c52799PtZ.A0A;
                break;
            case 2:
            case 3:
                imageView = c52799PtZ.A0B;
                break;
            default:
                imageView = c52799PtZ.A0C;
                break;
        }
        Object animatedValue = valueAnimator.getAnimatedValue();
        C24750yX.A0K(animatedValue, AnonymousClass000.A00(15));
        imageView.setColorFilter(AnonymousClass001.A01(animatedValue));
    }
}
