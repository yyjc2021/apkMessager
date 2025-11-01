package p000X;

import android.app.Activity;
import android.location.LocationManager;
import android.os.Build;
import androidx.fragment.app.Fragment;

/* renamed from: X.Jo9 */
/* loaded from: classes8.dex */
public final class C41816Jo9 {
    public static final AbstractC38772IYj A00(Activity activity) {
        Object systemService = activity.getSystemService("location");
        if (systemService == null) {
            throw AnonymousClass001.A0O();
        }
        LocationManager locationManager = (LocationManager) systemService;
        C271918d c271918dA00 = C271918d.A00(49243);
        C271918d c271918dA002 = C271918d.A00(114837);
        int i = Build.VERSION.SDK_INT;
        C51q c51qA00 = ((C51p) c271918dA00.get()).A00(activity);
        JEQ jeq = (JEQ) c271918dA002.get();
        C24750yX.A0G(locationManager, 3);
        if (i >= 29) {
            C24750yX.A0G(jeq, 5);
            return new C38771IYi(activity, locationManager, null, jeq, c51qA00);
        }
        C24750yX.A0G(jeq, 5);
        return new C38770IYh(activity, locationManager, null, jeq, c51qA00);
    }

    public static final AbstractC38772IYj A01(Fragment fragment) {
        Object systemService = fragment.requireContext().getSystemService("location");
        if (systemService == null) {
            throw AnonymousClass001.A0O();
        }
        LocationManager locationManager = (LocationManager) systemService;
        C271918d c271918dA00 = C271918d.A00(49243);
        C271918d c271918dA002 = C271918d.A00(114837);
        int i = Build.VERSION.SDK_INT;
        InterfaceC165107nL interfaceC165107nLA01 = ((C51p) c271918dA00.get()).A01(fragment);
        JEQ jeq = (JEQ) c271918dA002.get();
        C24750yX.A0G(locationManager, 3);
        if (i >= 29) {
            C24750yX.A0G(jeq, 5);
            return new C38771IYi(null, locationManager, fragment, jeq, interfaceC165107nLA01);
        }
        C24750yX.A0G(jeq, 5);
        return new C38770IYh(null, locationManager, fragment, jeq, interfaceC165107nLA01);
    }
}
