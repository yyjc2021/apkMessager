package com.crossapp.reliablemedia;

import android.net.Uri;
import com.facebook.common.jniexecutors.AndroidAsyncExecutorFactory;
import com.facebook.jni.HybridData;
import com.facebook.tigon.TigonXplatService;
import com.facebook.tigon.iface.TigonServiceHolder;
import kotlin.jvm.functions.Function0;
import p000X.C20050pB;
import p000X.C24750yX;
import p000X.C81263pz;

/* loaded from: classes3.dex */
public final class ReliableMediaMonitor {
    public static final C81263pz Companion = new C81263pz();
    public final String accessToken;
    public final AndroidAsyncExecutorFactory asyncExecutorFactory;
    public final String hardcodedTargetingMap;
    public final Function0 initNetworkChangeListenerIfNotAlready;
    public boolean initialized;
    public final HybridData mHybridData;
    public final String rmdHostname;
    public final String ruleContext;
    public final String targetingOverride;
    public final TigonServiceHolder tigonServiceHolder;
    public final TigonXplatService tigonXplatService;

    static {
        C20050pB.loadLibrary("reliablemediamonitor");
    }

    public ReliableMediaMonitor(TigonServiceHolder tigonServiceHolder, TigonXplatService tigonXplatService, AndroidAsyncExecutorFactory androidAsyncExecutorFactory, String str, String str2, String str3, String str4, String str5, Function0 function0) {
        C24750yX.A0G(tigonServiceHolder, 1);
        C24750yX.A0G(tigonXplatService, 2);
        C24750yX.A0G(androidAsyncExecutorFactory, 3);
        C24750yX.A0G(str, 4);
        C24750yX.A0G(str2, 5);
        C24750yX.A0G(str3, 6);
        C24750yX.A0G(str4, 7);
        C24750yX.A0G(str5, 8);
        C24750yX.A0G(function0, 9);
        this.tigonServiceHolder = tigonServiceHolder;
        this.tigonXplatService = tigonXplatService;
        this.asyncExecutorFactory = androidAsyncExecutorFactory;
        this.rmdHostname = str;
        this.ruleContext = str2;
        this.accessToken = str3;
        this.targetingOverride = str4;
        this.hardcodedTargetingMap = str5;
        this.initNetworkChangeListenerIfNotAlready = function0;
        this.mHybridData = initHybrid();
    }

    public static /* synthetic */ void getMHybridData$annotations() {
    }

    private final String getServerUrl() {
        String string = new Uri.Builder().scheme("https").authority(this.rmdHostname).path("rmd").appendQueryParameter("access_token", this.accessToken).appendQueryParameter("rule_context", this.ruleContext).toString();
        C24750yX.A0C(string);
        return string;
    }

    private final native HybridData initHybrid();

    private final native void onBackground();

    private final native void onForeground();

    private final native void onInit(TigonServiceHolder tigonServiceHolder, TigonXplatService tigonXplatService, int i, String str, AndroidAsyncExecutorFactory androidAsyncExecutorFactory, String str2, String str3);

    private final native void onLogin();

    private final native void onLogout();

    private final native void startService();

    public final synchronized void background() {
        onBackground();
    }

    public final synchronized void foreground() {
        initializeServiceIfNotAlready();
        this.initNetworkChangeListenerIfNotAlready.invoke();
        onForeground();
    }

    public final synchronized void initializeServiceIfNotAlready() {
        if (!this.initialized) {
            onInit(this.tigonServiceHolder, this.tigonXplatService, 180, getServerUrl(), this.asyncExecutorFactory, this.targetingOverride, this.hardcodedTargetingMap);
            this.initialized = true;
        }
    }

    public final synchronized void initializeTigonRMDService(boolean z) {
        initializeServiceIfNotAlready();
        if (!z) {
            startService();
        }
    }

    public final synchronized void login() {
        initializeServiceIfNotAlready();
        this.initNetworkChangeListenerIfNotAlready.invoke();
        onLogin();
    }

    public final synchronized void logout() {
        onLogout();
        this.initialized = false;
    }

    public final native void onCellConnection();

    public final native void onNoConnection();

    public final native void onOtherConnection();

    public final native void onWifiConnection();
}
