package p000X;

import com.facebook.common.jniexecutors.AndroidAsyncExecutorFactory;
import com.facebook.endtoend.EndToEnd;
import com.facebook.jni.HybridData;
import com.facebook.perf.background.BackgroundStartupDetector;
import com.facebook.proxygen.ClientTransportMonitor;
import com.facebook.proxygen.EventBase;
import com.facebook.proxygen.HTTPClient;
import com.facebook.proxygen.NetworkStatusMonitor;
import com.facebook.tigon.fbtigon.FBTigonConfig;
import com.facebook.tigon.fbtigon.FBTigonService;
import com.facebook.tigon.iface.TigonServiceHolder;
import com.facebook.tigon.iface.TigonServiceHolderProvider;
import com.facebook.tigon.interceptors.TigonXplatInterceptorsHolder;
import com.facebook.tigon.internal.TigonCrashReporter;
import com.facebook.tigon.internal.TigonStartupLogger;
import com.facebook.tigon.observers.TigonXplatObserversHolder;
import com.facebook.tigon.requestprioritization.calculatorprovider.HttpPriorityCalculatorProvider;
import com.facebook.tigon.tigonhuc.HucClient;
import com.facebook.tigon.tigonligerserviceholder.TigonLigerServiceHolder;
import com.facebook.tigon.tigonmns.TigonMNSConfig;
import com.facebook.tigon.tigonmns.TigonMNSServiceHolder;
import java.util.concurrent.Callable;
import java.util.concurrent.ScheduledExecutorService;

