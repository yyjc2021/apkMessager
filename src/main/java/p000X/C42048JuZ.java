package p000X;

import android.animation.Animator;
import android.view.View;
import android.view.ViewGroup;

/* renamed from: X.JuZ, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C42048JuZ implements Animator.AnimatorListener {
    public boolean A00;
    public final /* synthetic */ int A01;
    public final /* synthetic */ View A02;
    public final /* synthetic */ View A03;
    public final /* synthetic */ ViewGroup.MarginLayoutParams A04;
    public final /* synthetic */ C41953JsN A05;

    public C42048JuZ(View view, View view2, ViewGroup.MarginLayoutParams marginLayoutParams, C41953JsN c41953JsN, int i) {
        this.A05 = c41953JsN;
        this.A02 = view;
        this.A04 = marginLayoutParams;
        this.A01 = i;
        this.A03 = view2;
    }

    @Override // android.animation.Animator.AnimatorListener
    public void onAnimationCancel(Animator animator) {
        this.A00 = true;
    }

    @Override // android.animation.Animator.AnimatorListener
    public void onAnimationEnd(Animator animator) {
        C41953JsN c41953JsN = this.A05;
        if (!c41953JsN.A01 && this.A02.getVisibility() == 0 && !this.A00) {
            ViewGroup.MarginLayoutParams marginLayoutParams = this.A04;
            marginLayoutParams.bottomMargin = this.A01;
            this.A03.setLayoutParams(marginLayoutParams);
        }
        C41953JsN.A02(c41953JsN);
    }

    @Override // android.animation.Animator.AnimatorListener
    public void onAnimationRepeat(Animator animator) {
    }

    @Override // android.animation.Animator.AnimatorListener
    public void onAnimationStart(Animator animator) {
        this.A00 = false;
        C41953JsN.A02(this.A05);
    }
}
