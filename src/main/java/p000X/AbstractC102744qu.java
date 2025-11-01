package p000X;

import android.content.ComponentName;
import android.content.Context;

/* renamed from: X.4qu, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public abstract class AbstractC102744qu {
    static {
        C101804pE.A00("PackageManagerHelper");
    }

    public static void A00(Context context, Class klazz, boolean enabled) {
        try {
            String name = klazz.getName();
            int componentEnabledSetting = context.getPackageManager().getComponentEnabledSetting(new ComponentName(context, name));
            boolean z = false;
            if (componentEnabledSetting != 0) {
                z = true;
                if (componentEnabledSetting != 1) {
                    z = false;
                }
            }
            if (enabled != z) {
                context.getPackageManager().setComponentEnabledSetting(new ComponentName(context, name), enabled ? 1 : 2, 1);
            }
            C101804pE.A01();
        } catch (Exception unused) {
            C101804pE.A01();
        }
    }
}
