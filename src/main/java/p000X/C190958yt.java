package p000X;

import android.net.wifi.WifiInfo;
import android.util.LruCache;
import com.facebook.common.network.FbNetworkManager;
import com.facebook.secure.strictmodedi.StrictModeDI;
import com.facebook.traffic.monitor.impl.SimpleTrafficTransportMonitor;
import com.google.common.collect.ImmutableSet;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;
import java.util.Random;
import java.util.Set;

/* renamed from: X.8yt */
/* loaded from: classes5.dex */
public final class C190958yt {
    public static final Set A0B;
    public final int A00;
    public final LruCache A01;
    public final C0M4 A08;
    public final Map A09;
    public final Random A0A;
    public final C273418w A07 = C273518x.A00(67308);
    public final C273418w A03 = C273518x.A00(67307);
    public final C273418w A06 = C273518x.A00(65777);
    public final C273418w A04 = C273518x.A00(132848);
    public final C273418w A05 = C273518x.A00(65824);
    public final C273418w A02 = C273518x.A00(65725);

    static {
        ImmutableSet immutableSetA07 = ImmutableSet.A07(AbstractC115555c4.A01(C0RG.A0N), AbstractC115555c4.A01(C0RG.A0j), AbstractC115555c4.A01(C0RG.A0F), AbstractC115555c4.A01(C0RG.A0G), AbstractC115555c4.A01(C0RG.A0Y), AbstractC115555c4.A01(C0RG.A15), AbstractC115555c4.A01(C0RG.A1G), AbstractC115555c4.A01(C0RG.A0X), AbstractC115555c4.A01(C0RG.A0I));
        C24750yX.A0C(immutableSetA07);
        A0B = immutableSetA07;
    }

    public C190958yt() {
        C273418w c273418wA0b = AbstractC93734aB.A0b();
        this.A08 = c273418wA0b;
        C0M4 c0m4 = c273418wA0b.A00;
        this.A00 = C18N.A08((InterfaceC88924Cq) c0m4.get(), 36605181630094888L);
        int iA08 = C18N.A08((InterfaceC88924Cq) c0m4.get(), 36605181630225961L);
        if (iA08 <= 0) {
            iA08 = SimpleTrafficTransportMonitor.INSTANCE_KEY_CACHE_SIZE;
        } else if (iA08 > 5000) {
            iA08 = 5000;
        }
        this.A01 = new LruCache(iA08);
        this.A0A = new Random();
        this.A09 = Collections.synchronizedMap(AnonymousClass001.A0w());
    }

    public static final HashMap A00(C190958yt c190958yt) {
        HashMap mapA0w = AnonymousClass001.A0w();
        if (C18N.A1X((InterfaceC88924Cq) c190958yt.A08.get(), 36323706653463115L)) {
            C185908oy c185908oyA00 = ((C8ov) C273418w.A0D(c190958yt.A07)).A00();
            mapA0w.put("wifi_signal_strength_in_dbm", StrictModeDI.empty);
            try {
                if (!(!c185908oyA00.A02.A00.A08("android.permission.ACCESS_WIFI_STATE")) && c185908oyA00.A01 != null) {
                    ArrayList arrayListA02 = c185908oyA00.A03.A02();
                    WifiInfo wifiInfoA01 = C185908oy.A01(c185908oyA00);
                    if (arrayListA02 != null && !arrayListA02.isEmpty() && wifiInfoA01 != null) {
                        AnonymousClass001.A1E("wifi_signal_strength_in_dbm", mapA0w, wifiInfoA01.getRssi());
                    }
                }
            } catch (NullPointerException | SecurityException unused) {
            }
            C56982gs c56982gsA00 = ((C56912gl) C273418w.A0D(c190958yt.A03)).A00();
            mapA0w.put("cell_signal_strength_in_dbm", StrictModeDI.empty);
            C57032gx c57032gx = (C57032gx) c56982gsA00.A0M.get();
            if (c57032gx != null) {
                mapA0w.put("cell_signal_strength_in_dbm", String.valueOf(c57032gx.A04));
            }
        }
        if (!((FbNetworkManager) C273418w.A0D(c190958yt.A05)).A0P()) {
            ((C56912gl) C273418w.A0D(c190958yt.A03)).A00().A0V(mapA0w);
            return mapA0w;
        }
        String strA03 = ((C8ov) C273418w.A0D(c190958yt.A07)).A00().A03();
        if (strA03 != null) {
            mapA0w.put("hardware_address", strA03);
        }
        return mapA0w;
    }

    public static final boolean A01(C190958yt c190958yt) {
        return !((C1GO) C273418w.A0D(c190958yt.A02)).A0I() && ((L77) C273418w.A0D(c190958yt.A06)).A08(AnonymousClass000.A00(38));
    }

    public static final boolean A02(C190958yt c190958yt, String str) {
        Map map;
        int i = c190958yt.A00;
        if (i > 0 && (map = c190958yt.A09) != null) {
            if (map.containsKey(str)) {
                Boolean bool = (Boolean) map.get(str);
                if (bool != null) {
                    return bool.booleanValue();
                }
            } else {
                if (map.size() > 1000) {
                    map.clear();
                }
                z = c190958yt.A0A.nextInt(i) == 0;
                C18N.A1O(str, z, map);
            }
        }
        return z;
    }
}
