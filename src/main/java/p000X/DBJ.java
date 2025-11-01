package p000X;

import android.animation.ValueAnimator;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.Fragment;
import com.facebook.common.callercontext.CallerContext;
import com.facebook.messaging.msys.thread.aibot.nullstate.view.AiBotNullStateSpaceView;
import dalvik.annotation.optimization.NeverInline;
import kotlin.jvm.functions.Function2;

/* loaded from: classes6.dex */
public final class DBJ implements ValueAnimator.AnimatorUpdateListener {

    /* renamed from: $t */
    public final int f1148$t;
    public final Object A00;
    public final Object A01;

    @NeverInline
    public DBJ(Object obj, Object obj2, int i) {
        this.f1148$t = i;
        this.A01 = obj2;
        this.A00 = obj;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        C2JG c2jg;
        Object obj;
        int i;
        switch (this.f1148$t) {
            case 0:
                C24750yX.A0G(valueAnimator, 0);
                if (((Fragment) this.A01).getContext() != null) {
                    ((ValueAnimator.AnimatorUpdateListener) this.A00).onAnimationUpdate(valueAnimator);
                    return;
                }
                return;
            case 1:
                Object animatedValue = ((ValueAnimator) this.A01).getAnimatedValue();
                C24750yX.A0K(animatedValue, "null cannot be cast to non-null type kotlin.Int");
                int iA01 = AnonymousClass001.A01(animatedValue);
                View view = (View) this.A00;
                ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
                layoutParams.height = iA01;
                view.setLayoutParams(layoutParams);
                return;
            case 2:
                Object animatedValue2 = ((ValueAnimator) this.A00).getAnimatedValue();
                C24750yX.A0K(animatedValue2, "null cannot be cast to non-null type kotlin.Int");
                int iA012 = AnonymousClass001.A01(animatedValue2);
                AiBotNullStateSpaceView aiBotNullStateSpaceView = (AiBotNullStateSpaceView) this.A01;
                aiBotNullStateSpaceView.A00 = iA012;
                aiBotNullStateSpaceView.requestLayout();
                return;
            case 3:
                C24750yX.A0G(valueAnimator, 0);
                float fA00 = AbstractC22361AkM.A00(valueAnimator);
                float height = fA00 * r1.getHeight();
                ((View) this.A01).setTranslationY(height);
                C44001wZ c44001wZ = (C44001wZ) this.A00;
                if (c44001wZ != null) {
                    C34871er c34871er = c44001wZ.A00;
                    CallerContext callerContext = C34871er.A1R;
                    ViewGroup viewGroup = c34871er.A07;
                    if (viewGroup == null) {
                        throw AnonymousClass001.A0O();
                    }
                    viewGroup.setTranslationY(height);
                    return;
                }
                return;
            case 4:
                C24750yX.A0G(valueAnimator, 0);
                c2jg = (C2JG) this.A00;
                obj = this.A01;
                i = 20;
                break;
            case 5:
                C24750yX.A0G(valueAnimator, 0);
                c2jg = (C2JG) this.A00;
                obj = this.A01;
                i = 21;
                break;
            case 6:
                C24750yX.A0G(valueAnimator, 0);
                c2jg = (C2JG) this.A00;
                obj = this.A01;
                i = 23;
                break;
            default:
                C24750yX.A0G(valueAnimator, 0);
                C45441zC c45441zC = ((C27547CxE) this.A01).A05;
                Object animatedValue3 = valueAnimator.getAnimatedValue();
                C24750yX.A0K(animatedValue3, "null cannot be cast to non-null type kotlin.Float");
                c45441zC.A00(animatedValue3);
                Function2 function2 = (Function2) this.A00;
                if (function2 != null) {
                    Object animatedValue4 = valueAnimator.getAnimatedValue();
                    C24750yX.A0K(animatedValue4, "null cannot be cast to non-null type kotlin.Float");
                    AbstractC22354AkF.A1Y(animatedValue4, function2, false);
                    return;
                }
                return;
        }
        c2jg.A05(new ED7(i, valueAnimator, obj));
    }
}
