package p000X;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.View;
import com.facebook.orca.R;

/* renamed from: X.HhA, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C37015HhA extends AnimatorListenerAdapter implements UAk {
    public float A00;
    public float A01;
    public View A02;
    public View A03;
    public int[] A04;
    public float A05;
    public float A06;
    public boolean A07;

    @Override // p000X.UAk
    public void CbS(AbstractC59561TsQ abstractC59561TsQ) {
        this.A07 = true;
        View view = this.A02;
        view.setTranslationX(this.A00);
        view.setTranslationY(this.A01);
    }

    @Override // p000X.UAk
    public void CbT(AbstractC59561TsQ abstractC59561TsQ) {
        if (this.A07) {
            return;
        }
        this.A03.setTag(R.id._name_removed__res_0x7f0b1784, null);
    }

    @Override // p000X.UAk
    public void CbV() {
        int[] iArrA1Z = this.A04;
        if (iArrA1Z == null) {
            iArrA1Z = AbstractC36435HSq.A1Z();
            this.A04 = iArrA1Z;
        }
        this.A02.getLocationOnScreen(iArrA1Z);
        this.A03.setTag(R.id._name_removed__res_0x7f0b1784, this.A04);
        View view = this.A02;
        this.A05 = view.getTranslationX();
        this.A06 = view.getTranslationY();
        view.setTranslationX(this.A00);
        view.setTranslationY(this.A01);
    }

    @Override // p000X.UAk
    public void CbW() {
        View view = this.A02;
        view.setTranslationX(this.A05);
        view.setTranslationY(this.A06);
    }

    @Override // p000X.UAk
    public /* synthetic */ void CbX(AbstractC59561TsQ abstractC59561TsQ) {
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public void onAnimationCancel(Animator animator) {
        this.A07 = true;
        View view = this.A02;
        view.setTranslationX(this.A00);
        view.setTranslationY(this.A01);
    }

    @Override // android.animation.Animator.AnimatorListener
    public void onAnimationEnd(Animator animator, boolean z) {
        if (z) {
            return;
        }
        View view = this.A02;
        view.setTranslationX(this.A00);
        view.setTranslationY(this.A01);
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public void onAnimationEnd(Animator animator) {
        onAnimationEnd(animator, false);
    }
}
