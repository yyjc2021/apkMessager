package p000X;

import android.animation.ValueAnimator;

/* renamed from: X.Jun, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C42062Jun implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ float A00;
    public final /* synthetic */ C45441zC A01;
    public final /* synthetic */ C45441zC A02;

    public C42062Jun(C45441zC c45441zC, C45441zC c45441zC2, float f) {
        this.A01 = c45441zC;
        this.A02 = c45441zC2;
        this.A00 = f;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        Number number;
        Number number2;
        Number number3;
        Number number4;
        C24750yX.A0G(valueAnimator, 0);
        C45441zC c45441zC = this.A01;
        float fA00 = C18N.A00(c45441zC.A00);
        C45441zC c45441zC2 = this.A02;
        float fA002 = C18N.A00(c45441zC2.A00);
        float fFloatValue = 0.0f;
        Object animatedValue = valueAnimator.getAnimatedValue();
        boolean z = animatedValue instanceof Float;
        if (fA00 < fA002) {
            AbstractC22354AkF.A1M(c45441zC2, (!z || (number4 = (Number) animatedValue) == null) ? 0.0f : number4.floatValue());
            Object animatedValue2 = valueAnimator.getAnimatedValue();
            if ((animatedValue2 instanceof Float) && (number3 = (Number) animatedValue2) != null) {
                fFloatValue = number3.floatValue();
            }
            AbstractC22354AkF.A1M(c45441zC, fFloatValue - this.A00);
            return;
        }
        AbstractC22354AkF.A1M(c45441zC, (!z || (number2 = (Number) animatedValue) == null) ? 0.0f : number2.floatValue());
        Object animatedValue3 = valueAnimator.getAnimatedValue();
        if ((animatedValue3 instanceof Float) && (number = (Number) animatedValue3) != null) {
            fFloatValue = number.floatValue();
        }
        AbstractC22354AkF.A1M(c45441zC2, fFloatValue - this.A00);
    }
}
