package p000X;

import android.content.Context;
import android.net.ConnectivityManager;
import android.net.Network;
import android.net.NetworkCapabilities;
import android.net.TransportInfo;
import android.net.wifi.ScanResult;
import android.net.wifi.WifiInfo;
import android.net.wifi.WifiManager;
import android.os.Build;
import android.os.Handler;
import com.facebook.common.time.RealtimeSinceBootClock;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Map;

/* renamed from: X.8oy */
/* loaded from: classes5.dex */
public final class C185908oy {
    public final Context A00;
    public final WifiManager A01;
    public final C185898ox A02;
    public final C42G A03;
    public final C185888ow A04;

    public C185908oy(Context context, WifiManager wifiManager, C185898ox c185898ox, C185888ow c185888ow) {
        C24750yX.A0G(context, 1);
        this.A00 = context;
        this.A01 = wifiManager;
        this.A04 = c185888ow;
        this.A02 = c185898ox;
        AnonymousClass429 anonymousClass429A00 = AnonymousClass429.A00();
        C59512ms c59512msA00 = C59512ms.A00(context);
        C17980lP c17980lP = C17980lP.A00;
        RealtimeSinceBootClock realtimeSinceBootClock = RealtimeSinceBootClock.A00;
        this.A03 = new C42G(c59512msA00, null, new C42F(context, c17980lP, realtimeSinceBootClock, c59512msA00, null, new C42A(context), new C42D(c17980lP, realtimeSinceBootClock, 600000L), null, new C47W(new Handler(context.getMainLooper()))), anonymousClass429A00);
    }

    public static final WifiInfo A00(NetworkCapabilities networkCapabilities) {
        TransportInfo transportInfo;
        if (networkCapabilities == null || (transportInfo = networkCapabilities.getTransportInfo()) == null || !(transportInfo instanceof WifiInfo)) {
            return null;
        }
        return (WifiInfo) transportInfo;
    }

    public static final WifiInfo A01(C185908oy c185908oy) {
        ConnectivityManager connectivityManager;
        Network activeNetwork;
        WifiInfo wifiInfoA01 = c185908oy.A03.A01("WifiDiagnostics");
        if (wifiInfoA01 != null || Build.VERSION.SDK_INT < 29) {
            return wifiInfoA01;
        }
        NetworkCapabilities networkCapabilities = null;
        Object systemService = c185908oy.A00.getSystemService("connectivity");
        if ((systemService instanceof ConnectivityManager) && (connectivityManager = (ConnectivityManager) systemService) != null && (activeNetwork = connectivityManager.getActiveNetwork()) != null) {
            networkCapabilities = connectivityManager.getNetworkCapabilities(activeNetwork);
        }
        return A00(networkCapabilities);
    }

    private final void A02(ScanResult scanResult, Map map) {
        if (Build.VERSION.SDK_INT >= 30) {
            for (ScanResult.InformationElement informationElement : scanResult.getInformationElements()) {
                informationElement.getId();
                if (informationElement.getId() == 221 && this.A04.A00) {
                    map.put("vendor_specific_information_element", C97s.A00(informationElement));
                }
                if (informationElement.getId() == 11) {
                    map.put("bss_load", C97s.A00(informationElement));
                }
            }
        }
    }

    public final String A03() {
        WifiManager wifiManager;
        WifiInfo wifiInfoA01;
        try {
            if (!(!this.A02.A00.A08("android.permission.ACCESS_WIFI_STATE")) && (wifiManager = this.A01) != null && wifiManager.isWifiEnabled() && (wifiInfoA01 = A01(this)) != null) {
                return wifiInfoA01.getBSSID();
            }
        } catch (SecurityException unused) {
        }
        return null;
    }

