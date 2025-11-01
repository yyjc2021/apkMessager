package com.facebook.common.network;

import android.app.Activity;
import android.app.Application;
import android.content.Context;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.net.wifi.WifiInfo;
import android.os.Build;
import android.os.Bundle;
import android.os.PowerManager;
import android.telephony.TelephonyManager;
import com.facebook.common.network.FbNetworkManager;
import com.facebook.inject.FbInjector;
import com.facebookpay.offsite.models.message.OffsiteInitAvailabilityRequestKt;
import com.google.common.base.Absent;
import com.google.common.base.Optional;
import dalvik.annotation.optimization.NeverInline;
import java.util.Arrays;
import java.util.Locale;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.atomic.AtomicInteger;
import p000X.AbstractC08530Ft;
import p000X.AbstractC10760Rg;
import p000X.AbstractC112905Ra;
import p000X.AbstractC93724aA;
import p000X.AnonymousClass001;
import p000X.C09D;
import p000X.C09E;
import p000X.C0Js;
import p000X.C0M4;
import p000X.C0RG;
import p000X.C0RU;
import p000X.C114415Zj;
import p000X.C18960nH;
import p000X.C1CO;
import p000X.C1P1;
import p000X.C1UL;
import p000X.C24750yX;
import p000X.C272118f;
import p000X.C273318u;
import p000X.C273418w;
import p000X.C273518x;
import p000X.C27791Ba;
import p000X.C28231Dh;
import p000X.C42G;
import p000X.C49Y;
import p000X.InterfaceC88614Az;

/* loaded from: classes2.dex */
public final class FbNetworkManager {
    public long A00;
    public NetworkInfo A01;
    public ActivityLifecycleListener A02;
    public Boolean A03;
    public Boolean A04;
    public String A05;
    public String A06;
    public long A07;
    public final Context A08;
    public final C1P1 A09;
    public final C273418w A0A;
    public final C273418w A0B;
    public final C273418w A0C;
    public final C273418w A0D;
    public final C273418w A0E;
    public final C273418w A0F;
    public final C273418w A0G;
    public final C273418w A0H;
    public final C273418w A0I;
    public final C273418w A0J;
    public final C273418w A0K;
    public final C273418w A0L;
    public final C273418w A0M;
    public final Object A0N;
    public final Object A0O;
    public final Object A0P;
    public final Context A0Q;
    public final Object A0R;
    public final AtomicInteger A0S;
    public final AtomicInteger A0T;
    public volatile long A0U;
    public volatile long A0V;
    public volatile C114415Zj A0W;
    public volatile String A0X;
    public volatile boolean A0Y;
    public volatile Boolean A0Z;
    public volatile boolean A0a;

