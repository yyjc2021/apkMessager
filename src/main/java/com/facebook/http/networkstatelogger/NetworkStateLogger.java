package com.facebook.http.networkstatelogger;

import android.content.Context;
import android.location.Location;
import android.net.ConnectivityManager;
import android.net.Network;
import android.net.NetworkCapabilities;
import android.net.NetworkInfo;
import com.facebook.common.network.FbNetworkManager;
import com.facebook.inject.FbInjector;
import com.facebook.tigon.appnetsessionid.SessionIdGenerator;
import java.util.HashMap;
import java.util.Random;
import p000X.AbstractC10760Rg;
import p000X.AnonymousClass000;
import p000X.AnonymousClass001;
import p000X.C0M4;
import p000X.C0RG;
import p000X.C18P;
import p000X.C1MV;
import p000X.C271818c;
import p000X.C273418w;
import p000X.C273518x;
import p000X.C27801Bb;
import p000X.C3DD;
import p000X.C48673NGf;
import p000X.C56912gl;
import p000X.C5HJ;
import p000X.C61542qj;
import p000X.C63082tI;
import p000X.C8ov;
import p000X.MJh;
import p000X.NNS;

/* loaded from: classes3.dex */
public final class NetworkStateLogger {
    public static final String[] A0V = {"signal_dbm", "hardware_address", "frequency", "wifi_standard", "security_type", "access_points"};
    public int A00;
    public int A01;
    public int A02;
    public long A03;
    public String A04;
    public String A05;
    public String A06;
    public String A07;
    public String A08;
    public String A09;
    public boolean A0A;
    public boolean A0B;
    public boolean A0C;
    public boolean A0D;
    public boolean A0E;
    public final Context A0F;
    public final C0M4 A0I;
    public final C0M4 A0K;
    public final C0M4 A0L;
    public final C0M4 A0M;
    public final C0M4 A0N;
    public final C0M4 A0P;
    public final C0M4 A0Q;
    public final Random A0S;
    public final Context A0T;
    public final C0M4 A0J = new C271818c(131160);
    public final C0M4 A0U = new C271818c(66303);
    public final C0M4 A0G = new C271818c(65725);
    public final C0M4 A0H = new C271818c(67307);
    public final C0M4 A0R = new C271818c(67308);
    public final C0M4 A0O = C273518x.A00(131091);

