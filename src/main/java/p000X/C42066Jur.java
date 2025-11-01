package p000X;

import android.animation.ArgbEvaluator;
import android.animation.ValueAnimator;

/* renamed from: X.Jur */
/* loaded from: classes8.dex */
public final class C42066Jur implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ int A00;
    public final /* synthetic */ int A01;
    public final /* synthetic */ int A02;
    public final /* synthetic */ int A03;
    public final /* synthetic */ ArgbEvaluator A04;
    public final /* synthetic */ J7l A05;

    public C42066Jur(ArgbEvaluator argbEvaluator, J7l j7l, int i, int i2, int i3, int i4) {
        this.A04 = argbEvaluator;
        this.A03 = i;
        this.A02 = i2;
        this.A01 = i3;
        this.A00 = i4;
        this.A05 = j7l;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        C24750yX.A0G(valueAnimator, 0);
        float animatedFraction = valueAnimator.getAnimatedFraction();
        ArgbEvaluator argbEvaluator = this.A04;
        Object objEvaluate = argbEvaluator.evaluate(animatedFraction, Integer.valueOf(this.A03), Integer.valueOf(this.A02));
        C24750yX.A0K(objEvaluate, "null cannot be cast to non-null type kotlin.Int");
        int iA01 = AnonymousClass001.A01(objEvaluate);
        Object objEvaluate2 = argbEvaluator.evaluate(animatedFraction, Integer.valueOf(this.A01), Integer.valueOf(this.A00));
        C24750yX.A0K(objEvaluate2, "null cannot be cast to non-null type kotlin.Int");
        int iA012 = AnonymousClass001.A01(objEvaluate2);
        J7l j7l = this.A05;
        j7l.A0B.A00.A1S(iA01, iA012);
        C40263J7e c40263J7e = j7l.A0C.A0k;
        if (c40263J7e != null) {
            c40263J7e.A00 = iA01;
            c40263J7e.A03.setBackgroundColor(iA01);
        }
    }
}
