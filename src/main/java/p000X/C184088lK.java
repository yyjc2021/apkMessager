package p000X;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* renamed from: X.8lK, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C184088lK extends AnimatorListenerAdapter {
    public C41681s6 A00;
    public final C184028lE A01;

    public C184088lK(C41681s6 c41681s6, C184028lE c184028lE) {
        synchronized (this) {
            this.A00 = c41681s6;
        }
        this.A01 = c184028lE;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public void onAnimationCancel(Animator animator) {
        C24750yX.A0G(animator, 0);
        onAnimationEnd(animator);
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public synchronized void onAnimationEnd(Animator animator) {
        C41681s6 c41681s6 = this.A00;
        C184028lE c184028lE = this.A01;
        if (c41681s6.A02 != null) {
            c41681s6.A0T(new C52122Sr(new Object[]{c184028lE}, 1), "updateState:ReactionsAnimationComponent.onAnimationEnd");
        }
    }
}
