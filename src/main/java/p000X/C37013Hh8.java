package p000X;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* renamed from: X.Hh8, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C37013Hh8 extends AnimatorListenerAdapter {
    public final long A00;
    public final /* synthetic */ int A01;
    public final /* synthetic */ C37007Hgw A02;

    public C37013Hh8(C37007Hgw c37007Hgw, int i) {
        this.A02 = c37007Hgw;
        this.A01 = i;
        this.A00 = c37007Hgw.A03.getStartDelay();
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public void onAnimationCancel(Animator animator) {
        C24750yX.A0G(animator, 0);
        C37007Hgw c37007Hgw = this.A02;
        if (c37007Hgw.A01 == 0 && animator.getStartDelay() != 0) {
            animator.setStartDelay(this.A00);
        }
        c37007Hgw.A01 = 0;
        c37007Hgw.A04 = true;
        C37007Hgw.A00(c37007Hgw, new L9C(c37007Hgw, 13));
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public void onAnimationEnd(Animator animator) {
        int i;
        C24750yX.A0G(animator, 0);
        C37007Hgw c37007Hgw = this.A02;
        if (c37007Hgw.A01 == 0 && animator.getStartDelay() != 0) {
            animator.setStartDelay(this.A00);
        }
        int i2 = c37007Hgw.A01 + 1;
        c37007Hgw.A01 = i2;
        if (!c37007Hgw.A04 && ((i = this.A01) == -1 || i2 < i)) {
            C0ID.A00(animator);
            return;
        }
        c37007Hgw.A01 = 0;
        c37007Hgw.A04 = false;
        C37007Hgw.A00(c37007Hgw, new L9C(c37007Hgw, 14));
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public void onAnimationStart(Animator animator) {
        C37007Hgw c37007Hgw = this.A02;
        if (c37007Hgw.A01 == 0) {
            C37007Hgw.A00(c37007Hgw, new L9C(c37007Hgw, 15));
        }
    }
}
