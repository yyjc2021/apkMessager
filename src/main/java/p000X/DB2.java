package p000X;

import android.animation.Animator;
import android.animation.AnimatorSet;
import android.view.View;
import android.view.ViewPropertyAnimator;
import android.view.animation.Interpolator;
import android.view.animation.PathInterpolator;
import java.util.concurrent.ConcurrentLinkedQueue;
import kotlin.jvm.functions.Function0;

/* loaded from: classes6.dex */
public abstract class DB2 {
    public static final Interpolator A00 = new PathInterpolator(0.3f, 0.0f, 0.36f, 1.0f);

    public static final long A00(View view, View view2, Function0 function0) {
        C18P.A1I(view2, function0);
        view.setPivotX(view.getWidth());
        view.setPivotY(view.getHeight());
        ViewPropertyAnimator viewPropertyAnimatorWithEndAction = AbstractC22363AkO.A0B(view.animate(), 0.55f).x(view2.getWidth() - view.getWidth()).y(view2.getHeight() - view.getHeight()).alpha(1.0f).setInterpolator(A00).setDuration(1000L).withEndAction(new RunnableC28678Df1(function0));
        C24750yX.A0C(viewPropertyAnimatorWithEndAction);
        viewPropertyAnimatorWithEndAction.start();
        return 1000L;
    }

    public static final long A01(View view, Function0 function0) {
        C24750yX.A0G(function0, 1);
        ViewPropertyAnimator viewPropertyAnimatorWithEndAction = AbstractC22363AkO.A0B(view.animate(), 1.0f).x(0.0f).y(0.0f).alpha(1.0f).setInterpolator(A00).setDuration(1000L).withEndAction(new RunnableC28679Df2(function0));
        C24750yX.A0C(viewPropertyAnimatorWithEndAction);
        viewPropertyAnimatorWithEndAction.start();
        return 1000L;
    }

    public static final long A02(View view, Function0 function0) {
        C24750yX.A0I(view, function0);
        A05(view);
        AbstractC22354AkF.A16(AbstractC22363AkO.A0B(view.animate().x(0.0f).y(0.0f), 1.0f).alpha(1.0f).setDuration(500L).setInterpolator(A00), new RunnableC28680Df3(function0));
        return 500L;
    }

    public static final ViewPropertyAnimator A03(View view, Function0 function0) {
        if (view.getAlpha() == 1.0f) {
            return null;
        }
        A05(view);
        return AbstractC22363AkO.A0B(view.animate(), 1.0f).alpha(1.0f).setDuration(500L).setInterpolator(A00).withEndAction(new RunnableC28681Df4(function0));
    }

    public static final ViewPropertyAnimator A04(View view, Function0 function0) {
        if (view.getAlpha() == 0.0f) {
            function0.invoke();
            return null;
        }
        A05(view);
        return AbstractC22363AkO.A0B(view.animate(), 1.0f).alpha(0.0f).setDuration(500L).setInterpolator(A00);
    }

    public static final void A05(View view) {
        view.setPivotX(view.getMeasuredWidth() / 2.0f);
        view.setPivotY(view.getMeasuredHeight() / 2.0f);
    }

    public static final void A06(View view, View view2, Function0 function0) {
        Animator animator;
        boolean zA0V = C24750yX.A0V(view, view2);
        C27530Cwm c27530Cwm = new C27530Cwm();
        C29642Dvx c29642Dvx = C29642Dvx.A00;
        C24750yX.A0G(c29642Dvx, zA0V ? 1 : 0);
        Object tag = view.getTag();
        if ((tag instanceof AnimatorSet) && (animator = (Animator) tag) != null) {
            animator.cancel();
        }
        ViewPropertyAnimator viewPropertyAnimatorWithEndAction = AbstractC22363AkO.A0B(view.animate().x(0.0f).y(0.0f), 1.0f).setDuration(500L).setInterpolator(A00).withEndAction(new RunnableC28681Df4(c29642Dvx));
        C24750yX.A0C(viewPropertyAnimatorWithEndAction);
        ConcurrentLinkedQueue concurrentLinkedQueue = c27530Cwm.A01;
        concurrentLinkedQueue.add(new C27205Cqa(C24750yX.A07(viewPropertyAnimatorWithEndAction)));
        concurrentLinkedQueue.add(new C27205Cqa(AbstractC061004r.A0C(new ViewPropertyAnimator[]{A03(view, C29635Dvq.A00), A04(view2, C29637Dvs.A00)})));
        c27530Cwm.A00 = function0;
        c27530Cwm.A00();
    }
}
