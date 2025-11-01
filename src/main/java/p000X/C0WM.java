package p000X;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.content.Context;
import android.content.res.Resources;
import android.os.Build;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.Fragment;

/* renamed from: X.0WM, reason: invalid class name */
/* loaded from: classes.dex */
public final class C0WM extends C0WJ {
    public AnimatorSet A00;
    public final C08490Fp A01;

    @Override // p000X.C0WJ
    public void A04(final ViewGroup viewGroup) throws Resources.NotFoundException {
        C08490Fp c08490Fp = this.A01;
        if (c08490Fp.A01()) {
            return;
        }
        Context context = viewGroup.getContext();
        C24750yX.A0C(context);
        C0JO c0joA02 = c08490Fp.A02(context);
        this.A00 = c0joA02 != null ? c0joA02.A00 : null;
        final C07590Bm c07590Bm = ((C0WK) c08490Fp).A00;
        Fragment fragmentA00 = c07590Bm.A00();
        final boolean z = c07590Bm.A00 == C0RG.A0C;
        final View view = fragmentA00.mView;
        viewGroup.startViewTransition(view);
        AnimatorSet animatorSet = this.A00;
        if (animatorSet != null) {
            animatorSet.addListener(new AnimatorListenerAdapter() { // from class: X.0WL
                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                public void onAnimationEnd(Animator animator) {
                    ViewGroup viewGroup2 = viewGroup;
                    View view2 = view;
                    viewGroup2.endViewTransition(view2);
                    if (z) {
                        Integer num = c07590Bm.A00;
                        C24750yX.A0B(view2);
                        AbstractC07630Bq.A00(view2, viewGroup2, num);
                    }
                    C0WM c0wm = this;
                    ((C0WK) c0wm.A01).A00.A04(c0wm);
                }
            });
        }
        AnimatorSet animatorSet2 = this.A00;
        if (animatorSet2 != null) {
            animatorSet2.setTarget(view);
        }
    }

    @Override // p000X.C0WJ
    public void A05(ViewGroup viewGroup) {
        AnimatorSet animatorSet = this.A00;
        C07590Bm c07590Bm = ((C0WK) this.A01).A00;
        if (animatorSet == null) {
            c07590Bm.A04(this);
        } else if (c07590Bm.A05) {
            animatorSet.reverse();
        } else {
            animatorSet.end();
        }
    }

    @Override // p000X.C0WJ
    public void A06(ViewGroup viewGroup) {
        C07590Bm c07590Bm = ((C0WK) this.A01).A00;
        AnimatorSet animatorSet = this.A00;
        if (animatorSet == null) {
            c07590Bm.A04(this);
        } else {
            C0ID.A00(animatorSet);
        }
    }

    @Override // p000X.C0WJ
    public void A07(C0RH c0rh) {
        C07590Bm c07590Bm = ((C0WK) this.A01).A00;
        AnimatorSet animatorSet = this.A00;
        if (animatorSet == null) {
            c07590Bm.A04(this);
            return;
        }
        if (Build.VERSION.SDK_INT < 34 || !c07590Bm.A00().mTransitioning) {
            return;
        }
        long totalDuration = animatorSet.getTotalDuration();
        long j = (long) (c0rh.A00 * totalDuration);
        if (j == 0) {
            j = 1;
        }
        if (j == totalDuration) {
            j = totalDuration - 1;
        }
        animatorSet.setCurrentPlayTime(j);
    }

    @Override // p000X.C0WJ
    public boolean A08() {
        return true;
    }

    public C0WM(C08490Fp c08490Fp) {
        this.A01 = c08490Fp;
    }
}
