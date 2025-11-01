package p000X;

import android.app.Activity;
import android.content.Context;
import android.content.res.Resources;
import android.location.LocationManager;
import androidx.fragment.app.Fragment;
import com.facebook.runtimepermissions.RequestPermissionsConfig;
import redex.C$StoreFenceHelper;

/* renamed from: X.IYj */
/* loaded from: classes8.dex */
public abstract class AbstractC38772IYj extends N3H {
    public static long A02;
    public final JEQ A00;
    public final InterfaceC165107nL A01;

    public AbstractC38772IYj(Activity activity, LocationManager locationManager, Fragment fragment, JEQ jeq, InterfaceC165107nL interfaceC165107nL) {
        super.A00 = activity;
        this.A03 = fragment;
        this.A02 = locationManager;
        Context contextRequireContext = activity;
        if (activity == null) {
            if (fragment == null) {
                throw AnonymousClass001.A0O();
            }
            contextRequireContext = fragment.requireContext();
        }
        super.A01 = contextRequireContext;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        this.A01 = interfaceC165107nL;
        this.A00 = jeq;
    }

    public final RequestPermissionsConfig A03() {
        Resources resources = super.A01.getResources();
        C6F3 c6f3 = new C6F3();
        c6f3.A00 = AbstractC165607oQ.A11();
        c6f3.A03 = resources.getString(2132024839);
        c6f3.A00(resources.getString(2132024838));
        c6f3.A02 = resources.getString(2132024840);
        c6f3.A05 = true;
        return new RequestPermissionsConfig(c6f3);
    }
}
