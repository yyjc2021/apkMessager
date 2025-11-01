package p000X;

import android.animation.ArgbEvaluator;
import android.graphics.drawable.GradientDrawable;
import java.util.ArrayList;

/* renamed from: X.Cgh, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public abstract class AbstractC26617Cgh {
    public static final ArrayList A00(ArgbEvaluator argbEvaluator, int i, int i2, int i3) {
        int iA01;
        int iA012;
        ArrayList arrayListA0t = AnonymousClass001.A0t();
        for (int i4 = 0; i4 < i3; i4++) {
            int i5 = i3 - 1;
            float f = i5;
            float f2 = (i4 / f) - (1.0f / f);
            if (i4 == 0) {
                iA01 = i;
            } else {
                Object objEvaluate = argbEvaluator.evaluate(f2, Integer.valueOf(i), Integer.valueOf(i2));
                C24750yX.A0K(objEvaluate, "null cannot be cast to non-null type kotlin.Int");
                iA01 = AnonymousClass001.A01(objEvaluate);
            }
            if (i4 == i5) {
                iA012 = i2;
            } else {
                Object objEvaluate2 = argbEvaluator.evaluate(f2, Integer.valueOf(i), Integer.valueOf(i2));
                C24750yX.A0K(objEvaluate2, "null cannot be cast to non-null type kotlin.Int");
                iA012 = AnonymousClass001.A01(objEvaluate2);
            }
            arrayListA0t.add(AbstractC22358AkJ.A0V(GradientDrawable.Orientation.LEFT_RIGHT, iA01, iA012));
        }
        return arrayListA0t;
    }
}
