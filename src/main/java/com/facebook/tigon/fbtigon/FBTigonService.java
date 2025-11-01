package com.facebook.tigon.fbtigon;

import android.content.Context;
import com.facebook.common.jniexecutors.AndroidAsyncExecutorFactory;
import com.facebook.jni.HybridData;
import com.facebook.perf.background.BackgroundStartupDetector;
import com.facebook.proxygen.ClientTransportMonitor;
import com.facebook.proxygen.EventBase;
import com.facebook.proxygen.HTTPClient;
import com.facebook.proxygen.NetworkStatusMonitor;
import com.facebook.tigon.TigonXplatService;
import com.facebook.tigon.iface.TigonRequest;
import com.facebook.tigon.iface.TigonServiceHolder;
import com.facebook.tigon.iface.TigonServiceHolderProvider;
import com.facebook.tigon.interceptors.TigonXplatInterceptorsHolder;
import com.facebook.tigon.internal.TigonCrashReporter;
import com.facebook.tigon.internal.TigonStartupLogger;
import com.facebook.tigon.observers.TigonXplatObserversHolder;
import com.facebook.tigon.requestprioritization.calculatorprovider.HttpPriorityCalculatorProvider;
import com.facebook.xanalytics.XAnalyticsHolder;
import java.util.Map;
import p000X.AbstractC10760Rg;
import p000X.AbstractC272018e;
import p000X.AbstractC59452mj;
import p000X.AbstractC61222q5;
import p000X.C072509z;
import p000X.C0K8;
import p000X.C0KG;
import p000X.C0M4;
import p000X.C0RU;
import p000X.C16320gt;
import p000X.C18960nH;
import p000X.C24750yX;
import p000X.C272118f;
import p000X.C273318u;
import p000X.C273418w;
import p000X.C273518x;
import p000X.C2mk;
import p000X.C4Db;
import p000X.C56052es;
import p000X.C58802kh;
import p000X.C58822kk;
import p000X.C59012lW;
import p000X.C59442mh;
import p000X.C59462ml;
import p000X.C61532qi;
import p000X.InterfaceC75663dQ;
import p000X.InterfaceC75703dU;

/* loaded from: classes2.dex */
public final class FBTigonService extends TigonXplatService {
    public static final /* synthetic */ C0K8[] $$delegatedProperties = {new C072509z(FBTigonService.class, "endpointProvider", "getEndpointProvider()Lcom/facebook/tigon/endpoint/EndpointProvider;")};
    public static final C58802kh Companion = new C58802kh();
    public static final Class TAG = FBTigonService.class;
    public static boolean backgroundListenerRegistered;
    public final C273418w endpointProvider$delegate;
    public InterfaceC75703dU ligerClientProvider;

    public FBTigonService() {
        super(C58802kh.A00((InterfaceC75663dQ) AbstractC272018e.A05(16875), C273518x.A00(16876), (FBTigonConfig) C272118f.A01(65860), C273518x.A00(66135), C273518x.A00(66141), (AndroidAsyncExecutorFactory) C272118f.A01(65786), (TigonCrashReporter) AbstractC272018e.A05(68466), C273318u.A00(131144), (HttpPriorityCalculatorProvider) C272118f.A01(66139)), ((TigonCrashReporter) AbstractC272018e.A05(68466))._errorReporter, (C4Db) AbstractC272018e.A05(65884));
        this.endpointProvider$delegate = C273518x.A00(66136);
        registerListeners();
        try {
            try {
                this.ligerClientProvider = (InterfaceC75703dU) C273518x.A00(16876).A00.get();
            } catch (Exception e) {
                C18960nH.A06(TAG, "Can't initialize tigon", e);
            }
            TigonStartupLogger tigonStartupLogger = (TigonStartupLogger) C272118f.A01(68467);
            tigonStartupLogger.A00("tigon_liger_service_end");
            tigonStartupLogger.A01.markerEnd(17971040, (short) 2);
        } catch (Throwable th) {
            TigonStartupLogger tigonStartupLogger2 = (TigonStartupLogger) C272118f.A01(68467);
            tigonStartupLogger2.A00("tigon_liger_service_end");
            tigonStartupLogger2.A01.markerEnd(17971040, (short) 2);
            throw th;
        }
    }

    private final C56052es getEndpointProvider() {
        return (C56052es) this.endpointProvider$delegate.A00.get();
    }

