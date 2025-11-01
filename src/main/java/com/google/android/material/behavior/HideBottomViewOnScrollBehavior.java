package com.google.android.material.behavior;

import android.animation.TimeInterpolator;
import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewPropertyAnimator;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import p000X.AbstractC36435HSq;
import p000X.C36896Hf6;
import p000X.JK0;

/* loaded from: classes8.dex */
public class HideBottomViewOnScrollBehavior extends CoordinatorLayout.Behavior {
    public ViewPropertyAnimator A02;
    public int A01 = 0;
    public int A00 = 2;

    public HideBottomViewOnScrollBehavior(Context context, AttributeSet attributeSet) {
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.Behavior
    public boolean onLayoutChild(CoordinatorLayout coordinatorLayout, View view, int i) {
        this.A01 = view.getMeasuredHeight() + AbstractC36435HSq.A0i(view).bottomMargin;
        return false;
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.Behavior
    public void onNestedScroll(CoordinatorLayout coordinatorLayout, View view, View view2, int i, int i2, int i3, int i4, int i5, int[] iArr) {
        TimeInterpolator timeInterpolator;
        long j;
        ViewPropertyAnimator viewPropertyAnimatorAnimate;
        float f;
        if (i2 > 0) {
            if (this.A00 == 1) {
                return;
            }
            ViewPropertyAnimator viewPropertyAnimator = this.A02;
            if (viewPropertyAnimator != null) {
                viewPropertyAnimator.cancel();
                view.clearAnimation();
            }
            this.A00 = 1;
            int i6 = this.A01;
            timeInterpolator = JK0.A01;
            j = 175;
            viewPropertyAnimatorAnimate = view.animate();
            f = i6;
        } else {
            if (i2 >= 0 || this.A00 == 2) {
                return;
            }
            ViewPropertyAnimator viewPropertyAnimator2 = this.A02;
            if (viewPropertyAnimator2 != null) {
                viewPropertyAnimator2.cancel();
                view.clearAnimation();
            }
            this.A00 = 2;
            timeInterpolator = JK0.A04;
            j = 225;
            viewPropertyAnimatorAnimate = view.animate();
            f = 0.0f;
        }
        this.A02 = viewPropertyAnimatorAnimate.translationY(f).setInterpolator(timeInterpolator).setDuration(j).setListener(new C36896Hf6(this, 31));
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.Behavior
    public boolean onStartNestedScroll(CoordinatorLayout coordinatorLayout, View view, View view2, View view3, int i, int i2) {
        return i == 2;
    }

    public HideBottomViewOnScrollBehavior() {
    }
}
