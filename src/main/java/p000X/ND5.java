package p000X;

import android.content.Context;
import android.location.LocationManager;
import com.facebook.runtimepermissions.RequestPermissionsConfig;
import java.util.LinkedHashMap;
import redex.C$StoreFenceHelper;

/* loaded from: classes9.dex */
public final class ND5 {
    public Context A00;
    public C41886Jr7 A01;

    public static final MI3 A00(ND5 nd5, Integer num, boolean z) {
        Integer num2 = z ? C0RG.A01 : C0RG.A00;
        C24750yX.A0G(num2, 1);
        C46968MYn c46968MYn = new C46968MYn();
        c46968MYn.A00 = num2;
        c46968MYn.A01 = num;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        String[] strArrA01 = c46968MYn.A01();
        LinkedHashMap linkedHashMapA0s = AbstractC22352AkD.A0s(AbstractC22361AkM.A01(strArrA01.length));
        for (String str : strArrA01) {
            C41886Jr7 c41886Jr7 = nd5.A01;
            C24750yX.A0G(str, 0);
            linkedHashMapA0s.put(str, c41886Jr7.A00.BRh(str) ? MI3.A04 : MI3.A03);
        }
        return c46968MYn.A00(linkedHashMapA0s);
    }

    public static final void A01(C48332MzS c48332MzS, ND5 nd5, Integer num, boolean z) {
        Integer num2 = z ? C0RG.A01 : C0RG.A00;
        C24750yX.A0G(num2, 1);
        C46968MYn c46968MYn = new C46968MYn();
        c46968MYn.A00 = num2;
        c46968MYn.A01 = num;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        Object systemService = nd5.A00.getSystemService("location");
        C24750yX.A0K(systemService, "null cannot be cast to non-null type android.location.LocationManager");
        if ((((LocationManager) systemService).isLocationEnabled() ? C0RG.A00 : C0RG.A01) != C0RG.A00) {
            Integer num3 = c46968MYn.A01;
            C24750yX.A0G(num3, 0);
            c48332MzS.A00(A00(nd5, num3, false));
        }
        String[] strArrA01 = c46968MYn.A01();
        C6F3 c6f3 = new C6F3();
        c6f3.A00 = AbstractC93734aB.A10();
        nd5.A01.A01(new RequestPermissionsConfig(c6f3), new M0n(c48332MzS, c46968MYn, strArrA01), "katana_device_permission_location_core_api_shared_impl", MJh.A0K, strArrA01);
    }
}
