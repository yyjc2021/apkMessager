package p000X;

import android.os.SystemClock;
import com.facebook.messaging.locationpermission.LocationPermissionRequest;
import com.facebook.runtimepermissions.RequestPermissionsConfig;
import redex.C$StoreFenceHelper;

/* renamed from: X.IYh, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C38770IYh extends AbstractC38772IYj {
    public static final String[] A00 = {"android.permission.ACCESS_COARSE_LOCATION", "android.permission.ACCESS_FINE_LOCATION"};

    @Override // p000X.N3H
    public void A02(OWV owv, LocationPermissionRequest locationPermissionRequest) {
        InterfaceC165107nL interfaceC165107nL = ((AbstractC38772IYj) this).A01;
        String[] strArr = A00;
        if ((interfaceC165107nL.BRi(strArr) ? C0RG.A00 : C0RG.A0C) != C0RG.A0C) {
            A01(owv);
            return;
        }
        long j = AbstractC38772IYj.A02;
        if (j >= 0 && SystemClock.elapsedRealtime() - j <= 10000) {
            owv.CDD();
            return;
        }
        RequestPermissionsConfig requestPermissionsConfigA03 = A03();
        C42656KGa c42656KGa = new C42656KGa();
        c42656KGa.A01 = this;
        c42656KGa.A00 = owv;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        interfaceC165107nL.AHe(requestPermissionsConfigA03, c42656KGa, strArr);
        AbstractC38772IYj.A02 = SystemClock.elapsedRealtime();
    }
}
