package p000X;

import android.content.Context;
import android.net.ConnectivityManager;
import android.net.Network;
import android.net.NetworkCapabilities;
import android.net.wifi.ScanResult;
import android.net.wifi.SupplicantState;
import android.net.wifi.WifiInfo;
import android.net.wifi.WifiManager;
import android.os.Build;
import android.text.TextUtils;
import java.text.BreakIterator;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.ScheduledExecutorService;
import redex.C$StoreFenceHelper;

/* renamed from: X.42F */
/* loaded from: classes3.dex */
public final class C42F {
    public ScheduledExecutorService A00;
    public final Context A01;
    public final InterfaceC17960lN A02;
    public final C0Js A03;
    public final C42B A04;
    public final C42A A05;
    public final C42D A06;
    public final C42E A07;
    public final C59512ms A08;

    public C42F(Context context, InterfaceC17960lN interfaceC17960lN, C0Js c0Js, C59512ms c59512ms, C42B c42b, C42A c42a, C42D c42d, C42E c42e, ScheduledExecutorService scheduledExecutorService) {
        this.A01 = context.getApplicationContext();
        this.A02 = interfaceC17960lN;
        this.A03 = c0Js;
        this.A00 = scheduledExecutorService;
        this.A05 = c42a;
        this.A06 = c42d;
        this.A04 = c42b;
        this.A07 = c42e;
        this.A08 = c59512ms;
    }

    public static boolean A00() {
        if (Build.VERSION.SDK_INT >= 29) {
            return C19510oB.A08();
        }
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:32:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static boolean A01(C42F c42f, boolean z) {
        boolean z2;
        C42A c42a = c42f.A05;
        Context context = c42a.A00;
        if (context.checkCallingOrSelfPermission("android.permission.ACCESS_WIFI_STATE") == 0) {
            z2 = C42A.A00(c42a);
        }
        if (z2) {
            if (!z) {
                try {
                    if (context.getPackageManager().hasSystemFeature(AbstractC50862Ofx.A00(186))) {
                        if (!((WifiManager) context.getSystemService("wifi")).isScanAlwaysAvailable()) {
                            if (!((WifiManager) context.getSystemService("wifi")).isWifiEnabled()) {
                                return false;
                            }
                        }
                    }
                } catch (SecurityException | Exception unused) {
                }
            }
            return true;
        }
        return false;
    }

    /* JADX WARN: Code restructure failed: missing block: B:94:0x00ae, code lost:
    
        r6 = java.lang.Boolean.valueOf(r1.hasCapability(17));
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public C4UK A02() {
        WifiInfo wifiInfoA00;
        ConnectivityManager connectivityManager;
        Boolean boolValueOf = null;
        if (A00()) {
            C42A c42a = this.A05;
            Context context = c42a.A00;
            if (context.checkCallingOrSelfPermission("android.permission.ACCESS_WIFI_STATE") == 0 && C42A.A00(c42a)) {
                Context context2 = this.A01;
                WifiManager wifiManager = (WifiManager) context2.getSystemService("wifi");
                if (wifiManager != null && (wifiInfoA00 = C0P8.A00(wifiManager)) != null) {
                    String ssid = wifiInfoA00.getSSID();
                    if (ssid != null) {
                        BreakIterator characterInstance = BreakIterator.getCharacterInstance();
                        characterInstance.setText(ssid);
                        int iLast = characterInstance.last();
                        if (iLast > 2) {
                            int iCodePointAt = ssid.codePointAt(0);
                            int iCodePointAt2 = ssid.codePointAt(iLast - 1);
                            if (iCodePointAt == 34 && iCodePointAt2 == 34) {
                                ssid = ssid.substring(1, iLast - 1);
                            }
                        }
                    }
                    if (!TextUtils.isEmpty(wifiInfoA00.getBSSID()) && wifiInfoA00.getSupplicantState() == SupplicantState.COMPLETED && (ssid == null || (!ssid.endsWith("_nomap") && !ssid.contains("_optout")))) {
                        long jNow = this.A02.now();
                        try {
                            if (context.checkCallingOrSelfPermission(AnonymousClass000.A00(111)) == 0 && (connectivityManager = (ConnectivityManager) context2.getSystemService("connectivity")) != null) {
                                Network[] allNetworks = connectivityManager.getAllNetworks();
                                int length = allNetworks.length;
                                int i = 0;
                                while (true) {
                                    if (i < length) {
                                        NetworkCapabilities networkCapabilities = connectivityManager.getNetworkCapabilities(allNetworks[i]);
                                        if (networkCapabilities != null && networkCapabilities.hasTransport(1)) {
                                            break;
                                        }
                                        i++;
                                    } else {
                                        break;
                                    }
                                }
                            }
                        } catch (Exception e) {
                            C18960nH.A0H("WifiScan", "Cannot check if the connected wifi has the Captive Portal capability", e);
                        }
                        String bssid = wifiInfoA00.getBSSID();
                        int rssi = wifiInfoA00.getRssi();
                        Integer numValueOf = Integer.valueOf(wifiInfoA00.getFrequency());
                        C4UK c4uk = new C4UK();
                        c4uk.A01 = jNow;
                        c4uk.A04 = bssid;
                        c4uk.A00 = rssi;
                        c4uk.A05 = ssid;
                        c4uk.A03 = numValueOf;
                        c4uk.A02 = boolValueOf;
                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                        return c4uk;
                    }
                }
            }
        }
        return null;
    }

    /* JADX WARN: Removed duplicated region for block: B:58:0x006b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public ArrayList A03(long j) {
        int i;
        int iNow;
        try {
            ArrayList arrayListA04 = A04(true);
            if (arrayListA04 == null) {
                return null;
            }
            this.A06.A00(arrayListA04);
            C0Js c0Js = this.A03;
            ArrayList arrayListA00 = C4TY.A00(arrayListA04, j, c0Js.now());
            C42E c42e = this.A07;
            if (c42e != null) {
                if (!arrayListA04.isEmpty()) {
                    Iterator it = arrayListA04.iterator();
                    long j2 = Long.MIN_VALUE;
                    while (it.hasNext()) {
                        long j3 = ((ScanResult) it.next()).timestamp;
                        if (j3 > j2) {
                            j2 = j3;
                        }
                    }
                    if (j2 >= 0) {
                        long jNow = c0Js.now() - (j2 / 1000);
                        i = (int) (jNow / 1000);
                        iNow = (int) ((this.A02.now() - jNow) / 1000);
                    } else {
                        i = -1;
                        iNow = -1;
                    }
                    c42e.A00(i, iNow, arrayListA04.size(), arrayListA00 != null ? arrayListA00.size() : 0);
                }
            }
            return C4UK.A00(this.A02, c0Js, arrayListA00);
        } catch (SecurityException unused) {
            return null;
        }
    }

    public ArrayList A04(boolean z) {
        String str;
        ArrayList arrayList = null;
        if (A00() && A01(this, z)) {
            WifiManager wifiManager = (WifiManager) this.A01.getSystemService("wifi");
            C0ET.A00();
            List<ScanResult> scanResults = wifiManager.getScanResults();
            if (scanResults != null) {
                arrayList = new ArrayList(scanResults.size());
                for (ScanResult scanResult : scanResults) {
                    if (scanResult != null && ((str = scanResult.SSID) == null || (!str.endsWith("_nomap") && !str.contains("_optout")))) {
                        arrayList.add(scanResult);
                    }
                }
            }
        }
        return arrayList;
    }
}
