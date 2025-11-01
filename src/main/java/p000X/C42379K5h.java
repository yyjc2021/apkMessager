package p000X;

import android.animation.Animator;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.view.View;

/* renamed from: X.K5h, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C42379K5h implements InterfaceC44549KyV {
    public Animator A00;

    @Override // p000X.InterfaceC44549KyV
    public void ARH() {
        Animator animator = this.A00;
        if (animator != null) {
            animator.end();
        }
    }

    @Override // p000X.InterfaceC44549KyV
    public boolean BVF() {
        Animator animator = this.A00;
        return animator != null && animator.isStarted();
    }

    @Override // p000X.InterfaceC44549KyV
    public void CUI(View view) {
        view.setAlpha(0.0f);
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(view, "scaleX", 0.0f, 1.0f);
        long jA00 = JCN.A00(C0RG.A0j);
        objectAnimatorOfFloat.setDuration(jA00);
        EnumC39907Iwq enumC39907Iwq = EnumC39907Iwq.A04;
        objectAnimatorOfFloat.setInterpolator(enumC39907Iwq.value);
        ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(view, "scaleY", 0.0f, 1.0f);
        objectAnimatorOfFloat2.setDuration(jA00);
        objectAnimatorOfFloat2.setInterpolator(enumC39907Iwq.value);
        ObjectAnimator objectAnimatorOfFloat3 = ObjectAnimator.ofFloat(view, "alpha", 0.0f, 1.0f);
        objectAnimatorOfFloat3.setDuration(JCN.A00(C0RG.A01));
        objectAnimatorOfFloat3.setInterpolator(EnumC39907Iwq.A06.value);
        objectAnimatorOfFloat3.setStartDelay(50L);
        AnimatorSet animatorSetA0Q = AbstractC36435HSq.A0Q();
        animatorSetA0Q.playTogether(objectAnimatorOfFloat, objectAnimatorOfFloat2, objectAnimatorOfFloat3);
        C0ID.A00(animatorSetA0Q);
        this.A00 = animatorSetA0Q;
    }

    @Override // p000X.InterfaceC44549KyV
    public void Crc(InterfaceC164477mF interfaceC164477mF) {
    }
}
