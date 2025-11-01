package p000X;

import android.animation.ObjectAnimator;
import android.util.Property;
import android.view.View;
import redex.C$StoreFenceHelper;

/* loaded from: classes11.dex */
public final class S92 extends S8o {
    public static ObjectAnimator A00(View view, S92 s92, float f, float f2) {
        if (f == f2) {
            return null;
        }
        T9E.A02.A04(view, f);
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(view, (Property<View, Float>) T9E.A01, f2);
        S2N s2n = new S2N();
        s2n.A01 = false;
        s2n.A00 = view;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        objectAnimatorOfFloat.addListener(s2n);
        s92.A0D().A0c(s2n);
        return objectAnimatorOfFloat;
    }
}
