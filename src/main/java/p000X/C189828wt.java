package p000X;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.View;
import com.facebook.messaging.rtc.incall.impl.active.ActiveCallControls;
import dalvik.annotation.optimization.NeverInline;

/* renamed from: X.8wt, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C189828wt extends AnimatorListenerAdapter {

    /* renamed from: $t */
    public final int f576$t;
    public final Object A00;

    @NeverInline
    public C189828wt(Object obj, int i) {
        this.f576$t = i;
        this.A00 = obj;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public void onAnimationCancel(Animator animator) {
        if (this.f576$t != 0) {
            super.onAnimationCancel(animator);
        } else {
            ((C09Z) this.A00).A10();
        }
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public void onAnimationEnd(Animator animator) {
        View view;
        int i;
        switch (this.f576$t) {
            case 0:
                C09Z c09z = (C09Z) this.A00;
                if (c09z.mFragmentManager != null) {
                    c09z.A10();
                    return;
                }
                return;
            case 1:
                view = ((ActiveCallControls) this.A00).A0F;
                if (view != null) {
                    i = 4;
                    view.setVisibility(i);
                }
                return;
            case 2:
                ActiveCallControls activeCallControls = (ActiveCallControls) this.A00;
                activeCallControls.A0Z = false;
                activeCallControls.A0a = false;
                return;
            case 3:
                ActiveCallControls activeCallControls2 = (ActiveCallControls) this.A00;
                if (activeCallControls2.A01 != 0.0f || (view = activeCallControls2.A07) == null) {
                    return;
                }
                break;
            default:
                C24750yX.A0G(animator, 0);
                super.onAnimationEnd(animator);
                view = (View) this.A00;
                break;
        }
        i = 8;
        view.setVisibility(i);
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public void onAnimationStart(Animator animator) {
        View view;
        switch (this.f576$t) {
            case 1:
                view = ((ActiveCallControls) this.A00).A0F;
                break;
            case 2:
            default:
                super.onAnimationStart(animator);
                return;
            case 3:
                view = ((ActiveCallControls) this.A00).A07;
                break;
        }
        if (view != null) {
            view.setVisibility(0);
        }
    }
}
