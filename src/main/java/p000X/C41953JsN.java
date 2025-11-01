package p000X;

import android.animation.ValueAnimator;
import android.view.View;
import java.util.ArrayList;
import java.util.Iterator;

/* renamed from: X.JsN, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C41953JsN {
    public ValueAnimator A00;
    public boolean A01;
    public final int A02;
    public final ArrayList A03 = AnonymousClass001.A0t();

    public C41953JsN(int i) {
        this.A02 = i;
    }

    public static final ValueAnimator A00(View view, C41953JsN c41953JsN, int i) {
        ValueAnimator valueAnimator = c41953JsN.A00;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        ValueAnimator valueAnimatorA0R = AbstractC36437HSs.A0R(view.getHeight(), i);
        c41953JsN.A00 = valueAnimatorA0R;
        if (valueAnimatorA0R != null) {
            C36458HTw.A03(valueAnimatorA0R, view, 2);
        }
        ValueAnimator valueAnimator2 = c41953JsN.A00;
        if (valueAnimator2 != null) {
            valueAnimator2.setDuration(c41953JsN.A02);
        }
        return c41953JsN.A00;
    }

    public static final ValueAnimator A01(View view, C41953JsN c41953JsN, int i, int i2, boolean z) {
        ValueAnimator valueAnimator = c41953JsN.A00;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        ValueAnimator valueAnimatorA0R = AbstractC36437HSs.A0R(i, i2);
        c41953JsN.A00 = valueAnimatorA0R;
        if (valueAnimatorA0R != null) {
            valueAnimatorA0R.addUpdateListener(new C42060Jul(0, view, z));
        }
        ValueAnimator valueAnimator2 = c41953JsN.A00;
        if (valueAnimator2 != null) {
            valueAnimator2.setDuration(150L);
        }
        return c41953JsN.A00;
    }

    public static final void A02(C41953JsN c41953JsN) {
        Iterator it = c41953JsN.A03.iterator();
        C24750yX.A0C(it);
        if (it.hasNext()) {
            C24750yX.A0C(it.next());
            throw AnonymousClass001.A0R("isAnimatingChanged");
        }
    }
}
