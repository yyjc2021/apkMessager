package p000X;

import android.content.Context;
import android.util.DisplayMetrics;
import android.util.TypedValue;
import dalvik.annotation.optimization.NeverInline;

/* renamed from: X.JcZ */
/* loaded from: classes8.dex */
public abstract class AbstractC41124JcZ {
    @NeverInline
    public static final float A00(Context context, float f) {
        C24750yX.A0G(context, 0);
        return TypedValue.applyDimension(1, f, C18O.A08(context));
    }

    @NeverInline
    public static final float A01(Context context, float f) {
        C24750yX.A0G(context, 0);
        DisplayMetrics displayMetricsA08 = C18O.A08(context);
        C24750yX.A0C(displayMetricsA08);
        return f / displayMetricsA08.density;
    }
}
