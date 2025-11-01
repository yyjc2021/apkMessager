package p000X;

import android.content.Context;
import android.net.ConnectivityManager;
import com.crossapp.tigonhttp.TigonHttpClient$TigonHttpClientServiceHolder;
import com.crossapp.tigonhttp.TigonHttpClientConfig;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.distribgw.client.DGWClient;
import com.facebook.distribgw.client.DGWClientConfig;
import com.facebook.distribgw.client.DGWNetworkStackWrapperHolder;
import com.facebook.distribgw.client.DGWZeroRatingManager;
import com.facebook.distribgw.client.mns.MNSDGWNetworkStackConfig;
import com.facebook.distribgw.client.mns.MNSDGWNetworkStackWrapperHolder;
import com.facebook.distribgw.client.p012di.AppStateSyncerProvider;
import com.facebook.distribgw.client.tigon.TigonDGWNetworkStackWrapperHolder;
import com.facebook.inject.FbInjector;
import com.facebook.jni.HybridData;
import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;
import com.facebook.msys.mci.Execution;
import com.facebook.prefs.shared.FbSharedPreferences;
import com.facebook.realtime.common.appstate.AppStateSyncer;
import com.facebook.tigon.TigonXplatService;
import com.facebook.traffic.monitor.impl.SimpleTrafficTransportMonitor;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Set;
import java.util.concurrent.Executor;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledThreadPoolExecutor;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONException;
import org.json.JSONObject;
import redex.C$StoreFenceHelper;

/* renamed from: X.1VP */
/* loaded from: classes2.dex */
public final class C1VP {
    public volatile DGWClient A07;
    public final C273418w A02 = C273518x.A00(65939);
    public final C273418w A00 = C273518x.A00(16648);
    public final C273418w A01 = C273518x.A00(66098);
    public final C273418w A03 = C273318u.A00(66294);
    public final C273418w A04 = C273518x.A00(65663);
    public final Object A05 = new Object();
    public final AtomicBoolean A06 = new AtomicBoolean(false);

