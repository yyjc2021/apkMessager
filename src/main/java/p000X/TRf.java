package p000X;

import android.content.ComponentName;
import android.content.Context;
import android.content.pm.ActivityInfo;
import android.content.pm.ComponentInfo;
import android.content.pm.PackageManager;

/* loaded from: classes11.dex */
public final class TRf {
    public static C58541TMm A00;
    public static Object A01 = AnonymousClass001.A0S();
    public static Boolean A02;

    /* JADX WARN: Removed duplicated region for block: B:28:0x0023  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static boolean A00(Context context) throws PackageManager.NameNotFoundException {
        boolean z;
        ActivityInfo receiverInfo;
        C1ZW.A02(context);
        Boolean bool = A02;
        if (bool != null) {
            return bool.booleanValue();
        }
        try {
            receiverInfo = context.getPackageManager().getReceiverInfo(new ComponentName(context, "com.google.android.gms.analytics.AnalyticsReceiver"), 0);
        } catch (PackageManager.NameNotFoundException unused) {
        }
        if (receiverInfo != null) {
            z = ((ComponentInfo) receiverInfo).enabled;
        }
        A02 = Boolean.valueOf(z);
        return z;
    }
}
