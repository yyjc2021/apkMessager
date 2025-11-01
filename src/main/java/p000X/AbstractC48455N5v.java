package p000X;

import android.app.KeyguardManager;
import android.content.Context;

/* renamed from: X.N5v, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public abstract class AbstractC48455N5v {
    public static final void A00(Context context, C27583Cy1 c27583Cy1) {
        C24750yX.A0I(context, c27583Cy1);
        Object systemService = context.getSystemService("keyguard");
        C24750yX.A0K(systemService, "null cannot be cast to non-null type android.app.KeyguardManager");
        c27583Cy1.A01("is_device_secure_after", (((KeyguardManager) systemService).isDeviceSecure() ? C0RG.A00 : C0RG.A01).intValue() != 0 ? "not_secure" : "secure");
    }

    public static final void A01(Context context, C27583Cy1 c27583Cy1) {
        C24750yX.A0G(context, 0);
        Object systemService = context.getSystemService("keyguard");
        C24750yX.A0K(systemService, "null cannot be cast to non-null type android.app.KeyguardManager");
        c27583Cy1.A01("is_device_secure_before", (((KeyguardManager) systemService).isDeviceSecure() ? C0RG.A00 : C0RG.A01).intValue() != 0 ? "not_secure" : "secure");
    }
}
