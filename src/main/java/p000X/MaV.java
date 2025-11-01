package p000X;

import android.content.Context;
import android.os.Build;
import android.provider.Telephony;
import android.telephony.TelephonyManager;

/* loaded from: classes9.dex */
public abstract class MaV {
    public static final boolean A00(Context context) {
        if (AbstractC08530Ft.A00(context, "android.permission.READ_PHONE_NUMBERS") != 0 && (((Build.VERSION.SDK_INT >= 30 && context.getApplicationContext().getApplicationInfo().targetSdkVersion >= 30) || AbstractC08530Ft.A00(context, "android.permission.READ_PHONE_STATE") != 0) && AbstractC08530Ft.A00(context, AnonymousClass000.A00(61)) != 0 && !C24750yX.areEqual(context.getPackageName(), Telephony.Sms.getDefaultSmsPackage(context)))) {
            Object systemService = context.getSystemService("phone");
            C24750yX.A0K(systemService, "null cannot be cast to non-null type android.telephony.TelephonyManager");
            if (!((TelephonyManager) systemService).hasCarrierPrivileges()) {
                return false;
            }
        }
        return true;
    }
}
