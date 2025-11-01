package p000X;

import android.animation.Animator;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.view.View;

/* renamed from: X.K5f, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C42377K5f implements InterfaceC44427KwV {
    public Animator A00;

    @Override // p000X.InterfaceC44427KwV
    public boolean BVF() {
        Animator animator = this.A00;
        return animator != null && animator.isStarted();
    }

    @Override // p000X.InterfaceC44427KwV
    public void C10(View view, JV8 jv8) {
        C24750yX.A0G(jv8, 1);
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(view, "scaleX", 1.0f, 0.0f);
        long jA00 = JCN.A00(C0RG.A0u);
        objectAnimatorOfFloat.setDuration(jA00);
        EnumC39907Iwq enumC39907Iwq = EnumC39907Iwq.A05;
        objectAnimatorOfFloat.setInterpolator(enumC39907Iwq.value);
        ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(view, "scaleY", 1.0f, 0.0f);
        objectAnimatorOfFloat2.setDuration(jA00);
        objectAnimatorOfFloat2.setInterpolator(enumC39907Iwq.value);
        ObjectAnimator objectAnimatorOfFloat3 = ObjectAnimator.ofFloat(view, "alpha", 1.0f, 0.0f);
        objectAnimatorOfFloat3.setDuration(JCN.A00(C0RG.A0C));
        objectAnimatorOfFloat3.setInterpolator(EnumC39907Iwq.A07.value);
        AnimatorSet animatorSetA0Q = AbstractC36435HSq.A0Q();
        animatorSetA0Q.playTogether(objectAnimatorOfFloat, objectAnimatorOfFloat2, objectAnimatorOfFloat3);
        C36896Hf6.A00(animatorSetA0Q, jv8, 8);
        C0ID.A00(animatorSetA0Q);
        this.A00 = animatorSetA0Q;
    }
}
