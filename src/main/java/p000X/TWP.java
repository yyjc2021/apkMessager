package p000X;

import android.animation.ValueAnimator;
import android.view.View;
import android.view.WindowManager;

/* loaded from: classes11.dex */
public final class TWP implements ValueAnimator.AnimatorUpdateListener {

    /* renamed from: $t */
    public final int f3332$t;
    public final Object A00;

    public TWP(Object obj, int i) {
        this.f3332$t = i;
        this.A00 = obj;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        switch (this.f3332$t) {
            case 0:
                C56319S0n c56319S0n = (C56319S0n) this.A00;
                if (c56319S0n.A1W != null) {
                    float fA00 = C18N.A00(valueAnimator.getAnimatedValue());
                    THE the = c56319S0n.A1W;
                    C56618SLt c56618SLt = the.A04;
                    WindowManager.LayoutParams layoutParamsA00 = S15.A00(c56618SLt);
                    if (layoutParamsA00.alpha != fA00) {
                        layoutParamsA00.alpha = fA00;
                        S15.A01(c56618SLt);
                    }
                    C56619SLu c56619SLu = the.A05;
                    WindowManager.LayoutParams layoutParamsA002 = S15.A00(c56619SLu);
                    if (layoutParamsA002.alpha != fA00) {
                        layoutParamsA002.alpha = fA00;
                        S15.A01(c56619SLu);
                        break;
                    }
                }
                break;
            case 1:
                ((View) this.A00).postInvalidate();
                break;
            default:
                C24750yX.A0G(valueAnimator, 0);
                TNG tng = ((C59547Ts7) this.A00).A01;
                Object animatedValue = valueAnimator.getAnimatedValue();
                C24750yX.A0K(animatedValue, AbstractC76793hO.A00(0));
                tng.A04(C18N.A00(animatedValue));
                break;
        }
    }
}
