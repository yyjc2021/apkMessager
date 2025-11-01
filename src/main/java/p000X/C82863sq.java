package p000X;

import android.net.NetworkInfo;
import android.net.wifi.WifiInfo;
import com.facebook.common.network.FbNetworkManager;
import com.facebook.proxygen.TraceFieldType;
import dalvik.annotation.optimization.NeverInline;
import java.util.HashMap;
import java.util.Map;

/* renamed from: X.3sq */
/* loaded from: classes3.dex */
public final class C82863sq {
    public final C0M4 A00 = new C271818c(65824);

    @NeverInline
    public C82863sq() {
    }

    public static HashMap A00(String... strArr) {
        int length = strArr.length;
        if (length % 2 != 0) {
            throw AnonymousClass001.A0L("Map must have an even (or zero) number of parameters");
        }
        HashMap mapA0w = AnonymousClass001.A0w();
        for (int i = 0; i < length; i += 2) {
            String str = strArr[i];
            if (str == null) {
                str = "";
            }
            String str2 = strArr[i + 1];
            if (str2 == null) {
                str2 = "";
            }
            mapA0w.put(str, str2);
        }
        return mapA0w;
    }

    public void A01(Map map) {
        String extraInfo;
        String typeName;
        String subtypeName;
        C0M4 c0m4 = this.A00;
        NetworkInfo networkInfoA0A = ((FbNetworkManager) c0m4.get()).A0A();
        WifiInfo wifiInfoA0C = ((FbNetworkManager) c0m4.get()).A0C();
        if (networkInfoA0A != null) {
            typeName = networkInfoA0A.getTypeName();
            subtypeName = networkInfoA0A.getSubtypeName();
            extraInfo = networkInfoA0A.getExtraInfo();
        } else {
            extraInfo = null;
            typeName = null;
            subtypeName = null;
        }
        String string = wifiInfoA0C != null ? Integer.toString(wifiInfoA0C.getRssi()) : null;
        if (typeName == null) {
            typeName = "";
        }
        if (subtypeName == null) {
            subtypeName = "";
        }
        if (extraInfo == null) {
            extraInfo = "";
        }
        if (string == null) {
            string = "";
        }
        map.put("network_is_connected", Boolean.toString(((FbNetworkManager) c0m4.get()).A0R()));
        map.put(TraceFieldType.NetworkType, typeName);
        map.put(AnonymousClass000.A00(252), subtypeName);
        map.put("network_extra_info", extraInfo);
        map.put("network_wifi_rssi", string);
    }
}
