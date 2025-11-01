package p000X;

import android.app.Activity;
import android.os.Build;

/* renamed from: X.0Oq */
/* loaded from: classes.dex */
public abstract class AbstractC10190Oq {
    public static final void A00(Activity activity, String str) {
        String strA05;
        C24750yX.A0G(str, 1);
        if (Build.VERSION.SDK_INT >= 34) {
            C56332fO c56332fOA00 = AbstractC64062vG.A00((InterfaceC12540aG) C273518x.A01(16518));
            if (c56332fOA00.A00.isSampled()) {
                c56332fOA00.A0C("component_identifier", str);
                c56332fOA00.A0A("is_same_app", Boolean.valueOf(activity.getPackageName().equals(activity.getLaunchedFromPackage())));
                C0H5 c0h5A00 = AbstractC07730Ca.A00(activity, activity.getIntent());
                if (c0h5A00 == null || (strA05 = c0h5A00.A05()) == null) {
                    strA05 = "";
                }
                c56332fOA00.A0C("caller_identity_package_name", strA05);
                c56332fOA00.Beo();
            }
        }
    }
}