    public static final HybridData initHybrid(InterfaceC75663dQ interfaceC75663dQ, C0M4 c0m4, FBTigonConfig fBTigonConfig, C0M4 c0m42, C0M4 c0m43, AndroidAsyncExecutorFactory androidAsyncExecutorFactory, TigonCrashReporter tigonCrashReporter, C0M4 c0m44, HttpPriorityCalculatorProvider httpPriorityCalculatorProvider) {
        return C58802kh.A00(interfaceC75663dQ, c0m4, fBTigonConfig, c0m42, c0m43, androidAsyncExecutorFactory, tigonCrashReporter, c0m44, httpPriorityCalculatorProvider);
    }

    public static final native HybridData initHybrid(TigonServiceHolderProvider tigonServiceHolderProvider, TigonServiceHolder tigonServiceHolder, EventBase eventBase, HTTPClient hTTPClient, NetworkStatusMonitor networkStatusMonitor, ClientTransportMonitor clientTransportMonitor, FBTigonConfig fBTigonConfig, TigonXplatInterceptorsHolder tigonXplatInterceptorsHolder, TigonXplatObserversHolder tigonXplatObserversHolder, AndroidAsyncExecutorFactory androidAsyncExecutorFactory, TigonCrashReporter tigonCrashReporter, boolean z, String str, HttpPriorityCalculatorProvider httpPriorityCalculatorProvider, XAnalyticsHolder xAnalyticsHolder);

    public final native void onEndpointChangedNative(String str);

    private final void registerListeners() {
        C56052es endpointProvider = getEndpointProvider();
        C59442mh c59442mh = new C59442mh(this);
        synchronized (endpointProvider) {
            endpointProvider.A00.add(c59442mh);
            String str = endpointProvider.A01;
            C24750yX.A0G(str, 0);
            c59442mh.A00.onEndpointChangedNative(str);
        }
        synchronized (FBTigonService.class) {
            if (!backgroundListenerRegistered) {
                BackgroundStartupDetector.Companion.A05(new C0KG() { // from class: X.2mi
                    public C2mi() {
                    }

                    @Override // p000X.C0KG
                    public final void CAA(boolean z) {
                        this.A00.onAppStateChange(z);
                    }
                });
                backgroundListenerRegistered = true;
            }
        }
        Context context = (Context) ((C58822kk) C272118f.A01(98394)).A00.get();
        C24750yX.A0G(context, 0);
        if (C16320gt.A01(context).A4k) {
            C2mk c2mk = AbstractC59452mj.A01;
            C59462ml c59462ml = new C59462ml(this);
            synchronized (c2mk) {
                AbstractC59452mj.A00 = c59462ml;
            }
        }
    }

    @Override // com.facebook.tigon.TigonXplatService
    public native void cancelAllRequests();

    public final ClientTransportMonitor getClientTransportMonitor() {
        InterfaceC75703dU interfaceC75703dU = this.ligerClientProvider;
        if (interfaceC75703dU != null) {
            return (ClientTransportMonitor) ((C59012lW) interfaceC75703dU).A01;
        }
        C24750yX.A0O("ligerClientProvider");
        throw C0RU.createAndThrow();
    }

    public final EventBase getEventBase() {
        InterfaceC75703dU interfaceC75703dU = this.ligerClientProvider;
        if (interfaceC75703dU == null) {
            C24750yX.A0O("ligerClientProvider");
            throw C0RU.createAndThrow();
        }
        EventBase eventBase = ((C59012lW) interfaceC75703dU).A08.mEventBase;
        C24750yX.A0C(eventBase);
        return eventBase;
    }

    public final void init() {
    }

    public final native void onAppStateChange(boolean z);

    @Override // com.facebook.tigon.TigonXplatService
    public void onPreRequest(TigonRequest tigonRequest) {
        C24750yX.A0G(tigonRequest, 0);
        InterfaceC75703dU interfaceC75703dU = this.ligerClientProvider;
        if (interfaceC75703dU == null) {
            C24750yX.A0O("ligerClientProvider");
            throw C0RU.createAndThrow();
        }
        interfaceC75703dU.DIN();
        C61532qi c61532qi = (C61532qi) tigonRequest.getLayerInformation(AbstractC61222q5.A06);
        if (c61532qi != null) {
            Map map = c61532qi.A00;
            String str = (String) map.get("platform_path");
            if (str == null) {
                str = "";
            }
            if (str.length() == 0) {
                map.put("platform_path", "FBTigonService");
            } else {
                map.put("platform_path", AbstractC10760Rg.A0k(str, "::", "FBTigonService"));
            }
        }
    }

    public final native void pauseRtcQueue();

    public final native void resumeRtcQueue();
}