    public final void A04(Map map) {
        WifiManager wifiManager;
        ConnectivityManager connectivityManager;
        Network activeNetwork;
        NetworkCapabilities networkCapabilities;
        Object obj;
        try {
            if ((!this.A02.A00.A08("android.permission.ACCESS_WIFI_STATE")) || (wifiManager = this.A01) == null || !wifiManager.isWifiEnabled()) {
                return;
            }
            ArrayList arrayListA02 = this.A03.A02();
            WifiInfo wifiInfoA01 = A01(this);
            if (arrayListA02 != null && !arrayListA02.isEmpty() && wifiInfoA01 != null) {
                String bssid = wifiInfoA01.getBSSID();
                Iterator it = arrayListA02.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        break;
                    }
                    Object next = it.next();
                    ScanResult scanResult = (ScanResult) next;
                    if (C24750yX.areEqual(scanResult != null ? scanResult.BSSID : null, bssid)) {
                        obj = next;
                        break;
                    }
                }
                ScanResult scanResult2 = (ScanResult) obj;
                if (scanResult2 != null) {
                    A02(scanResult2, map);
                    C2L6 c2l6A0v = AbstractC93734aB.A0v();
                    c2l6A0v.A0r("hardware_address", scanResult2.BSSID);
                    c2l6A0v.A0n(C18M.A00(2126), scanResult2.level);
                    c2l6A0v.A0n("frequency", scanResult2.frequency);
                    c2l6A0v.A0r("capabilities", scanResult2.capabilities);
                    c2l6A0v.A0o(AbstractC76793hO.A00(96), scanResult2.timestamp);
                    c2l6A0v.A0n("center_freq_0", scanResult2.centerFreq0);
                    c2l6A0v.A0n("center_freq_1", scanResult2.centerFreq1);
                    c2l6A0v.A0n("channel_width", scanResult2.channelWidth);
                    c2l6A0v.A0s("is_80211_mc_responder", scanResult2.is80211mcResponder());
                    c2l6A0v.A0s("is_passpoint", scanResult2.isPasspointNetwork());
                    map.put("access_points", c2l6A0v);
                }
                map.put("is_5g_band_supported", Boolean.valueOf(wifiManager.is5GHzBandSupported()));
            }
            WifiInfo wifiInfoA012 = A01(this);
            if (wifiInfoA012 != null) {
                map.put("supplicant_state", wifiInfoA012.getSupplicantState());
                map.put("signal_dbm", Integer.valueOf(wifiInfoA012.getRssi()));
                map.put("hardware_address", wifiInfoA012.getBSSID());
                map.put("is_ssid_hidden", Boolean.valueOf(wifiInfoA012.getHiddenSSID()));
                map.put("link_speed", Integer.valueOf(wifiInfoA012.getLinkSpeed()));
                map.put("frequency", Integer.valueOf(wifiInfoA012.getFrequency()));
                int i = Build.VERSION.SDK_INT;
                if (i >= 29) {
                    map.put("rx_link_speed_mbps", Integer.valueOf(wifiInfoA012.getRxLinkSpeedMbps()));
                    map.put("tx_link_speed_mbps", Integer.valueOf(wifiInfoA012.getTxLinkSpeedMbps()));
                    if (i >= 30) {
                        map.put("max_rx_link_speed_mbps", Integer.valueOf(wifiInfoA012.getMaxSupportedRxLinkSpeedMbps()));
                        map.put("max_tx_link_speed_mbps", Integer.valueOf(wifiInfoA012.getMaxSupportedTxLinkSpeedMbps()));
                        map.put("wifi_standard", Integer.valueOf(wifiInfoA012.getWifiStandard()));
                        if (i >= 31) {
                            map.put("security_type", Integer.valueOf(wifiInfoA012.getCurrentSecurityType()));
                        }
                    }
                }
                Object systemService = this.A00.getSystemService("connectivity");
                if (!(systemService instanceof ConnectivityManager) || (connectivityManager = (ConnectivityManager) systemService) == null || (activeNetwork = connectivityManager.getActiveNetwork()) == null || (networkCapabilities = connectivityManager.getNetworkCapabilities(activeNetwork)) == null) {
                    return;
                }
                map.put("upstream_bandwidth_kbps", Integer.valueOf(networkCapabilities.getLinkUpstreamBandwidthKbps()));
                map.put("downstream_bandwidth_kbps", Integer.valueOf(networkCapabilities.getLinkDownstreamBandwidthKbps()));
                map.put("is_congested", Boolean.valueOf(!networkCapabilities.hasCapability(20)));
            }
        } catch (NullPointerException | SecurityException unused) {
        }
    }
}