/* renamed from: X.2kh, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C58802kh {
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r100v0, types: [X.0M4, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r100v1 */
    /* JADX WARN: Type inference failed for: r100v2, types: [com.facebook.tigon.internal.TigonCrashReporter] */
    /* JADX WARN: Type inference failed for: r2v9, types: [X.3rD, com.facebook.tigon.iface.TigonServiceHolderProvider] */
    public static final HybridData A00(InterfaceC75663dQ interfaceC75663dQ, final C0M4 c0m4, final FBTigonConfig fBTigonConfig, C0M4 c0m42, C0M4 c0m43, AndroidAsyncExecutorFactory androidAsyncExecutorFactory, TigonCrashReporter tigonCrashReporter, C0M4 c0m44, HttpPriorityCalculatorProvider httpPriorityCalculatorProvider) {
        TigonServiceHolder tigonLigerServiceHolder;
        Class cls;
        String str;
        TigonStartupLogger tigonStartupLogger = (TigonStartupLogger) C272118f.A01(68467);
        synchronized (tigonStartupLogger) {
            if (!tigonStartupLogger.A00) {
                tigonStartupLogger.A01.markerStart(17971040);
                tigonStartupLogger.A00 = true;
            }
        }
        tigonStartupLogger.A00("tigon_liger_service_start");
        tigonStartupLogger.A00("block_for_liger_start");
        final CallableC62292rz callableC62292rz = new CallableC62292rz((Object) c0m4, 7);
        C16130gX c16130gX = C16130gX.A0M;
        if (c16130gX != null) {
            c16130gX.A03("InjectHttpClient", callableC62292rz);
        }
        tigonStartupLogger.A00("block_for_liger_end");
        try {
            c0m4 = tigonCrashReporter;
            C20050pB.loadLibrary("fbtigon");
            if (interfaceC75663dQ.DG6()) {
                final C59212ls c59212ls = ((C59012lW) ((InterfaceC75703dU) c0m4.get())).A00;
                ClientTransportMonitor clientTransportMonitor = (ClientTransportMonitor) ((C59012lW) ((InterfaceC75703dU) c0m4.get())).A01;
                boolean zA07 = BackgroundStartupDetector.Companion.A07();
                tigonStartupLogger.A01.markerAnnotate(17971040, "app_start_in_background", zA07);
                tigonStartupLogger.A00("block_for_interceptors_start");
                TigonXplatInterceptorsHolder tigonXplatInterceptorsHolder = (TigonXplatInterceptorsHolder) c0m42.get();
                tigonStartupLogger.A00("block_for_interceptors_end");
                TigonXplatObserversHolder tigonXplatObserversHolder = (TigonXplatObserversHolder) c0m43.get();
                String strAZO = ((C0L4) c0m44.get()).AZO();
                C28691Fu c28691Fu = (C28691Fu) C272118f.A01(68522);
                TigonServiceHolderProvider tigonServiceHolderProvider = null;
                if (!fBTigonConfig.enableTigonLigerServiceHolder) {
                    tigonLigerServiceHolder = null;
                } else if (fBTigonConfig.enableMNS) {
                    final ?? r2 = new TigonServiceHolderProvider() { // from class: X.3rD
                        @Override // com.facebook.tigon.iface.TigonServiceHolderProvider
                        public TigonServiceHolder get() throws Exception {
                            C59422mc c59422mc = TigonLigerServiceHolder.Companion;
                            Callable callable = callableC62292rz;
                            Object objCall = callable.call();
                            if (objCall == null) {
                                throw AnonymousClass001.A0P("Required value was null.");
                            }
                            EventBase eventBase = ((HTTPClient) objCall).mEventBase;
                            C24750yX.A0C(eventBase);
                            Object objCall2 = callable.call();
                            C24750yX.A0C(objCall2);
                            HTTPClient hTTPClient = (HTTPClient) objCall2;
                            NetworkStatusMonitor networkStatusMonitor = c59212ls;
                            FBTigonConfig fBTigonConfig2 = fBTigonConfig;
                            return new TigonLigerServiceHolder(eventBase, hTTPClient, networkStatusMonitor, fBTigonConfig2.enableCrashReporter ? c0m4 : null, fBTigonConfig2.isHttpPriorityEnabled, fBTigonConfig2.combinableResponseHeaders, fBTigonConfig2.extendedUploadCallbacksEnabled, fBTigonConfig2.bidirectionalStreamingEnabled);
                        }
                    };
                    final ScheduledExecutorService scheduledExecutorService = (ScheduledExecutorService) C272118f.A01(16429);
                    tigonLigerServiceHolder = null;
                    final TigonMNSConfig tigonMNSConfig = new TigonMNSConfig(0, 0, null, 0, null, null, null, null, null, 0L, false, false, false, false, false, false, false, false, false, null, 0, 0, 0, false, false, false, 0, 0, false, false, false, 0, false, 0, false, false, false, false, false, false, null, false, 0, null, 0, 0L, false, false, false, 0, 0, 0L, 0, 0, null, 0, false, 0, false, 0, false, false, 0, 0, 0, 0, false, -1, -1, 7, null);
                    C59062lc c59062lc = (C59062lc) C272118f.A01(65731);
                    tigonMNSConfig.quicUseMvfstMobile = true;
                    tigonMNSConfig.enableBugReport = true;
                    tigonMNSConfig.setCombinableResponseHeaders(fBTigonConfig.combinableResponseHeaders);
                    tigonMNSConfig.trustSandboxCertificates = c59062lc.A00;
                    tigonMNSConfig.enableConnectionUUIDHeader = true;
                    tigonMNSConfig.eventLoopThreadPriority = fBTigonConfig.mnsEventLoopThreadPriority;
                    tigonMNSConfig.eventLoopThreadStartPriority = fBTigonConfig.mnsEventLoopThreadStartPriority;
                    tigonMNSConfig.setPreconnectHosts(AbstractC061004r.A0D(fBTigonConfig.mnsPreconnectHosts));
                    tigonMNSConfig.setCacheDirectory(((AbstractC89554Fs) C272118f.A01(131131)).AZT(null, 225068857).toString());
                    if (fBTigonConfig.mnsLazyInit) {
                        tigonServiceHolderProvider = new TigonServiceHolderProvider() { // from class: X.3Tw
                            @Override // com.facebook.tigon.iface.TigonServiceHolderProvider
                            public TigonServiceHolder get() {
                                C82023rH c82023rH = TigonMNSServiceHolder.Companion;
                                return new TigonMNSServiceHolder(tigonMNSConfig, (String) AbstractC272018e.A05(98450), new HucClient(scheduledExecutorService, null, null), EndToEnd.isRunningEndToEndTest(), r2, fBTigonConfig.urlsServedRegex, "MNSEventLoop");
                            }
                        };
                    } else {
                        C82023rH c82023rH = TigonMNSServiceHolder.Companion;
                        tigonLigerServiceHolder = new TigonMNSServiceHolder(tigonMNSConfig, (String) AbstractC272018e.A05(98450), new HucClient(scheduledExecutorService, null, null), EndToEnd.isRunningEndToEndTest(), r2, fBTigonConfig.urlsServedRegex, "MNSEventLoop");
                    }
                } else {
                    C59422mc c59422mc = TigonLigerServiceHolder.Companion;
                    Object objCall = callableC62292rz.call();
                    if (objCall == null) {
                        throw new IllegalStateException("Required value was null.");
                    }
                    EventBase eventBase = ((HTTPClient) objCall).mEventBase;
                    C24750yX.A0C(eventBase);
                    Object objCall2 = callableC62292rz.call();
                    C24750yX.A0C(objCall2);
                    HTTPClient hTTPClient = (HTTPClient) objCall2;
                    TigonCrashReporter tigonCrashReporter2 = null;
                    if (fBTigonConfig.enableCrashReporter) {
                        tigonCrashReporter2 = c0m4;
                    }
                    tigonLigerServiceHolder = new TigonLigerServiceHolder(eventBase, hTTPClient, c59212ls, tigonCrashReporter2, fBTigonConfig.isHttpPriorityEnabled, fBTigonConfig.combinableResponseHeaders, fBTigonConfig.extendedUploadCallbacksEnabled, fBTigonConfig.bidirectionalStreamingEnabled);
                }
                try {
                    Object objCall3 = callableC62292rz.call();
                    if (objCall3 == null) {
                        throw new IllegalStateException("Required value was null.");
                    }
                    EventBase eventBase2 = ((HTTPClient) objCall3).mEventBase;
                    C24750yX.A0C(eventBase2);
                    Object objCall4 = callableC62292rz.call();
                    C24750yX.A0C(objCall4);
                    C24750yX.A0F(tigonXplatInterceptorsHolder);
                    C24750yX.A0F(tigonXplatObserversHolder);
                    HybridData hybridDataInitHybrid = FBTigonService.initHybrid(tigonServiceHolderProvider, tigonLigerServiceHolder, eventBase2, (HTTPClient) objCall4, c59212ls, clientTransportMonitor, fBTigonConfig, tigonXplatInterceptorsHolder, tigonXplatObserversHolder, androidAsyncExecutorFactory, c0m4, zA07, strAZO, httpPriorityCalculatorProvider, c28691Fu.A03);
                    if (hybridDataInitHybrid != null) {
                        return hybridDataInitHybrid;
                    }
                    cls = FBTigonService.TAG;
                    str = "Can't load liger pointers";
                } catch (Exception e) {
                    throw new RuntimeException(e);
                }
            } else {
                cls = FBTigonService.TAG;
                str = "Can't load liger";
            }
            C18960nH.A03(cls, str);
            return new HybridData();
        } catch (Throwable th) {
            c0m4.crashReport("failed to load native tigonliger lib", th);
            throw th;
        }
    }
}
