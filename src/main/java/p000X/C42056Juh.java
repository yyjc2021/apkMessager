package p000X;

import android.animation.ValueAnimator;
import android.view.View;

/* renamed from: X.Juh, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C42056Juh implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ int A00;
    public final /* synthetic */ int A01;
    public final /* synthetic */ C136426aV A02;

    public C42056Juh(C136426aV c136426aV, int i, int i2) {
        this.A02 = c136426aV;
        this.A01 = i;
        this.A00 = i2;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public void onAnimationUpdate(ValueAnimator valueAnimator) {
        C24750yX.A0G(valueAnimator, 0);
        C136426aV c136426aV = this.A02;
        int iA03 = AbstractC36439HSu.A03(valueAnimator);
        C29T c29t = C136426aV.A0a;
        View view = c136426aV.A08;
        if (view != null) {
            view.setTranslationY(iA03);
            AbstractC186008pI.A00(view);
        }
        View view2 = c136426aV.A09;
        float alpha = view2 != null ? view2.getAlpha() : 0.0f;
        float animatedFraction = this.A01 < this.A00 ? alpha * (1.0f - valueAnimator.getAnimatedFraction()) : alpha + ((1.0f - alpha) * valueAnimator.getAnimatedFraction());
        View view3 = c136426aV.A09;
        if (view3 != null) {
            view3.setAlpha(animatedFraction);
        }
    }
}
