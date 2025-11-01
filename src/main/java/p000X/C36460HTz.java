package p000X;

import android.animation.ValueAnimator;
import android.view.View;

/* renamed from: X.HTz, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C36460HTz implements ValueAnimator.AnimatorUpdateListener {

    /* renamed from: $t */
    public final int f2117$t;
    public final Object A00;

    public C36460HTz(Object obj, int i) {
        this.f2117$t = i;
        this.A00 = obj;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public void onAnimationUpdate(ValueAnimator valueAnimator) {
        C45441zC c45441zC;
        Object animatedValue;
        switch (this.f2117$t) {
            case 0:
                float fA04 = AbstractC36438HSt.A04(valueAnimator);
                C125665vm c125665vm = (C125665vm) this.A00;
                c125665vm.A0C.setY(fA04);
                c125665vm.A0C.setText(c125665vm.A0M);
                return;
            case 1:
                ((C125665vm) this.A00).A0C.setHeight((int) AbstractC36438HSt.A04(valueAnimator));
                return;
            case 2:
                ((View) this.A00).setTranslationY(AbstractC36439HSu.A02(valueAnimator));
                return;
            case 3:
                C6SR c6sr = (C6SR) this.A00;
                c6sr.A01 = AnonymousClass001.A01(valueAnimator.getAnimatedValue());
                C6SR.A0m(c6sr);
                return;
            case 4:
                int iA02 = AbstractC36439HSu.A02(valueAnimator);
                C135776Ye c135776Ye = ((C135106Vg) this.A00).A06;
                if (c135776Ye != null) {
                    C135096Vf c135096Vf = c135776Ye.A00;
                    c135096Vf.A00 = iA02;
                    c135096Vf.A0D.DHf();
                    C135096Vf.A00(c135096Vf.A09, c135096Vf, null);
                    return;
                }
                return;
            case 5:
            default:
                C24750yX.A0G(valueAnimator, 0);
                c45441zC = (C45441zC) this.A00;
                animatedValue = valueAnimator.getAnimatedValue();
                if (animatedValue == null) {
                    C24750yX.A0K(animatedValue, "null cannot be cast to non-null type kotlin.Float");
                    throw C0RU.createAndThrow();
                }
                break;
            case 6:
            case 7:
                C24750yX.A0G(valueAnimator, 0);
                c45441zC = (C45441zC) this.A00;
                animatedValue = valueAnimator.getAnimatedValue();
                C24750yX.A0K(animatedValue, "null cannot be cast to non-null type kotlin.Float");
                break;
        }
        c45441zC.A00(animatedValue);
    }
}
