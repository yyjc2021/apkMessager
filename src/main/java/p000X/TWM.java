package p000X;

import android.animation.Animator;

/* loaded from: classes11.dex */
public final class TWM implements Animator.AnimatorListener {

    /* renamed from: $t */
    public final int f3330$t;
    public final Object A00;

    public TWM(Object obj, int i) {
        this.f3330$t = i;
        this.A00 = obj;
    }

    @Override // android.animation.Animator.AnimatorListener
    public void onAnimationCancel(Animator animator) {
        if (1 - this.f3330$t == 0) {
            ((C59547Ts7) this.A00).A01.A06.D3b(0.0f);
        }
    }

    @Override // android.animation.Animator.AnimatorListener
    public void onAnimationEnd(Animator animator) {
        switch (this.f3330$t) {
            case 0:
                TVv tVv = (TVv) this.A00;
                int[] iArr = TVv.A0U;
                tVv.A0O = false;
                tVv.A02 = null;
                tVv.A0A();
                break;
            case 1:
                break;
            default:
                TNG tng = ((C59547Ts7) this.A00).A01;
                if (tng.A06.B7m() == 0.0f) {
                    TNG.A00(tng);
                    break;
                }
                break;
        }
    }

    @Override // android.animation.Animator.AnimatorListener
    public void onAnimationRepeat(Animator animator) {
    }

    @Override // android.animation.Animator.AnimatorListener
    public void onAnimationStart(Animator animator) {
    }
}
