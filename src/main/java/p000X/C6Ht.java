package p000X;

import android.content.ComponentName;
import android.content.Context;
import android.content.pm.PackageManager;

/* renamed from: X.6Ht, reason: invalid class name */
/* loaded from: classes4.dex */
public abstract class C6Ht {
    public static final void A00(Context context, String str, boolean z) {
        C24750yX.A0G(context, 0);
        PackageManager packageManager = context.getPackageManager();
        if (packageManager != null) {
            ComponentName componentName = new ComponentName(context, str);
            try {
                int componentEnabledSetting = packageManager.getComponentEnabledSetting(componentName);
                if (z) {
                    if (componentEnabledSetting != 1) {
                        packageManager.setComponentEnabledSetting(componentName, 1, 1);
                    }
                } else if (componentEnabledSetting != 2) {
                    packageManager.setComponentEnabledSetting(componentName, 2, 1);
                }
            } catch (IllegalArgumentException unused) {
            }
        }
    }
}
