package p000X;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import com.facebook.litho.LithoView;
import com.facebook.messaging.reactions.plugins.reactionsactionsdrawer.contextmenu.ReactionsContextMenuPresenter;
import com.facebook.messaging.reactions.plugins.reactionsactionsdrawer.themed.ThemedReactionsActionDrawerPresenter;

/* loaded from: classes11.dex */
public final class TWN implements Animator.AnimatorListener {

    /* renamed from: $t */
    public final int f3331$t;
    public final Object A00;
    public final Object A01;
    public final Object A02;

    public TWN(int i, Object obj, Object obj2, Object obj3) {
        this.f3331$t = i;
        this.A00 = obj;
        this.A02 = obj3;
        this.A01 = obj2;
    }

    private final void A00() {
        ViewGroup viewGroup;
        ReactionsContextMenuPresenter reactionsContextMenuPresenter = (ReactionsContextMenuPresenter) this.A02;
        LithoView lithoView = reactionsContextMenuPresenter.A03;
        if (lithoView != null) {
            ViewParent parent = ((View) this.A01).getParent();
            if ((parent instanceof ViewGroup) && (viewGroup = (ViewGroup) parent) != null) {
                viewGroup.removeView(lithoView);
            }
        }
        reactionsContextMenuPresenter.A03 = null;
    }

    private final void A01() {
        ViewGroup viewGroup;
        ThemedReactionsActionDrawerPresenter themedReactionsActionDrawerPresenter = (ThemedReactionsActionDrawerPresenter) this.A02;
        LithoView lithoView = themedReactionsActionDrawerPresenter.A02;
        if (lithoView != null) {
            ViewParent parent = ((View) this.A01).getParent();
            if ((parent instanceof ViewGroup) && (viewGroup = (ViewGroup) parent) != null) {
                viewGroup.removeView(lithoView);
            }
        }
        themedReactionsActionDrawerPresenter.A02 = null;
    }

    @Override // android.animation.Animator.AnimatorListener
    public void onAnimationCancel(Animator animator) {
        if (this.f3331$t != 0) {
            C24750yX.A0G(animator, 0);
            A01();
        } else {
            C24750yX.A0G(animator, 0);
            A00();
        }
        ((AnimatorListenerAdapter) this.A00).onAnimationCancel(animator);
    }

    @Override // android.animation.Animator.AnimatorListener
    public void onAnimationEnd(Animator animator) {
        if (this.f3331$t != 0) {
            C24750yX.A0G(animator, 0);
            A01();
        } else {
            C24750yX.A0G(animator, 0);
            A00();
        }
        ((AnimatorListenerAdapter) this.A00).onAnimationEnd(animator);
    }

    @Override // android.animation.Animator.AnimatorListener
    public void onAnimationRepeat(Animator animator) {
        C24750yX.A0G(animator, 0);
        ((AnimatorListenerAdapter) this.A00).onAnimationRepeat(animator);
    }

    @Override // android.animation.Animator.AnimatorListener
    public void onAnimationStart(Animator animator) {
        C24750yX.A0G(animator, 0);
        ((AnimatorListenerAdapter) this.A00).onAnimationStart(animator);
    }
}
