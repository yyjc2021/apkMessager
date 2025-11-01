package p000X;

import android.net.wifi.WifiInfo;
import android.net.wifi.WifiManager;
import dalvik.annotation.optimization.NeverInline;

/* renamed from: X.0P8, reason: invalid class name */
/* loaded from: classes.dex */
public abstract class C0P8 {
    @NeverInline
    public static WifiInfo A00(WifiManager wifiManager) {
        C0ET.A00();
        return wifiManager.getConnectionInfo();
    }
}
