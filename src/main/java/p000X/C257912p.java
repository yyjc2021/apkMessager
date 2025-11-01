package p000X;

import android.net.NetworkInfo;
import java.util.Map;

/* renamed from: X.12p, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C257912p implements InterfaceC257712n {
    public C256712d A00;

    @Override // p000X.InterfaceC257712n
    public boolean D7O(Map map) {
        C256712d c256712d = this.A00;
        NetworkInfo networkInfoA02 = c256712d.A02();
        if (networkInfoA02 != null && networkInfoA02.isConnected()) {
            return true;
        }
        NetworkInfo networkInfoA022 = c256712d.A02();
        map.put("MqttNetworkManagerMonitor", networkInfoA022 == null ? "no_info" : AnonymousClass002.A08("%s_%s_%s", new Object[]{Integer.valueOf(networkInfoA022.getType()), Integer.valueOf(networkInfoA022.getSubtype()), networkInfoA022.getState()}));
        return false;
    }
}
