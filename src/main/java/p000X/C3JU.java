package p000X;

import android.net.NetworkInfo;
import android.net.wifi.WifiInfo;
import android.net.wifi.WifiManager;
import com.facebook.common.connectionstatus.FbDataConnectionManager;
import com.facebook.common.network.FbNetworkManager;
import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;
import java.util.HashMap;
import java.util.concurrent.atomic.AtomicReference;

/* renamed from: X.3JU */
/* loaded from: classes2.dex */
public final class C3JU {
    public final AtomicReference A03;
    public final C0M4 A02 = C271818c.A00(65824);
    public final C0M4 A01 = C271818c.A00(16831);
    public final C0M4 A00 = C271818c.A00(67307);

    public C3JU() {
        C271918d c271918dA00 = C271918d.A00(131885);
        C1BN.A0B();
        ((MobileConfigUnsafeContext) ((InterfaceC90164Io) C273418w.A0D(((C48140MuS) c271918dA00.get()).A02))).AkJ(37156999029784925L);
        this.A03 = new AtomicReference(EnumC57652i8.A07);
        ((MobileConfigUnsafeContext) ((InterfaceC90164Io) C273418w.A0D(((C48140MuS) c271918dA00.get()).A02))).AxI(36594049076430787L);
    }

    public HashMap A00() {
        C57032gx c57032gx;
        int iA08;
        HashMap mapA0w = AnonymousClass001.A0w();
        C0M4 c0m4 = this.A01;
        mapA0w.put("bandwidth_quality", ((FbDataConnectionManager) c0m4.get()).A06().name());
        mapA0w.put("connection_name", ((FbDataConnectionManager) c0m4.get()).A07());
        mapA0w.put("current_bandwidth", String.valueOf(((FbDataConnectionManager) c0m4.get()).A02()));
        mapA0w.put("current_rtt", String.valueOf(((FbDataConnectionManager) c0m4.get()).A03()));
        C0M4 c0m42 = this.A02;
        mapA0w.put("network_state", ((FbNetworkManager) c0m42.get()).A0K());
        mapA0w.put("latency_connection_quality", ((FbDataConnectionManager) c0m4.get()).A05().name());
        NetworkInfo networkInfoA0A = ((FbNetworkManager) c0m42.get()).A0A();
        if (networkInfoA0A != null) {
            if (networkInfoA0A.getType() == 1) {
                WifiInfo wifiInfoA0C = ((FbNetworkManager) c0m42.get()).A0C();
                if (wifiInfoA0C != null) {
                    mapA0w.put("wifi_frequency_mhz", String.valueOf(wifiInfoA0C.getFrequency()));
                }
                mapA0w.put("signal_level", String.valueOf(WifiManager.calculateSignalLevel(((FbNetworkManager) c0m42.get()).A08(), 5)));
                iA08 = ((FbNetworkManager) c0m42.get()).A08();
                if (iA08 != Integer.MIN_VALUE) {
                    mapA0w.put("signal_strength", String.valueOf(iA08));
                }
            } else if (networkInfoA0A.getType() == 0 && (c57032gx = (C57032gx) ((C56912gl) this.A00.get()).A00().A0M.get()) != null) {
                mapA0w.put("signal_level", String.valueOf(c57032gx.A05));
                iA08 = c57032gx.A04;
                mapA0w.put("signal_strength", String.valueOf(iA08));
            }
        }
        return mapA0w;
    }
}
