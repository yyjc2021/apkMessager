package p000X;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.View;
import android.view.ViewGroup;
import com.facebook.orca.R;

/* loaded from: classes11.dex */
public final class S2P extends AnimatorListenerAdapter implements UAk {
    public boolean A00 = true;
    public final View A01;
    public final View A02;
    public final ViewGroup A03;
    public final /* synthetic */ S8o A04;

    public S2P(View view, View view2, ViewGroup viewGroup, S8o s8o) {
        this.A04 = s8o;
        this.A03 = viewGroup;
        this.A01 = view;
        this.A02 = view2;
    }

    private void A00() {
        this.A02.setTag(R.id._name_removed__res_0x7f0b1389, null);
        this.A03.getOverlay().remove(this.A01);
        this.A00 = false;
    }

    @Override // p000X.UAk
    public void CbS(AbstractC59561TsQ abstractC59561TsQ) {
        if (this.A00) {
            A00();
        }
    }

    @Override // p000X.UAk
    public /* synthetic */ void CbT(AbstractC59561TsQ abstractC59561TsQ) {
        abstractC59561TsQ.A0d(this);
    }

    @Override // p000X.UAk
    public void CbV() {
    }

    @Override // p000X.UAk
    public void CbW() {
    }

    @Override // p000X.UAk
    public /* synthetic */ void CbX(AbstractC59561TsQ abstractC59561TsQ) {
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public void onAnimationEnd(Animator animator) {
        A00();
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorPauseListener
    public void onAnimationPause(Animator animator) {
        this.A03.getOverlay().remove(this.A01);
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorPauseListener
    public void onAnimationResume(Animator animator) {
        View view = this.A01;
        if (view.getParent() == null) {
            this.A03.getOverlay().add(view);
        } else {
            this.A04.A0H();
        }
    }

    @Override // android.animation.Animator.AnimatorListener
    public void onAnimationStart(Animator animator, boolean z) {
        if (z) {
            View view = this.A02;
            View view2 = this.A01;
            view.setTag(R.id._name_removed__res_0x7f0b1389, view2);
            this.A03.getOverlay().add(view2);
            this.A00 = true;
        }
    }

    @Override // android.animation.Animator.AnimatorListener
    public void onAnimationEnd(Animator animator, boolean z) {
        if (!z) {
            A00();
        }
    }
}
