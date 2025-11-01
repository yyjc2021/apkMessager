package p000X;

import android.os.SystemClock;
import com.facebook.messaging.locationpermission.LocationPermissionRequest;
import com.facebook.runtimepermissions.RequestPermissionsConfig;
import redex.C$StoreFenceHelper;

/* renamed from: X.IYi, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C38771IYi extends AbstractC38772IYj {
    public static final String[] A00 = {"android.permission.ACCESS_COARSE_LOCATION", "android.permission.ACCESS_FINE_LOCATION", "android.permission.ACCESS_BACKGROUND_LOCATION"};
    public static final String[] A01 = {"android.permission.ACCESS_COARSE_LOCATION", "android.permission.ACCESS_FINE_LOCATION"};

    @Override // p000X.N3H
    public void A02(OWV owv, LocationPermissionRequest locationPermissionRequest) {
        InterfaceC165107nL interfaceC165107nL = ((AbstractC38772IYj) this).A01;
        String[] strArr = A00;
        Integer num = interfaceC165107nL.BRi(strArr) ? C0RG.A00 : interfaceC165107nL.BRi(A01) ? C0RG.A01 : C0RG.A0C;
        if (num != C0RG.A0C && (!locationPermissionRequest.A02 || num != C0RG.A01)) {
            A01(owv);
            return;
        }
        long j = AbstractC38772IYj.A02;
        if (j >= 0 && SystemClock.elapsedRealtime() - j <= 10000) {
            owv.CDD();
            return;
        }
        boolean z = locationPermissionRequest.A02;
        if (!z) {
            strArr = A01;
        }
        RequestPermissionsConfig requestPermissionsConfigA03 = A03();
        C42657KGb c42657KGb = new C42657KGb();
        c42657KGb.A01 = this;
        c42657KGb.A02 = z;
        c42657KGb.A00 = owv;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        interfaceC165107nL.AHe(requestPermissionsConfigA03, c42657KGb, strArr);
        AbstractC38772IYj.A02 = SystemClock.elapsedRealtime();
    }
}
