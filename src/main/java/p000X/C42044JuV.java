package p000X;

import android.animation.Animator;
import android.app.Activity;
import android.app.Dialog;
import android.view.View;
import dalvik.annotation.optimization.NeverInline;

/* renamed from: X.JuV, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C42044JuV implements Animator.AnimatorListener {

    /* renamed from: $t */
    public final int f2274$t;
    public final Object A00;
    public final Object A01;

    @NeverInline
    public C42044JuV(Object obj, Object obj2, int i) {
        this.f2274$t = i;
        this.A01 = obj2;
        this.A00 = obj;
    }

    @Override // android.animation.Animator.AnimatorListener
    public void onAnimationCancel(Animator animator) {
    }

    @Override // android.animation.Animator.AnimatorListener
    public void onAnimationEnd(Animator animator) {
        Activity activity;
        switch (this.f2274$t) {
            case 0:
                ((View) this.A00).animate().setListener(null);
                C135106Vg c135106Vg = ((ViewOnTouchListenerC42248K0f) this.A01).A05;
                if (c135106Vg.A0A) {
                    c135106Vg.A0A = false;
                    C135106Vg.A01(c135106Vg);
                    break;
                }
                break;
            case 1:
                Dialog dialog = (Dialog) this.A01;
                if (dialog.isShowing() && (activity = (Activity) this.A00) != null && !activity.isDestroyed()) {
                    dialog.dismiss();
                    break;
                }
                break;
            default:
                AbstractC22352AkD.A1R(this.A00);
                ((JWL) this.A01).A00();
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