    public final class ActivityLifecycleListener implements Application.ActivityLifecycleCallbacks {
        public ActivityLifecycleListener() {
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityCreated(Activity activity, Bundle bundle) {
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityDestroyed(Activity activity) {
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityPaused(Activity activity) {
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityResumed(Activity activity) {
            final FbNetworkManager fbNetworkManager = FbNetworkManager.this;
            C273418w.A0E(fbNetworkManager.A0E).execute(new Runnable() { // from class: X.3WC
                public static final String __redex_internal_original_name = "FbNetworkManager$ActivityLifecycleListener$onActivityResumed$1";

                @Override // java.lang.Runnable
                public final void run() {
                    final FbNetworkManager fbNetworkManager2 = fbNetworkManager;
                    synchronized (fbNetworkManager2.A0N) {
                        NetworkInfo networkInfo = fbNetworkManager2.A01;
                        if (networkInfo != null && networkInfo.getDetailedState() == NetworkInfo.DetailedState.BLOCKED) {
                            ((ExecutorService) C273418w.A0D(fbNetworkManager2.A0E)).execute(new Runnable() { // from class: X.3WB
                                public static final String __redex_internal_original_name = "FbNetworkManager$ActivityLifecycleListener$onActivityResumed$1$1$1";

                                @Override // java.lang.Runnable
                                public final void run() {
                                    FbNetworkManager.A01(fbNetworkManager2, true);
                                }
                            });
                        }
                    }
                }
            });
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivitySaveInstanceState(Activity activity, Bundle bundle) {
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityStarted(Activity activity) {
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityStopped(Activity activity) {
        }
    }

    public FbNetworkManager() {
        Context contextA00 = FbInjector.A02 == null ? FbInjector.A00() : FbInjector.A02;
        C24750yX.A0C(contextA00);
        this.A0Q = contextA00;
        this.A0J = C27791Ba.A00(contextA00, 131204);
        this.A0K = C27791Ba.A00(contextA00, 131203);
        this.A0M = C273518x.A00(147545);
        this.A0C = C273518x.A00(65750);
        this.A0H = C27791Ba.A00(contextA00, 65620);
        this.A0I = C27791Ba.A00(contextA00, 65619);
        this.A0F = C273518x.A00(65727);
        Context contextA002 = FbInjector.A02 == null ? FbInjector.A00() : FbInjector.A02;
        C24750yX.A0C(contextA002);
        this.A08 = contextA002;
        this.A0D = C273518x.A00(65826);
        this.A09 = new C1P1(10);
        this.A0R = new Object();
        this.A0E = C273518x.A00(16414);
        this.A0A = C273518x.A00(65782);
        this.A0L = C273518x.A00(16424);
        this.A0B = C273318u.A00(16419);
        this.A0G = C273318u.A00(16428);
        this.A07 = Long.MIN_VALUE;
        this.A0T = new AtomicInteger(0);
        this.A0S = new AtomicInteger(0);
        this.A0N = new Object();
        this.A0O = new Object();
        this.A0P = new Object();
    }

    private final NetworkInfo A00() {
        try {
            Context contextA00 = FbInjector.A02 == null ? FbInjector.A00() : FbInjector.A02;
            if (contextA00 == null) {
                C24750yX.A08();
                throw C0RU.createAndThrow();
            }
            NetworkInfo activeNetworkInfo = ((ConnectivityManager) C28231Dh.A01(contextA00, 131195)).getActiveNetworkInfo();
            this.A0T.incrementAndGet();
            return activeNetworkInfo;
        } catch (SecurityException e) {
            A05(e);
            return null;
        } catch (RuntimeException e2) {
            C18960nH.A0I("FbNetworkManager", "getConnectivityManagerNetworkInfo caught Exception", e2);
            return null;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:61:0x007b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final NetworkInfo A01(FbNetworkManager fbNetworkManager, boolean z) {
        NetworkInfo networkInfo;
        NetworkInfo networkInfoA00 = fbNetworkManager.A00();
        synchronized (fbNetworkManager.A0N) {
            networkInfo = fbNetworkManager.A01;
            A03(networkInfoA00, fbNetworkManager);
            fbNetworkManager.A06 = null;
            fbNetworkManager.A05 = null;
            C0M4 c0m4 = fbNetworkManager.A0C.A00;
            fbNetworkManager.A00 = ((C0Js) c0m4.get()).now();
            long jNow = 0;
            if (networkInfoA00 != null && networkInfoA00.isConnected()) {
                if (fbNetworkManager.A0V == 0) {
                    jNow = ((C0Js) c0m4.get()).now();
                }
            }
            fbNetworkManager.A0V = jNow;
        }
        fbNetworkManager.A0Z = Boolean.valueOf(fbNetworkManager.A06());
        fbNetworkManager.A0D.A00.get();
        fbNetworkManager.A0X = C1UL.A00();
        if (z && networkInfo != networkInfoA00) {
            if (networkInfo == null || networkInfoA00 == null) {
                A04(fbNetworkManager);
            } else {
                if ((networkInfo.isConnected()) != (networkInfoA00.isConnected()) || networkInfo.getType() != networkInfoA00.getType()) {
                }
            }
        }
        return networkInfoA00;
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x001a A[PHI: r5
      0x001a: PHI (r5v3 boolean) = (r5v1 boolean), (r5v0 boolean) binds: [B:30:0x002f, B:22:0x0018] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Integer A02(Context context, TelephonyManager telephonyManager) {
        boolean z = true;
        boolean zA1O = AnonymousClass001.A1O(AbstractC08530Ft.A00(context, "android.permission.READ_PHONE_STATE"));
        int i = Build.VERSION.SDK_INT;
        if (i < 33 || AbstractC08530Ft.A00(context, "android.permission.READ_BASIC_PHONE_STATE") != 0) {
            z = false;
            if (i >= 33) {
                context.getPackageManager().hasSystemFeature("android.hardware.telephony.subscription");
            }
        }
        boolean zHasCarrierPrivileges = telephonyManager.hasCarrierPrivileges();
        if (zA1O || z || zHasCarrierPrivileges) {
            return Integer.valueOf(telephonyManager.getDataNetworkType());
        }
        return null;
    }

    /* JADX WARN: Removed duplicated region for block: B:42:0x0026 A[Catch: all -> 0x0044, TryCatch #0 {, blocks: (B:32:0x0003, B:34:0x000c, B:36:0x0014, B:45:0x0034, B:37:0x0018, B:40:0x001e, B:42:0x0026, B:44:0x002a, B:46:0x0038, B:48:0x003c), top: B:54:0x0003 }] */
    /* JADX WARN: Removed duplicated region for block: B:46:0x0038 A[Catch: all -> 0x0044, TryCatch #0 {, blocks: (B:32:0x0003, B:34:0x000c, B:36:0x0014, B:45:0x0034, B:37:0x0018, B:40:0x001e, B:42:0x0026, B:44:0x002a, B:46:0x0038, B:48:0x003c), top: B:54:0x0003 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void A03(NetworkInfo networkInfo, FbNetworkManager fbNetworkManager) {
        Application application;
        Object obj = fbNetworkManager.A0N;
        synchronized (obj) {
            fbNetworkManager.A01 = networkInfo;
            Context applicationContext = fbNetworkManager.A08;
            if (applicationContext instanceof Application) {
                application = (Application) applicationContext;
                if (application != null && networkInfo != null) {
                    if (networkInfo.getDetailedState() == NetworkInfo.DetailedState.BLOCKED) {
                        ActivityLifecycleListener activityLifecycleListener = fbNetworkManager.A02;
                        if (activityLifecycleListener != null) {
                            application.unregisterActivityLifecycleCallbacks(activityLifecycleListener);
                            fbNetworkManager.A02 = null;
                        }
                    } else if (fbNetworkManager.A02 == null) {
                        ActivityLifecycleListener activityLifecycleListener2 = fbNetworkManager.new ActivityLifecycleListener();
                        fbNetworkManager.A02 = activityLifecycleListener2;
                        application.registerActivityLifecycleCallbacks(activityLifecycleListener2);
                    }
                }
                obj.notifyAll();
            } else {
                if (applicationContext.getApplicationContext() instanceof Application) {
                    applicationContext = applicationContext.getApplicationContext();
                    application = (Application) applicationContext;
                    if (application != null) {
                        if (networkInfo.getDetailedState() == NetworkInfo.DetailedState.BLOCKED) {
                        }
                    }
                }
                obj.notifyAll();
            }
        }
    }

    public static final void A04(FbNetworkManager fbNetworkManager) {
        NetworkInfo networkInfoA0B = fbNetworkManager.A0B(null, false);
        if (networkInfoA0B != null) {
            networkInfoA0B.isConnected();
        }
        boolean z = fbNetworkManager.A0Y;
        if (z) {
            ((C49Y) C273418w.A0D(fbNetworkManager.A0I)).Cus("com.facebook.orca.ACTION_NETWORK_CONNECTIVITY_CHANGED");
        }
        ((InterfaceC88614Az) C272118f.A01(147528)).DDo(C0RG.A0C, C0RG.A01, new Runnable(fbNetworkManager) { // from class: X.2gm
            public static final String __redex_internal_original_name = "FbNetworkManager$broadcastConnectivityChange$1";
            public final /* synthetic */ FbNetworkManager A00;
            public final /* synthetic */ boolean A01;

            public RunnableC56922gm(FbNetworkManager fbNetworkManager2, boolean z2) {
                z = z2;
                this.A00 = fbNetworkManager2;
            }

            @Override // java.lang.Runnable
            public final void run() {
                if (!z) {
                    ((C49Y) C273418w.A0D(this.A00.A0I)).Cus("com.facebook.orca.ACTION_NETWORK_CONNECTIVITY_CHANGED");
                }
                ((C467123s) C273418w.A0D(this.A00.A0A)).A00("action_network_connectivity_changed");
            }
        }, "NetworkConnectivityChanged");
        Object obj = fbNetworkManager2.A0R;
        synchronized (obj) {
            fbNetworkManager2.A07 = ((C0Js) fbNetworkManager2.A0C.A00.get()).now();
            obj.notifyAll();
        }
    }

    private final void A05(SecurityException securityException) {
        int iIncrementAndGet = this.A0S.incrementAndGet();
        if (iIncrementAndGet % 64 == 1) {
            C09E c09eA01 = C09D.A01("FbNetworkManager", AbstractC10760Rg.A0C(this.A0T.get(), iIncrementAndGet, "success: ", " failures: "));
            c09eA01.A04 = securityException;
            c09eA01.A05 = true;
            C273418w.A06(this.A0F).DBH(new C09D(c09eA01));
        }
    }

    private final boolean A06() {
        try {
            Context contextA00 = FbInjector.A02 == null ? FbInjector.A00() : FbInjector.A02;
            if (contextA00 != null) {
                return ((ConnectivityManager) C28231Dh.A01(contextA00, 131195)).isActiveNetworkMetered();
            }
            C24750yX.A08();
            throw C0RU.createAndThrow();
        } catch (SecurityException e) {
            A05(e);
            return true;
        } catch (RuntimeException e2) {
            C18960nH.A0I("FbNetworkManager", "isActiveNetworkMeteredSync caught Exception", e2);
            return true;
        }
    }

    @NeverInline
    public static boolean A07(C0M4 c0m4) {
        return ((FbNetworkManager) c0m4.get()).A0R();
    }

    public final int A08() {
        WifiInfo wifiInfoA01 = ((C42G) this.A0M.A00.get()).A01("FbNetworkManager");
        if (wifiInfoA01 != null) {
            return wifiInfoA01.getRssi();
        }
        return Integer.MIN_VALUE;
    }

    public final long A09() {
        String ssid;
        int type;
        int subtype;
        NetworkInfo networkInfoA0B = A0B(null, false);
        WifiInfo wifiInfoA01 = ((C42G) this.A0M.A00.get()).A01("FbNetworkManager");
        NetworkInfo.State state = NetworkInfo.State.DISCONNECTED;
        ssid = "";
        if (networkInfoA0B != null) {
            ssid = wifiInfoA01 != null ? wifiInfoA01.getSSID() : "";
            type = networkInfoA0B.getType();
            subtype = networkInfoA0B.getSubtype();
            state = networkInfoA0B.getState();
            networkInfoA0B.getTypeName();
            networkInfoA0B.getSubtypeName();
            networkInfoA0B.getState();
        } else {
            type = 0;
            subtype = 0;
        }
        return Arrays.hashCode(new Object[]{Integer.valueOf(type), Integer.valueOf(subtype), state, ssid});
    }

    public final NetworkInfo A0A() {
        NetworkInfo networkInfoA0B = A0B(null, false);
        if (networkInfoA0B == null || !networkInfoA0B.isConnected()) {
            return null;
        }
        return networkInfoA0B;
    }

    public final NetworkInfo A0B(Long l, boolean z) {
        if (this.A0a) {
            return null;
        }
        if (z) {
            return A01(this, true);
        }
        long jLongValue = l != null ? l.longValue() : C1CO.A06().AxI(18593690813473150L) * 1000;
        synchronized (this.A0N) {
            long jNow = ((C0Js) this.A0C.A00.get()).now();
            boolean z2 = jNow - this.A00 > jLongValue;
            NetworkInfo networkInfo = this.A01;
            if (z2) {
                this.A00 = jNow;
                ((ExecutorService) this.A0E.A00.get()).execute(new Runnable() { // from class: X.1SQ
                    public static final String __redex_internal_original_name = "FbNetworkManager$getActiveNetworkInfo$1$1";

                    public C1SQ() {
                    }

                    @Override // java.lang.Runnable
                    public final void run() {
                        FbNetworkManager.A01(this.A00, true);
                    }
                });
            } else if (networkInfo == null) {
                NetworkInfo networkInfoA00 = A00();
                A03(networkInfoA00, this);
                return networkInfoA00;
            }
            return networkInfo;
        }
    }

    public final WifiInfo A0C() {
        if (A0R()) {
            try {
                return ((C42G) this.A0M.A00.get()).A01("FbNetworkManager");
            } catch (Exception unused) {
            }
        }
        return null;
    }

    public final Optional A0D() {
        Optional optionalM407of;
        synchronized (this.A0R) {
            optionalM407of = this.A07 == Long.MIN_VALUE ? Absent.INSTANCE : Optional.m407of(Long.valueOf(((C0Js) this.A0C.A00.get()).now() - this.A07));
        }
        return optionalM407of;
    }

    public final String A0E() {
        String str = this.A0X;
        if (str != null) {
            return str;
        }
        C273418w.A0G(this.A0D);
        String strA00 = C1UL.A00();
        this.A0X = strA00;
        return strA00;
    }

    public final String A0F() {
        String strA0b;
        NetworkInfo networkInfoA0A = A0A();
        return (networkInfoA0A == null || (strA0b = AbstractC10760Rg.A0b(networkInfoA0A.getTypeName(), networkInfoA0A.getSubtypeName(), '_')) == null) ? "disconnected" : strA0b;
    }

    public final String A0G() {
        NetworkInfo.State state;
        WifiInfo wifiInfoA0C;
        synchronized (this.A0N) {
            NetworkInfo networkInfoA0A = A0A();
            if (networkInfoA0A == null || (state = networkInfoA0A.getState()) == NetworkInfo.State.DISCONNECTED || state == NetworkInfo.State.DISCONNECTING) {
                return null;
            }
            int type = networkInfoA0A.getType();
            String strA0Z = type != 0 ? (type == 1 && (wifiInfoA0C = A0C()) != null) ? AbstractC10760Rg.A0Z("WIFI/", wifiInfoA0C.getSSID()) : AbstractC10760Rg.A0b(networkInfoA0A.getTypeName(), networkInfoA0A.getSubtypeName(), '/') : AbstractC10760Rg.A0b(networkInfoA0A.getSubtypeName(), A0L(), '/');
            return strA0Z;
        }
    }

    public final String A0H() {
        String strA0b;
        synchronized (this.A0N) {
            strA0b = this.A05;
            if (strA0b == null) {
                strA0b = AbstractC10760Rg.A0b(A0J(), A0I(), '-');
                this.A05 = strA0b;
            }
        }
        return strA0b;
    }

    public final String A0I() {
        String lowerCase;
        String subtypeName;
        synchronized (this.A0N) {
            NetworkInfo networkInfoA0A = A0A();
            if (networkInfoA0A == null || (subtypeName = networkInfoA0A.getSubtypeName()) == null || subtypeName.length() == 0) {
                lowerCase = "none";
            } else {
                String subtypeName2 = networkInfoA0A.getSubtypeName();
                C24750yX.A0C(subtypeName2);
                lowerCase = subtypeName2.toLowerCase(Locale.ROOT);
                C24750yX.A0C(lowerCase);
            }
        }
        return lowerCase;
    }

    public final String A0J() {
        String lowerCase;
        String typeName;
        synchronized (this.A0N) {
            lowerCase = this.A06;
            if (lowerCase == null) {
                NetworkInfo networkInfoA0A = A0A();
                if (networkInfoA0A == null || (typeName = networkInfoA0A.getTypeName()) == null || typeName.length() == 0) {
                    lowerCase = "none";
                } else {
                    String typeName2 = networkInfoA0A.getTypeName();
                    C24750yX.A0C(typeName2);
                    lowerCase = typeName2.toLowerCase(Locale.ROOT);
                    C24750yX.A0C(lowerCase);
                }
                this.A06 = lowerCase;
            }
        }
        return lowerCase;
    }

    public final String A0K() {
        NetworkInfo networkInfoA0A = A0A();
        if (networkInfoA0A != null) {
            NetworkInfo.DetailedState detailedState = networkInfoA0A.getDetailedState();
            C24750yX.A0C(detailedState);
            String strName = detailedState.name();
            if (strName != null && strName.length() != 0) {
                return strName;
            }
        }
        return "none";
    }

    @NeverInline
    public final String A0L() {
        String networkOperatorName = ((TelephonyManager) this.A0K.A00.get()).getNetworkOperatorName();
        C24750yX.A0C(networkOperatorName);
        return networkOperatorName;
    }

    public final String A0M(Context context, boolean z, boolean z2) {
        int wifiStandard;
        if (z) {
            if (Build.VERSION.SDK_INT < 30) {
                return "UNSUPPORTED_API_VERSION";
            }
            WifiInfo wifiInfoA0C = A0C();
            if (wifiInfoA0C == null || (wifiStandard = wifiInfoA0C.getWifiStandard()) == 0) {
                return OffsiteInitAvailabilityRequestKt.DEFAULT_PARTNER_ID;
            }
            if (wifiStandard == 1) {
                return "WIFI_1_to_3";
            }
            switch (wifiStandard) {
                case 4:
                    return "WIFI_4";
                case 5:
                    return "WIFI_5";
                case 6:
                    return "WIFI_6";
                case 7:
                    return "WIFI_AD";
                case 8:
                    return "WIFI_7";
            }
        }
        if (!z2) {
            return OffsiteInitAvailabilityRequestKt.DEFAULT_PARTNER_ID;
        }
        TelephonyManager telephonyManager = (TelephonyManager) C273418w.A0D(this.A0K);
        C24750yX.A0G(telephonyManager, 1);
        Integer numA02 = A02(context, telephonyManager);
        if (numA02 == null) {
            return "PERMISSION_DENIED";
        }
        int iIntValue = numA02.intValue();
        if (iIntValue == 0) {
            return OffsiteInitAvailabilityRequestKt.DEFAULT_PARTNER_ID;
        }
        if (iIntValue == 1 || iIntValue == 2) {
            return "2G";
        }
        if (iIntValue == 3) {
            return "3G";
        }
        if (iIntValue == 13) {
            return "4G";
        }
        if (iIntValue == 20) {
            return "5G";
        }
        if (iIntValue == 15) {
            return "3G";
        }
        if (iIntValue == 16) {
            return "2G";
        }
        switch (iIntValue) {
            case 8:
            case 9:
            case 10:
                return "3G";
        }
        return AbstractC93724aA.A00(118);
    }

    public final String A0N(Context context, boolean z, boolean z2) {
        int wifiStandard;
        if (!z) {
            if (!z2) {
                return OffsiteInitAvailabilityRequestKt.DEFAULT_PARTNER_ID;
            }
            TelephonyManager telephonyManager = (TelephonyManager) C273418w.A0D(this.A0K);
            C24750yX.A0G(telephonyManager, 1);
            Integer numA02 = A02(context, telephonyManager);
            return numA02 == null ? "PERMISSION_DENIED" : AbstractC112905Ra.A00(numA02.intValue());
        }
        if (Build.VERSION.SDK_INT < 30) {
            return "UNSUPPORTED_API_VERSION";
        }
        WifiInfo wifiInfoA0C = A0C();
        if (wifiInfoA0C == null || (wifiStandard = wifiInfoA0C.getWifiStandard()) == 0) {
            return OffsiteInitAvailabilityRequestKt.DEFAULT_PARTNER_ID;
        }
        if (wifiStandard == 1) {
            return "802.11a/b/g";
        }
        switch (wifiStandard) {
            case 4:
                return "802.11n";
            case 5:
                return "802.11ac";
            case 6:
                return "802.11ax";
            case 7:
                return "802.11ad";
            case 8:
                return "802.11be";
            default:
                return AbstractC93724aA.A00(118);
        }
    }

    public final void A0O(long j) {
        C0M4 c0m4 = this.A0C.A00;
        long jNow = ((C0Js) c0m4.get()).now() + j;
        Object obj = this.A0N;
        synchronized (obj) {
            for (long jNow2 = jNow - ((C0Js) c0m4.get()).now(); jNow2 > 0; jNow2 = jNow - ((C0Js) c0m4.get()).now()) {
                if (A0R()) {
                    break;
                }
                obj.wait(jNow2);
            }
        }
    }

    @NeverInline
    public final boolean A0P() {
        NetworkInfo networkInfoA0A = A0A();
        return networkInfoA0A != null && networkInfoA0A.getType() == 1;
    }

    public final boolean A0Q() {
        Boolean bool = this.A0Z;
        if (bool != null) {
            return bool.booleanValue();
        }
        boolean zA06 = A06();
        this.A0Z = Boolean.valueOf(zA06);
        return zA06;
    }

    public final boolean A0R() {
        NetworkInfo networkInfoA0B = A0B(null, false);
        return networkInfoA0B != null && networkInfoA0B.isConnected();
    }

    @NeverInline
    public final boolean A0S() {
        NetworkInfo networkInfoA0A = A0A();
        return networkInfoA0A != null && networkInfoA0A.getType() == 0;
    }

    public final boolean A0T() {
        NetworkInfo networkInfoA0B = A0B(null, true);
        return networkInfoA0B != null && networkInfoA0B.isConnected();
    }

    public final boolean A0U() {
        boolean zBooleanValue;
        synchronized (this.A0O) {
            Boolean boolValueOf = this.A03;
            if (boolValueOf == null) {
                boolValueOf = Boolean.valueOf(((PowerManager) this.A0J.A00.get()).isDeviceIdleMode());
                this.A03 = boolValueOf;
                if (boolValueOf == null) {
                    C24750yX.A08();
                    throw C0RU.createAndThrow();
                }
            }
            zBooleanValue = boolValueOf.booleanValue();
        }
        return zBooleanValue;
    }

    public final boolean A0V() {
        boolean zBooleanValue;
        synchronized (this.A0P) {
            Boolean boolValueOf = this.A04;
            if (boolValueOf == null) {
                boolValueOf = Boolean.valueOf(((PowerManager) C273418w.A0D(this.A0J)).isPowerSaveMode());
                this.A04 = boolValueOf;
            }
            C24750yX.A0F(boolValueOf);
            zBooleanValue = boolValueOf.booleanValue();
        }
        return zBooleanValue;
    }

    public final void enterLameDuckMode() {
        this.A0a = true;
        A04(this);
    }

    public final void exitLameDuckMode() {
        this.A0a = false;
        A04(this);
    }
}
