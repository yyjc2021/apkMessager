package p000X;

import android.content.Context;
import android.content.res.Resources;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.Animation;

/* renamed from: X.0Nj, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C09910Nj extends C0WJ {
    public final C08490Fp A00;

    @Override // p000X.C0WJ
    public void A05(ViewGroup viewGroup) {
        C07590Bm c07590Bm = ((C0WK) this.A00).A00;
        View view = c07590Bm.A00().mView;
        view.clearAnimation();
        viewGroup.endViewTransition(view);
        c07590Bm.A04(this);
    }

    @Override // p000X.C0WJ
    public void A06(final ViewGroup viewGroup) throws Resources.NotFoundException {
        C08490Fp c08490Fp = this.A00;
        if (!c08490Fp.A01()) {
            Context context = viewGroup.getContext();
            final C07590Bm c07590Bm = ((C0WK) c08490Fp).A00;
            final View view = c07590Bm.A00().mView;
            C24750yX.A0C(context);
            C0JO c0joA02 = c08490Fp.A02(context);
            if (c0joA02 == null) {
                throw AnonymousClass001.A0P("Required value was null.");
            }
            Animation animation = c0joA02.A01;
            if (animation == null) {
                throw AnonymousClass001.A0P("Required value was null.");
            }
            if (c07590Bm.A00 == C0RG.A00) {
                viewGroup.startViewTransition(view);
                RunnableC11940Wk runnableC11940Wk = new RunnableC11940Wk(view, viewGroup, animation);
                runnableC11940Wk.setAnimationListener(new Animation.AnimationListener() { // from class: X.0WI
                    @Override // android.view.animation.Animation.AnimationListener
                    public void onAnimationEnd(Animation animation2) {
                        final ViewGroup viewGroup2 = viewGroup;
                        final View view2 = view;
                        final C09910Nj c09910Nj = this;
                        viewGroup2.post(new Runnable() { // from class: X.0WH
                            public static final String __redex_internal_original_name = "DefaultSpecialEffectsController$AnimationEffect$onCommit$1$$ExternalSyntheticLambda0";

                            @Override // java.lang.Runnable
                            public final void run() {
                                ViewGroup viewGroup3 = viewGroup2;
                                View view3 = view2;
                                C09910Nj c09910Nj2 = c09910Nj;
                                viewGroup3.endViewTransition(view3);
                                ((C0WK) c09910Nj2.A00).A00.A04(c09910Nj2);
                            }
                        });
                    }

                    @Override // android.view.animation.Animation.AnimationListener
                    public void onAnimationRepeat(Animation animation2) {
                    }

                    @Override // android.view.animation.Animation.AnimationListener
                    public void onAnimationStart(Animation animation2) {
                    }
                });
                view.startAnimation(runnableC11940Wk);
                return;
            }
            view.startAnimation(animation);
        }
        ((C0WK) c08490Fp).A00.A04(this);
    }

    public C09910Nj(C08490Fp c08490Fp) {
        this.A00 = c08490Fp;
    }
}
