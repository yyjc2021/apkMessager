package p000X;

import android.util.DisplayMetrics;
import android.util.TypedValue;

/* renamed from: X.JdW */
/* loaded from: classes8.dex */
public abstract class AbstractC41182JdW {
    public static final DisplayMetrics A00 = AbstractC22356AkH.A0D();

    public static int A00(float f) {
        if (f == 0.0f) {
            return 0;
        }
        float fApplyDimension = TypedValue.applyDimension(1, f, A00);
        if (fApplyDimension <= 0.0f || fApplyDimension >= 1.0f) {
            return C27L.A00(fApplyDimension);
        }
        return 1;
    }
}
