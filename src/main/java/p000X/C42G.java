package p000X;

import android.net.wifi.WifiInfo;
import android.net.wifi.WifiManager;
import android.os.Build;
import java.util.ArrayList;

/* renamed from: X.42G, reason: invalid class name */
/* loaded from: classes3.dex */
public final class C42G {
    public C59512ms A00;
    public C59522mu A01;
    public final AnonymousClass429 A02;
    public final C42F A03;

    public C42G(C59512ms c59512ms, C59522mu c59522mu, C42F c42f, AnonymousClass429 anonymousClass429) {
        this.A02 = anonymousClass429;
        this.A03 = c42f;
        this.A00 = c59512ms;
        this.A01 = c59522mu;
    }

    private void A00(String str, String str2, boolean z) {
        C59522mu c59522mu = this.A01;
        if (c59522mu != null) {
            c59522mu.A00(null, "WifiScanner", str, str2, null, null, z);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x0033  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public WifiInfo A01(String str) {
        WifiManager wifiManager;
        WifiInfo wifiInfoA00 = null;
        if (Build.VERSION.SDK_INT >= 29 ? C19510oB.A08() : true) {
            A00("getConnectionInfo", str, false);
            C42F c42f = this.A03;
            if (C42F.A00()) {
                C42A c42a = c42f.A05;
                if (c42a.A00.checkCallingOrSelfPermission("android.permission.ACCESS_WIFI_STATE") == 0) {
                    boolean z = C42A.A00(c42a);
                    if (z && (wifiManager = (WifiManager) c42f.A01.getSystemService("wifi")) != null) {
                        try {
                            wifiInfoA00 = C0P8.A00(wifiManager);
                            return wifiInfoA00;
                        } catch (Exception unused) {
                            return wifiInfoA00;
                        }
                    }
                }
            }
        } else {
            A00("getConnectionInfo", str, true);
        }
        return null;
    }

    public ArrayList A02() {
        if (!(Build.VERSION.SDK_INT >= 29 ? C19510oB.A08() : true)) {
            A00("getScanResults", "WifiDiagnostics", true);
            return null;
        }
        A00("getScanResults", "WifiDiagnostics", false);
        try {
            return this.A03.A04(true);
        } catch (SecurityException unused) {
            return null;
        }
    }
}
