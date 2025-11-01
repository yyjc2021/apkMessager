package p000X;

import android.animation.Animator;
import android.graphics.PointF;

/* renamed from: X.JuX */
/* loaded from: classes8.dex */
public final class C42046JuX implements Animator.AnimatorListener {
    public final /* synthetic */ C37234Hkz A00;
    public final /* synthetic */ C23950we A01;
    public final /* synthetic */ C10700Qz A02;
    public final /* synthetic */ C03G A03;

    public C42046JuX(C37234Hkz c37234Hkz, C23950we c23950we, C10700Qz c10700Qz, C03G c03g) {
        this.A03 = c03g;
        this.A00 = c37234Hkz;
        this.A01 = c23950we;
        this.A02 = c10700Qz;
    }

    @Override // android.animation.Animator.AnimatorListener
    public void onAnimationCancel(Animator animator) {
    }

    @Override // android.animation.Animator.AnimatorListener
    public void onAnimationEnd(Animator animator) {
    }

    @Override // android.animation.Animator.AnimatorListener
    public void onAnimationRepeat(Animator animator) {
        C03G c03g = this.A03;
        C37234Hkz c37234Hkz = this.A00;
        int i = C37234Hkz.A05;
        c03g.element = AbstractC41096Jc5.A01((PointF) c37234Hkz.A02.A01);
        this.A01.element = AbstractC41096Jc5.A00(c37234Hkz.A02.A00);
        this.A02.element = AbstractC08010Dg.A01.A09(1200L, 1600L);
    }

    @Override // android.animation.Animator.AnimatorListener
    public void onAnimationStart(Animator animator) {
    }
}
