package p000X;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.View;

/* renamed from: X.17M, reason: invalid class name */
/* loaded from: classes.dex */
public final class C17M extends AnimatorListenerAdapter {

    /* renamed from: $t */
    public final int f26$t;
    public final Object A00;
    public final Object A01;
    public final Object A02;

    public C17M(int i, Object obj, Object obj2, Object obj3) {
        this.f26$t = i;
        this.A00 = obj2;
        this.A01 = obj3;
        this.A02 = obj;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public void onAnimationCancel(Animator animator) {
        if (this.f26$t != 0) {
            super.onAnimationCancel(animator);
        } else {
            ((C0VH) this.A01).onAnimationCancel((View) this.A02);
        }
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public void onAnimationEnd(Animator animator) {
        if (this.f26$t == 0) {
            ((C0VH) this.A01).onAnimationEnd((View) this.A02);
            return;
        }
        C0VV c0vv = (C0VV) this.A01;
        c0vv.A00.A09(1.0f);
        C0VS.A04((View) this.A02, c0vv);
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public void onAnimationStart(Animator animator) {
        if (this.f26$t != 0) {
            super.onAnimationStart(animator);
        } else {
            ((C0VH) this.A01).onAnimationStart((View) this.A02);
        }
    }
}