    public static final DGWClient A00(C1VP c1vp) throws Throwable {
        int i;
        DGWNetworkStackWrapperHolder mNSDGWNetworkStackWrapperHolder;
        ScheduledExecutorService scheduledExecutorService;
        String str;
        String str2;
        C02M.A05("MNSDGWClientProviderBuildNewClient", -1780827952);
        C272118f.A01(16535);
        FbUserSession fbUserSessionA00 = C28681Ft.A00();
        C24750yX.A0C(fbUserSessionA00);
        DGWClientConfig dGWClientConfigA00 = ((C1VZ) c1vp.A01.A00.get()).A00();
        try {
            C02M.A05("MNSDGWClientProviderConfigureMsys", -1042178372);
            Set setA02 = C272118f.A02(90);
            C24750yX.A0C(setA02);
            Iterator it = setA02.iterator();
            while (it.hasNext()) {
                C31891Xb.A02(((C1RO) ((C1XZ) it.next()).A00.A00.get()).A00(fbUserSessionA00));
                Execution.initialize();
            }
            C02M.A00(-233870120);
            C02M.A05("MNSDGWClientProviderBuildConfig", -1051812893);
            InterfaceC90164Io interfaceC90164IoA08 = C1CO.A08();
            String str3 = (String) c1vp.A03.A00.get();
            String str4 = (String) AbstractC272018e.A05(98450);
            long j = dGWClientConfigA00.quicIdleTimeoutSec;
            long j2 = dGWClientConfigA00.quicKeepaliveTimeoutSec;
            boolean z = dGWClientConfigA00.enableEarlyData;
            long j3 = dGWClientConfigA00.tcpDelayMs;
            boolean z2 = dGWClientConfigA00.highPriorityEvLoopThread;
            long j4 = dGWClientConfigA00.h2PingIntervalSeconds;
            long j5 = dGWClientConfigA00.h2MaxRequestsPerConnection;
            boolean z3 = dGWClientConfigA00.enableHttpVersionCache;
            String str5 = dGWClientConfigA00.quicKnobs;
            C24750yX.A0B(str5);
            boolean z4 = dGWClientConfigA00.quicUseMvfstMobileLibrary;
            boolean z5 = dGWClientConfigA00.mvfstUseHandshakeTimeout;
            boolean z6 = dGWClientConfigA00.preferIPv6ForBothTCPAndQUIC;
            boolean z7 = dGWClientConfigA00.closeConnectionWhenNoRequests;
            long j6 = dGWClientConfigA00.closeMnsConnectionThrottlingMs;
            boolean z8 = dGWClientConfigA00.useTigon;
            boolean z9 = dGWClientConfigA00.useTigonJava;
            boolean z10 = dGWClientConfigA00.useTigonZeroRating;
            String str6 = dGWClientConfigA00.appId;
            boolean z11 = dGWClientConfigA00.mvfstUseUDPSocketConnect;
            long j7 = dGWClientConfigA00.mvfstKeepAliveTimeoutSeconds;
            boolean z12 = dGWClientConfigA00.enableSeparateHTTPClientForTunnel;
            boolean z13 = dGWClientConfigA00.forceHTTP2ForTunnel;
            boolean z14 = false;
            long j8 = 5;
            long j9 = 30;
            boolean z15 = dGWClientConfigA00.enableHTTP3;
            boolean z16 = dGWClientConfigA00.enableQlog;
            long j10 = dGWClientConfigA00.maxQlogLines;
            MobileConfigUnsafeContext mobileConfigUnsafeContext = (MobileConfigUnsafeContext) interfaceC90164IoA08;
            long jAxI = mobileConfigUnsafeContext.AxI(36598648986407539L);
            if (jAxI > 4) {
                j8 = jAxI;
                j9 = jAxI;
            }
            C0M4 c0m4 = c1vp.A04.A00;
            String strBGH = ((FbSharedPreferences) c0m4.get()).BGH(C1E9.A0B);
            if (strBGH == null) {
                strBGH = "";
            }
            HashMap map = new HashMap();
            if (strBGH.length() != 0) {
                try {
                    JSONObject jSONObject = new JSONObject(strBGH);
                    Iterator<String> itKeys = jSONObject.keys();
                    C24750yX.A0C(itKeys);
                    while (itKeys.hasNext()) {
                        String next = itKeys.next();
                        String string = jSONObject.getString(next);
                        C24750yX.A0C(string);
                        map.put(next, string);
                    }
                    if (!map.isEmpty()) {
                        z14 = true;
                    }
                } catch (JSONException e) {
                    C18960nH.A0H("MNSDGWClientBuilder", "Sandbox overrides are not set because of a malformed JSON", e);
                }
            }
            String strBGH2 = ((FbSharedPreferences) c0m4.get()).BGH(C1E9.A0e);
            if (strBGH2 == null) {
                strBGH2 = "";
            }
            String strA0Z = strBGH2.length() > 0 ? AbstractC10760Rg.A0Z("www.", strBGH2) : "";
            MNSDGWNetworkStackConfig mNSDGWNetworkStackConfig = new MNSDGWNetworkStackConfig(str3, z15, j, j2, j8, j4, j5, str4, z, j3, j9, z2, z3, str5, z14, z4, z16, j10, z5, z6, z7, j6, z8, z11, j7, z12, z13);
            C02M.A00(334259264);
            try {
                C02M.A05("MNSDGWClientProviderBuildMnsClient", 1165066304);
                if (z9) {
                    C59242lz c59242lz = (C59242lz) C272118f.A01(66135);
                    int i2 = ((int) j) * SimpleTrafficTransportMonitor.INSTANCE_KEY_CACHE_SIZE;
                    int i3 = ((int) j2) * SimpleTrafficTransportMonitor.INSTANCE_KEY_CACHE_SIZE;
                    boolean z17 = !dGWClientConfigA00.enableHTTP3;
                    if (str3 == null) {
                        str3 = "";
                    }
                    TigonHttpClientConfig tigonHttpClientConfig = new TigonHttpClientConfig(str3, null, false, false, false, false, z17, false, 0, z5, 0, z6, null, i2, i3, str5, z4, z10 ? new String[]{"ZeroNativeRequestInterceptor"} : new String[0], null, 0, 0, false, 0, mNSDGWNetworkStackConfig.trustSandboxCertificates, false, 24909246, null);
                    C24750yX.A0F(str6);
                    C0M4 c0m42 = c1vp.A02.A00;
                    ScheduledThreadPoolExecutor scheduledThreadPoolExecutorA00 = ((C1VQ) c0m42.get()).A00();
                    C24750yX.A0C(scheduledThreadPoolExecutorA00);
                    ScheduledThreadPoolExecutor scheduledThreadPoolExecutorA002 = ((C1VQ) c0m42.get()).A00();
                    C24750yX.A0C(scheduledThreadPoolExecutorA002);
                    C24750yX.A0G(str4, 2);
                    C24750yX.A0G(str6, 3);
                    final C3Bz c3Bz = new C3Bz();
                    c3Bz.A01 = tigonHttpClientConfig;
                    c3Bz.A06 = scheduledThreadPoolExecutorA00;
                    c3Bz.A05 = scheduledThreadPoolExecutorA002;
                    c3Bz.A02 = c59242lz;
                    c3Bz.A00 = new TigonHttpClient$TigonHttpClientServiceHolder(tigonHttpClientConfig, str4, str6, scheduledThreadPoolExecutorA00, scheduledThreadPoolExecutorA002, null, null, c59242lz, null);
                    Thread threadNewThread = new C19q("TigonHttpClientEventLoop", 0).newThread(new Runnable() { // from class: X.3W6
                        public static final String __redex_internal_original_name = "TigonHttpClient$1";

                        @Override // java.lang.Runnable
                        public void run() {
                            C3Bz c3Bz2 = c3Bz;
                            if (c3Bz2.A01.useOSHttpStack) {
                                return;
                            }
                            c3Bz2.A00.runEventLoop();
                        }
                    });
                    c3Bz.A04 = threadNewThread;
                    threadNewThread.start();
                    try {
                        Class<?> cls = Class.forName("com.crossapp.tigonhttp.observers.TigonObservableProxy");
                        c3Bz.A03 = cls.getDeclaredConstructor(null).newInstance(null);
                        cls.getMethod("setTigonObservable", TigonXplatService.class, Executor.class, InterfaceC76483fP[].class, InterfaceC76253eq[].class).invoke(c3Bz.A03, c3Bz.A00, c3Bz.A06, new InterfaceC76483fP[0], new InterfaceC76253eq[0]);
                    } catch (ClassNotFoundException unused) {
                    }
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    C3DK c3dk = TigonDGWNetworkStackWrapperHolder.Companion;
                    TigonHttpClient$TigonHttpClientServiceHolder tigonHttpClient$TigonHttpClientServiceHolder = c3Bz.A00;
                    C71273Pn c71273Pn = new C71273Pn();
                    C24750yX.A0G(tigonHttpClient$TigonHttpClientServiceHolder, 1);
                    HybridData hybridDataInitHybrid = TigonDGWNetworkStackWrapperHolder.initHybrid(tigonHttpClient$TigonHttpClientServiceHolder, c71273Pn);
                    C24750yX.A0F(hybridDataInitHybrid);
                    mNSDGWNetworkStackWrapperHolder = new TigonDGWNetworkStackWrapperHolder(hybridDataInitHybrid);
                } else {
                    C1Y8 c1y8 = MNSDGWNetworkStackWrapperHolder.Companion;
                    HybridData hybridDataInitHybrid2 = MNSDGWNetworkStackWrapperHolder.initHybrid(mNSDGWNetworkStackConfig, dGWClientConfigA00.getGatewayDomain(), dGWClientConfigA00.getFallbackConfig(), new DGWZeroRatingManager(fbUserSessionA00) { // from class: X.1YQ
                        public final FbUserSession A00;
                        public final C0M4 A01 = new C271818c(16702);

                        public C1YQ(FbUserSession fbUserSessionA002) {
                            this.A00 = fbUserSessionA002;
                        }

                        @Override // com.facebook.distribgw.client.DGWZeroRatingManager
                        public String getEligibilityHash() {
                            String strA0G = ((C41771sF) this.A01.get()).A0G();
                            return strA0G == null ? "" : strA0G;
                        }
                    });
                    if (hybridDataInitHybrid2 == null) {
                        C24750yX.A08();
                        throw C0RU.createAndThrow();
                    }
                    mNSDGWNetworkStackWrapperHolder = new MNSDGWNetworkStackWrapperHolder(hybridDataInitHybrid2);
                }
                C02M.A00(-806275416);
                C0M4 c0m43 = c1vp.A02.A00;
                ScheduledThreadPoolExecutor scheduledThreadPoolExecutorA003 = ((C1VQ) c0m43.get()).A00();
                C24750yX.A0C(scheduledThreadPoolExecutorA003);
                if (dGWClientConfigA00.useTunnelExecutor) {
                    scheduledExecutorService = (ScheduledExecutorService) ((C1VQ) c0m43.get()).A01.getValue();
                    C24750yX.A0C(scheduledExecutorService);
                } else {
                    scheduledExecutorService = scheduledThreadPoolExecutorA003;
                }
                try {
                    C02M.A05("MNSDGWClientProviderBuildNativeClient", -306523721);
                    DGWClient dGWClient = DGWClient.$redex_init_class;
                    C0M4 c0m44 = c1vp.A00.A00;
                    DGWClient dGWClient2 = new DGWClient(mNSDGWNetworkStackWrapperHolder, scheduledThreadPoolExecutorA003, scheduledExecutorService, ((AppStateSyncerProvider) c0m44.get()).A06, dGWClientConfigA00, map, strA0Z);
                    C02M.A00(1098704825);
                    c1vp.A07 = dGWClient2;
                    try {
                        C02M.A05("MNSDGWClientProviderBuildNetworkMonitor", -1987514424);
                        if (dGWClientConfigA00.connectivityManagerOptions.enableNetworkMonitorV2) {
                            Context contextA00 = FbInjector.A00();
                            C24750yX.A0C(contextA00);
                            ScheduledThreadPoolExecutor scheduledThreadPoolExecutorA004 = ((C1VQ) c0m43.get()).A00();
                            C24750yX.A0C(scheduledThreadPoolExecutorA004);
                            AppStateSyncer appStateSyncer = ((AppStateSyncerProvider) c0m44.get()).A06;
                            C24750yX.A0C(appStateSyncer);
                            C79613mw c79613mw = new C79613mw(contextA00, C79603mv.A00, appStateSyncer, scheduledThreadPoolExecutorA004, mobileConfigUnsafeContext.Ac4(36322637208505579L) ? 16 : 12);
                            str = "DgwNetworkMonitorV2";
                            try {
                                ConnectivityManager connectivityManager = (ConnectivityManager) c79613mw.A01.getSystemService(ConnectivityManager.class);
                                if (connectivityManager != null) {
                                    connectivityManager.registerDefaultNetworkCallback(new C79623mx(connectivityManager, c79613mw));
                                }
                            } catch (IllegalArgumentException e2) {
                                e = e2;
                                str2 = "Illegal arguments. Updates will not be reported";
                                C18960nH.A0H(str, str2, e);
                                C02M.A00(-1535346372);
                                C02M.A00(1889163516);
                                return dGWClient2;
                            } catch (SecurityException e3) {
                                e = e3;
                                str2 = "Error listening for network updates. Updates will not be reported";
                                C18960nH.A0H(str, str2, e);
                                C02M.A00(-1535346372);
                                C02M.A00(1889163516);
                                return dGWClient2;
                            } catch (RuntimeException e4) {
                                e = e4;
                                str2 = "Too many listeners. Updates will not be reported";
                                C18960nH.A0H(str, str2, e);
                                C02M.A00(-1535346372);
                                C02M.A00(1889163516);
                                return dGWClient2;
                            }
                        } else if (mobileConfigUnsafeContext.Ac4(36317174009770077L)) {
                            Context contextA002 = FbInjector.A00();
                            C24750yX.A0C(contextA002);
                            ScheduledThreadPoolExecutor scheduledThreadPoolExecutorA005 = ((C1VQ) c0m43.get()).A00();
                            C24750yX.A0C(scheduledThreadPoolExecutorA005);
                            AppStateSyncer appStateSyncer2 = ((AppStateSyncerProvider) c0m44.get()).A06;
                            C24750yX.A0C(appStateSyncer2);
                            C32501a8 c32501a8 = new C32501a8(contextA002, C32481a6.A00, appStateSyncer2, scheduledThreadPoolExecutorA005);
                            str = "DgwNetworkMonitor";
                            try {
                                ConnectivityManager connectivityManager2 = (ConnectivityManager) c32501a8.A00.getSystemService(ConnectivityManager.class);
                                if (connectivityManager2 != null) {
                                    connectivityManager2.registerDefaultNetworkCallback(new C32511a9(connectivityManager2, c32501a8));
                                }
                            } catch (IllegalArgumentException e5) {
                                e = e5;
                                str2 = "Illegal arguments. Updates will not be reported";
                                C18960nH.A0H(str, str2, e);
                                C02M.A00(-1535346372);
                                C02M.A00(1889163516);
                                return dGWClient2;
                            } catch (SecurityException e6) {
                                e = e6;
                                str2 = "Error listening for network updates. Updates will not be reported";
                                C18960nH.A0H(str, str2, e);
                                C02M.A00(-1535346372);
                                C02M.A00(1889163516);
                                return dGWClient2;
                            } catch (RuntimeException e7) {
                                e = e7;
                                str2 = "Too many listeners. Updates will not be reported";
                                C18960nH.A0H(str, str2, e);
                                C02M.A00(-1535346372);
                                C02M.A00(1889163516);
                                return dGWClient2;
                            }
                        }
                        C02M.A00(-1535346372);
                        C02M.A00(1889163516);
                        return dGWClient2;
                    } catch (Throwable th) {
                        th = th;
                        i = 788157487;
                        C02M.A00(i);
                        throw th;
                    }
                } catch (Throwable th2) {
                    th = th2;
                    i = 65541317;
                }
            } catch (Throwable th3) {
                th = th3;
                i = 1548526550;
            }
        } catch (Throwable th4) {
            th = th4;
            i = -2022694602;
        }
    }
}
