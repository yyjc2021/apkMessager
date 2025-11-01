package p000X;

import android.animation.ValueAnimator;
import android.view.animation.Interpolator;
import kotlin.jvm.functions.Function1;
import redex.C$StoreFenceHelper;

/* renamed from: X.D9h, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C27842D9h {
    public static final C27842D9h A00 = new C27842D9h();

    public static final KA1 A00(C45441zC c45441zC, InterfaceC44257Kte interfaceC44257Kte, C27093Cok c27093Cok, Function1 function1, float f) {
        AbstractC93754aD.A1K(c45441zC, c27093Cok);
        C62N c62n = new C62N();
        c62n.A00 = c45441zC;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        C62D c62d = new C62D(c62n);
        C62G c62g = new C62G();
        c62g.A02 = f;
        c62g.A03(c27093Cok.A01);
        c62g.A02(c27093Cok.A00);
        c62d.A07 = c62g;
        if (function1 != null) {
            c62d.A06(new DG2(function1));
        }
        KA1 ka1 = new KA1();
        ka1.A00 = c62d;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        if (interfaceC44257Kte != null) {
            ka1.A6I(interfaceC44257Kte);
        }
        return ka1;
    }

    public static final KA2 A01(Interpolator interpolator, C45441zC c45441zC, InterfaceC44257Kte interfaceC44257Kte, float f, long j) {
        C24750yX.A0G(c45441zC, 0);
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(C18N.A00(c45441zC.A00), f);
        valueAnimatorOfFloat.setDuration(j);
        valueAnimatorOfFloat.setInterpolator(interpolator);
        valueAnimatorOfFloat.addUpdateListener(new C22808As2(c45441zC, 0));
        KA2 ka2 = new KA2();
        ka2.A00 = valueAnimatorOfFloat;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        if (interfaceC44257Kte != null) {
            ka2.A6I(interfaceC44257Kte);
        }
        return ka2;
    }

    public final KA5 A02(InterfaceC44551KyX interfaceC44551KyX, long j) {
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        valueAnimatorOfFloat.setStartDelay(j);
        KA2 ka2 = new KA2();
        ka2.A00 = valueAnimatorOfFloat;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return new KA5(new InterfaceC44551KyX[]{ka2, interfaceC44551KyX});
    }
}
