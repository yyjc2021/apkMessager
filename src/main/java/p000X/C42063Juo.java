package p000X;

import android.animation.ArgbEvaluator;
import android.animation.ValueAnimator;
import android.view.View;
import android.view.ViewGroup;

/* renamed from: X.Juo */
/* loaded from: classes8.dex */
public final class C42063Juo implements ValueAnimator.AnimatorUpdateListener {

    /* renamed from: $t */
    public final int f2280$t;
    public final int A00;
    public final Object A01;
    public final Object A02;

    public C42063Juo(int i, int i2, Object obj, Object obj2) {
        this.f2280$t = i2;
        this.A01 = obj;
        this.A02 = obj2;
        this.A00 = i;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        if (this.f2280$t == 0) {
            C24750yX.A0G(valueAnimator, 0);
            float fA00 = AbstractC22361AkM.A00(valueAnimator);
            ArgbEvaluator argbEvaluator = (ArgbEvaluator) this.A01;
            C45441zC c45441zC = (C45441zC) this.A02;
            Object objEvaluate = argbEvaluator.evaluate(fA00, c45441zC.A00, Integer.valueOf(this.A00));
            C24750yX.A0K(objEvaluate, "null cannot be cast to non-null type kotlin.Int");
            c45441zC.A00(objEvaluate);
            return;
        }
        C24750yX.A0G(valueAnimator, 0);
        int iA03 = AbstractC36439HSu.A03(valueAnimator);
        View view = (View) this.A02;
        view.setTranslationY(iA03);
        if (iA03 == this.A00) {
            ((ViewGroup.LayoutParams) this.A01).height = 0;
            view.requestLayout();
        }
    }
}
