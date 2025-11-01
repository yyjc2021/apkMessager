package p000X;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* renamed from: X.AvM */
/* loaded from: classes6.dex */
public final class C23008AvM extends AnimatorListenerAdapter {

    /* renamed from: $t */
    public final int f1036$t;
    public final Object A00;
    public final Object A01;

    public C23008AvM(Object obj, Object obj2, int i) {
        this.f1036$t = i;
        this.A01 = obj2;
        this.A00 = obj;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public void onAnimationEnd(Animator animator) {
        switch (this.f1036$t) {
            case 0:
                ((QP3) AbstractC165617oR.A0o(this.A00)).A01(((C479229a) this.A01).A06.A0C);
                break;
            case 1:
                ((C23019AvY) this.A01).A08 = true;
                break;
            default:
                ((C23056AwC) this.A01).A0A = (Integer) this.A00;
                break;
        }
    }
}
