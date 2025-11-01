package p000X;

import android.animation.Animator;
import android.view.View;
import android.view.ViewGroup;
import android.view.inputmethod.InputMethodManager;
import java.util.Iterator;

/* loaded from: classes8.dex */
public final class HVz implements Animator.AnimatorListener {

    /* renamed from: $t */
    public final int f2141$t;
    public final Object A00;
    public final Object A01;

    public HVz(Object obj, Object obj2, int i) {
        this.f2141$t = i;
        this.A00 = obj2;
        this.A01 = obj;
    }

    @Override // android.animation.Animator.AnimatorListener
    public void onAnimationCancel(Animator animator) {
    }

    @Override // android.animation.Animator.AnimatorListener
    public void onAnimationEnd(Animator animator) {
        switch (this.f2141$t) {
            case 0:
                C136426aV c136426aV = (C136426aV) this.A01;
                C29T c29t = C136426aV.A0a;
                c136426aV.A0L = false;
                Iterator it = c136426aV.A0X.iterator();
                while (it.hasNext()) {
                    ((InterfaceC44573Kyt) it.next()).Boa();
                }
                ((InterfaceC36288HMo) this.A00).onSuccess();
                break;
            case 1:
                C62D c62d = (C62D) AbstractC22354AkF.A0w(this.A00);
                if (c62d != null) {
                    c62d.A02 = 1.1f;
                    c62d.A09 = true;
                    c62d.A03();
                    break;
                }
                break;
            default:
                C6Z1 c6z1 = (C6Z1) this.A00;
                c6z1.A04 = null;
                c6z1.A05 = C0RG.A01;
                c6z1.A01 = 0.0f;
                ViewGroup viewGroup = (ViewGroup) this.A01;
                viewGroup.invalidate();
                viewGroup.requestDisallowInterceptTouchEvent(false);
                break;
        }
    }

    @Override // android.animation.Animator.AnimatorListener
    public void onAnimationRepeat(Animator animator) {
    }

    @Override // android.animation.Animator.AnimatorListener
    public void onAnimationStart(Animator animator) {
        if (this.f2141$t == 0) {
            C136426aV c136426aV = (C136426aV) this.A01;
            C29T c29t = C136426aV.A0a;
            InputMethodManager inputMethodManager = (InputMethodManager) C273418w.A0D(c136426aV.A0U);
            View view = c136426aV.A08;
            inputMethodManager.hideSoftInputFromWindow(view != null ? view.getWindowToken() : null, 0);
            Iterator it = c136426aV.A0X.iterator();
            while (it.hasNext()) {
                ((InterfaceC44573Kyt) it.next()).BrT();
            }
        }
    }
}