    public NetworkStateLogger() {
        Context contextA00 = FbInjector.A02 == null ? FbInjector.A00() : FbInjector.A02;
        this.A0T = contextA00;
        this.A0L = new C27801Bb(contextA00, 65619);
        this.A0M = new C271818c(65824);
        this.A0F = FbInjector.A02 == null ? FbInjector.A00() : FbInjector.A02;
        this.A0K = new C27801Bb(contextA00, 131195);
        this.A0Q = new C271818c(66312);
        this.A0P = new C271818c(66137);
        this.A0N = new C271818c(68940);
        this.A0I = new C271818c(67712);
        this.A02 = -1;
        this.A0S = new Random();
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x0039  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x008c  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x0091  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x00c7  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static void A00(NetworkStateLogger networkStateLogger) {
        String strUpdateAndGetLocationId;
        int i;
        String str;
        String strA0k;
        boolean zContains;
        String str2;
        C48673NGf c48673NGfA04;
        NetworkCapabilities networkCapabilities;
        String str3 = networkStateLogger.A07;
        if (str3 == null) {
            strUpdateAndGetLocationId = ((SessionIdGenerator) networkStateLogger.A0P.get()).updateAndGetLocationId();
            networkStateLogger.A08 = strUpdateAndGetLocationId;
        } else if (!str3.equals("INET_CHANGE")) {
            if (str3.equals("SESSION_END")) {
                ((SessionIdGenerator) networkStateLogger.A0P.get()).clearLocationId();
                strUpdateAndGetLocationId = null;
            }
            networkStateLogger.A08 = strUpdateAndGetLocationId;
        }
        C0M4 c0m4 = networkStateLogger.A0M;
        NetworkInfo networkInfoA0A = ((FbNetworkManager) c0m4.get()).A0A();
        if (networkInfoA0A != null) {
            i = networkInfoA0A.isConnected() ? 1 : 0;
        }
        String strA00 = AnonymousClass000.A00(139);
        if (i != 0) {
            String[] strArrSplit = ((FbNetworkManager) c0m4.get()).A0J().split("-");
            if (strArrSplit.length > 0) {
                str = strArrSplit[0];
                if (str.equals("none")) {
                    str = null;
                } else if (str.equals("cell")) {
                    str = strA00;
                }
                strA0k = AbstractC10760Rg.A0k(str, " ", ((FbNetworkManager) c0m4.get()).A0I());
            }
        } else {
            str = null;
            strA0k = null;
        }
        String str4 = networkStateLogger.A07;
        if (str4 != null && str4.equals("SESSION_START")) {
            boolean z = true;
            boolean z2 = false;
            C0M4 c0m42 = networkStateLogger.A0K;
            try {
                Network activeNetwork = ((ConnectivityManager) c0m42.get()).getActiveNetwork();
                if (activeNetwork != null && (networkCapabilities = ((ConnectivityManager) c0m42.get()).getNetworkCapabilities(activeNetwork)) != null) {
                    if (networkCapabilities.hasCapability(12)) {
                        if (!networkCapabilities.hasCapability(16)) {
                            z = false;
                        }
                        z2 = z;
                    }
                }
            } catch (Exception unused) {
            }
            networkStateLogger.A0A = z2;
        }
        String strA0q = AbstractC10760Rg.A0q("{NET:", ",INET:", "}", i, networkStateLogger.A0A ? 1 : 0);
        HashMap mapA0w = AnonymousClass001.A0w();
        mapA0w.put("event_type", networkStateLogger.A07);
        mapA0w.put("session_id", networkStateLogger.A09);
        if (networkStateLogger.A08 != null && (str2 = networkStateLogger.A07) != null && !str2.equals("INET_CHANGE")) {
            C5HJ c5hj = (C5HJ) networkStateLogger.A0N.get();
            long j = c5hj.A00;
            if (j > 0 && c5hj.A00() && (c48673NGfA04 = ((NNS) C273418w.A0D(c5hj.A01)).A04("LocationHelper", MJh.A0q, j)) != null) {
                Location location = c48673NGfA04.A00;
                mapA0w.put("device_lat", String.valueOf(location.getLatitude()));
                mapA0w.put("device_long", String.valueOf(location.getLongitude()));
                Double dA01 = c48673NGfA04.A01();
                if (dA01 != null) {
                    mapA0w.put("device_altitude", String.valueOf(dA01.doubleValue()));
                }
                Float fA02 = c48673NGfA04.A02();
                if (fA02 != null) {
                    mapA0w.put("device_acc", String.valueOf(fA02.floatValue()));
                }
                if (location.hasVerticalAccuracy()) {
                    float verticalAccuracyMeters = location.getVerticalAccuracyMeters();
                    if (Float.valueOf(verticalAccuracyMeters) != null) {
                        mapA0w.put("device_altitude_acc", String.valueOf(verticalAccuracyMeters));
                    }
                }
            }
            mapA0w.put("location_session_id", networkStateLogger.A08);
        }
        int i2 = networkStateLogger.A01 + 1;
        networkStateLogger.A01 = i2;
        mapA0w.put("state_count", String.valueOf(i2));
        if (str != null) {
            mapA0w.put("connection_type", str);
        }
        String str5 = networkStateLogger.A06;
        if (str5 != null) {
            mapA0w.put("previous_connection_type", str5);
        }
        mapA0w.put(AnonymousClass000.A00(123), strA0q);
        String str6 = networkStateLogger.A05;
        if (str6 != null) {
            mapA0w.put("previous_connection_state", str6);
        }
        if (strA0k != null) {
            mapA0w.put("connection_subtype", strA0k);
        }
        long j2 = networkStateLogger.A03;
        if (j2 != 0) {
            mapA0w.put("previous_state_start_time", Long.toString(j2));
        }
        long jA0D = C18P.A0D(networkStateLogger.A0J);
        networkStateLogger.A03 = jA0D;
        mapA0w.put("state_start_time", Long.toString(jA0D));
        String str7 = networkStateLogger.A04;
        if (str7 != null) {
            mapA0w.put("client_address", str7);
            if (i == 0) {
                networkStateLogger.A04 = null;
            }
        }
        if (str != null) {
            if (str.equals("wifi")) {
                HashMap mapA0w2 = AnonymousClass001.A0w();
                ((C8ov) networkStateLogger.A0R.get()).A00().A04(mapA0w2);
                if (!mapA0w2.isEmpty()) {
                    String[] strArr = A0V;
                    int i3 = 0;
                    do {
                        String str8 = strArr[i3];
                        Object obj = mapA0w2.get(str8);
                        if (obj != null) {
                            mapA0w.put(str8, obj.toString());
                        }
                        i3++;
                    } while (i3 < 6);
                }
            } else if (str.equals(strA00)) {
                int i4 = networkStateLogger.A02;
                C0M4 c0m43 = networkStateLogger.A0H;
                int iA0S = ((C56912gl) c0m43.get()).A00().A0S();
                networkStateLogger.A02 = iA0S;
                if (str.equals(networkStateLogger.A06)) {
                    mapA0w.put("tower_changed", String.valueOf(iA0S != i4));
                }
                ((C56912gl) c0m43.get()).A00().A0V(mapA0w);
            }
        }
        Context context = networkStateLogger.A0F;
        if (context != null) {
            mapA0w.put("is_airplane_mode_on", String.valueOf(C3DD.A00(context)));
        }
        mapA0w.put("weight", String.valueOf(networkStateLogger.A00));
        C61542qj c61542qj = (C61542qj) networkStateLogger.A0I.get();
        synchronized (c61542qj) {
            zContains = c61542qj.A01.contains(c61542qj.A00);
        }
        mapA0w.put("is_sampled_cellid", String.valueOf(zContains));
        networkStateLogger.A06 = str;
        networkStateLogger.A05 = strA0q;
        C63082tI c63082tIA02 = C1MV.A02((C1MV) networkStateLogger.A0U.get(), C0RG.A00, "NetworkState", "mobile_network_change", false);
        if (c63082tIA02.A0F()) {
            c63082tIA02.A0E(mapA0w);
            c63082tIA02.A09();
        }
    }

    public synchronized void A01() {
        if (this.A0C && !this.A0D) {
            this.A07 = "SESSION_END";
            A00(this);
            this.A0C = false;
            this.A0D = true;
            this.A0E = false;
        }
    }
}
