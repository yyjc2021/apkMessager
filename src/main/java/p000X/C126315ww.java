package p000X;

import android.content.Context;
import android.net.NetworkInfo;
import android.os.Build;
import android.os.PowerManager;
import com.facebook.cameracore.ardelivery.xplat.models.XplatRemoteAsset;
import com.facebook.common.network.FbNetworkManager;
import java.util.HashMap;

/* renamed from: X.5ww */
/* loaded from: classes4.dex */
public final class C126315ww {
    public final C273418w A00 = C273518x.A00(65824);

    public static HashMap A00(Context context) {
        PowerManager powerManager;
        C24750yX.A0G(context, 0);
        HashMap map = new HashMap();
        Object systemService = context.getSystemService("power");
        if ((systemService instanceof PowerManager) && (powerManager = (PowerManager) systemService) != null) {
            map.put("idle_mode", String.valueOf(powerManager.isDeviceIdleMode()));
            map.put("power_save_mode", String.valueOf(powerManager.isPowerSaveMode()));
            int i = Build.VERSION.SDK_INT;
            if (i >= 33) {
                map.put("light_idle_mode", String.valueOf(powerManager.isDeviceLightIdleMode()));
                map.put("low_power_standby", String.valueOf(powerManager.isLowPowerStandbyEnabled()));
                if (i >= 34) {
                    map.put("allowed_in_standby", String.valueOf(powerManager.isAllowedInLowPowerStandby(context.getPackageName())));
                }
            }
        }
        return map;
    }

    public String A01() {
        C0M4 c0m4 = this.A00.A00;
        return ((FbNetworkManager) c0m4.get()).A0P() ? "wifi" : ((FbNetworkManager) c0m4.get()).A0S() ? "cellular" : XplatRemoteAsset.UNKNOWN;
    }

    public boolean A02() {
        NetworkInfo networkInfoA0A = ((FbNetworkManager) this.A00.A00.get()).A0A();
        if (networkInfoA0A == null) {
            return false;
        }
        int type = networkInfoA0A.getType();
        int subtype = networkInfoA0A.getSubtype();
        if (type == 0) {
            return AbstractC112905Ra.A01(type, subtype);
        }
        return false;
    }
}
