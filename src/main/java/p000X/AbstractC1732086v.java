package p000X;

import android.content.Context;
import android.content.res.Resources;
import dalvik.annotation.optimization.NeverInline;

/* renamed from: X.86v */
/* loaded from: classes5.dex */
public abstract class AbstractC1732086v {
    public static final int A00(Context context) {
        C24750yX.A0G(context, 0);
        Resources resources = context.getResources();
        if (resources == null) {
            C24750yX.A0F(resources);
        }
        C24750yX.A0G(resources, 0);
        return (int) ((resources.getConfiguration().screenHeightDp * resources.getDisplayMetrics().density) + 0.5f);
    }

    @NeverInline
    public static final int A01(Context context) {
        C24750yX.A0G(context, 0);
        Resources resources = context.getResources();
        C24750yX.A0F(resources);
        C24750yX.A0G(resources, 0);
        return (int) (AbstractC165617oR.A00(resources, resources.getConfiguration().screenWidthDp) + 0.5f);
    }
}
