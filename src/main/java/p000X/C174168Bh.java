package p000X;

import android.os.Build;
import com.facebook.inject.FbInjector;
import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;

/* renamed from: X.8Bh */
/* loaded from: classes5.dex */
public final class C174168Bh {
    public boolean A00() {
        int i = Build.VERSION.SDK_INT;
        if (i > 34 || !C0Nt.A02()) {
            C24750yX.A0C(FbInjector.A00);
            if (FbInjector.A02.getPackageManager().hasSystemFeature(i >= 33 ? "android.software.telecom" : "android.software.connectionservice") && AbstractC08530Ft.A00(FbInjector.A02, "android.permission.MANAGE_OWN_CALLS") == 0 && ((MobileConfigUnsafeContext) C1CO.A08()).Ac4(2342155097981981103L) && i >= 33) {
                String str = Build.MANUFACTURER;
                if ((str != null && str.equalsIgnoreCase("google")) || i > 34) {
                    return true;
                }
                if (str != null && str.equalsIgnoreCase("samsung")) {
                    return true;
                }
            }
        }
        return false;
    }
}
