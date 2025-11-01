package p000X;

import android.animation.ArgbEvaluator;
import android.animation.ValueAnimator;
import android.graphics.LinearGradient;
import android.graphics.Shader;
import android.view.View;
import android.view.ViewGroup;
import com.facebook.wearable.mediastream.layouts.SupToggle;
import java.util.ArrayList;

/* renamed from: X.Jum */
/* loaded from: classes8.dex */
public final class C42061Jum implements ValueAnimator.AnimatorUpdateListener {

    /* renamed from: $t */
    public final int f2279$t;
    public final Object A00;
    public final Object A01;

    public C42061Jum(Object obj, Object obj2, int i) {
        this.f2279$t = i;
        this.A01 = obj2;
        this.A00 = obj;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        View view;
        switch (this.f2279$t) {
            case 0:
                C24750yX.A0G(valueAnimator, 0);
                view = ((AbstractC39182Ii6) this.A01).A04;
                if (view != null) {
                    ((ViewGroup.LayoutParams) this.A00).height = AbstractC36439HSu.A03(valueAnimator);
                    break;
                } else {
                    return;
                }
            case 1:
                ((ViewGroup.LayoutParams) this.A00).height = AbstractC36439HSu.A02(valueAnimator);
                view = (View) this.A01;
                break;
            case 2:
                ((AbstractC39237Ik9) this.A01).A08.setTranslationY(AbstractC22361AkM.A00((ValueAnimator) this.A00));
                return;
            case 3:
                AbstractC36438HSt.A1B(((SupToggle) this.A01).A0A, AbstractC36439HSu.A03((ValueAnimator) this.A00));
                return;
            default:
                C24750yX.A0G(valueAnimator, 0);
                float fA00 = AbstractC22361AkM.A00(valueAnimator);
                C37235Hl1 c37235Hl1 = (C37235Hl1) this.A01;
                float height = (c37235Hl1.getHeight() * 3) / 4.0f;
                int[] iArr = C37235Hl1.A0E;
                int[] iArr2 = C37235Hl1.A0F;
                ArgbEvaluator argbEvaluator = (ArgbEvaluator) this.A00;
                int iMin = Math.min(4, 4);
                ArrayList arrayListA0u = AnonymousClass001.A0u(iMin);
                for (int i = 0; i < iMin; i++) {
                    Object objEvaluate = argbEvaluator.evaluate(fA00, Integer.valueOf(iArr[i]), Integer.valueOf(iArr2[i]));
                    C24750yX.A0K(objEvaluate, "null cannot be cast to non-null type kotlin.Int");
                    arrayListA0u.add(objEvaluate);
                }
                c37235Hl1.A05.setShader(new LinearGradient(height, AbstractC36435HSq.A05(c37235Hl1) - height, AbstractC36435HSq.A04(c37235Hl1) - height, height, AbstractC12100Xa.A18(arrayListA0u), C37235Hl1.A0D, Shader.TileMode.CLAMP));
                c37235Hl1.invalidate();
                return;
        }
        view.requestLayout();
    }
}
