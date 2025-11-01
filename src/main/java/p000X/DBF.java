package p000X;

import android.animation.Animator;
import android.animation.ValueAnimator;
import android.view.View;
import androidx.fragment.app.Fragment;
import kotlin.jvm.functions.Function2;

/* loaded from: classes6.dex */
public final class DBF implements Animator.AnimatorListener {

    /* renamed from: $t */
    public final int f1147$t;
    public final Object A00;
    public final Object A01;

    public DBF(Object obj, Object obj2, int i) {
        this.f1147$t = i;
        this.A00 = obj2;
        this.A01 = obj;
    }

    @Override // android.animation.Animator.AnimatorListener
    public void onAnimationCancel(Animator animator) {
        Function2 function2;
        if (5 - this.f1147$t != 0 || (function2 = (Function2) this.A00) == null) {
            return;
        }
        Object animatedValue = ((ValueAnimator) this.A01).getAnimatedValue();
        C24750yX.A0K(animatedValue, "null cannot be cast to non-null type kotlin.Float");
        function2.invoke(animatedValue, AnonymousClass001.A0K());
    }

    @Override // android.animation.Animator.AnimatorListener
    public void onAnimationEnd(Animator animator) {
        Object obj;
        switch (this.f1147$t) {
            case 0:
                obj = this.A01;
                break;
            case 1:
                if (((Fragment) this.A01).getContext() != null) {
                    AbstractC22352AkD.A1R(this.A00);
                    return;
                }
                return;
            case 2:
                C24750yX.A0G(animator, 0);
                if (this.A00 == C0RG.A00) {
                    C27235Cr9 c27235Cr9 = ((C1088959k) this.A01).A03;
                    B67 b67 = c27235Cr9.A00;
                    if (b67.A08) {
                        B67.A02(b67, C0RG.A01, null, c27235Cr9.A01, c27235Cr9.A02);
                    }
                    animator.removeAllListeners();
                    return;
                }
                return;
            case 3:
                if (!((C27793D4m) this.A01).A03) {
                    obj = this.A00;
                    break;
                } else {
                    return;
                }
            case 4:
                AbstractC22352AkD.A1R(this.A00);
                C0ID.A00((Animator) this.A01);
                return;
            case 5:
                return;
            default:
                Function2 function2 = (Function2) this.A00;
                if (function2 != null) {
                    Object animatedValue = ((ValueAnimator) this.A01).getAnimatedValue();
                    C24750yX.A0K(animatedValue, "null cannot be cast to non-null type kotlin.Float");
                    function2.invoke(animatedValue, AnonymousClass001.A0K());
                    return;
                }
                return;
        }
        ((View) obj).setVisibility(8);
    }

    @Override // android.animation.Animator.AnimatorListener
    public void onAnimationRepeat(Animator animator) {
    }

    @Override // android.animation.Animator.AnimatorListener
    public void onAnimationStart(Animator animator) {
    }
}
