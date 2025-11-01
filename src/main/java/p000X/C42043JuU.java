package p000X;

import android.animation.Animator;
import android.view.View;

/* renamed from: X.JuU */
/* loaded from: classes8.dex */
public final class C42043JuU implements Animator.AnimatorListener {

    /* renamed from: $t */
    public final int f2273$t;
    public final Object A00;
    public final boolean A01;

    public C42043JuU(int i, Object obj, boolean z) {
        this.f2273$t = i;
        this.A00 = obj;
        this.A01 = z;
    }

    @Override // android.animation.Animator.AnimatorListener
    public void onAnimationCancel(Animator animator) {
    }

    /* JADX WARN: Removed duplicated region for block: B:62:0x0058 A[PHI: r1
      0x0058: PHI (r1v3 android.view.View) = (r1v1 android.view.View), (r1v2 android.view.View), (r1v6 android.view.View), (r1v6 android.view.View) binds: [B:61:0x0056, B:55:0x0041, B:48:0x0031, B:50:0x0034] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // android.animation.Animator.AnimatorListener
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void onAnimationEnd(Animator animator) {
        View view;
        int i;
        switch (this.f2273$t) {
            case 0:
                C41971Jsi c41971Jsi = ((J7l) this.A00).A0C;
                if (c41971Jsi.A04.getVisibility() == 0 && this.A01) {
                    view = c41971Jsi.A04;
                    view.setVisibility(i);
                    break;
                }
                break;
            case 1:
                if (!this.A01 || (view = ((J7l) this.A00).A09) == null) {
                }
                view.setVisibility(i);
                break;
            case 2:
                boolean z = this.A01;
                C39238IkA c39238IkA = (C39238IkA) this.A00;
                boolean zA1N = AnonymousClass001.A1N(z ? 1 : 0);
                c39238IkA.A0e = zA1N;
                view = c39238IkA.A0H;
                if (view != null) {
                    if (c39238IkA.A0f) {
                        i = zA1N ? 0 : 8;
                    }
                    view.setVisibility(i);
                    break;
                }
                break;
            default:
                boolean z2 = this.A01;
                AbstractC39237Ik9 abstractC39237Ik9 = (AbstractC39237Ik9) this.A00;
                if (z2) {
                    AbstractC39237Ik9.A03(abstractC39237Ik9, false);
                    AbstractC39237Ik9.A01(abstractC39237Ik9, 0);
                } else {
                    AbstractC39237Ik9.A03(abstractC39237Ik9, true);
                }
                AbstractC39237Ik9.A02(abstractC39237Ik9, !z2);
                break;
        }
    }

    @Override // android.animation.Animator.AnimatorListener
    public void onAnimationRepeat(Animator animator) {
    }

    @Override // android.animation.Animator.AnimatorListener
    public void onAnimationStart(Animator animator) {
        View view;
        switch (this.f2273$t) {
            case 0:
                C41971Jsi c41971Jsi = ((J7l) this.A00).A0C;
                if (c41971Jsi.A04.getVisibility() != 0 && !this.A01) {
                    view = c41971Jsi.A04;
                    break;
                } else {
                    return;
                }
            case 1:
                view = ((J7l) this.A00).A09;
                if (view == null) {
                    return;
                }
                break;
            case 2:
                ((C39238IkA) this.A00).A0e = true;
                return;
            default:
                AbstractC39237Ik9.A03((AbstractC39237Ik9) this.A00, true);
                return;
        }
        view.setVisibility(0);
    }
}
