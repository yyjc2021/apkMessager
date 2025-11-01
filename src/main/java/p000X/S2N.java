package p000X;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.View;
import com.facebook.orca.R;

/* loaded from: classes11.dex */
public final class S2N extends AnimatorListenerAdapter implements UAk {
    public View A00;
    public boolean A01;

    @Override // p000X.UAk
    public void CbS(AbstractC59561TsQ abstractC59561TsQ) {
    }

    @Override // p000X.UAk
    public /* synthetic */ void CbT(AbstractC59561TsQ abstractC59561TsQ) {
    }

    @Override // p000X.UAk
    public void CbV() {
        View view = this.A00;
        view.setTag(R.id._name_removed__res_0x7f0b1783, Float.valueOf(view.getVisibility() == 0 ? T9E.A02.A00(view) : 0.0f));
    }

    @Override // p000X.UAk
    public void CbW() {
        this.A00.setTag(R.id._name_removed__res_0x7f0b1783, null);
    }

    @Override // p000X.UAk
    public void CbX(AbstractC59561TsQ abstractC59561TsQ) {
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public void onAnimationCancel(Animator animator) {
        T9E.A02.A04(this.A00, 1.0f);
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public void onAnimationEnd(Animator animator) {
        onAnimationEnd(animator, false);
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public void onAnimationStart(Animator animator) {
        View view = this.A00;
        if (view.hasOverlappingRendering() && view.getLayerType() == 0) {
            this.A01 = true;
            view.setLayerType(2, null);
        }
    }

    @Override // android.animation.Animator.AnimatorListener
    public void onAnimationEnd(Animator animator, boolean z) {
        if (this.A01) {
            this.A00.setLayerType(0, null);
        }
        if (!z) {
            T9E.A02.A04(this.A00, 1.0f);
        }
    }
}
