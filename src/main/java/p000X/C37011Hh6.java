package p000X;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* renamed from: X.Hh6 */
/* loaded from: classes8.dex */
public final class C37011Hh6 extends AnimatorListenerAdapter {

    /* renamed from: $t */
    public final int f2195$t;
    public boolean A00;
    public final Object A01;
    public final Object A02;
    public final Object A03;

    public C37011Hh6(int i, Object obj, Object obj2, Object obj3) {
        this.f2195$t = i;
        this.A01 = obj;
        this.A03 = obj3;
        this.A02 = obj2;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public void onAnimationCancel(Animator animator) {
        this.A00 = true;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public void onAnimationEnd(Animator animator) {
        if (this.f2195$t != 0) {
            if (!this.A00) {
                ((C1075453g) this.A01).A01(((IN0) this.A03).A04);
            }
            this.A00 = true;
            ((C2JG) this.A02).A03(null);
            return;
        }
        C24750yX.A0G(animator, 0);
        C36443HSz c36443HSz = new C36443HSz();
        c36443HSz.A04(animator, 0);
        c36443HSz.A03(AbstractC22353AkE.A0q(this.A00));
        c36443HSz.A04(this.A01, 2);
        AbstractC36680HbT.A00((C36624HaZ) this.A03, C36443HSz.A00(c36443HSz), (InterfaceC44543KyP) this.A02);
        this.A00 = false;
    }
}
