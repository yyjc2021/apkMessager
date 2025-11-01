package p000X;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.View;
import android.view.ViewGroup;

/* loaded from: classes11.dex */
public final class S2O extends AnimatorListenerAdapter implements UAk {
    public int A00;
    public View A01;
    public ViewGroup A02;
    public boolean A03;
    public boolean A04;
    public boolean A05;

    public static void A00(S2O s2o, boolean z) {
        ViewGroup viewGroup;
        if (!s2o.A04 || s2o.A05 == z || (viewGroup = s2o.A02) == null) {
            return;
        }
        s2o.A05 = z;
        TKX.A01(viewGroup, z);
    }

    @Override // p000X.UAk
    public void CbS(AbstractC59561TsQ abstractC59561TsQ) {
    }

    @Override // p000X.UAk
    public /* synthetic */ void CbT(AbstractC59561TsQ abstractC59561TsQ) {
        abstractC59561TsQ.A0d(this);
    }

    @Override // p000X.UAk
    public void CbV() throws IllegalAccessException, NoSuchFieldException, SecurityException, IllegalArgumentException {
        A00(this, false);
        if (this.A03) {
            return;
        }
        T9E.A02.A05(this.A01, this.A00);
    }

    @Override // p000X.UAk
    public void CbW() throws IllegalAccessException, NoSuchFieldException, SecurityException, IllegalArgumentException {
        A00(this, true);
        if (this.A03) {
            return;
        }
        T9E.A02.A05(this.A01, 0);
    }

    @Override // p000X.UAk
    public /* synthetic */ void CbX(AbstractC59561TsQ abstractC59561TsQ) {
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public void onAnimationCancel(Animator animator) {
        this.A03 = true;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public void onAnimationEnd(Animator animator) throws IllegalAccessException, NoSuchFieldException, SecurityException, IllegalArgumentException {
        if (!this.A03) {
            T9E.A02.A05(this.A01, this.A00);
            ViewGroup viewGroup = this.A02;
            if (viewGroup != null) {
                viewGroup.invalidate();
            }
        }
        A00(this, false);
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public void onAnimationRepeat(Animator animator) {
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public void onAnimationStart(Animator animator) {
    }

    @Override // android.animation.Animator.AnimatorListener
    public void onAnimationEnd(Animator animator, boolean z) throws IllegalAccessException, NoSuchFieldException, SecurityException, IllegalArgumentException {
        if (!z) {
            if (!this.A03) {
                T9E.A02.A05(this.A01, this.A00);
                ViewGroup viewGroup = this.A02;
                if (viewGroup != null) {
                    viewGroup.invalidate();
                }
            }
            A00(this, false);
        }
    }

    @Override // android.animation.Animator.AnimatorListener
    public void onAnimationStart(Animator animator, boolean z) throws IllegalAccessException, NoSuchFieldException, SecurityException, IllegalArgumentException {
        if (z) {
            T9E.A02.A05(this.A01, 0);
            ViewGroup viewGroup = this.A02;
            if (viewGroup != null) {
                viewGroup.invalidate();
            }
        }
    }
}
