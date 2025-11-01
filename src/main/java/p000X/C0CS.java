package p000X;

import android.content.Context;
import android.content.res.Resources;
import android.util.TypedValue;
import com.facebook.wearable.common.comms.hera.shared.engine.consts.ConstantsKt;

/* renamed from: X.0CS, reason: invalid class name */
/* loaded from: classes.dex */
public abstract class C0CS {
    public static final int A00(Context context, float f) {
        C24750yX.A0G(context, 0);
        float f2 = f * context.getResources().getDisplayMetrics().density;
        return (int) (f2 >= 0.0f ? f2 + 0.5f : f2 - 0.5f);
    }

    public static final int A01(Context context, float f) {
        C24750yX.A0G(context, 0);
        return (int) (f / context.getResources().getDisplayMetrics().density);
    }

    public static final int A02(Context context, float f) {
        C24750yX.A0G(context, 0);
        float f2 = f * context.getResources().getDisplayMetrics().scaledDensity;
        return (int) (f2 >= 0.0f ? f2 + 0.5f : f2 - 0.5f);
    }

    public static final int A03(Resources resources, float f) {
        C24750yX.A0G(resources, 0);
        float f2 = f * resources.getDisplayMetrics().density;
        return (int) (f2 >= 0.0f ? f2 + 0.5f : f2 - 0.5f);
    }

    public static final int A05(Resources resources, int i) {
        C24750yX.A0G(resources, 0);
        return C09670Ly.A01(resources.getDimensionPixelSize(i) * resources.getConfiguration().fontScale);
    }

    public static final int A06(Resources resources, int i) throws Resources.NotFoundException {
        C24750yX.A0G(resources, 0);
        TypedValue typedValue = new TypedValue();
        resources.getValue(i, typedValue, false);
        return C09670Ly.A01(TypedValue.complexToFloat(typedValue.data));
    }

    public static final String A07(Resources resources) {
        int i;
        return (resources == null || (i = resources.getDisplayMetrics().densityDpi) <= 160) ? ConstantsKt.CAMERA_ID_BACK : i >= 320 ? "2" : "1.5";
    }

    public static final int A04(Resources resources, float f) {
        float f2 = f * resources.getDisplayMetrics().scaledDensity;
        return (int) (f2 >= 0.0f ? f2 + 0.5f : f2 - 0.5f);
    }
}
