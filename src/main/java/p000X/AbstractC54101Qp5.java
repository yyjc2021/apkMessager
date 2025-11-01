package p000X;

import android.animation.Animator;

/* renamed from: X.Qp5, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public abstract class AbstractC54101Qp5 implements Animator.AnimatorListener {
    @Override // android.animation.Animator.AnimatorListener
    public void onAnimationCancel(Animator animator) {
        onAnimationEnd(animator);
    }

    @Override // android.animation.Animator.AnimatorListener
    public void onAnimationRepeat(Animator animator) {
    }

    @Override // android.animation.Animator.AnimatorListener
    public void onAnimationStart(Animator animator) {
    }
}
