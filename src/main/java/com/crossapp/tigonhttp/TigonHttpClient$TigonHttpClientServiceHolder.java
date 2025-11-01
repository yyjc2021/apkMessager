package com.crossapp.tigonhttp;

import com.facebook.jni.HybridData;
import com.facebook.tigon.TigonXplatService;
import com.facebook.tigon.interceptors.TigonXplatInterceptorsHolder;
import com.facebook.tigon.requestprioritization.calculatorprovider.HttpPriorityCalculatorProvider;
import com.facebook.tigon.tigonhuc.HucClient;
import com.facebook.xanalytics.XAnalyticsHolder;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.ScheduledExecutorService;
import p000X.C18Q;
import p000X.C20050pB;
import p000X.C3D0;

/* loaded from: classes2.dex */
public final class TigonHttpClient$TigonHttpClientServiceHolder extends TigonXplatService {
    public static final C3D0 Companion = new C3D0();
    public final String appId;
    public final TigonHttpClientConfig config;
    public final HttpPriorityCalculatorProvider httpPriorityCalculatorProvider;
    public final HucClient hucClient;
    public final ExecutorService hucExecutorService;
    public final TigonXplatInterceptorsHolder interceptorsHolder;
    public final ScheduledExecutorService scheduledExecutorService;
    public final String userAgent;
    public final XAnalyticsHolder xAnalyticsHolder;

    static {
        C20050pB.loadLibrary("tigonhttpclient-jni");
        C20050pB.loadLibrary("mnscertificateverifier");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TigonHttpClient$TigonHttpClientServiceHolder(TigonHttpClientConfig tigonHttpClientConfig, String str, String str2, ScheduledExecutorService scheduledExecutorService, ExecutorService executorService, HucClient hucClient, XAnalyticsHolder xAnalyticsHolder, TigonXplatInterceptorsHolder tigonXplatInterceptorsHolder, HttpPriorityCalculatorProvider httpPriorityCalculatorProvider) {
        super(initHybrid(tigonHttpClientConfig, str, str2, scheduledExecutorService, executorService, hucClient, xAnalyticsHolder, tigonXplatInterceptorsHolder, httpPriorityCalculatorProvider), null, null);
        C18Q.A0J(1, tigonHttpClientConfig, str, str2, scheduledExecutorService);
        this.config = tigonHttpClientConfig;
        this.userAgent = str;
        this.appId = str2;
        this.scheduledExecutorService = scheduledExecutorService;
        this.hucExecutorService = executorService;
        this.hucClient = hucClient;
        this.xAnalyticsHolder = xAnalyticsHolder;
        this.interceptorsHolder = tigonXplatInterceptorsHolder;
        this.httpPriorityCalculatorProvider = httpPriorityCalculatorProvider;
    }

    public static final native HybridData initHybrid(TigonHttpClientConfig tigonHttpClientConfig, String str, String str2, ScheduledExecutorService scheduledExecutorService, ExecutorService executorService, HucClient hucClient, XAnalyticsHolder xAnalyticsHolder, TigonXplatInterceptorsHolder tigonXplatInterceptorsHolder, HttpPriorityCalculatorProvider httpPriorityCalculatorProvider);

    @Override // com.facebook.tigon.TigonXplatService
    public native void cancelAllRequests();

    public final native void onAppStateChange(boolean z);

    public final native void runEventLoop();

    public final native void setProxyHostAndPort(String str, int i);
}
