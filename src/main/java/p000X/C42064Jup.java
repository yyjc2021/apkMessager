package p000X;

import android.animation.ValueAnimator;

/* renamed from: X.Jup */
/* loaded from: classes8.dex */
public final class C42064Jup implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ float A00;
    public final /* synthetic */ float A01;
    public final /* synthetic */ float A02;
    public final /* synthetic */ C37232Hkw A03;

    public C42064Jup(C37232Hkw c37232Hkw, float f, float f2, float f3) {
        this.A03 = c37232Hkw;
        this.A01 = f;
        this.A00 = f2;
        this.A02 = f3;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        C24750yX.A0G(valueAnimator, 0);
        C37232Hkw c37232Hkw = this.A03;
        c37232Hkw.A02 = AbstractC22361AkM.A00(valueAnimator);
        float animatedFraction = valueAnimator.getAnimatedFraction();
        c37232Hkw.A06 = (int) (animatedFraction < 0.5f ? 255.0f * animatedFraction : (1.0f - animatedFraction) * 255.0f);
        int i = c37232Hkw.A07;
        if (i > 0 && c37232Hkw.A08 == i && valueAnimator.getAnimatedFraction() > 0.5f) {
            c37232Hkw.A06 = Math.max(c37232Hkw.A06, 32);
            c37232Hkw.A02 = Math.min(c37232Hkw.A02, this.A01);
        }
        float f = c37232Hkw.A02;
        float f2 = this.A00;
        float f3 = f2 - this.A02;
        float f4 = f - (f3 * 0.5f);
        c37232Hkw.A03 = f4;
        if (f4 <= f3) {
            float f5 = f4 + f3;
            c37232Hkw.A03 = f5;
            if (f5 > f2) {
                c37232Hkw.A03 = f5 - f3;
            }
        }
        float animatedFraction2 = valueAnimator.getAnimatedFraction() - 0.5f;
        if (animatedFraction2 <= 0.0f) {
            animatedFraction2 += 1.0f;
        }
        c37232Hkw.A09 = (int) (animatedFraction2 < 0.5f ? 255.0f * animatedFraction2 : 255.0f * (1.0f - animatedFraction2));
        c37232Hkw.invalidate();
    }
}
