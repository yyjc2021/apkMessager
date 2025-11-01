package p000X;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

/* renamed from: X.Hh9 */
/* loaded from: classes8.dex */
public final class C37014Hh9 extends AnimatorListenerAdapter {

    /* renamed from: $t */
    public final int f2196$t;
    public boolean A00;
    public final Object A01;

    public C37014Hh9(JYJ jyj, int i, boolean z) {
        this.f2196$t = i;
        this.A00 = z;
        this.A01 = jyj;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public void onAnimationCancel(Animator animator) {
        if (this.f2196$t != 0) {
            super.onAnimationCancel(animator);
        } else {
            this.A00 = true;
            AbstractC40554JIv.A00((ViewGroup) this.A01, false);
        }
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public void onAnimationEnd(Animator animator) {
        int i;
        View view;
        View view2;
        switch (this.f2196$t) {
            case 0:
                C24750yX.A0G(animator, 0);
                if (!this.A00) {
                    AbstractC40554JIv.A00((ViewGroup) this.A01, false);
                }
                animator.removeListener(this);
                return;
            case 1:
                boolean z = this.A00;
                JYJ jyj = (JYJ) this.A01;
                View view3 = jyj.A05;
                if (view3 == null) {
                    throw AnonymousClass001.A0P("Required value was null.");
                }
                view3.setClickable(true);
                if (!z) {
                    return;
                }
                View view4 = jyj.A06;
                if (view4 == null) {
                    throw AnonymousClass001.A0P("Required value was null.");
                }
                i = 8;
                view4.setVisibility(8);
                view = jyj.A04;
                if (view == null) {
                    throw AnonymousClass001.A0P("Required value was null.");
                }
                break;
            case 2:
                boolean z2 = this.A00;
                JYJ jyj2 = (JYJ) this.A01;
                jyj2.A05.setClickable(true);
                TextView textView = jyj2.A07;
                if (!z2) {
                    if (textView != null) {
                        textView.setVisibility(4);
                    }
                    TextView textView2 = jyj2.A08;
                    if (textView2 != null) {
                        textView2.setVisibility(0);
                        return;
                    }
                    return;
                }
                if (textView != null) {
                    textView.setVisibility(0);
                }
                TextView textView3 = jyj2.A08;
                if (textView3 != null) {
                    textView3.setVisibility(4);
                }
                i = 8;
                jyj2.A06.setVisibility(8);
                view = jyj2.A04;
                break;
            default:
                C24750yX.A0G(animator, 0);
                super.onAnimationEnd(animator);
                C40225J5o c40225J5o = (C40225J5o) this.A01;
                c40225J5o.A01.setClickable(true);
                View view5 = c40225J5o.A03;
                C24750yX.A0F(view5);
                view5.setClickable(true);
                if (this.A00) {
                    View view6 = c40225J5o.A02;
                    C24750yX.A0F(view6);
                    view6.setVisibility(8);
                    view2 = c40225J5o.A01;
                    C24750yX.A0F(view2);
                    view2.setVisibility(8);
                    view6.setAlpha(1.0f);
                } else {
                    view2 = c40225J5o.A05;
                    C24750yX.A0F(view2);
                    view2.setVisibility(8);
                }
                view2.setAlpha(1.0f);
                C24750yX.A0F(c40225J5o.A04);
                return;
        }
        view.setVisibility(i);
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorPauseListener
    public void onAnimationPause(Animator animator) {
        if (this.f2196$t != 0) {
            super.onAnimationPause(animator);
        } else {
            AbstractC40554JIv.A00((ViewGroup) this.A01, false);
        }
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorPauseListener
    public void onAnimationResume(Animator animator) {
        if (this.f2196$t != 0) {
            super.onAnimationResume(animator);
        } else {
            AbstractC40554JIv.A00((ViewGroup) this.A01, true);
        }
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public void onAnimationStart(Animator animator) {
        if (3 - this.f2196$t != 0) {
            super.onAnimationStart(animator);
            return;
        }
        C24750yX.A0G(animator, 0);
        super.onAnimationStart(animator);
        C40225J5o c40225J5o = (C40225J5o) this.A01;
        c40225J5o.A01.setClickable(false);
        View view = c40225J5o.A03;
        C24750yX.A0F(view);
        view.setClickable(false);
    }

    public C37014Hh9(ViewGroup viewGroup) {
        this.f2196$t = 0;
        this.A01 = viewGroup;
    }

    public C37014Hh9(C40225J5o c40225J5o, boolean z) {
        this.f2196$t = 3;
        this.A01 = c40225J5o;
        this.A00 = z;
    }
}
