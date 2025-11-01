package p000X;

import android.animation.Animator;
import android.view.View;
import android.view.ViewGroup;

/* renamed from: X.JuW, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C42045JuW implements Animator.AnimatorListener {
    public final /* synthetic */ int A00;
    public final /* synthetic */ View A01;
    public final /* synthetic */ ViewGroup.MarginLayoutParams A02;
    public final /* synthetic */ C41953JsN A03;

    public C42045JuW(View view, ViewGroup.MarginLayoutParams marginLayoutParams, C41953JsN c41953JsN, int i) {
        this.A02 = marginLayoutParams;
        this.A00 = i;
        this.A01 = view;
        this.A03 = c41953JsN;
    }

    @Override // android.animation.Animator.AnimatorListener
    public void onAnimationCancel(Animator animator) {
    }

    @Override // android.animation.Animator.AnimatorListener
    public void onAnimationEnd(Animator animator) {
        C41953JsN c41953JsN = this.A03;
        c41953JsN.A01 = false;
        C41953JsN.A02(c41953JsN);
    }

    @Override // android.animation.Animator.AnimatorListener
    public void onAnimationRepeat(Animator animator) {
    }

    @Override // android.animation.Animator.AnimatorListener
    public void onAnimationStart(Animator animator) {
        ViewGroup.MarginLayoutParams marginLayoutParams = this.A02;
        marginLayoutParams.bottomMargin = this.A00;
        this.A01.setLayoutParams(marginLayoutParams);
        C41953JsN c41953JsN = this.A03;
        c41953JsN.A01 = true;
        C41953JsN.A02(c41953JsN);
    }
}
