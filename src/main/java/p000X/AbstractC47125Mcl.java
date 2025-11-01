package p000X;

import android.content.ComponentName;
import android.content.Context;

/* renamed from: X.Mcl, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public abstract class AbstractC47125Mcl {
    public static void A00(ComponentName componentName, Context context, IllegalArgumentException illegalArgumentException) {
        int componentEnabledSetting = context.getPackageManager().getComponentEnabledSetting(componentName);
        if (componentEnabledSetting == 1 || componentEnabledSetting == 0) {
            throw illegalArgumentException;
        }
    }
}
