package p000X;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.util.Property;
import android.view.View;

/* loaded from: classes8.dex */
public final class Hh4 extends AnimatorListenerAdapter {

    /* renamed from: $t */
    public final int f2193$t;
    public final Object A00;
    public final Object A01;

    public Hh4(Object obj, Object obj2, int i) {
        this.f2193$t = i;
        this.A01 = obj2;
        this.A00 = obj;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public void onAnimationCancel(Animator animator) {
        switch (this.f2193$t) {
            case 2:
                ((InterfaceC44257Kte) this.A00).C5o(true);
                break;
            case 3:
            default:
                super.onAnimationCancel(animator);
                break;
            case 4:
                ((AbstractC62992t9) this.A01).cancel(false);
                break;
        }
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public void onAnimationEnd(Animator animator) {
        switch (this.f2193$t) {
            case 0:
                C42482K9g c42482K9g = (C42482K9g) this.A01;
                JXI jxi = c42482K9g.A03;
                if (jxi == null) {
                    throw AnonymousClass001.A0O();
                }
                ((View) this.A00).setScaleX(jxi.A00(c42482K9g.A04));
                return;
            case 1:
                C42482K9g c42482K9g2 = (C42482K9g) this.A01;
                JXI jxi2 = c42482K9g2.A03;
                if (jxi2 == null) {
                    throw AnonymousClass001.A0O();
                }
                ((View) this.A00).setScaleY(jxi2.A00(c42482K9g2.A04));
                return;
            case 2:
                KA2 ka2 = (KA2) this.A01;
                if (ka2.A02) {
                    return;
                }
                ((InterfaceC44257Kte) this.A00).C5o(false);
                ka2.A01 = false;
                return;
            case 3:
                C37236Hl2 c37236Hl2 = (C37236Hl2) this.A01;
                Property property = C37236Hl2.A0E;
                c37236Hl2.A06++;
                c37236Hl2.invalidate();
                c37236Hl2.A03 = 0.0f;
                c37236Hl2.invalidate();
                c37236Hl2.A04 = 0.0f;
                c37236Hl2.invalidate();
                ((Runnable) this.A00).run();
                return;
            default:
                ((AbstractC62992t9) this.A01).set(null);
                return;
        }
    }
}
