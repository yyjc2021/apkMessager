package com.facebook.common.appinit.invoker;

import android.app.ActivityManager;
import android.app.Application;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.content.pm.PackageManager;
import android.os.Bundle;
import android.os.ConditionVariable;
import android.os.Handler;
import android.os.Looper;
import android.os.SystemClock;
import android.util.Log;
import android.util.Pair;
import com.crossapp.reliablemedia.ReliableMediaMonitor;
import com.facebook.acra.perf.StartTimeBlockedRecorder;
import com.facebook.acra.util.minidump.MinidumpReader;
import com.facebook.analytics.AnalyticsClientModule;
import com.facebook.appcomponentmanager.appinit.PreTosAppInit;
import com.facebook.appperf.messagequeue.apps.M4aMessageQueueDoctorInitializer;
import com.facebook.auth.login.p006ui.AuthFragmentLogoViewGroup;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.auth.usersession.manager.FbUserSessionImpl;
import com.facebook.base.receiver.AppInitReplayBroadcastReceiver;
import com.facebook.cameracore.ardelivery.xplat.models.XplatRemoteAsset;
import com.facebook.common.callercontext.CallerContext;
import com.facebook.common.dextricks.DalvikInternals;
import com.facebook.common.dextricks.Experiments;
import com.facebook.common.dextricks.OdexSchemeArtXdex;
import com.facebook.common.fury.Fury;
import com.facebook.common.init.impl.FbSharedPreferenceInitializer;
import com.facebook.common.mallochooks.jni.NativeAllocationHooksUtil$NativeImpl;
import com.facebook.common.util.TriState;
import com.facebook.endtoend.EndToEnd;
import com.facebook.errorreporting.lacrima.common.check.DirectReports;
import com.facebook.fbservice.ops.BlueServiceOperationFactory;
import com.facebook.fixie.apps.messenger.MessengerFixieOps;
import com.facebook.fury.context.ReqContext;
import com.facebook.graphservice.asset.GraphServiceAsset;
import com.facebook.inject.FbInjector;
import com.facebook.messaging.analytics.perf.MessagingPerformanceLogger;
import com.facebook.messaging.analytics.ttrc.surface.appstart.events.OnColdStart;
import com.facebook.messaging.analytics.ttrc.surface.inbox.event.PrefetchRankScoreStart;
import com.facebook.messenger.app.MessengerApplication;
import com.facebook.messenger.app.MessengerInstacrashLoopBugReportService;
import com.facebook.messenger.app.preload.MessengerLightSharedPreferencesCache;
import com.facebook.messenger.app.warmupreceiver.ColdStartWarmUpReceiver;
import com.facebook.messenger.mcp.integration.MCPPluginsRegistryIntegration;
import com.facebook.messenger.mcp.sessionlesscontext.MessengerSessionlessMCPContext;
import com.facebook.messenger.platform_logger.MPLTracker;
import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;
import com.facebook.mobileconfig.init.appinit.p076fb.FbMobileConfigAppInitRegistrar;
import com.facebook.mobileconfig.init.appinit.p076fb.FbMobileConfigSessionlessAppInitRegistrar;
import com.facebook.msys.mci.ExecutionLogger;
import com.facebook.orca.R$style.C01942;
import com.facebook.perf.background.BackgroundStartupDetector;
import com.facebook.perf.startupstatemachine.StartupStateMachine;
import com.facebook.prefs.shared.FbSharedPreferences;
import com.facebook.privacy.e2ee.EncryptedBlob;
import com.facebook.profilo.ipc.TraceContext;
import com.facebook.proxygen.LigerHttpResponseHandler;
import com.facebook.pushlite.pushability_healthcheck.PushabilityCheckerWorker;
import com.facebook.quicklog.LightweightQuickPerformanceLogger;
import com.facebook.quicklog.MarkerEditor;
import com.facebook.quicklog.QuickPerformanceLogger;
import com.facebook.quicklog.QuickPerformanceLoggerGKs;
import com.facebook.systrace.Systrace;
import com.facebook.tigon.reliablemedia.FBReliableMediaMonitor;
import com.facebook.tigon.tigonhuc.HucClient;
import com.facebook.traffic.monitor.impl.SimpleTrafficTransportMonitor;
import com.facebook.video.exoserviceclient.FbVpsController;
import com.facebook.xapp.messaging.pre.event.PRELoggingEvent;
import com.facebook.zero.sdk.fb4a.ZeroSDKServiceProvider;
import com.google.common.util.concurrent.ListenableFuture;
import com.mapbox.mapboxsdk.BuildConfig;
import com.mapbox.mapboxsdk.constants.MapboxConstants;
import com.meta.common.appcontext.AppContext;
import dalvik.annotation.optimization.NeverInline;
import java.io.BufferedReader;
import java.io.File;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Random;
import java.util.Set;
import java.util.concurrent.Executor;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.locks.ReentrantLock;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import p000X.AbstractC055801y;
import p000X.AbstractC055901z;
import p000X.AbstractC058102y;
import p000X.AbstractC064706g;
import p000X.AbstractC070709g;
import p000X.AbstractC10760Rg;
import p000X.AbstractC11170Te;
import p000X.AbstractC11850Vz;
import p000X.AbstractC12100Xa;
import p000X.AbstractC14420dZ;
import p000X.AbstractC14450dc;
import p000X.AbstractC16140gY;
import p000X.AbstractC16160ga;
import p000X.AbstractC16220gg;
import p000X.AbstractC17300kB;
import p000X.AbstractC187008qz;
import p000X.AbstractC18730mj;
import p000X.AbstractC19000nL;
import p000X.AbstractC19450o5;
import p000X.AbstractC19630oQ;
import p000X.AbstractC22980uL;
import p000X.AbstractC23000uN;
import p000X.AbstractC23580vO;
import p000X.AbstractC23620vY;
import p000X.AbstractC25100zr;
import p000X.AbstractC272018e;
import p000X.AbstractC27921Bn;
import p000X.AbstractC28271Dl;
import p000X.AbstractC28351Dx;
import p000X.AbstractC29061Hl;
import p000X.AbstractC29191Ia;
import p000X.AbstractC63092tJ;
import p000X.AbstractC68673Co;
import p000X.AbstractC89874Hd;
import p000X.AnonymousClass001;
import p000X.AnonymousClass023;
import p000X.AnonymousClass030;
import p000X.AnonymousClass063;
import p000X.AnonymousClass192;
import p000X.AnonymousClass197;
import p000X.AnonymousClass199;
import p000X.C00z;
import p000X.C01Z;
import p000X.C01a;
import p000X.C01l;
import p000X.C02M;
import p000X.C02P;
import p000X.C03H;
import p000X.C03L;
import p000X.C056002b;
import p000X.C056102c;
import p000X.C056902k;
import p000X.C059903x;
import p000X.C06F;
import p000X.C08600Gd;
import p000X.C08660Gj;
import p000X.C0DZ;
import p000X.C0GM;
import p000X.C0Js;
import p000X.C0K2;
import p000X.C0K3;
import p000X.C0KI;
import p000X.C0M4;
import p000X.C0NX;
import p000X.C0P4;
import p000X.C0RG;
import p000X.C0RU;
import p000X.C0SJ;
import p000X.C0Yl;
import p000X.C0Z3;
import p000X.C0y3;
import p000X.C119705ke;
import p000X.C14310dO;
import p000X.C14370dU;
import p000X.C14460dd;
import p000X.C14470de;
import p000X.C16130gX;
import p000X.C16320gt;
import p000X.C16390h0;
import p000X.C17000jT;
import p000X.C17890lF;
import p000X.C18170lm;
import p000X.C18960nH;
import p000X.C18980nJ;
import p000X.C18N;
import p000X.C18P;
import p000X.C18s;
import p000X.C19510oB;
import p000X.C19740oc;
import p000X.C19A;
import p000X.C19B;
import p000X.C19Z;
import p000X.C19p;
import p000X.C1A7;
import p000X.C1A9;
import p000X.C1AM;
import p000X.C1AW;
import p000X.C1AY;
import p000X.C1B0;
import p000X.C1B1;
import p000X.C1B2;
import p000X.C1BN;
import p000X.C1BV;
import p000X.C1C7;
import p000X.C1CO;
import p000X.C1CY;
import p000X.C1CZ;
import p000X.C1Ct;
import p000X.C1D9;
import p000X.C1DL;
import p000X.C1DM;
import p000X.C1DY;
import p000X.C1Df;
import p000X.C1Dq;
import p000X.C1E9;
import p000X.C1F8;
import p000X.C1FB;
import p000X.C1FS;
import p000X.C1FW;
import p000X.C1Fe;
import p000X.C1G6;
import p000X.C1GH;
import p000X.C1GI;
import p000X.C1GN;
import p000X.C1GO;
import p000X.C1HI;
import p000X.C1HL;
import p000X.C1HN;
import p000X.C1I7;
import p000X.C1IT;
import p000X.C1IY;
import p000X.C1ON;
import p000X.C1P0;
import p000X.C1R4;
import p000X.C1R6;
import p000X.C1R7;
import p000X.C1R8;
import p000X.C1RA;
import p000X.C1RV;
import p000X.C1RX;
import p000X.C1RY;
import p000X.C1SK;
import p000X.C1SL;
import p000X.C1UO;
import p000X.C1VI;
import p000X.C1VW;
import p000X.C1YP;
import p000X.C1YW;
import p000X.C1Z5;
import p000X.C1Z8;
import p000X.C21070r1;
import p000X.C21630ry;
import p000X.C24260xT;
import p000X.C24310xY;
import p000X.C24620yF;
import p000X.C24750yX;
import p000X.C271918d;
import p000X.C272118f;
import p000X.C273018o;
import p000X.C273218q;
import p000X.C273318u;
import p000X.C273418w;
import p000X.C273518x;
import p000X.C273618z;
import p000X.C274619l;
import p000X.C27561Aa;
import p000X.C27691Aq;
import p000X.C27881Bj;
import p000X.C27971Bt;
import p000X.C28051Cd;
import p000X.C28101Ck;
import p000X.C28191Da;
import p000X.C28231Dh;
import p000X.C28341Dv;
import p000X.C28521Fb;
import p000X.C28581Fi;
import p000X.C28591Fj;
import p000X.C28671Fs;
import p000X.C28681Ft;
import p000X.C28761Gd;
import p000X.C28961Hb;
import p000X.C29181Hz;
import p000X.C29231Ie;
import p000X.C29251Ig;
import p000X.C29321Iv;
import p000X.C30341Nf;
import p000X.C30451Nw;
import p000X.C30851Pw;
import p000X.C31121Rg;
import p000X.C31531Us;
import p000X.C31551Vi;
import p000X.C31561Vj;
import p000X.C31601Vo;
import p000X.C31621Vq;
import p000X.C31931Xg;
import p000X.C31941Xh;
import p000X.C31A;
import p000X.C32111Yb;
import p000X.C32131Yd;
import p000X.C32141Yf;
import p000X.C32171Yi;
import p000X.C36841iS;
import p000X.C3DM;
import p000X.C3HT;
import p000X.C3T2;
import p000X.C47937Mqo;
import p000X.C47H;
import p000X.C48c;
import p000X.C49Y;
import p000X.C4BJ;
import p000X.C4CN;
import p000X.C4DV;
import p000X.C4DX;
import p000X.C4FF;
import p000X.C4FV;
import p000X.C4JG;
import p000X.C4JT;
import p000X.C5JA;
import p000X.C62192rp;
import p000X.C62542sO;
import p000X.C63142tO;
import p000X.C63292tg;
import p000X.C63922v0;
import p000X.C71293Pp;
import p000X.C78353kW;
import p000X.C82153rZ;
import p000X.C8Qg;
import p000X.EnumC20320pd;
import p000X.EnumC20980qs;
import p000X.EnumC28011By;
import p000X.EnumC32161Yh;
import p000X.GzN;
import p000X.HT1;
import p000X.InterfaceC056402f;
import p000X.InterfaceC09540Lg;
import p000X.InterfaceC12540aG;
import p000X.InterfaceC12750aj;
import p000X.InterfaceC13230bV;
import p000X.InterfaceC16080gS;
import p000X.InterfaceC16480iN;
import p000X.InterfaceC17040jX;
import p000X.InterfaceC17310kC;
import p000X.InterfaceC20950qp;
import p000X.InterfaceC22950uI;
import p000X.InterfaceC24200xI;
import p000X.InterfaceC50466OUd;
import p000X.InterfaceC75763da;
import p000X.InterfaceC76673fl;
import p000X.InterfaceC88544Ar;
import p000X.InterfaceC88614Az;
import p000X.InterfaceC88924Cq;
import p000X.InterfaceC90164Io;
import p000X.InterfaceC90234Iy;
import p000X.RunnableC27891Bk;
import p000X.TS7;
import redex.C$StoreFenceHelper;

/* loaded from: classes2.dex */
public final class OnApplicationInitInvoker implements InterfaceC16080gS {
    public final Application A00;
    public final ConditionVariable A01;

    public OnApplicationInitInvoker(Application application, ConditionVariable conditionVariable) {
        this.A00 = application;
        this.A01 = conditionVariable;
    }

    public static void A00() {
        C18960nH.A0O("OnApplicationInitInvoker", "Ignored missing AppInit dependency: %d:%s", 99, "ComposeRecompositionTracking");
        C18960nH.A0O("OnApplicationInitInvoker", "Ignored missing AppInit dependency: %d:%s", 101, "ComposeTracingInit");
        C18960nH.A0O("OnApplicationInitInvoker", "Ignored missing AppInit dependency: %d:%s", 116, "EagerInitFBTigon");
        C18960nH.A0O("OnApplicationInitInvoker", "Ignored missing AppInit dependency: %d:%s", 118, "EagerInitImagePipeline");
        C18960nH.A0O("OnApplicationInitInvoker", "Ignored missing AppInit dependency: %d:%s", Integer.valueOf(AuthFragmentLogoViewGroup.LOGIN_GROUP_ANIM_DURATION_MS), "FbMCPPluginInitializer");
        C18960nH.A0O("OnApplicationInitInvoker", "Ignored missing AppInit dependency: %d:%s", 143, "GraphServiceEagerInit");
        C18960nH.A0O("OnApplicationInitInvoker", "Ignored missing AppInit dependency: %d:%s", 313, "PreloadWordmark");
        C18960nH.A0O("OnApplicationInitInvoker", "Ignored missing AppInit dependency: %d:%s", 372, "ZeroABTestStaticBootstrap");
    }

    public static void A01() {
        boolean zA1X = C18N.A1X(C1CO.A03(), 72343136350053990L);
        if ((!new C056102c(C18N.A0D()).A00().A00("start_to_default").getString("last_stopped_surface", "").equals("reels_tab") || (A19() && !zA1X)) && ((!((MobileConfigUnsafeContext) C1CO.A03()).Ac4(72339885076778458L) || A19() || EndToEnd.isRunningEndToEndTest()) && !(((MobileConfigUnsafeContext) C1CO.A03()).Ac4(72343136349791842L) && A19()))) {
            return;
        }
        ((FbVpsController) C272118f.A01(49291)).A0C();
    }

    public static void A02(Context context, FbUserSession fbUserSession, InterfaceC76673fl interfaceC76673fl, C271918d c271918d, C1YP c1yp, C4DV c4dv, Object obj, InterfaceC12750aj interfaceC12750aj) throws PackageManager.NameNotFoundException, SecurityException {
        InterfaceC12540aG interfaceC12540aGA00;
        C0NX c0nx;
        C4JT c4jt;
        if (C18N.A1X((InterfaceC88924Cq) C272118f.A01(131089), 72341530034314243L)) {
            interfaceC12540aGA00 = AbstractC187008qz.A00();
            c0nx = (C0NX) c271918d.get();
            c4jt = (C4JT) AbstractC29061Hl.A05(interfaceC76673fl, fbUserSession, 16586);
            C24750yX.A0G(c0nx, 3);
        } else {
            C30851Pw.A00((C30851Pw) C272118f.A01(114698));
            interfaceC12540aGA00 = AbstractC187008qz.A00();
            c0nx = (C0NX) c271918d.get();
            c4jt = (C4JT) AbstractC29061Hl.A05(interfaceC76673fl, fbUserSession, 16586);
        }
        if (C1YW.A00(context, interfaceC12540aGA00, c4jt, c4dv, c0nx, interfaceC12750aj) == null) {
            C18960nH.A0E("InitPushLiteSdk", "Did not init a PushManager from PushLite SDK");
        }
        C24750yX.A0G(obj, 0);
        MobileConfigUnsafeContext mobileConfigUnsafeContext = (MobileConfigUnsafeContext) obj;
        if (mobileConfigUnsafeContext.Ac4(36322074567068206L)) {
            ((C4FF) C273418w.A0D(c1yp.A04)).Bn1(fbUserSession, "cold_start from InitPushLiteSdk");
            ((C5JA) C273418w.A0D(c1yp.A05)).A09(fbUserSession, new InterfaceC50466OUd() { // from class: X.3TE
                @Override // p000X.InterfaceC50466OUd
                public void CMK(FbUserSession fbUserSession2, int i) {
                }
            }, EnumC32161Yh.FCM);
        }
        if (mobileConfigUnsafeContext.Ac4(36322074567199280L)) {
            ((C0P4) C273418w.A0D(c1yp.A03)).A02(fbUserSession);
        }
        if (mobileConfigUnsafeContext.Ac4(36322074567133743L)) {
            C0P4 c0p4 = (C0P4) C273418w.A0D(c1yp.A03);
            C273418w.A0D(c1yp.A02);
            c0p4.A01(fbUserSession);
        }
    }

    @NeverInline
    public static void A03(InterfaceC16080gS interfaceC16080gS, C16130gX c16130gX) {
        c16130gX.A01(interfaceC16080gS, "RuntimesPermissionsUtilLoader", null, null, 329, false);
        c16130gX.A01(interfaceC16080gS, "SetupBlockingBackgroundComponentReporting", new int[]{342}, null, 335, false);
    }

    @NeverInline
    public static void A04(InterfaceC16080gS interfaceC16080gS, C16130gX c16130gX) {
        c16130gX.A01(interfaceC16080gS, "FbSharedPreferenceInitializer", null, null, 128, true);
        c16130gX.A01(interfaceC16080gS, "GatekeeperStoreInitializer", null, null, 141, true);
        c16130gX.A01(interfaceC16080gS, "InitAuthentication", null, null, 153, true);
    }

    @NeverInline
    public static void A05(InterfaceC16080gS interfaceC16080gS, C16130gX c16130gX) {
        c16130gX.A01(interfaceC16080gS, "PreloadStartupLightSharedPreferenceUsagesAppInit", null, null, 306, false);
        c16130gX.A01(interfaceC16080gS, "EarliestPossibleColdStartClassPreloadStarterOrca", null, null, HucClient.BODY_UPLOAD_TIMEOUT_SECONDS, false);
    }

    public static void A06(InterfaceC16080gS interfaceC16080gS, C16130gX c16130gX, int i) {
        if (i != 0) {
            c16130gX.A01(interfaceC16080gS, "MobileConfigAdminIdInit", new int[]{153}, null, 223, true);
            c16130gX.A01(interfaceC16080gS, "MobileConfigInit", new int[]{153}, null, 225, true);
            c16130gX.A01(interfaceC16080gS, "MobileConfigSessionlessInit", null, null, 228, true);
        }
    }

    @NeverInline
    public static void A07(InterfaceC16080gS interfaceC16080gS, C16130gX c16130gX, int i) {
        if (i != 0) {
            c16130gX.A01(interfaceC16080gS, "MessengerMCPPluginInitializer", new int[]{200}, null, 215, false);
        }
    }

    @NeverInline
    public static void A08(InterfaceC16080gS interfaceC16080gS, C16130gX c16130gX, int i) {
        if (i != 0) {
            c16130gX.A01(interfaceC16080gS, "StartupQPLReplayer", new int[]{342}, null, 343, false);
            c16130gX.A01(interfaceC16080gS, "StartupQPLTransitToMatureStage", new int[]{343}, null, 344, false);
        }
    }

    @NeverInline
    public static void A09(InterfaceC16080gS interfaceC16080gS, C16130gX c16130gX, int i) {
        if (i != 0) {
            c16130gX.A01(interfaceC16080gS, "InitExecutors", null, null, 162, true);
        }
    }

    @NeverInline
    public static void A0A(InterfaceC16080gS interfaceC16080gS, C16130gX c16130gX, int i) {
        if (i != 0) {
            c16130gX.A01(interfaceC16080gS, "FdidInitSync", new int[]{225}, null, 131, true);
        }
    }

    @NeverInline
    public static void A0B(InterfaceC16080gS interfaceC16080gS, C16130gX c16130gX, int i) {
        if (i != 0) {
            c16130gX.A01(interfaceC16080gS, "LogController", new int[]{128}, null, 204, false);
        }
    }

    @NeverInline
    public static void A0C(InterfaceC16080gS interfaceC16080gS, C16130gX c16130gX, int i) {
        if (i != 0) {
            c16130gX.A01(interfaceC16080gS, "InitAppChoreographer", null, null, MapboxConstants.ANIMATION_DURATION_SHORT, false);
        }
    }

    @NeverInline
    public static void A0D(InterfaceC16080gS interfaceC16080gS, C16130gX c16130gX, int i) {
        if (i != 0) {
            c16130gX.A01(interfaceC16080gS, "DismissSplashScreens", new int[]{367}, null, MinidumpReader.MODULE_FULL_SIZE, true);
        }
    }

    @NeverInline
    public static void A0E(InterfaceC16080gS interfaceC16080gS, C16130gX c16130gX, int i) {
        if (i != 0) {
            c16130gX.A01(interfaceC16080gS, "MessengerMdCoreBootstrap", new int[]{225}, null, 216, false);
        }
    }

    @NeverInline
    public static void A0F(InterfaceC16080gS interfaceC16080gS, C16130gX c16130gX, int i) {
        if (i != 0) {
            c16130gX.A01(interfaceC16080gS, "StaticGraphServiceFactoryInitializer", new int[]{200}, null, 345, true);
        }
    }

    @NeverInline
    public static void A0G(InterfaceC16080gS interfaceC16080gS, C16130gX c16130gX, int i) {
        if (i != 0) {
            c16130gX.A01(interfaceC16080gS, "InitAndroidX", new int[]{199}, null, 149, false);
        }
    }

    @NeverInline
    public static void A0H(InterfaceC16080gS interfaceC16080gS, C16130gX c16130gX, int i) {
        if (i != 0) {
            c16130gX.A01(interfaceC16080gS, "InitLacrimaLaterInit", new int[]{168}, null, 169, false);
        }
    }

    @NeverInline
    public static void A0I(InterfaceC16080gS interfaceC16080gS, C16130gX c16130gX, int i) {
        if ((i & 9) != 0) {
            c16130gX.A01(interfaceC16080gS, "InitAppModuleFallbackLoader", null, null, 152, true);
        }
    }

    @NeverInline
    public static void A0J(InterfaceC16080gS interfaceC16080gS, C16130gX c16130gX, int i) {
        if (i != 0) {
            c16130gX.A01(interfaceC16080gS, "InitFury", new int[]{225}, null, 164, false);
            c16130gX.A01(interfaceC16080gS, "InitImagePipeline", new int[]{225}, null, 166, false);
        }
    }

    @NeverInline
    public static void A0K(InterfaceC16080gS interfaceC16080gS, C16130gX c16130gX, int i) {
        if ((i & 8) != 0) {
            c16130gX.A01(interfaceC16080gS, "DismissSplashScreensForSecondaryMultiDexProcess", null, null, 109, false);
        }
    }

    public static void A0L(InterfaceC16080gS interfaceC16080gS, C16130gX c16130gX, int i) {
        if (i != 0) {
            c16130gX.A01(interfaceC16080gS, "E2EForceMobileConfigFetch", new int[]{225}, null, 113, true);
            c16130gX.A01(interfaceC16080gS, "E2EForceMobileConfigSessionlessFetch", new int[]{228}, null, 114, true);
        }
    }

    @NeverInline
    public static void A0M(InterfaceC16080gS interfaceC16080gS, C16130gX c16130gX, int i) {
        if (i != 0) {
            c16130gX.A01(interfaceC16080gS, "FbSharedPreferenceInitializerAsync", null, null, 129, false);
        }
    }

    public static void A0N(InterfaceC16080gS interfaceC16080gS, C16130gX c16130gX, int i) {
        int i2 = i & 33;
        if (i2 != 0) {
            A04(interfaceC16080gS, c16130gX);
        }
        A06(interfaceC16080gS, c16130gX, i2);
        int i3 = i & 41;
        A09(interfaceC16080gS, c16130gX, i3);
        if (i2 != 0) {
            A0Y(interfaceC16080gS, c16130gX, new int[]{162, 223, 225, 228});
        }
        if (i2 != 0) {
            A0t(interfaceC16080gS, c16130gX, new int[]{162, 223, 225, 228}, A1G(interfaceC16080gS, c16130gX, new int[]{128, 162}));
        }
        A0L(interfaceC16080gS, c16130gX, i2);
        int i4 = i & 1;
        A0A(interfaceC16080gS, c16130gX, i4);
        A0I(interfaceC16080gS, c16130gX, i);
        if (i4 != 0) {
            int[] iArrA1F = A1F(interfaceC16080gS, c16130gX);
            A0q(interfaceC16080gS, c16130gX, new int[]{3, 328}, iArrA1F);
            A0s(interfaceC16080gS, c16130gX, new int[]{128, 162, 223, 225}, iArrA1F);
            int[] iArrA1L = A1L(interfaceC16080gS, c16130gX, iArrA1F);
            // fill-array-data instruction
            iArrA1L[0] = 113;
            iArrA1L[1] = 114;
            iArrA1L[2] = 131;
            iArrA1L[3] = 141;
            iArrA1L[4] = 152;
            iArrA1L[5] = 181;
            iArrA1L[6] = 198;
            iArrA1L[7] = 314;
            iArrA1L[8] = 347;
            A0n(interfaceC16080gS, c16130gX, iArrA1L, iArrA1F);
        }
        A0D(interfaceC16080gS, c16130gX, i4);
        A0F(interfaceC16080gS, c16130gX, i4);
        A0M(interfaceC16080gS, c16130gX, i2);
        if (i4 != 0) {
            A05(interfaceC16080gS, c16130gX);
            A12(interfaceC16080gS, c16130gX, new int[]{212, 328}, A1I(interfaceC16080gS, c16130gX, new int[]{128, 141}));
        }
        A07(interfaceC16080gS, c16130gX, i2);
        A0E(interfaceC16080gS, c16130gX, i4);
        if (i2 != 0) {
            A0j(interfaceC16080gS, c16130gX, new int[]{215, 225});
        }
        if (i4 != 0) {
            A0i(interfaceC16080gS, c16130gX, new int[]{141, 225});
        }
        if (i4 != 0) {
            A0o(interfaceC16080gS, c16130gX, new int[]{162, 200, 223, 225, 228}, A1A(interfaceC16080gS, c16130gX));
        }
        A0K(interfaceC16080gS, c16130gX, i);
        if (i2 != 0) {
            A0z(interfaceC16080gS, c16130gX, new int[]{128, 153, 162}, A1M(interfaceC16080gS, c16130gX, new int[]{225, 228}));
        }
        if (i4 != 0) {
            A0m(interfaceC16080gS, c16130gX, new int[]{128, 283}, A1K(interfaceC16080gS, c16130gX, new int[]{162, 225}));
        }
        A0C(interfaceC16080gS, c16130gX, i2);
        if (i4 != 0) {
            A0d(interfaceC16080gS, c16130gX, new int[]{MapboxConstants.ANIMATION_DURATION_SHORT, 367});
        }
        if (i2 != 0) {
            A11(interfaceC16080gS, c16130gX, new int[]{223, 225, 228}, A1C(interfaceC16080gS, c16130gX));
        }
        A0G(interfaceC16080gS, c16130gX, i3);
        A0J(interfaceC16080gS, c16130gX, i4);
        A0H(interfaceC16080gS, c16130gX, i3);
        if (i2 != 0) {
            A0u(interfaceC16080gS, c16130gX, new int[]{141, 225}, A1E(interfaceC16080gS, c16130gX));
        }
        if (i4 != 0) {
            int[] iArrA1B = A1B(interfaceC16080gS, c16130gX);
            A0x(interfaceC16080gS, c16130gX, new int[]{3, 128}, iArrA1B);
            A0r(interfaceC16080gS, c16130gX, new int[]{200, 328, 373}, iArrA1B);
            A0f(interfaceC16080gS, c16130gX, iArrA1B);
        }
        A0B(interfaceC16080gS, c16130gX, i2);
        if (i4 != 0) {
            int[] iArrA1D = A1D(interfaceC16080gS, c16130gX);
            A0p(interfaceC16080gS, c16130gX, new int[]{MinidumpReader.MODULE_FULL_SIZE, 215}, iArrA1D);
            A0k(interfaceC16080gS, c16130gX, iArrA1D);
            A0y(interfaceC16080gS, c16130gX, new int[]{208, 342}, iArrA1D);
            A0b(interfaceC16080gS, c16130gX, iArrA1D);
            A0g(interfaceC16080gS, c16130gX, iArrA1D);
        }
        if ((i & 32) != 0) {
            A0h(interfaceC16080gS, c16130gX, new int[]{141, 225, 228, 347});
        }
        if (i4 != 0) {
            int[] iArrA1H = A1H(interfaceC16080gS, c16130gX, new int[]{128, 225});
            A10(interfaceC16080gS, c16130gX, new int[]{128, 141}, iArrA1H);
            A0w(interfaceC16080gS, c16130gX, new int[]{162, 225}, iArrA1H);
            A0e(interfaceC16080gS, c16130gX, iArrA1H);
        }
        if (i2 != 0) {
            int[] iArrA1J = A1J(interfaceC16080gS, c16130gX, new int[]{162, 223, 228});
            A0v(interfaceC16080gS, c16130gX, new int[]{113, 162, 228}, iArrA1J);
            A0l(interfaceC16080gS, c16130gX, new int[]{114, 162}, iArrA1J);
        }
        if (i4 != 0) {
            A0Z(interfaceC16080gS, c16130gX, new int[]{128, 342});
            A0c(interfaceC16080gS, c16130gX, new int[]{128, 342});
            A0a(interfaceC16080gS, c16130gX, new int[]{128, 342});
            A03(interfaceC16080gS, c16130gX);
        }
        A08(interfaceC16080gS, c16130gX, i2);
        C18960nH.A0O("OnApplicationInitInvoker", "Ignored missing AppInit dependency: %d:%s", 116, "EagerInitFBTigon");
        A17(118, "EagerInitImagePipeline");
        A17(Integer.valueOf(AuthFragmentLogoViewGroup.LOGIN_GROUP_ANIM_DURATION_MS), "FbMCPPluginInitializer");
        A17(143, "GraphServiceEagerInit");
        A17(296, "PreloadFeedFullCacheLoad");
        A17(313, "PreloadWordmark");
        A17(326, "RunEarlyInitForActivity");
        A17(372, "ZeroABTestStaticBootstrap");
    }

    public static void A0O(InterfaceC16080gS interfaceC16080gS, C16130gX c16130gX, int i) {
        int i2 = i & 33;
        if (i2 != 0) {
            A04(interfaceC16080gS, c16130gX);
        }
        A06(interfaceC16080gS, c16130gX, i2);
        int i3 = i & 41;
        A09(interfaceC16080gS, c16130gX, i3);
        if (i2 != 0) {
            A0Y(interfaceC16080gS, c16130gX, new int[]{162, 223, 225, 228});
        }
        if (i2 != 0) {
            A0t(interfaceC16080gS, c16130gX, new int[]{162, 223, 225, 228}, A1G(interfaceC16080gS, c16130gX, new int[]{128, 162}));
        }
        A0L(interfaceC16080gS, c16130gX, i2);
        int i4 = i & 1;
        A0A(interfaceC16080gS, c16130gX, i4);
        A0I(interfaceC16080gS, c16130gX, i);
        if (i4 != 0) {
            int[] iArrA1F = A1F(interfaceC16080gS, c16130gX);
            A0q(interfaceC16080gS, c16130gX, new int[]{3, 328}, iArrA1F);
            A0s(interfaceC16080gS, c16130gX, new int[]{128, 162, 223, 225}, iArrA1F);
            int[] iArrA1L = A1L(interfaceC16080gS, c16130gX, iArrA1F);
            // fill-array-data instruction
            iArrA1L[0] = 113;
            iArrA1L[1] = 114;
            iArrA1L[2] = 131;
            iArrA1L[3] = 141;
            iArrA1L[4] = 152;
            iArrA1L[5] = 181;
            iArrA1L[6] = 198;
            iArrA1L[7] = 314;
            iArrA1L[8] = 347;
            A0n(interfaceC16080gS, c16130gX, iArrA1L, iArrA1F);
        }
        A0D(interfaceC16080gS, c16130gX, i4);
        A0F(interfaceC16080gS, c16130gX, i4);
        A0M(interfaceC16080gS, c16130gX, i2);
        if (i4 != 0) {
            A05(interfaceC16080gS, c16130gX);
            A12(interfaceC16080gS, c16130gX, new int[]{212, 328}, A1I(interfaceC16080gS, c16130gX, new int[]{128, 141}));
        }
        A07(interfaceC16080gS, c16130gX, i2);
        A0E(interfaceC16080gS, c16130gX, i4);
        if (i2 != 0) {
            A0j(interfaceC16080gS, c16130gX, new int[]{215, 225});
        }
        if (i4 != 0) {
            A0i(interfaceC16080gS, c16130gX, new int[]{141, 225});
        }
        if (i4 != 0) {
            A0o(interfaceC16080gS, c16130gX, new int[]{162, 200, 223, 225, 228}, A1A(interfaceC16080gS, c16130gX));
        }
        A0K(interfaceC16080gS, c16130gX, i);
        if (i2 != 0) {
            A0z(interfaceC16080gS, c16130gX, new int[]{128, 153, 162}, A1M(interfaceC16080gS, c16130gX, new int[]{225, 228}));
        }
        if (i4 != 0) {
            A0m(interfaceC16080gS, c16130gX, new int[]{128, 283}, A1K(interfaceC16080gS, c16130gX, new int[]{162, 225}));
        }
        A0C(interfaceC16080gS, c16130gX, i2);
        if (i4 != 0) {
            A0d(interfaceC16080gS, c16130gX, new int[]{MapboxConstants.ANIMATION_DURATION_SHORT, 367});
        }
        if (i2 != 0) {
            A11(interfaceC16080gS, c16130gX, new int[]{223, 225, 228}, A1C(interfaceC16080gS, c16130gX));
        }
        A0G(interfaceC16080gS, c16130gX, i3);
        A0J(interfaceC16080gS, c16130gX, i4);
        A0H(interfaceC16080gS, c16130gX, i3);
        if (i2 != 0) {
            A0u(interfaceC16080gS, c16130gX, new int[]{141, 225}, A1E(interfaceC16080gS, c16130gX));
        }
        if (i4 != 0) {
            int[] iArrA1B = A1B(interfaceC16080gS, c16130gX);
            A0x(interfaceC16080gS, c16130gX, new int[]{3, 128}, iArrA1B);
            A0r(interfaceC16080gS, c16130gX, new int[]{200, 328, 373}, iArrA1B);
            A0f(interfaceC16080gS, c16130gX, iArrA1B);
        }
        A0B(interfaceC16080gS, c16130gX, i2);
        if (i4 != 0) {
            int[] iArrA1D = A1D(interfaceC16080gS, c16130gX);
            A0p(interfaceC16080gS, c16130gX, new int[]{MinidumpReader.MODULE_FULL_SIZE, 215}, iArrA1D);
            A0k(interfaceC16080gS, c16130gX, iArrA1D);
            A0y(interfaceC16080gS, c16130gX, new int[]{208, 342}, iArrA1D);
            A0b(interfaceC16080gS, c16130gX, iArrA1D);
            A0g(interfaceC16080gS, c16130gX, iArrA1D);
        }
        if ((i & 32) != 0) {
            A0h(interfaceC16080gS, c16130gX, new int[]{141, 225, 228, 347});
        }
        if (i4 != 0) {
            int[] iArrA1H = A1H(interfaceC16080gS, c16130gX, new int[]{128, 225});
            A10(interfaceC16080gS, c16130gX, new int[]{128, 141}, iArrA1H);
            A0w(interfaceC16080gS, c16130gX, new int[]{162, 225}, iArrA1H);
            A0e(interfaceC16080gS, c16130gX, iArrA1H);
        }
        if (i2 != 0) {
            int[] iArrA1J = A1J(interfaceC16080gS, c16130gX, new int[]{162, 223, 228});
            A0v(interfaceC16080gS, c16130gX, new int[]{113, 162, 228}, iArrA1J);
            A0l(interfaceC16080gS, c16130gX, new int[]{114, 162}, iArrA1J);
        }
        if (i4 != 0) {
            A0Z(interfaceC16080gS, c16130gX, new int[]{128, 342});
            A0c(interfaceC16080gS, c16130gX, new int[]{128, 342});
            A0a(interfaceC16080gS, c16130gX, new int[]{128, 342});
            A03(interfaceC16080gS, c16130gX);
        }
        A08(interfaceC16080gS, c16130gX, i2);
        A00();
    }

    public static void A0P(InterfaceC16080gS interfaceC16080gS, C16130gX c16130gX, int i) {
        int i2 = i & 33;
        if (i2 != 0) {
            A04(interfaceC16080gS, c16130gX);
        }
        A06(interfaceC16080gS, c16130gX, i2);
        int i3 = i & 41;
        A09(interfaceC16080gS, c16130gX, i3);
        if (i2 != 0) {
            A0Y(interfaceC16080gS, c16130gX, new int[]{162, 223, 225, 228});
        }
        if (i2 != 0) {
            A0t(interfaceC16080gS, c16130gX, new int[]{162, 223, 225, 228}, A1G(interfaceC16080gS, c16130gX, new int[]{128, 162}));
        }
        A0L(interfaceC16080gS, c16130gX, i2);
        int i4 = i & 1;
        A0A(interfaceC16080gS, c16130gX, i4);
        A0I(interfaceC16080gS, c16130gX, i);
        if (i4 != 0) {
            int[] iArrA1F = A1F(interfaceC16080gS, c16130gX);
            A0q(interfaceC16080gS, c16130gX, new int[]{3, 328}, iArrA1F);
            A0s(interfaceC16080gS, c16130gX, new int[]{128, 162, 223, 225}, iArrA1F);
            int[] iArrA1L = A1L(interfaceC16080gS, c16130gX, iArrA1F);
            // fill-array-data instruction
            iArrA1L[0] = 113;
            iArrA1L[1] = 114;
            iArrA1L[2] = 131;
            iArrA1L[3] = 141;
            iArrA1L[4] = 152;
            iArrA1L[5] = 181;
            iArrA1L[6] = 198;
            iArrA1L[7] = 314;
            iArrA1L[8] = 347;
            A0n(interfaceC16080gS, c16130gX, iArrA1L, iArrA1F);
        }
        A0D(interfaceC16080gS, c16130gX, i4);
        A0F(interfaceC16080gS, c16130gX, i4);
        A0M(interfaceC16080gS, c16130gX, i2);
        if (i4 != 0) {
            A05(interfaceC16080gS, c16130gX);
            A12(interfaceC16080gS, c16130gX, new int[]{212, 328}, A1I(interfaceC16080gS, c16130gX, new int[]{128, 141}));
        }
        A07(interfaceC16080gS, c16130gX, i2);
        A0E(interfaceC16080gS, c16130gX, i4);
        if (i2 != 0) {
            A0j(interfaceC16080gS, c16130gX, new int[]{215, 225});
        }
        if (i4 != 0) {
            A0i(interfaceC16080gS, c16130gX, new int[]{141, 225});
        }
        if (i4 != 0) {
            A0o(interfaceC16080gS, c16130gX, new int[]{162, 200, 223, 225, 228}, A1A(interfaceC16080gS, c16130gX));
        }
        A0K(interfaceC16080gS, c16130gX, i);
        if (i2 != 0) {
            A0z(interfaceC16080gS, c16130gX, new int[]{128, 153, 162}, A1M(interfaceC16080gS, c16130gX, new int[]{225, 228}));
        }
        if (i4 != 0) {
            A0m(interfaceC16080gS, c16130gX, new int[]{128, 283}, A1K(interfaceC16080gS, c16130gX, new int[]{162, 225}));
        }
        A0C(interfaceC16080gS, c16130gX, i2);
        if (i4 != 0) {
            A0d(interfaceC16080gS, c16130gX, new int[]{MapboxConstants.ANIMATION_DURATION_SHORT, 367});
        }
        if (i2 != 0) {
            A11(interfaceC16080gS, c16130gX, new int[]{223, 225, 228}, A1C(interfaceC16080gS, c16130gX));
        }
        A0G(interfaceC16080gS, c16130gX, i3);
        A0J(interfaceC16080gS, c16130gX, i4);
        A0H(interfaceC16080gS, c16130gX, i3);
        if (i2 != 0) {
            A0u(interfaceC16080gS, c16130gX, new int[]{141, 225}, A1E(interfaceC16080gS, c16130gX));
        }
        if (i4 != 0) {
            int[] iArrA1B = A1B(interfaceC16080gS, c16130gX);
            A0x(interfaceC16080gS, c16130gX, new int[]{3, 128}, iArrA1B);
            A0r(interfaceC16080gS, c16130gX, new int[]{200, 328, 373}, iArrA1B);
            A0f(interfaceC16080gS, c16130gX, iArrA1B);
        }
        A0B(interfaceC16080gS, c16130gX, i2);
        if (i4 != 0) {
            int[] iArrA1D = A1D(interfaceC16080gS, c16130gX);
            A0k(interfaceC16080gS, c16130gX, iArrA1D);
            A0y(interfaceC16080gS, c16130gX, new int[]{208, 342}, iArrA1D);
            A0b(interfaceC16080gS, c16130gX, iArrA1D);
            A0g(interfaceC16080gS, c16130gX, iArrA1D);
        }
        if ((i & 32) != 0) {
            A0h(interfaceC16080gS, c16130gX, new int[]{141, 225, 228, 347});
        }
        if (i4 != 0) {
            int[] iArrA1H = A1H(interfaceC16080gS, c16130gX, new int[]{128, 225});
            A10(interfaceC16080gS, c16130gX, new int[]{128, 141}, iArrA1H);
            A0w(interfaceC16080gS, c16130gX, new int[]{162, 225}, iArrA1H);
            A0e(interfaceC16080gS, c16130gX, iArrA1H);
        }
        if (i2 != 0) {
            int[] iArrA1J = A1J(interfaceC16080gS, c16130gX, new int[]{162, 223, 228});
            A0v(interfaceC16080gS, c16130gX, new int[]{113, 162, 228}, iArrA1J);
            A0l(interfaceC16080gS, c16130gX, new int[]{114, 162}, iArrA1J);
        }
        if (i4 != 0) {
            A0Z(interfaceC16080gS, c16130gX, new int[]{128, 342});
            A0c(interfaceC16080gS, c16130gX, new int[]{128, 342});
            A0a(interfaceC16080gS, c16130gX, new int[]{128, 342});
            A03(interfaceC16080gS, c16130gX);
        }
        A08(interfaceC16080gS, c16130gX, i2);
        C18960nH.A0O("OnApplicationInitInvoker", "Ignored missing AppInit dependency: %d:%s", 99, "ComposeRecompositionTracking");
        A17(101, "ComposeTracingInit");
        A17(116, "EagerInitFBTigon");
        A17(118, "EagerInitImagePipeline");
        A17(143, "GraphServiceEagerInit");
        A17(313, "PreloadWordmark");
        A17(372, "ZeroABTestStaticBootstrap");
    }

    public static void A0Q(InterfaceC16080gS interfaceC16080gS, C16130gX c16130gX, int i) {
        int i2 = i & 33;
        if (i2 != 0) {
            A04(interfaceC16080gS, c16130gX);
        }
        A06(interfaceC16080gS, c16130gX, i2);
        int i3 = i & 41;
        A09(interfaceC16080gS, c16130gX, i3);
        if (i2 != 0) {
            A0Y(interfaceC16080gS, c16130gX, new int[]{162, 223, 225, 228});
        }
        if (i2 != 0) {
            A0t(interfaceC16080gS, c16130gX, new int[]{162, 223, 225, 228}, A1G(interfaceC16080gS, c16130gX, new int[]{128, 162}));
        }
        A0L(interfaceC16080gS, c16130gX, i2);
        int i4 = i & 1;
        A0A(interfaceC16080gS, c16130gX, i4);
        A0I(interfaceC16080gS, c16130gX, i);
        if (i4 != 0) {
            int[] iArrA1F = A1F(interfaceC16080gS, c16130gX);
            A0q(interfaceC16080gS, c16130gX, new int[]{3, 328}, iArrA1F);
            A0s(interfaceC16080gS, c16130gX, new int[]{128, 162, 223, 225}, iArrA1F);
            int[] iArrA1L = A1L(interfaceC16080gS, c16130gX, iArrA1F);
            // fill-array-data instruction
            iArrA1L[0] = 113;
            iArrA1L[1] = 114;
            iArrA1L[2] = 131;
            iArrA1L[3] = 141;
            iArrA1L[4] = 152;
            iArrA1L[5] = 181;
            iArrA1L[6] = 198;
            iArrA1L[7] = 314;
            iArrA1L[8] = 347;
            A0n(interfaceC16080gS, c16130gX, iArrA1L, iArrA1F);
        }
        A0D(interfaceC16080gS, c16130gX, i4);
        A0F(interfaceC16080gS, c16130gX, i4);
        A0M(interfaceC16080gS, c16130gX, i2);
        if (i4 != 0) {
            A05(interfaceC16080gS, c16130gX);
            A12(interfaceC16080gS, c16130gX, new int[]{212, 328}, A1I(interfaceC16080gS, c16130gX, new int[]{128, 141}));
        }
        A07(interfaceC16080gS, c16130gX, i2);
        A0E(interfaceC16080gS, c16130gX, i4);
        if (i2 != 0) {
            A0j(interfaceC16080gS, c16130gX, new int[]{215, 225});
        }
        if (i4 != 0) {
            A0i(interfaceC16080gS, c16130gX, new int[]{141, 225});
        }
        if (i4 != 0) {
            A0o(interfaceC16080gS, c16130gX, new int[]{162, 200, 223, 225, 228}, A1A(interfaceC16080gS, c16130gX));
        }
        A0K(interfaceC16080gS, c16130gX, i);
        if (i2 != 0) {
            A0z(interfaceC16080gS, c16130gX, new int[]{128, 153, 162}, A1M(interfaceC16080gS, c16130gX, new int[]{225, 228}));
        }
        if (i4 != 0) {
            A0m(interfaceC16080gS, c16130gX, new int[]{128, 283}, A1K(interfaceC16080gS, c16130gX, new int[]{162, 225}));
        }
        A0C(interfaceC16080gS, c16130gX, i2);
        if (i4 != 0) {
            A0d(interfaceC16080gS, c16130gX, new int[]{MapboxConstants.ANIMATION_DURATION_SHORT, 367});
        }
        if (i2 != 0) {
            A11(interfaceC16080gS, c16130gX, new int[]{223, 225, 228}, A1C(interfaceC16080gS, c16130gX));
        }
        A0G(interfaceC16080gS, c16130gX, i3);
        A0J(interfaceC16080gS, c16130gX, i4);
        A0H(interfaceC16080gS, c16130gX, i3);
        if (i2 != 0) {
            A0u(interfaceC16080gS, c16130gX, new int[]{141, 225}, A1E(interfaceC16080gS, c16130gX));
        }
        if (i4 != 0) {
            int[] iArrA1B = A1B(interfaceC16080gS, c16130gX);
            A0x(interfaceC16080gS, c16130gX, new int[]{3, 128}, iArrA1B);
            A0r(interfaceC16080gS, c16130gX, new int[]{200, 328, 373}, iArrA1B);
            A0f(interfaceC16080gS, c16130gX, iArrA1B);
        }
        A0B(interfaceC16080gS, c16130gX, i2);
        if (i4 != 0) {
            int[] iArrA1D = A1D(interfaceC16080gS, c16130gX);
            A0p(interfaceC16080gS, c16130gX, new int[]{MinidumpReader.MODULE_FULL_SIZE, 215}, iArrA1D);
            A0k(interfaceC16080gS, c16130gX, iArrA1D);
            A0y(interfaceC16080gS, c16130gX, new int[]{208, 342}, iArrA1D);
            A0b(interfaceC16080gS, c16130gX, iArrA1D);
            A0g(interfaceC16080gS, c16130gX, iArrA1D);
        }
        if ((i & 32) != 0) {
            A0h(interfaceC16080gS, c16130gX, new int[]{141, 225, 228, 347});
        }
        if (i4 != 0) {
            int[] iArrA1H = A1H(interfaceC16080gS, c16130gX, new int[]{128, 225});
            A10(interfaceC16080gS, c16130gX, new int[]{128, 141}, iArrA1H);
            A0w(interfaceC16080gS, c16130gX, new int[]{162, 225}, iArrA1H);
            A0e(interfaceC16080gS, c16130gX, iArrA1H);
        }
        if (i2 != 0) {
            int[] iArrA1J = A1J(interfaceC16080gS, c16130gX, new int[]{162, 223, 228});
            A0v(interfaceC16080gS, c16130gX, new int[]{113, 162, 228}, iArrA1J);
            A0l(interfaceC16080gS, c16130gX, new int[]{114, 162}, iArrA1J);
        }
        if (i4 != 0) {
            A0Z(interfaceC16080gS, c16130gX, new int[]{128, 342});
            A0c(interfaceC16080gS, c16130gX, new int[]{128, 342});
            A0a(interfaceC16080gS, c16130gX, new int[]{128, 342});
            A03(interfaceC16080gS, c16130gX);
        }
        A08(interfaceC16080gS, c16130gX, i2);
        A00();
    }

    public static void A0R(InterfaceC16080gS interfaceC16080gS, C16130gX c16130gX, int i) {
        int i2 = i & 33;
        if (i2 != 0) {
            A04(interfaceC16080gS, c16130gX);
        }
        A06(interfaceC16080gS, c16130gX, i2);
        int i3 = i & 41;
        A09(interfaceC16080gS, c16130gX, i3);
        if (i2 != 0) {
            A0Y(interfaceC16080gS, c16130gX, new int[]{162, 223, 225, 228});
        }
        if (i2 != 0) {
            A0t(interfaceC16080gS, c16130gX, new int[]{162, 223, 225, 228}, A1G(interfaceC16080gS, c16130gX, new int[]{128, 162}));
        }
        A0L(interfaceC16080gS, c16130gX, i2);
        int i4 = i & 1;
        A0A(interfaceC16080gS, c16130gX, i4);
        A0I(interfaceC16080gS, c16130gX, i);
        if (i4 != 0) {
            int[] iArrA1F = A1F(interfaceC16080gS, c16130gX);
            A0q(interfaceC16080gS, c16130gX, new int[]{3, 328}, iArrA1F);
            A0s(interfaceC16080gS, c16130gX, new int[]{128, 162, 223, 225}, iArrA1F);
            int[] iArrA1L = A1L(interfaceC16080gS, c16130gX, iArrA1F);
            // fill-array-data instruction
            iArrA1L[0] = 113;
            iArrA1L[1] = 114;
            iArrA1L[2] = 131;
            iArrA1L[3] = 141;
            iArrA1L[4] = 152;
            iArrA1L[5] = 181;
            iArrA1L[6] = 198;
            iArrA1L[7] = 314;
            iArrA1L[8] = 347;
            A0n(interfaceC16080gS, c16130gX, iArrA1L, iArrA1F);
        }
        A0D(interfaceC16080gS, c16130gX, i4);
        A0F(interfaceC16080gS, c16130gX, i4);
        A0M(interfaceC16080gS, c16130gX, i2);
        if (i4 != 0) {
            A05(interfaceC16080gS, c16130gX);
            A12(interfaceC16080gS, c16130gX, new int[]{212, 328}, A1I(interfaceC16080gS, c16130gX, new int[]{128, 141}));
        }
        A07(interfaceC16080gS, c16130gX, i2);
        A0E(interfaceC16080gS, c16130gX, i4);
        if (i2 != 0) {
            A0j(interfaceC16080gS, c16130gX, new int[]{215, 225});
        }
        if (i4 != 0) {
            A0i(interfaceC16080gS, c16130gX, new int[]{141, 225});
        }
        if (i4 != 0) {
            A0o(interfaceC16080gS, c16130gX, new int[]{162, 200, 223, 225, 228}, A1A(interfaceC16080gS, c16130gX));
        }
        A0K(interfaceC16080gS, c16130gX, i);
        if (i2 != 0) {
            A0z(interfaceC16080gS, c16130gX, new int[]{128, 153, 162}, A1M(interfaceC16080gS, c16130gX, new int[]{225, 228}));
        }
        if (i4 != 0) {
            A0m(interfaceC16080gS, c16130gX, new int[]{128, 283}, A1K(interfaceC16080gS, c16130gX, new int[]{162, 225}));
        }
        A0C(interfaceC16080gS, c16130gX, i2);
        if (i4 != 0) {
            A0d(interfaceC16080gS, c16130gX, new int[]{MapboxConstants.ANIMATION_DURATION_SHORT, 367});
        }
        if (i2 != 0) {
            A11(interfaceC16080gS, c16130gX, new int[]{223, 225, 228}, A1C(interfaceC16080gS, c16130gX));
        }
        A0G(interfaceC16080gS, c16130gX, i3);
        A0J(interfaceC16080gS, c16130gX, i4);
        A0H(interfaceC16080gS, c16130gX, i3);
        if (i2 != 0) {
            A0u(interfaceC16080gS, c16130gX, new int[]{141, 225}, A1E(interfaceC16080gS, c16130gX));
        }
        if (i4 != 0) {
            int[] iArrA1B = A1B(interfaceC16080gS, c16130gX);
            A0x(interfaceC16080gS, c16130gX, new int[]{3, 128}, iArrA1B);
            A0r(interfaceC16080gS, c16130gX, new int[]{200, 328, 373}, iArrA1B);
            A0f(interfaceC16080gS, c16130gX, iArrA1B);
        }
        A0B(interfaceC16080gS, c16130gX, i2);
        if (i4 != 0) {
            int[] iArrA1D = A1D(interfaceC16080gS, c16130gX);
            A0p(interfaceC16080gS, c16130gX, new int[]{MinidumpReader.MODULE_FULL_SIZE, 215}, iArrA1D);
            A0k(interfaceC16080gS, c16130gX, iArrA1D);
            A0y(interfaceC16080gS, c16130gX, new int[]{208, 342}, iArrA1D);
            A0b(interfaceC16080gS, c16130gX, iArrA1D);
            A0g(interfaceC16080gS, c16130gX, iArrA1D);
        }
        if ((i & 32) != 0) {
            A0h(interfaceC16080gS, c16130gX, new int[]{141, 225, 228, 347});
        }
        if (i4 != 0) {
            int[] iArrA1H = A1H(interfaceC16080gS, c16130gX, new int[]{128, 225});
            A10(interfaceC16080gS, c16130gX, new int[]{128, 141}, iArrA1H);
            A0w(interfaceC16080gS, c16130gX, new int[]{162, 225}, iArrA1H);
            A0e(interfaceC16080gS, c16130gX, iArrA1H);
        }
        if (i2 != 0) {
            int[] iArrA1J = A1J(interfaceC16080gS, c16130gX, new int[]{162, 223, 228});
            A0v(interfaceC16080gS, c16130gX, new int[]{113, 162, 228}, iArrA1J);
            A0l(interfaceC16080gS, c16130gX, new int[]{114, 162}, iArrA1J);
        }
        if (i4 != 0) {
            A0Z(interfaceC16080gS, c16130gX, new int[]{128, 342});
            A0c(interfaceC16080gS, c16130gX, new int[]{128, 342});
            A0a(interfaceC16080gS, c16130gX, new int[]{128, 342});
            A03(interfaceC16080gS, c16130gX);
        }
        A08(interfaceC16080gS, c16130gX, i2);
        A00();
    }

    public static void A0S(InterfaceC16080gS interfaceC16080gS, C16130gX c16130gX, int i) {
        int i2 = i & 33;
        if (i2 != 0) {
            A04(interfaceC16080gS, c16130gX);
        }
        A06(interfaceC16080gS, c16130gX, i2);
        int i3 = i & 41;
        A09(interfaceC16080gS, c16130gX, i3);
        if (i2 != 0) {
            A0Y(interfaceC16080gS, c16130gX, new int[]{162, 223, 225, 228});
        }
        if (i2 != 0) {
            A0t(interfaceC16080gS, c16130gX, new int[]{162, 223, 225, 228}, A1G(interfaceC16080gS, c16130gX, new int[]{128, 162}));
        }
        A0L(interfaceC16080gS, c16130gX, i2);
        int i4 = i & 1;
        A0A(interfaceC16080gS, c16130gX, i4);
        A0I(interfaceC16080gS, c16130gX, i);
        if (i4 != 0) {
            int[] iArrA1F = A1F(interfaceC16080gS, c16130gX);
            A0q(interfaceC16080gS, c16130gX, new int[]{3, 328}, iArrA1F);
            A0s(interfaceC16080gS, c16130gX, new int[]{128, 162, 223, 225}, iArrA1F);
            int[] iArrA1L = A1L(interfaceC16080gS, c16130gX, iArrA1F);
            // fill-array-data instruction
            iArrA1L[0] = 113;
            iArrA1L[1] = 114;
            iArrA1L[2] = 131;
            iArrA1L[3] = 141;
            iArrA1L[4] = 152;
            iArrA1L[5] = 181;
            iArrA1L[6] = 198;
            iArrA1L[7] = 314;
            iArrA1L[8] = 347;
            A0n(interfaceC16080gS, c16130gX, iArrA1L, iArrA1F);
        }
        A0D(interfaceC16080gS, c16130gX, i4);
        A0F(interfaceC16080gS, c16130gX, i4);
        A0M(interfaceC16080gS, c16130gX, i2);
        if (i4 != 0) {
            A05(interfaceC16080gS, c16130gX);
            A12(interfaceC16080gS, c16130gX, new int[]{212, 328}, A1I(interfaceC16080gS, c16130gX, new int[]{128, 141}));
        }
        A07(interfaceC16080gS, c16130gX, i2);
        A0E(interfaceC16080gS, c16130gX, i4);
        if (i2 != 0) {
            A0j(interfaceC16080gS, c16130gX, new int[]{215, 225});
        }
        if (i4 != 0) {
            A0i(interfaceC16080gS, c16130gX, new int[]{141, 225});
        }
        if (i4 != 0) {
            A0o(interfaceC16080gS, c16130gX, new int[]{162, 200, 223, 225, 228}, A1A(interfaceC16080gS, c16130gX));
        }
        A0K(interfaceC16080gS, c16130gX, i);
        if (i2 != 0) {
            A0z(interfaceC16080gS, c16130gX, new int[]{128, 153, 162}, A1M(interfaceC16080gS, c16130gX, new int[]{225, 228}));
        }
        if (i4 != 0) {
            A0m(interfaceC16080gS, c16130gX, new int[]{128, 283}, A1K(interfaceC16080gS, c16130gX, new int[]{162, 225}));
        }
        A0C(interfaceC16080gS, c16130gX, i2);
        if (i4 != 0) {
            A0d(interfaceC16080gS, c16130gX, new int[]{MapboxConstants.ANIMATION_DURATION_SHORT, 367});
        }
        if (i2 != 0) {
            A11(interfaceC16080gS, c16130gX, new int[]{223, 225, 228}, A1C(interfaceC16080gS, c16130gX));
        }
        A0G(interfaceC16080gS, c16130gX, i3);
        A0J(interfaceC16080gS, c16130gX, i4);
        A0H(interfaceC16080gS, c16130gX, i3);
        if (i2 != 0) {
            A0u(interfaceC16080gS, c16130gX, new int[]{141, 225}, A1E(interfaceC16080gS, c16130gX));
        }
        if (i4 != 0) {
            int[] iArrA1B = A1B(interfaceC16080gS, c16130gX);
            A0x(interfaceC16080gS, c16130gX, new int[]{3, 128}, iArrA1B);
            A0r(interfaceC16080gS, c16130gX, new int[]{200, 328, 373}, iArrA1B);
            A0f(interfaceC16080gS, c16130gX, iArrA1B);
        }
        A0B(interfaceC16080gS, c16130gX, i2);
        if (i4 != 0) {
            int[] iArrA1D = A1D(interfaceC16080gS, c16130gX);
            A0p(interfaceC16080gS, c16130gX, new int[]{MinidumpReader.MODULE_FULL_SIZE, 215}, iArrA1D);
            A0k(interfaceC16080gS, c16130gX, iArrA1D);
            A0y(interfaceC16080gS, c16130gX, new int[]{208, 342}, iArrA1D);
            A0b(interfaceC16080gS, c16130gX, iArrA1D);
            A0g(interfaceC16080gS, c16130gX, iArrA1D);
        }
        if ((i & 32) != 0) {
            A0h(interfaceC16080gS, c16130gX, new int[]{141, 225, 228, 347});
        }
        if (i4 != 0) {
            int[] iArrA1H = A1H(interfaceC16080gS, c16130gX, new int[]{128, 225});
            A10(interfaceC16080gS, c16130gX, new int[]{128, 141}, iArrA1H);
            A0w(interfaceC16080gS, c16130gX, new int[]{162, 225}, iArrA1H);
            A0e(interfaceC16080gS, c16130gX, iArrA1H);
        }
        if (i2 != 0) {
            int[] iArrA1J = A1J(interfaceC16080gS, c16130gX, new int[]{162, 223, 228});
            A0v(interfaceC16080gS, c16130gX, new int[]{113, 162, 228}, iArrA1J);
            A0l(interfaceC16080gS, c16130gX, new int[]{114, 162}, iArrA1J);
        }
        if (i4 != 0) {
            A0Z(interfaceC16080gS, c16130gX, new int[]{128, 342});
            A0c(interfaceC16080gS, c16130gX, new int[]{128, 342});
            A0a(interfaceC16080gS, c16130gX, new int[]{128, 342});
            A03(interfaceC16080gS, c16130gX);
        }
        A08(interfaceC16080gS, c16130gX, i2);
        A00();
    }

    public static void A0T(InterfaceC16080gS interfaceC16080gS, C16130gX c16130gX, int i) {
        int i2 = i & 33;
        if (i2 != 0) {
            A04(interfaceC16080gS, c16130gX);
        }
        A06(interfaceC16080gS, c16130gX, i2);
        int i3 = i & 41;
        A09(interfaceC16080gS, c16130gX, i3);
        if (i2 != 0) {
            A0Y(interfaceC16080gS, c16130gX, new int[]{162, 223, 225, 228});
        }
        if (i2 != 0) {
            A0t(interfaceC16080gS, c16130gX, new int[]{162, 223, 225, 228}, A1G(interfaceC16080gS, c16130gX, new int[]{128, 162}));
        }
        A0L(interfaceC16080gS, c16130gX, i2);
        int i4 = i & 1;
        A0A(interfaceC16080gS, c16130gX, i4);
        A0I(interfaceC16080gS, c16130gX, i);
        if (i4 != 0) {
            int[] iArrA1F = A1F(interfaceC16080gS, c16130gX);
            A0q(interfaceC16080gS, c16130gX, new int[]{3, 328}, iArrA1F);
            A0s(interfaceC16080gS, c16130gX, new int[]{128, 162, 223, 225}, iArrA1F);
            int[] iArrA1L = A1L(interfaceC16080gS, c16130gX, iArrA1F);
            // fill-array-data instruction
            iArrA1L[0] = 113;
            iArrA1L[1] = 114;
            iArrA1L[2] = 131;
            iArrA1L[3] = 141;
            iArrA1L[4] = 152;
            iArrA1L[5] = 181;
            iArrA1L[6] = 198;
            iArrA1L[7] = 314;
            iArrA1L[8] = 347;
            A0n(interfaceC16080gS, c16130gX, iArrA1L, iArrA1F);
        }
        A0D(interfaceC16080gS, c16130gX, i4);
        A0F(interfaceC16080gS, c16130gX, i4);
        A0M(interfaceC16080gS, c16130gX, i2);
        if (i4 != 0) {
            A05(interfaceC16080gS, c16130gX);
            A12(interfaceC16080gS, c16130gX, new int[]{212, 328}, A1I(interfaceC16080gS, c16130gX, new int[]{128, 141}));
        }
        A07(interfaceC16080gS, c16130gX, i2);
        A0E(interfaceC16080gS, c16130gX, i4);
        if (i2 != 0) {
            A0j(interfaceC16080gS, c16130gX, new int[]{215, 225});
        }
        if (i4 != 0) {
            A0i(interfaceC16080gS, c16130gX, new int[]{141, 225});
        }
        if (i4 != 0) {
            A0o(interfaceC16080gS, c16130gX, new int[]{162, 200, 223, 225, 228}, A1A(interfaceC16080gS, c16130gX));
        }
        A0K(interfaceC16080gS, c16130gX, i);
        if (i2 != 0) {
            A0z(interfaceC16080gS, c16130gX, new int[]{128, 153, 162}, A1M(interfaceC16080gS, c16130gX, new int[]{225, 228}));
        }
        if (i4 != 0) {
            A0m(interfaceC16080gS, c16130gX, new int[]{128, 283}, A1K(interfaceC16080gS, c16130gX, new int[]{162, 225}));
        }
        A0C(interfaceC16080gS, c16130gX, i2);
        if (i4 != 0) {
            A0d(interfaceC16080gS, c16130gX, new int[]{MapboxConstants.ANIMATION_DURATION_SHORT, 367});
        }
        if (i2 != 0) {
            A11(interfaceC16080gS, c16130gX, new int[]{223, 225, 228}, A1C(interfaceC16080gS, c16130gX));
        }
        A0G(interfaceC16080gS, c16130gX, i3);
        A0J(interfaceC16080gS, c16130gX, i4);
        A0H(interfaceC16080gS, c16130gX, i3);
        if (i2 != 0) {
            A0u(interfaceC16080gS, c16130gX, new int[]{141, 225}, A1E(interfaceC16080gS, c16130gX));
        }
        if (i4 != 0) {
            int[] iArrA1B = A1B(interfaceC16080gS, c16130gX);
            A0x(interfaceC16080gS, c16130gX, new int[]{3, 128}, iArrA1B);
            A0r(interfaceC16080gS, c16130gX, new int[]{200, 328, 373}, iArrA1B);
            A0f(interfaceC16080gS, c16130gX, iArrA1B);
        }
        A0B(interfaceC16080gS, c16130gX, i2);
        if (i4 != 0) {
            int[] iArrA1D = A1D(interfaceC16080gS, c16130gX);
            A0p(interfaceC16080gS, c16130gX, new int[]{MinidumpReader.MODULE_FULL_SIZE, 215}, iArrA1D);
            A0k(interfaceC16080gS, c16130gX, iArrA1D);
            A0y(interfaceC16080gS, c16130gX, new int[]{208, 342}, iArrA1D);
            A0b(interfaceC16080gS, c16130gX, iArrA1D);
            A0g(interfaceC16080gS, c16130gX, iArrA1D);
        }
        if ((i & 32) != 0) {
            A0h(interfaceC16080gS, c16130gX, new int[]{141, 225, 228, 347});
        }
        if (i4 != 0) {
            int[] iArrA1H = A1H(interfaceC16080gS, c16130gX, new int[]{128, 225});
            A10(interfaceC16080gS, c16130gX, new int[]{128, 141}, iArrA1H);
            A0w(interfaceC16080gS, c16130gX, new int[]{162, 225}, iArrA1H);
            A0e(interfaceC16080gS, c16130gX, iArrA1H);
        }
        if (i2 != 0) {
            int[] iArrA1J = A1J(interfaceC16080gS, c16130gX, new int[]{162, 223, 228});
            A0v(interfaceC16080gS, c16130gX, new int[]{113, 162, 228}, iArrA1J);
            A0l(interfaceC16080gS, c16130gX, new int[]{114, 162}, iArrA1J);
        }
        if (i4 != 0) {
            A0Z(interfaceC16080gS, c16130gX, new int[]{128, 342});
            A0c(interfaceC16080gS, c16130gX, new int[]{128, 342});
            A0a(interfaceC16080gS, c16130gX, new int[]{128, 342});
            A03(interfaceC16080gS, c16130gX);
        }
        A08(interfaceC16080gS, c16130gX, i2);
        A00();
    }

    public static void A0U(InterfaceC16080gS interfaceC16080gS, C16130gX c16130gX, int i) {
        int i2 = i & 33;
        if (i2 != 0) {
            A04(interfaceC16080gS, c16130gX);
        }
        A06(interfaceC16080gS, c16130gX, i2);
        int i3 = i & 41;
        A09(interfaceC16080gS, c16130gX, i3);
        if (i2 != 0) {
            A0Y(interfaceC16080gS, c16130gX, new int[]{162, 223, 225, 228});
        }
        if (i2 != 0) {
            A0t(interfaceC16080gS, c16130gX, new int[]{162, 223, 225, 228}, A1G(interfaceC16080gS, c16130gX, new int[]{128, 162}));
        }
        A0L(interfaceC16080gS, c16130gX, i2);
        int i4 = i & 1;
        A0A(interfaceC16080gS, c16130gX, i4);
        A0I(interfaceC16080gS, c16130gX, i);
        if (i4 != 0) {
            int[] iArrA1F = A1F(interfaceC16080gS, c16130gX);
            A0q(interfaceC16080gS, c16130gX, new int[]{3, 328}, iArrA1F);
            A0s(interfaceC16080gS, c16130gX, new int[]{128, 162, 223, 225}, iArrA1F);
            int[] iArrA1L = A1L(interfaceC16080gS, c16130gX, iArrA1F);
            // fill-array-data instruction
            iArrA1L[0] = 113;
            iArrA1L[1] = 114;
            iArrA1L[2] = 131;
            iArrA1L[3] = 141;
            iArrA1L[4] = 152;
            iArrA1L[5] = 181;
            iArrA1L[6] = 198;
            iArrA1L[7] = 314;
            iArrA1L[8] = 347;
            A0n(interfaceC16080gS, c16130gX, iArrA1L, iArrA1F);
        }
        A0D(interfaceC16080gS, c16130gX, i4);
        A0F(interfaceC16080gS, c16130gX, i4);
        A0M(interfaceC16080gS, c16130gX, i2);
        if (i4 != 0) {
            A05(interfaceC16080gS, c16130gX);
            A12(interfaceC16080gS, c16130gX, new int[]{212, 328}, A1I(interfaceC16080gS, c16130gX, new int[]{128, 141}));
        }
        A07(interfaceC16080gS, c16130gX, i2);
        A0E(interfaceC16080gS, c16130gX, i4);
        if (i2 != 0) {
            A0j(interfaceC16080gS, c16130gX, new int[]{215, 225});
        }
        if (i4 != 0) {
            A0i(interfaceC16080gS, c16130gX, new int[]{141, 225});
        }
        if (i4 != 0) {
            A0o(interfaceC16080gS, c16130gX, new int[]{162, 200, 223, 225, 228}, A1A(interfaceC16080gS, c16130gX));
        }
        A0K(interfaceC16080gS, c16130gX, i);
        if (i2 != 0) {
            A0z(interfaceC16080gS, c16130gX, new int[]{128, 153, 162}, A1M(interfaceC16080gS, c16130gX, new int[]{225, 228}));
        }
        if (i4 != 0) {
            A0m(interfaceC16080gS, c16130gX, new int[]{128, 283}, A1K(interfaceC16080gS, c16130gX, new int[]{162, 225}));
        }
        A0C(interfaceC16080gS, c16130gX, i2);
        if (i4 != 0) {
            A0d(interfaceC16080gS, c16130gX, new int[]{MapboxConstants.ANIMATION_DURATION_SHORT, 367});
        }
        if (i2 != 0) {
            A11(interfaceC16080gS, c16130gX, new int[]{223, 225, 228}, A1C(interfaceC16080gS, c16130gX));
        }
        A0G(interfaceC16080gS, c16130gX, i3);
        A0J(interfaceC16080gS, c16130gX, i4);
        A0H(interfaceC16080gS, c16130gX, i3);
        if (i2 != 0) {
            A0u(interfaceC16080gS, c16130gX, new int[]{141, 225}, A1E(interfaceC16080gS, c16130gX));
        }
        if (i4 != 0) {
            int[] iArrA1B = A1B(interfaceC16080gS, c16130gX);
            A0x(interfaceC16080gS, c16130gX, new int[]{3, 128}, iArrA1B);
            A0r(interfaceC16080gS, c16130gX, new int[]{200, 328, 373}, iArrA1B);
            A0f(interfaceC16080gS, c16130gX, iArrA1B);
        }
        A0B(interfaceC16080gS, c16130gX, i2);
        if (i4 != 0) {
            int[] iArrA1D = A1D(interfaceC16080gS, c16130gX);
            A0p(interfaceC16080gS, c16130gX, new int[]{MinidumpReader.MODULE_FULL_SIZE, 215}, iArrA1D);
            A0k(interfaceC16080gS, c16130gX, iArrA1D);
            A0y(interfaceC16080gS, c16130gX, new int[]{208, 342}, iArrA1D);
            A0b(interfaceC16080gS, c16130gX, iArrA1D);
            A0g(interfaceC16080gS, c16130gX, iArrA1D);
        }
        if ((i & 32) != 0) {
            A0h(interfaceC16080gS, c16130gX, new int[]{141, 225, 228, 347});
        }
        if (i4 != 0) {
            int[] iArrA1H = A1H(interfaceC16080gS, c16130gX, new int[]{128, 225});
            A10(interfaceC16080gS, c16130gX, new int[]{128, 141}, iArrA1H);
            A0w(interfaceC16080gS, c16130gX, new int[]{162, 225}, iArrA1H);
            A0e(interfaceC16080gS, c16130gX, iArrA1H);
        }
        if (i2 != 0) {
            int[] iArrA1J = A1J(interfaceC16080gS, c16130gX, new int[]{162, 223, 228});
            A0v(interfaceC16080gS, c16130gX, new int[]{113, 162, 228}, iArrA1J);
            A0l(interfaceC16080gS, c16130gX, new int[]{114, 162}, iArrA1J);
        }
        if (i4 != 0) {
            A0Z(interfaceC16080gS, c16130gX, new int[]{128, 342});
            A0c(interfaceC16080gS, c16130gX, new int[]{128, 342});
            A0a(interfaceC16080gS, c16130gX, new int[]{128, 342});
            A03(interfaceC16080gS, c16130gX);
        }
        A08(interfaceC16080gS, c16130gX, i2);
        A00();
    }

    public static void A0V(InterfaceC16080gS interfaceC16080gS, C16130gX c16130gX, int i) {
        int i2 = i & 33;
        if (i2 != 0) {
            A04(interfaceC16080gS, c16130gX);
        }
        A06(interfaceC16080gS, c16130gX, i2);
        int i3 = i & 41;
        A09(interfaceC16080gS, c16130gX, i3);
        if (i2 != 0) {
            A0Y(interfaceC16080gS, c16130gX, new int[]{162, 223, 225, 228});
        }
        if (i2 != 0) {
            A0t(interfaceC16080gS, c16130gX, new int[]{162, 223, 225, 228}, A1G(interfaceC16080gS, c16130gX, new int[]{128, 162}));
        }
        A0L(interfaceC16080gS, c16130gX, i2);
        int i4 = i & 1;
        A0A(interfaceC16080gS, c16130gX, i4);
        A0I(interfaceC16080gS, c16130gX, i);
        if (i4 != 0) {
            int[] iArrA1F = A1F(interfaceC16080gS, c16130gX);
            A0q(interfaceC16080gS, c16130gX, new int[]{3, 328}, iArrA1F);
            A0s(interfaceC16080gS, c16130gX, new int[]{128, 162, 223, 225}, iArrA1F);
            int[] iArrA1L = A1L(interfaceC16080gS, c16130gX, iArrA1F);
            // fill-array-data instruction
            iArrA1L[0] = 113;
            iArrA1L[1] = 114;
            iArrA1L[2] = 131;
            iArrA1L[3] = 141;
            iArrA1L[4] = 152;
            iArrA1L[5] = 181;
            iArrA1L[6] = 198;
            iArrA1L[7] = 314;
            iArrA1L[8] = 347;
            A0n(interfaceC16080gS, c16130gX, iArrA1L, iArrA1F);
        }
        A0D(interfaceC16080gS, c16130gX, i4);
        A0F(interfaceC16080gS, c16130gX, i4);
        A0M(interfaceC16080gS, c16130gX, i2);
        if (i4 != 0) {
            A05(interfaceC16080gS, c16130gX);
        }
        if (i4 != 0) {
            A12(interfaceC16080gS, c16130gX, new int[]{212, 328}, A1I(interfaceC16080gS, c16130gX, new int[]{128, 141, 225}));
        }
        A07(interfaceC16080gS, c16130gX, i2);
        A0E(interfaceC16080gS, c16130gX, i4);
        if (i2 != 0) {
            A0j(interfaceC16080gS, c16130gX, new int[]{215, 225});
        }
        if (i4 != 0) {
            c16130gX.A01(interfaceC16080gS, "AnalyticsInit", new int[]{141, 225}, null, 2, false);
            c16130gX.A01(interfaceC16080gS, "AnalyticsLoggerPostInitReplay", new int[]{3}, null, 4, false);
            A0o(interfaceC16080gS, c16130gX, new int[]{162, 200, 223, 225, 228}, null);
        }
        A0K(interfaceC16080gS, c16130gX, i);
        if (i2 != 0) {
            A0z(interfaceC16080gS, c16130gX, new int[]{128, 153, 162}, A1M(interfaceC16080gS, c16130gX, new int[]{225, 228}));
        }
        if (i4 != 0) {
            A0m(interfaceC16080gS, c16130gX, new int[]{128, 283}, A1K(interfaceC16080gS, c16130gX, new int[]{162, 225}));
        }
        A0C(interfaceC16080gS, c16130gX, i2);
        if (i4 != 0) {
            A0d(interfaceC16080gS, c16130gX, new int[]{MapboxConstants.ANIMATION_DURATION_SHORT, 367});
        }
        if (i2 != 0) {
            A11(interfaceC16080gS, c16130gX, new int[]{223, 225, 228}, A1C(interfaceC16080gS, c16130gX));
        }
        A0G(interfaceC16080gS, c16130gX, i3);
        A0J(interfaceC16080gS, c16130gX, i4);
        A0H(interfaceC16080gS, c16130gX, i3);
        if (i2 != 0) {
            A0u(interfaceC16080gS, c16130gX, new int[]{141, 225}, A1E(interfaceC16080gS, c16130gX));
        }
        if (i4 != 0) {
            int[] iArrA1B = A1B(interfaceC16080gS, c16130gX);
            A0x(interfaceC16080gS, c16130gX, new int[]{3, 128}, iArrA1B);
            A0r(interfaceC16080gS, c16130gX, new int[]{200, 328, 373}, iArrA1B);
            A0f(interfaceC16080gS, c16130gX, iArrA1B);
        }
        A0B(interfaceC16080gS, c16130gX, i2);
        if (i4 != 0) {
            int[] iArrA1D = A1D(interfaceC16080gS, c16130gX);
            A0p(interfaceC16080gS, c16130gX, new int[]{MinidumpReader.MODULE_FULL_SIZE, 215}, iArrA1D);
            A0k(interfaceC16080gS, c16130gX, iArrA1D);
            A0y(interfaceC16080gS, c16130gX, new int[]{208, 342}, iArrA1D);
            A0b(interfaceC16080gS, c16130gX, iArrA1D);
            A0g(interfaceC16080gS, c16130gX, iArrA1D);
        }
        if ((i & 32) != 0) {
            A0h(interfaceC16080gS, c16130gX, new int[]{141, 225, 228, 347});
        }
        if (i4 != 0) {
            int[] iArrA1H = A1H(interfaceC16080gS, c16130gX, new int[]{128, 225});
            A10(interfaceC16080gS, c16130gX, new int[]{128, 141}, iArrA1H);
            A0w(interfaceC16080gS, c16130gX, new int[]{162, 225}, iArrA1H);
            A0e(interfaceC16080gS, c16130gX, iArrA1H);
        }
        if (i2 != 0) {
            int[] iArrA1J = A1J(interfaceC16080gS, c16130gX, new int[]{162, 223, 228});
            A0v(interfaceC16080gS, c16130gX, new int[]{113, 162, 228}, iArrA1J);
            A0l(interfaceC16080gS, c16130gX, new int[]{114, 162}, iArrA1J);
        }
        if (i4 != 0) {
            A0Z(interfaceC16080gS, c16130gX, new int[]{128, 342});
            A0c(interfaceC16080gS, c16130gX, new int[]{128, 342});
            A0a(interfaceC16080gS, c16130gX, new int[]{128, 342});
            A03(interfaceC16080gS, c16130gX);
        }
        A08(interfaceC16080gS, c16130gX, i2);
        A00();
    }

    public static void A0W(InterfaceC16080gS interfaceC16080gS, C16130gX c16130gX, int i) {
        int i2 = i & 33;
        if (i2 != 0) {
            A04(interfaceC16080gS, c16130gX);
        }
        A06(interfaceC16080gS, c16130gX, i2);
        int i3 = i & 41;
        A09(interfaceC16080gS, c16130gX, i3);
        if (i2 != 0) {
            A0Y(interfaceC16080gS, c16130gX, new int[]{162, 223, 225, 228});
        }
        if (i2 != 0) {
            A0t(interfaceC16080gS, c16130gX, new int[]{162, 223, 225, 228}, A1G(interfaceC16080gS, c16130gX, new int[]{128, 162}));
        }
        A0L(interfaceC16080gS, c16130gX, i2);
        int i4 = i & 1;
        A0A(interfaceC16080gS, c16130gX, i4);
        A0I(interfaceC16080gS, c16130gX, i);
        if (i4 != 0) {
            int[] iArrA1F = A1F(interfaceC16080gS, c16130gX);
            A0q(interfaceC16080gS, c16130gX, new int[]{3, 328}, iArrA1F);
            A0s(interfaceC16080gS, c16130gX, new int[]{128, 162, 223, 225}, iArrA1F);
            int[] iArrA1L = A1L(interfaceC16080gS, c16130gX, iArrA1F);
            // fill-array-data instruction
            iArrA1L[0] = 113;
            iArrA1L[1] = 114;
            iArrA1L[2] = 131;
            iArrA1L[3] = 141;
            iArrA1L[4] = 152;
            iArrA1L[5] = 181;
            iArrA1L[6] = 198;
            iArrA1L[7] = 314;
            iArrA1L[8] = 347;
            A0n(interfaceC16080gS, c16130gX, iArrA1L, iArrA1F);
            c16130gX.A01(interfaceC16080gS, "DismissSplashScreens", new int[]{367}, null, MinidumpReader.MODULE_FULL_SIZE, true);
            c16130gX.A01(interfaceC16080gS, "StaticGraphServiceFactoryInitializer", new int[]{200}, null, 345, true);
        }
        A0M(interfaceC16080gS, c16130gX, i2);
        if (i4 != 0) {
            A05(interfaceC16080gS, c16130gX);
            int[] iArrA1I = A1I(interfaceC16080gS, c16130gX, new int[]{128, 141});
            A12(interfaceC16080gS, c16130gX, new int[]{212, 328}, iArrA1I);
            c16130gX.A01(interfaceC16080gS, "MessengerMdCoreBootstrap", new int[]{225}, iArrA1I, 216, false);
        }
        if (i2 != 0) {
            c16130gX.A01(interfaceC16080gS, "MessengerMCPPluginInitializer", null, null, 215, false);
            A0j(interfaceC16080gS, c16130gX, new int[]{215, 225});
        }
        if (i4 != 0) {
            A0i(interfaceC16080gS, c16130gX, new int[]{141, 225});
        }
        if (i4 != 0) {
            A0o(interfaceC16080gS, c16130gX, new int[]{162, 200, 223, 225, 228}, A1A(interfaceC16080gS, c16130gX));
        }
        A0K(interfaceC16080gS, c16130gX, i);
        if (i2 != 0) {
            A0z(interfaceC16080gS, c16130gX, new int[]{128, 153, 162}, A1M(interfaceC16080gS, c16130gX, new int[]{225, 228}));
        }
        if (i4 != 0) {
            A0m(interfaceC16080gS, c16130gX, new int[]{128, 283}, A1K(interfaceC16080gS, c16130gX, new int[]{162, 225}));
        }
        A0C(interfaceC16080gS, c16130gX, i2);
        if (i4 != 0) {
            A0d(interfaceC16080gS, c16130gX, new int[]{MapboxConstants.ANIMATION_DURATION_SHORT, 367});
        }
        if (i2 != 0) {
            A11(interfaceC16080gS, c16130gX, new int[]{223, 225, 228}, A1C(interfaceC16080gS, c16130gX));
        }
        A0G(interfaceC16080gS, c16130gX, i3);
        A0J(interfaceC16080gS, c16130gX, i4);
        A0H(interfaceC16080gS, c16130gX, i3);
        if (i2 != 0) {
            A0u(interfaceC16080gS, c16130gX, new int[]{141, 225}, A1E(interfaceC16080gS, c16130gX));
        }
        if (i4 != 0) {
            int[] iArrA1B = A1B(interfaceC16080gS, c16130gX);
            A0x(interfaceC16080gS, c16130gX, new int[]{3, 128}, iArrA1B);
            A0r(interfaceC16080gS, c16130gX, new int[]{200, 328, 373}, iArrA1B);
            A0f(interfaceC16080gS, c16130gX, iArrA1B);
        }
        A0B(interfaceC16080gS, c16130gX, i2);
        if (i4 != 0) {
            int[] iArrA1D = A1D(interfaceC16080gS, c16130gX);
            A0p(interfaceC16080gS, c16130gX, new int[]{MinidumpReader.MODULE_FULL_SIZE, 215}, iArrA1D);
            A0k(interfaceC16080gS, c16130gX, iArrA1D);
            A0y(interfaceC16080gS, c16130gX, new int[]{208, 342}, iArrA1D);
            A0b(interfaceC16080gS, c16130gX, iArrA1D);
            A0g(interfaceC16080gS, c16130gX, iArrA1D);
        }
        if ((i & 32) != 0) {
            A0h(interfaceC16080gS, c16130gX, new int[]{141, 225, 228, 347});
        }
        if (i4 != 0) {
            int[] iArrA1H = A1H(interfaceC16080gS, c16130gX, new int[]{128, 225});
            A10(interfaceC16080gS, c16130gX, new int[]{128, 141}, iArrA1H);
            A0w(interfaceC16080gS, c16130gX, new int[]{162, 225}, iArrA1H);
            A0e(interfaceC16080gS, c16130gX, iArrA1H);
        }
        if (i2 != 0) {
            int[] iArrA1J = A1J(interfaceC16080gS, c16130gX, new int[]{162, 223, 228});
            A0v(interfaceC16080gS, c16130gX, new int[]{113, 162, 228}, iArrA1J);
            A0l(interfaceC16080gS, c16130gX, new int[]{114, 162}, iArrA1J);
        }
        if (i4 != 0) {
            A0Z(interfaceC16080gS, c16130gX, new int[]{128, 342});
            A0c(interfaceC16080gS, c16130gX, new int[]{128, 342});
            A0a(interfaceC16080gS, c16130gX, new int[]{128, 342});
            A03(interfaceC16080gS, c16130gX);
        }
        A08(interfaceC16080gS, c16130gX, i2);
        A00();
    }

    public static void A0X(InterfaceC16080gS interfaceC16080gS, C16130gX c16130gX, int i, int i2) {
        if (12 - i2 != 0) {
            throw new IllegalArgumentException(AbstractC10760Rg.A0V("Invalid configSet: ", i2));
        }
        int i3 = i & 33;
        if (i3 != 0) {
            c16130gX.A01(interfaceC16080gS, "FbSharedPreferenceInitializer", null, null, 128, true);
            c16130gX.A01(interfaceC16080gS, "InitAuthentication", null, null, 153, true);
        }
        A06(interfaceC16080gS, c16130gX, i3);
        int i4 = i & 41;
        A09(interfaceC16080gS, c16130gX, i4);
        if (i3 != 0) {
            A0Y(interfaceC16080gS, c16130gX, new int[]{162, 223, 225, 228});
        }
        if (i3 != 0) {
            A0t(interfaceC16080gS, c16130gX, new int[]{162, 223, 225, 228}, A1G(interfaceC16080gS, c16130gX, new int[]{128, 162}));
        }
        A0L(interfaceC16080gS, c16130gX, i3);
        int i5 = i & 1;
        A0A(interfaceC16080gS, c16130gX, i5);
        A0I(interfaceC16080gS, c16130gX, i);
        if (i5 != 0) {
            int[] iArrA1F = A1F(interfaceC16080gS, c16130gX);
            A0q(interfaceC16080gS, c16130gX, new int[]{3, 328}, iArrA1F);
            A0s(interfaceC16080gS, c16130gX, new int[]{128, 162, 223, 225}, iArrA1F);
            c16130gX.A01(interfaceC16080gS, "PrivacyUiiDetectionLogger", new int[]{225}, iArrA1F, 314, true);
            A0n(interfaceC16080gS, c16130gX, new int[]{113, 114, 131, 152, 181, 198, 314, 347}, iArrA1F);
        }
        A0D(interfaceC16080gS, c16130gX, i5);
        A0F(interfaceC16080gS, c16130gX, i5);
        A0M(interfaceC16080gS, c16130gX, i3);
        if (i5 != 0) {
            A05(interfaceC16080gS, c16130gX);
        }
        if (i5 != 0) {
            A12(interfaceC16080gS, c16130gX, new int[]{212, 328}, A1I(interfaceC16080gS, c16130gX, new int[]{128}));
        }
        A07(interfaceC16080gS, c16130gX, i3);
        A0E(interfaceC16080gS, c16130gX, i5);
        if (i3 != 0) {
            A0j(interfaceC16080gS, c16130gX, new int[]{215, 225});
        }
        if (i5 != 0) {
            A0i(interfaceC16080gS, c16130gX, new int[]{225});
        }
        if (i5 != 0) {
            c16130gX.A01(interfaceC16080gS, "AnalyticsLoggerPostInitReplay", new int[]{3}, null, 4, false);
            A0o(interfaceC16080gS, c16130gX, new int[]{162, 200, 223, 225, 228}, null);
        }
        A0K(interfaceC16080gS, c16130gX, i);
        if (i3 != 0) {
            A0z(interfaceC16080gS, c16130gX, new int[]{128, 153, 162}, A1M(interfaceC16080gS, c16130gX, new int[]{225, 228}));
        }
        if (i5 != 0) {
            A0m(interfaceC16080gS, c16130gX, new int[]{128, 283}, A1K(interfaceC16080gS, c16130gX, new int[]{162, 225}));
        }
        A0C(interfaceC16080gS, c16130gX, i3);
        if (i5 != 0) {
            A0d(interfaceC16080gS, c16130gX, new int[]{MapboxConstants.ANIMATION_DURATION_SHORT, 367});
        }
        if (i3 != 0) {
            A11(interfaceC16080gS, c16130gX, new int[]{223, 225, 228}, A1C(interfaceC16080gS, c16130gX));
        }
        A0G(interfaceC16080gS, c16130gX, i4);
        A0J(interfaceC16080gS, c16130gX, i5);
        A0H(interfaceC16080gS, c16130gX, i4);
        if (i3 != 0) {
            A0u(interfaceC16080gS, c16130gX, new int[]{225}, A1E(interfaceC16080gS, c16130gX));
        }
        if (i5 != 0) {
            int[] iArrA1B = A1B(interfaceC16080gS, c16130gX);
            A0x(interfaceC16080gS, c16130gX, new int[]{3, 128}, iArrA1B);
            A0r(interfaceC16080gS, c16130gX, new int[]{200, 328, 373}, iArrA1B);
            A0f(interfaceC16080gS, c16130gX, iArrA1B);
        }
        A0B(interfaceC16080gS, c16130gX, i3);
        if (i5 != 0) {
            int[] iArrA1D = A1D(interfaceC16080gS, c16130gX);
            A0p(interfaceC16080gS, c16130gX, new int[]{MinidumpReader.MODULE_FULL_SIZE, 215}, iArrA1D);
            A0k(interfaceC16080gS, c16130gX, iArrA1D);
            A0y(interfaceC16080gS, c16130gX, new int[]{208, 342}, iArrA1D);
            A0b(interfaceC16080gS, c16130gX, iArrA1D);
            A0g(interfaceC16080gS, c16130gX, iArrA1D);
        }
        if ((i & 32) != 0) {
            A0h(interfaceC16080gS, c16130gX, new int[]{225, 228, 347});
        }
        if (i5 != 0) {
            int[] iArrA1H = A1H(interfaceC16080gS, c16130gX, new int[]{128, 225});
            A10(interfaceC16080gS, c16130gX, new int[]{128}, iArrA1H);
            A0w(interfaceC16080gS, c16130gX, new int[]{162, 225}, iArrA1H);
            A0e(interfaceC16080gS, c16130gX, iArrA1H);
        }
        if (i3 != 0) {
            int[] iArrA1J = A1J(interfaceC16080gS, c16130gX, new int[]{162, 223, 228});
            A0v(interfaceC16080gS, c16130gX, new int[]{113, 162, 228}, iArrA1J);
            A0l(interfaceC16080gS, c16130gX, new int[]{114, 162}, iArrA1J);
        }
        if (i5 != 0) {
            A0Z(interfaceC16080gS, c16130gX, new int[]{128, 342});
            A0c(interfaceC16080gS, c16130gX, new int[]{128, 342});
            A0a(interfaceC16080gS, c16130gX, new int[]{128, 342});
            A03(interfaceC16080gS, c16130gX);
        }
        A08(interfaceC16080gS, c16130gX, i3);
        C18960nH.A0O("OnApplicationInitInvoker", "Ignored missing AppInit dependency: %d:%s", 99, "ComposeRecompositionTracking");
        A17(101, "ComposeTracingInit");
        A17(116, "EagerInitFBTigon");
        A17(118, "EagerInitImagePipeline");
        A17(Integer.valueOf(AuthFragmentLogoViewGroup.LOGIN_GROUP_ANIM_DURATION_MS), "FbMCPPluginInitializer");
        A17(141, "GatekeeperStoreInitializer");
        A17(143, "GraphServiceEagerInit");
        A17(313, "PreloadWordmark");
        A17(372, "ZeroABTestStaticBootstrap");
    }

    @NeverInline
    public static void A0Y(InterfaceC16080gS interfaceC16080gS, C16130gX c16130gX, int[] iArr) {
        c16130gX.A01(interfaceC16080gS, "StartupQPLInit", iArr, null, 342, true);
    }

    @NeverInline
    public static void A0Z(InterfaceC16080gS interfaceC16080gS, C16130gX c16130gX, int[] iArr) {
        c16130gX.A01(interfaceC16080gS, "PreloadHeroManager", iArr, new int[]{197}, 299, false);
    }

    @NeverInline
    public static void A0a(InterfaceC16080gS interfaceC16080gS, C16130gX c16130gX, int[] iArr) {
        c16130gX.A01(interfaceC16080gS, "PreloadVideoTabRestart", iArr, new int[]{197}, 312, false);
    }

    public static void A0b(InterfaceC16080gS interfaceC16080gS, C16130gX c16130gX, int[] iArr) {
        c16130gX.A01(interfaceC16080gS, "RasFileInitializer", iArr, iArr, 316, false);
        c16130gX.A01(interfaceC16080gS, "RegisterFrameRateTraceListener", iArr, iArr, 317, false);
        c16130gX.A01(interfaceC16080gS, "RegisterMainLooperTracer", iArr, iArr, 318, false);
        c16130gX.A01(interfaceC16080gS, "RegisterMessengerBackgroundRestartedReceiver", iArr, iArr, 319, false);
        c16130gX.A01(interfaceC16080gS, "ReplayBroadcastReceivedDuringAppInit", new int[]{367}, iArr, 325, false);
        c16130gX.A01(interfaceC16080gS, "ScheduleLowPriWork", new int[]{367}, iArr, 330, false);
        c16130gX.A01(interfaceC16080gS, "SetupDynaBuilds", iArr, iArr, 336, false);
    }

    @NeverInline
    public static void A0c(InterfaceC16080gS interfaceC16080gS, C16130gX c16130gX, int[] iArr) {
        c16130gX.A01(interfaceC16080gS, "PreloadVideoPrivateSharing", iArr, new int[]{197}, 311, false);
    }

    public static void A0d(InterfaceC16080gS interfaceC16080gS, C16130gX c16130gX, int[] iArr) {
        c16130gX.A01(interfaceC16080gS, "FixieScheduleIdleWork", iArr, null, 136, false);
        c16130gX.A01(interfaceC16080gS, "ForegroundServiceTracker", null, null, 139, false);
        c16130gX.A01(interfaceC16080gS, "HandleAppComponentsForPreTosBuild", null, null, 144, false);
        c16130gX.A01(interfaceC16080gS, "INeedInitForBroadcastReceiverRegister", new int[]{342}, null, 145, false);
        c16130gX.A01(interfaceC16080gS, "INeedInitForEventBusRegister", null, null, 146, false);
    }

    @NeverInline
    public static void A0e(InterfaceC16080gS interfaceC16080gS, C16130gX c16130gX, int[] iArr) {
        c16130gX.A01(interfaceC16080gS, "MessengerScheduleInitMallocHooks", new int[]{225}, iArr, 218, false);
    }

    public static void A0f(InterfaceC16080gS interfaceC16080gS, C16130gX c16130gX, int[] iArr) {
        c16130gX.A01(interfaceC16080gS, "InitSystrace", iArr, iArr, 189, false);
        c16130gX.A01(interfaceC16080gS, "LanguageSwitcherCommonExInit", new int[]{130}, iArr, 195, false);
        c16130gX.A01(interfaceC16080gS, "LocationRequestDetector", new int[]{225}, iArr, 203, false);
    }

    @NeverInline
    public static void A0g(InterfaceC16080gS interfaceC16080gS, C16130gX c16130gX, int[] iArr) {
        c16130gX.A01(interfaceC16080gS, "TransientNetworkTraceEarlyInit", new int[]{342}, iArr, 351, false);
    }

    @NeverInline
    public static void A0h(InterfaceC16080gS interfaceC16080gS, C16130gX c16130gX, int[] iArr) {
        c16130gX.A01(interfaceC16080gS, "WaitForVRUIDependenciesInitializer", iArr, null, 368, false);
    }

    @NeverInline
    public static void A0i(InterfaceC16080gS interfaceC16080gS, C16130gX c16130gX, int[] iArr) {
        c16130gX.A01(interfaceC16080gS, "AnalyticsInit", iArr, null, 2, false);
    }

    @NeverInline
    public static void A0j(InterfaceC16080gS interfaceC16080gS, C16130gX c16130gX, int[] iArr) {
        c16130gX.A01(interfaceC16080gS, "MessengerMsysBootstrap", iArr, null, 217, false);
        c16130gX.A01(interfaceC16080gS, "AddProcessNameToErrorReport", null, null, 1, false);
    }

    @NeverInline
    public static void A0k(InterfaceC16080gS interfaceC16080gS, C16130gX c16130gX, int[] iArr) {
        c16130gX.A01(interfaceC16080gS, "ObjectCountJestE2EBridge", iArr, iArr, 284, false);
        c16130gX.A01(interfaceC16080gS, "OrcaFirstInstallInitializer", new int[]{128}, iArr, 286, false);
    }

    @NeverInline
    public static void A0l(InterfaceC16080gS interfaceC16080gS, C16130gX c16130gX, int[] iArr, int[] iArr2) {
        c16130gX.A01(interfaceC16080gS, "MobileConfigSessionlessLaterInit", iArr, iArr2, 229, false);
    }

    public static void A0m(InterfaceC16080gS interfaceC16080gS, C16130gX c16130gX, int[] iArr, int[] iArr2) {
        c16130gX.A01(interfaceC16080gS, "FbSharedUIQREnvironment", iArr, iArr2, 130, false);
        c16130gX.A01(interfaceC16080gS, "FixieActivityManagerHook", iArr2, iArr2, 133, false);
        c16130gX.A01(interfaceC16080gS, "FixieLimitNativeStackSize", iArr2, iArr2, 134, false);
        c16130gX.A01(interfaceC16080gS, "FixieNoSync", iArr2, iArr2, 135, false);
    }

    @NeverInline
    public static void A0n(InterfaceC16080gS interfaceC16080gS, C16130gX c16130gX, int[] iArr, int[] iArr2) {
        c16130gX.A01(interfaceC16080gS, "WaitForUIDependenciesInitializer", iArr, iArr2, 367, true);
    }

    @NeverInline
    public static void A0o(InterfaceC16080gS interfaceC16080gS, C16130gX c16130gX, int[] iArr, int[] iArr2) {
        c16130gX.A01(interfaceC16080gS, "DgwEarlySyncInitializer", iArr, iArr2, 105, false);
        c16130gX.A01(interfaceC16080gS, "DgwPlatformizedSignalingProxyInitializerAppInit", new int[]{105}, iArr2, 106, false);
    }

    @NeverInline
    public static void A0p(InterfaceC16080gS interfaceC16080gS, C16130gX c16130gX, int[] iArr, int[] iArr2) {
        c16130gX.A01(interfaceC16080gS, "MqttEarlySyncInitializerAfterAppCreate", iArr, iArr2, 232, false);
    }

    @NeverInline
    public static void A0q(InterfaceC16080gS interfaceC16080gS, C16130gX c16130gX, int[] iArr, int[] iArr2) {
        c16130gX.A01(interfaceC16080gS, "InitPushLiteSdk", iArr, iArr2, 181, true);
    }

    @NeverInline
    public static void A0r(InterfaceC16080gS interfaceC16080gS, C16130gX c16130gX, int[] iArr, int[] iArr2) {
        c16130gX.A01(interfaceC16080gS, "InitReliableMedia", iArr, iArr2, 182, false);
    }

    @NeverInline
    public static void A0s(InterfaceC16080gS interfaceC16080gS, C16130gX c16130gX, int[] iArr, int[] iArr2) {
        c16130gX.A01(interfaceC16080gS, "LithoConfiguration", iArr, iArr2, 198, true);
    }

    @NeverInline
    public static void A0t(InterfaceC16080gS interfaceC16080gS, C16130gX c16130gX, int[] iArr, int[] iArr2) {
        c16130gX.A01(interfaceC16080gS, "AnalyticsLoggerInit", iArr, iArr2, 3, true);
    }

    @NeverInline
    public static void A0u(InterfaceC16080gS interfaceC16080gS, C16130gX c16130gX, int[] iArr, int[] iArr2) {
        c16130gX.A01(interfaceC16080gS, "InitMessengerLoggers", iArr, iArr2, 174, false);
    }

    @NeverInline
    public static void A0v(InterfaceC16080gS interfaceC16080gS, C16130gX c16130gX, int[] iArr, int[] iArr2) {
        c16130gX.A01(interfaceC16080gS, "MobileConfigLaterInit", iArr, iArr2, 226, false);
    }

    @NeverInline
    public static void A0w(InterfaceC16080gS interfaceC16080gS, C16130gX c16130gX, int[] iArr, int[] iArr2) {
        c16130gX.A01(interfaceC16080gS, "LongtailVoltronAppInit", iArr, iArr2, 206, false);
    }

    @NeverInline
    public static void A0x(InterfaceC16080gS interfaceC16080gS, C16130gX c16130gX, int[] iArr, int[] iArr2) {
        c16130gX.A01(interfaceC16080gS, "ZeroLibraryInitializer", iArr, iArr2, 373, false);
    }

    @NeverInline
    public static void A0y(InterfaceC16080gS interfaceC16080gS, C16130gX c16130gX, int[] iArr, int[] iArr2) {
        c16130gX.A01(interfaceC16080gS, "ProfiloBridgeFactoryImpl", iArr, iArr2, 315, false);
    }

    @NeverInline
    public static void A0z(InterfaceC16080gS interfaceC16080gS, C16130gX c16130gX, int[] iArr, int[] iArr2) {
        c16130gX.A01(interfaceC16080gS, "ErrorReporterSecondaryInit", iArr, iArr2, 122, false);
    }

    @NeverInline
    public static void A10(InterfaceC16080gS interfaceC16080gS, C16130gX c16130gX, int[] iArr, int[] iArr2) {
        c16130gX.A01(interfaceC16080gS, "WhitehatOverlayInitializer", iArr, iArr2, 371, false);
    }

    @NeverInline
    public static void A11(InterfaceC16080gS interfaceC16080gS, C16130gX c16130gX, int[] iArr, int[] iArr2) {
        c16130gX.A01(interfaceC16080gS, "INeedInitForSharedPrefsListenerRegister", iArr, iArr2, 148, false);
    }

    @NeverInline
    public static void A12(InterfaceC16080gS interfaceC16080gS, C16130gX c16130gX, int[] iArr, int[] iArr2) {
        c16130gX.A01(interfaceC16080gS, "MessengerInboxCloseConnectionsLater", iArr, iArr2, 213, false);
    }

    /* JADX WARN: Removed duplicated region for block: B:152:0x0449  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x01ca  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x01d0  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static void A13(OnApplicationInitInvoker onApplicationInitInvoker, int i) throws Throwable {
        InterfaceC16480iN c28191Da;
        C01a[] c01aArr;
        InterfaceC056402f interfaceC056402f;
        switch (i) {
            case 215:
                if (((C19B) ((AnonymousClass199) C272118f.A01(68388)).A00.A00.get()).A00.A5y) {
                    MCPPluginsRegistryIntegration.nativePreregisterMCPPluginsRegistry((MessengerSessionlessMCPContext) C272118f.A01(16390));
                    return;
                }
                return;
            case 216:
                C272118f.A01(131466);
                InterfaceC90234Iy interfaceC90234Iy = (InterfaceC90234Iy) C273318u.A05(AppContext.A01(), 65552);
                FbUserSession fbUserSession = C19p.A07;
                FbUserSession fbUserSessionA06 = C1BN.A06(interfaceC90234Iy);
                if (((MobileConfigUnsafeContext) C1CO.A08()).Ac4(36326489792207993L) && C18N.A1X(C1CO.A08(), 36326489792601214L)) {
                    ((TS7) AbstractC29061Hl.A06(fbUserSessionA06, 131464)).A03();
                    return;
                }
                return;
            case 217:
                C28671Fs c28671Fs = (C28671Fs) C272118f.A01(68379);
                if (C272118f.A01(131141) == C02P.A0Q) {
                    InterfaceC90234Iy interfaceC90234Iy2 = (InterfaceC90234Iy) AbstractC272018e.A05(65552);
                    FbUserSession fbUserSession2 = C19p.A07;
                    FbUserSession fbUserSessionA062 = C1BN.A06(interfaceC90234Iy2);
                    MCPPluginsRegistryIntegration.nativePreregisterMCPPluginsRegistry((MessengerSessionlessMCPContext) C272118f.A01(16390));
                    Context contextA00 = FbInjector.A02 == null ? FbInjector.A00() : FbInjector.A02;
                    C24750yX.A0C(contextA00);
                    if (C16320gt.A01(contextA00).A41 || !((C4BJ) c28671Fs.A00.A00.get()).BYw()) {
                        return;
                    }
                    MessagingPerformanceLogger messagingPerformanceLogger = (MessagingPerformanceLogger) C272118f.A01(66918);
                    C0Js c0Js = (C0Js) C272118f.A01(65750);
                    long jNow = c0Js.now();
                    TimeUnit timeUnit = TimeUnit.MILLISECONDS;
                    messagingPerformanceLogger.A0r("msys_bootstrap_init_start", timeUnit, jNow);
                    try {
                        try {
                            ((C1GI) c28671Fs.A01.A00.get()).A00(fbUserSessionA062);
                        } catch (Exception e) {
                            C18960nH.A0H("MessengerAppImplInstrumentationOps", "Exception during MSYS Bootstrap", e);
                        }
                        return;
                    } finally {
                        messagingPerformanceLogger.A0r("msys_bootstrap_init_stop", timeUnit, c0Js.now());
                    }
                }
                return;
            case 218:
                C272118f.A01(16468);
                final Context contextA002 = FbInjector.A02 == null ? FbInjector.A00() : FbInjector.A02;
                C1I7 c1i7 = (C1I7) AbstractC272018e.A05(67032);
                c1i7.A03("InitMallocHooks");
                c1i7.A03 = "Other";
                c1i7.A02("ForUiThread");
                c1i7.A01 = new Runnable() { // from class: X.1I8
                    public static final String __redex_internal_original_name = "MessengerAppImplOps$$ExternalSyntheticLambda1";

                    @Override // java.lang.Runnable
                    public final void run() {
                        int i2;
                        int i3;
                        Context context = contextA002;
                        try {
                            synchronized (C48582Ca.class) {
                                C24750yX.A0G(context, 0);
                                boolean z = false;
                                boolean z2 = C056002b.A00(context).A1F;
                                if (!C48582Ca.A00 && z2 && C17360kI.A00(context, false)) {
                                    int i4 = C056002b.A00(context).A0I;
                                    int i5 = C056002b.A00(context).A0J;
                                    int i6 = C056002b.A00(context).A0L;
                                    int i7 = C056002b.A00(context).A0K;
                                    int i8 = C056002b.A00(context).A0M;
                                    boolean z3 = C056002b.A00(context).A1A;
                                    boolean z4 = C056002b.A00(context).A1B;
                                    int i9 = C056002b.A00(context).A0N;
                                    Integer num = i9 != 1 ? i9 != 2 ? i9 != 3 ? C0RG.A00 : C0RG.A0N : C0RG.A0C : C0RG.A01;
                                    int i10 = C056002b.A00(context).A0H;
                                    Integer num2 = i10 != 1 ? i10 != 2 ? C0RG.A00 : C0RG.A0C : C0RG.A01;
                                    switch (num.intValue()) {
                                        case 0:
                                            i2 = 0;
                                            break;
                                        case 1:
                                            i2 = 1;
                                            break;
                                        case 2:
                                            i2 = 2;
                                            break;
                                        default:
                                            i2 = 3;
                                            break;
                                    }
                                    switch (num2.intValue()) {
                                        case 0:
                                            i3 = 0;
                                            break;
                                        case 1:
                                            i3 = 1;
                                            break;
                                        default:
                                            i3 = 2;
                                            break;
                                    }
                                    if (NativeAllocationHooksUtil$NativeImpl.installGwpAsanNative(i4, i5, i6, i7, i8, z3, z4, i2, i3)) {
                                        C18960nH.A03(C48582Ca.class, "Successfully installed GWP-ASan allocator hooks");
                                        z = true;
                                    } else {
                                        C18960nH.A02(C48582Ca.class, "Failed to install GWP-ASan allocator hooks");
                                    }
                                    C48582Ca.A00 = z;
                                }
                            }
                        } catch (Exception | NoClassDefFoundError unused) {
                        }
                    }
                };
                ((C1IT) C272118f.A01(67028)).A03(c1i7.A01(), "None");
                return;
            case 219:
                C272118f.A01(68335);
                (FbInjector.A02 == null ? FbInjector.A00() : FbInjector.A02).setTheme(C01942._name_removed__res_0x7f1f04f9);
                return;
            case 223:
                A15((C1F8) AbstractC272018e.A08(onApplicationInitInvoker.A00, null, 65774));
                return;
            case 224:
                final C1F8 c1f8 = (C1F8) AbstractC272018e.A08(onApplicationInitInvoker.A00, null, 65774);
                ((AbstractC89874Hd) c1f8.A00.A00.get()).execute(new Runnable() { // from class: X.3Ww
                    public static final String __redex_internal_original_name = "FbMobileConfigAdminIdInit$mobileConfigAdminIdLaterInit$1";

                    @Override // java.lang.Runnable
                    public final void run() {
                        FbUserSession fbUserSessionA0K = C18P.A0K();
                        C1B0 c1b0 = (C1B0) AbstractC28271Dl.A00.A01();
                        final C1F8 c1f82 = c1f8;
                        if (C1F8.A00(fbUserSessionA0K)) {
                            c1b0.A0L();
                        }
                        C24750yX.A0F(c1b0);
                        if (c1b0.Axm().isValid()) {
                            ((AbstractC89874Hd) C273418w.A0D(c1f82.A00)).execute(C0w1.A01(new Runnable() { // from class: X.3Wx
                                public static final String __redex_internal_original_name = "FbMobileConfigAdminIdInit$schedulePostInitTasks$1";

                                @Override // java.lang.Runnable
                                public final void run() {
                                    C18P.A0v();
                                    MobileConfigUnsafeContext mobileConfigUnsafeContext = (MobileConfigUnsafeContext) C1CO.A03();
                                    mobileConfigUnsafeContext.Ac4(72339322417710136L);
                                    mobileConfigUnsafeContext.Ac4(72339322417775673L);
                                    mobileConfigUnsafeContext.Ac4(72339322417841210L);
                                    mobileConfigUnsafeContext.Ac4(72339322417906747L);
                                    mobileConfigUnsafeContext.AxI(72620797394747577L);
                                    mobileConfigUnsafeContext.AkJ(73183747348103198L);
                                    mobileConfigUnsafeContext.BGD(72902272371523644L);
                                    mobileConfigUnsafeContext.Ac4(72339326712677436L);
                                    mobileConfigUnsafeContext.Ac4(72339326712742973L);
                                    mobileConfigUnsafeContext.Ac4(72339326712808510L);
                                }
                            }, "MobileConfigAdminIdInit", 0));
                        }
                    }
                });
                return;
            case 225:
                ((FbMobileConfigAppInitRegistrar) C272118f.A01(67555)).onSessionedMobileConfigInit();
                return;
            case 226:
                ((FbMobileConfigAppInitRegistrar) C272118f.A01(67555)).onSessionedMobileConfigLaterInit();
                return;
            case 228:
                ((FbMobileConfigSessionlessAppInitRegistrar) C272118f.A01(67556)).onSessionlessMobileConfigInit();
                return;
            case 229:
                ((FbMobileConfigSessionlessAppInitRegistrar) C272118f.A01(67556)).onSessionlessMobileConfigLaterInit();
                return;
            case 232:
                C1Z8 c1z8 = (C1Z8) C272118f.A01(68405);
                C0M4 c0m4 = c1z8.A01.A00;
                Object obj = c0m4.get();
                C02P c02p = C02P.A0Q;
                if (obj == c02p) {
                    InterfaceC90234Iy interfaceC90234Iy3 = (InterfaceC90234Iy) AbstractC272018e.A05(65552);
                    FbUserSession fbUserSession3 = C19p.A07;
                    FbUserSession fbUserSessionA063 = C1BN.A06(interfaceC90234Iy3);
                    if (c0m4.get() == c02p) {
                        Context contextA003 = FbInjector.A02 == null ? FbInjector.A00() : FbInjector.A02;
                        if (contextA003 == null) {
                            C24750yX.A08();
                            throw C0RU.createAndThrow();
                        }
                        if (C16320gt.A01(contextA003).A5Z) {
                            BackgroundStartupDetector.Companion.A04(new C62542sO(fbUserSessionA063, c1z8, 2));
                            return;
                        } else {
                            C1Z8.A00(c1z8);
                            return;
                        }
                    }
                    return;
                }
                return;
            case 284:
                C272118f.A01(67649);
                return;
            case 286:
                FbSharedPreferences fbSharedPreferences = ((C1DL) AbstractC272018e.A08(onApplicationInitInvoker.A00, null, 16471)).A00;
                C28051Cd c28051Cd = C1DM.A1Z;
                if (fbSharedPreferences.AxM(c28051Cd, -1L) == -1) {
                    C48c c48cEdit = fbSharedPreferences.edit();
                    c48cEdit.CkB(c28051Cd, System.currentTimeMillis());
                    c48cEdit.commit();
                    C48c c48cEdit2 = fbSharedPreferences.edit();
                    c48cEdit2.putBoolean(C1DM.A3k, false);
                    c48cEdit2.commit();
                    return;
                }
                return;
            case 306:
                C272118f.A01(68340);
                Context contextA004 = FbInjector.A02 == null ? FbInjector.A00() : FbInjector.A02;
                C24750yX.A0C(contextA004);
                if (C16320gt.A01(contextA004).A4Z) {
                    MessengerLightSharedPreferencesCache messengerLightSharedPreferencesCache = (MessengerLightSharedPreferencesCache) C272118f.A01(68339);
                    Context contextA005 = FbInjector.A00();
                    C24750yX.A0C(contextA005);
                    C056102c c056102c = new C056102c(contextA005);
                    c056102c.A03 = true;
                    InterfaceC056402f interfaceC056402fA00 = c056102c.A00().A00("lsp_preload");
                    messengerLightSharedPreferencesCache.A00 = interfaceC056402fA00;
                    int i2 = messengerLightSharedPreferencesCache.A01.A1R;
                    if (i2 >= 0) {
                        String str = "lspPreload";
                        if (interfaceC056402fA00 != null) {
                            if (interfaceC056402fA00.getLong("creation_time", 0L) >= System.currentTimeMillis() - TimeUnit.DAYS.toMillis(i2)) {
                                Set set = messengerLightSharedPreferencesCache.A03;
                                interfaceC056402f = messengerLightSharedPreferencesCache.A00;
                                if (interfaceC056402f == null) {
                                    Set stringSet = interfaceC056402f.getStringSet("prefs", C18170lm.A00);
                                    C24750yX.A0C(stringSet);
                                    AbstractC11850Vz.A05(stringSet, set);
                                    C056902k.A0E = messengerLightSharedPreferencesCache;
                                    return;
                                }
                                str = "lspPreload";
                            } else {
                                InterfaceC056402f interfaceC056402f2 = messengerLightSharedPreferencesCache.A00;
                                if (interfaceC056402f2 != null) {
                                    C06F c06fAQD = interfaceC056402f2.AQD();
                                    c06fAQD.A06();
                                    c06fAQD.A09("creation_time", System.currentTimeMillis());
                                    c06fAQD.A0D();
                                    Set set2 = messengerLightSharedPreferencesCache.A03;
                                    interfaceC056402f = messengerLightSharedPreferencesCache.A00;
                                    if (interfaceC056402f == null) {
                                    }
                                }
                            }
                        }
                        C24750yX.A0O(str);
                    }
                    throw C0RU.createAndThrow();
                }
                return;
            case 314:
                C4JG c4jg = (C4JG) C272118f.A01(66113);
                InterfaceC90234Iy interfaceC90234Iy4 = (InterfaceC90234Iy) AbstractC272018e.A05(65552);
                FbUserSession fbUserSession4 = C19p.A07;
                C1BN.A06(interfaceC90234Iy4);
                MobileConfigUnsafeContext mobileConfigUnsafeContext = (MobileConfigUnsafeContext) C1CO.A08();
                if (mobileConfigUnsafeContext.Ac4(36323474725556463L)) {
                    C0Z3.A05 = c4jg;
                }
                if (mobileConfigUnsafeContext.Ac4(36323474725884146L)) {
                    GzN gzN = new GzN(c4jg);
                    synchronized (AbstractC070709g.class) {
                        AbstractC070709g.A00.add(gzN);
                    }
                    return;
                }
                return;
            case 315:
                C1RV c1rv = (C1RV) AbstractC272018e.A08(onApplicationInitInvoker.A00, null, 16611);
                if (C01l.A06()) {
                    C01Z.A01().A05("ProfiloBridgeFactoryImpl", "init()");
                    C01l c01lA00 = C01l.A00();
                    synchronized (c01lA00) {
                        c01lA00.A02 = c1rv;
                        final C1RY c1ry = (C1RY) c1rv.A03.get();
                        if (((MobileConfigUnsafeContext) ((InterfaceC88924Cq) c1ry.A00.get())).Ac4(36314214775791780L)) {
                            final InterfaceC12750aj interfaceC12750aj = c1ry.A04;
                            C01a c01a = new C01a(interfaceC12750aj) { // from class: X.1Ra
                                public C01a A00;
                                public final InterfaceC12750aj A01;

                                {
                                    this.A01 = interfaceC12750aj;
                                }

                                private synchronized C01a A00() {
                                    C01a c01a2;
                                    c01a2 = this.A00;
                                    if (c01a2 == null) {
                                        c01a2 = (C01a) this.A01.get();
                                        this.A00 = c01a2;
                                    }
                                    return c01a2;
                                }

                                @Override // p000X.C01a
                                public boolean ADp(TraceContext traceContext, File file) {
                                    return A00().ADp(traceContext, file);
                                }

                                @Override // p000X.C01a
                                public void Bx6() {
                                    A00().Bx6();
                                }

                                @Override // p000X.C01a
                                public void CHC() {
                                    A00().CHC();
                                }

                                @Override // p000X.C01a
                                public void CN5(TraceContext traceContext) {
                                    A00().CN5(traceContext);
                                }

                                @Override // p000X.C01a
                                public void CN6(TraceContext traceContext, int i3) {
                                    A00().CN6(traceContext, i3);
                                }

                                @Override // p000X.C01a
                                public void Can(int i3, int i4, int i5, int i6) {
                                    A00().Can(i3, i4, i5, i6);
                                }

                                @Override // p000X.C01a
                                public void Cao(TraceContext traceContext) {
                                    A00().Cao(traceContext);
                                }

                                @Override // p000X.C0NV
                                public void Cat(TraceContext traceContext, int i3) {
                                    A00().Cat(traceContext, i3);
                                }

                                @Override // p000X.C0NV
                                public void Cau(TraceContext traceContext) {
                                    A00().Cau(traceContext);
                                }

                                @Override // p000X.C0NV
                                public void Cav(TraceContext traceContext, Throwable th) {
                                    A00().Cav(traceContext, th);
                                }

                                @Override // p000X.C0NV
                                public void Caw(TraceContext traceContext) {
                                    A00().Caw(traceContext);
                                }

                                @Override // p000X.C0Kt
                                public void Ccd(File file, int i3) {
                                    A00().Ccd(file, i3);
                                }

                                @Override // p000X.C0Kt
                                public void Cck(File file) {
                                    A00().Cck(file);
                                }

                                @Override // p000X.C01a
                                public void onTraceAbort(TraceContext traceContext) {
                                    A00().onTraceAbort(traceContext);
                                }

                                @Override // p000X.C01a
                                public void onTraceStart(TraceContext traceContext) {
                                    A00().onTraceStart(traceContext);
                                }

                                @Override // p000X.C01a
                                public void onTraceStop(TraceContext traceContext) {
                                    A00().onTraceStop(traceContext);
                                }
                            };
                            final InterfaceC12750aj interfaceC12750aj2 = c1ry.A05;
                            C01a c01a2 = new C01a(interfaceC12750aj2) { // from class: X.1Ra
                                public C01a A00;
                                public final InterfaceC12750aj A01;

                                {
                                    this.A01 = interfaceC12750aj2;
                                }

                                private synchronized C01a A00() {
                                    C01a c01a22;
                                    c01a22 = this.A00;
                                    if (c01a22 == null) {
                                        c01a22 = (C01a) this.A01.get();
                                        this.A00 = c01a22;
                                    }
                                    return c01a22;
                                }

                                @Override // p000X.C01a
                                public boolean ADp(TraceContext traceContext, File file) {
                                    return A00().ADp(traceContext, file);
                                }

                                @Override // p000X.C01a
                                public void Bx6() {
                                    A00().Bx6();
                                }

                                @Override // p000X.C01a
                                public void CHC() {
                                    A00().CHC();
                                }

                                @Override // p000X.C01a
                                public void CN5(TraceContext traceContext) {
                                    A00().CN5(traceContext);
                                }

                                @Override // p000X.C01a
                                public void CN6(TraceContext traceContext, int i3) {
                                    A00().CN6(traceContext, i3);
                                }

                                @Override // p000X.C01a
                                public void Can(int i3, int i4, int i5, int i6) {
                                    A00().Can(i3, i4, i5, i6);
                                }

                                @Override // p000X.C01a
                                public void Cao(TraceContext traceContext) {
                                    A00().Cao(traceContext);
                                }

                                @Override // p000X.C0NV
                                public void Cat(TraceContext traceContext, int i3) {
                                    A00().Cat(traceContext, i3);
                                }

                                @Override // p000X.C0NV
                                public void Cau(TraceContext traceContext) {
                                    A00().Cau(traceContext);
                                }

                                @Override // p000X.C0NV
                                public void Cav(TraceContext traceContext, Throwable th) {
                                    A00().Cav(traceContext, th);
                                }

                                @Override // p000X.C0NV
                                public void Caw(TraceContext traceContext) {
                                    A00().Caw(traceContext);
                                }

                                @Override // p000X.C0Kt
                                public void Ccd(File file, int i3) {
                                    A00().Ccd(file, i3);
                                }

                                @Override // p000X.C0Kt
                                public void Cck(File file) {
                                    A00().Cck(file);
                                }

                                @Override // p000X.C01a
                                public void onTraceAbort(TraceContext traceContext) {
                                    A00().onTraceAbort(traceContext);
                                }

                                @Override // p000X.C01a
                                public void onTraceStart(TraceContext traceContext) {
                                    A00().onTraceStart(traceContext);
                                }

                                @Override // p000X.C01a
                                public void onTraceStop(TraceContext traceContext) {
                                    A00().onTraceStop(traceContext);
                                }
                            };
                            final InterfaceC12750aj interfaceC12750aj3 = c1ry.A03;
                            C01a c01a3 = new C01a(interfaceC12750aj3) { // from class: X.1Ra
                                public C01a A00;
                                public final InterfaceC12750aj A01;

                                {
                                    this.A01 = interfaceC12750aj3;
                                }

                                private synchronized C01a A00() {
                                    C01a c01a22;
                                    c01a22 = this.A00;
                                    if (c01a22 == null) {
                                        c01a22 = (C01a) this.A01.get();
                                        this.A00 = c01a22;
                                    }
                                    return c01a22;
                                }

                                @Override // p000X.C01a
                                public boolean ADp(TraceContext traceContext, File file) {
                                    return A00().ADp(traceContext, file);
                                }

                                @Override // p000X.C01a
                                public void Bx6() {
                                    A00().Bx6();
                                }

                                @Override // p000X.C01a
                                public void CHC() {
                                    A00().CHC();
                                }

                                @Override // p000X.C01a
                                public void CN5(TraceContext traceContext) {
                                    A00().CN5(traceContext);
                                }

                                @Override // p000X.C01a
                                public void CN6(TraceContext traceContext, int i3) {
                                    A00().CN6(traceContext, i3);
                                }

                                @Override // p000X.C01a
                                public void Can(int i3, int i4, int i5, int i6) {
                                    A00().Can(i3, i4, i5, i6);
                                }

                                @Override // p000X.C01a
                                public void Cao(TraceContext traceContext) {
                                    A00().Cao(traceContext);
                                }

                                @Override // p000X.C0NV
                                public void Cat(TraceContext traceContext, int i3) {
                                    A00().Cat(traceContext, i3);
                                }

                                @Override // p000X.C0NV
                                public void Cau(TraceContext traceContext) {
                                    A00().Cau(traceContext);
                                }

                                @Override // p000X.C0NV
                                public void Cav(TraceContext traceContext, Throwable th) {
                                    A00().Cav(traceContext, th);
                                }

                                @Override // p000X.C0NV
                                public void Caw(TraceContext traceContext) {
                                    A00().Caw(traceContext);
                                }

                                @Override // p000X.C0Kt
                                public void Ccd(File file, int i3) {
                                    A00().Ccd(file, i3);
                                }

                                @Override // p000X.C0Kt
                                public void Cck(File file) {
                                    A00().Cck(file);
                                }

                                @Override // p000X.C01a
                                public void onTraceAbort(TraceContext traceContext) {
                                    A00().onTraceAbort(traceContext);
                                }

                                @Override // p000X.C01a
                                public void onTraceStart(TraceContext traceContext) {
                                    A00().onTraceStart(traceContext);
                                }

                                @Override // p000X.C01a
                                public void onTraceStop(TraceContext traceContext) {
                                    A00().onTraceStop(traceContext);
                                }
                            };
                            final InterfaceC12750aj interfaceC12750aj4 = c1ry.A02;
                            c01aArr = new C01a[]{c01a, c01a2, c01a3, new C01a(interfaceC12750aj4) { // from class: X.1Ra
                                public C01a A00;
                                public final InterfaceC12750aj A01;

                                {
                                    this.A01 = interfaceC12750aj4;
                                }

                                private synchronized C01a A00() {
                                    C01a c01a22;
                                    c01a22 = this.A00;
                                    if (c01a22 == null) {
                                        c01a22 = (C01a) this.A01.get();
                                        this.A00 = c01a22;
                                    }
                                    return c01a22;
                                }

                                @Override // p000X.C01a
                                public boolean ADp(TraceContext traceContext, File file) {
                                    return A00().ADp(traceContext, file);
                                }

                                @Override // p000X.C01a
                                public void Bx6() {
                                    A00().Bx6();
                                }

                                @Override // p000X.C01a
                                public void CHC() {
                                    A00().CHC();
                                }

                                @Override // p000X.C01a
                                public void CN5(TraceContext traceContext) {
                                    A00().CN5(traceContext);
                                }

                                @Override // p000X.C01a
                                public void CN6(TraceContext traceContext, int i3) {
                                    A00().CN6(traceContext, i3);
                                }

                                @Override // p000X.C01a
                                public void Can(int i3, int i4, int i5, int i6) {
                                    A00().Can(i3, i4, i5, i6);
                                }

                                @Override // p000X.C01a
                                public void Cao(TraceContext traceContext) {
                                    A00().Cao(traceContext);
                                }

                                @Override // p000X.C0NV
                                public void Cat(TraceContext traceContext, int i3) {
                                    A00().Cat(traceContext, i3);
                                }

                                @Override // p000X.C0NV
                                public void Cau(TraceContext traceContext) {
                                    A00().Cau(traceContext);
                                }

                                @Override // p000X.C0NV
                                public void Cav(TraceContext traceContext, Throwable th) {
                                    A00().Cav(traceContext, th);
                                }

                                @Override // p000X.C0NV
                                public void Caw(TraceContext traceContext) {
                                    A00().Caw(traceContext);
                                }

                                @Override // p000X.C0Kt
                                public void Ccd(File file, int i3) {
                                    A00().Ccd(file, i3);
                                }

                                @Override // p000X.C0Kt
                                public void Cck(File file) {
                                    A00().Cck(file);
                                }

                                @Override // p000X.C01a
                                public void onTraceAbort(TraceContext traceContext) {
                                    A00().onTraceAbort(traceContext);
                                }

                                @Override // p000X.C01a
                                public void onTraceStart(TraceContext traceContext) {
                                    A00().onTraceStart(traceContext);
                                }

                                @Override // p000X.C01a
                                public void onTraceStop(TraceContext traceContext) {
                                    A00().onTraceStop(traceContext);
                                }
                            }};
                        } else {
                            final InterfaceC12750aj interfaceC12750aj5 = c1ry.A04;
                            C01a c01a4 = new C01a(interfaceC12750aj5) { // from class: X.1Ra
                                public C01a A00;
                                public final InterfaceC12750aj A01;

                                {
                                    this.A01 = interfaceC12750aj5;
                                }

                                private synchronized C01a A00() {
                                    C01a c01a22;
                                    c01a22 = this.A00;
                                    if (c01a22 == null) {
                                        c01a22 = (C01a) this.A01.get();
                                        this.A00 = c01a22;
                                    }
                                    return c01a22;
                                }

                                @Override // p000X.C01a
                                public boolean ADp(TraceContext traceContext, File file) {
                                    return A00().ADp(traceContext, file);
                                }

                                @Override // p000X.C01a
                                public void Bx6() {
                                    A00().Bx6();
                                }

                                @Override // p000X.C01a
                                public void CHC() {
                                    A00().CHC();
                                }

                                @Override // p000X.C01a
                                public void CN5(TraceContext traceContext) {
                                    A00().CN5(traceContext);
                                }

                                @Override // p000X.C01a
                                public void CN6(TraceContext traceContext, int i3) {
                                    A00().CN6(traceContext, i3);
                                }

                                @Override // p000X.C01a
                                public void Can(int i3, int i4, int i5, int i6) {
                                    A00().Can(i3, i4, i5, i6);
                                }

                                @Override // p000X.C01a
                                public void Cao(TraceContext traceContext) {
                                    A00().Cao(traceContext);
                                }

                                @Override // p000X.C0NV
                                public void Cat(TraceContext traceContext, int i3) {
                                    A00().Cat(traceContext, i3);
                                }

                                @Override // p000X.C0NV
                                public void Cau(TraceContext traceContext) {
                                    A00().Cau(traceContext);
                                }

                                @Override // p000X.C0NV
                                public void Cav(TraceContext traceContext, Throwable th) {
                                    A00().Cav(traceContext, th);
                                }

                                @Override // p000X.C0NV
                                public void Caw(TraceContext traceContext) {
                                    A00().Caw(traceContext);
                                }

                                @Override // p000X.C0Kt
                                public void Ccd(File file, int i3) {
                                    A00().Ccd(file, i3);
                                }

                                @Override // p000X.C0Kt
                                public void Cck(File file) {
                                    A00().Cck(file);
                                }

                                @Override // p000X.C01a
                                public void onTraceAbort(TraceContext traceContext) {
                                    A00().onTraceAbort(traceContext);
                                }

                                @Override // p000X.C01a
                                public void onTraceStart(TraceContext traceContext) {
                                    A00().onTraceStart(traceContext);
                                }

                                @Override // p000X.C01a
                                public void onTraceStop(TraceContext traceContext) {
                                    A00().onTraceStop(traceContext);
                                }
                            };
                            final InterfaceC12750aj interfaceC12750aj6 = c1ry.A05;
                            C01a c01a5 = new C01a(interfaceC12750aj6) { // from class: X.1Ra
                                public C01a A00;
                                public final InterfaceC12750aj A01;

                                {
                                    this.A01 = interfaceC12750aj6;
                                }

                                private synchronized C01a A00() {
                                    C01a c01a22;
                                    c01a22 = this.A00;
                                    if (c01a22 == null) {
                                        c01a22 = (C01a) this.A01.get();
                                        this.A00 = c01a22;
                                    }
                                    return c01a22;
                                }

                                @Override // p000X.C01a
                                public boolean ADp(TraceContext traceContext, File file) {
                                    return A00().ADp(traceContext, file);
                                }

                                @Override // p000X.C01a
                                public void Bx6() {
                                    A00().Bx6();
                                }

                                @Override // p000X.C01a
                                public void CHC() {
                                    A00().CHC();
                                }

                                @Override // p000X.C01a
                                public void CN5(TraceContext traceContext) {
                                    A00().CN5(traceContext);
                                }

                                @Override // p000X.C01a
                                public void CN6(TraceContext traceContext, int i3) {
                                    A00().CN6(traceContext, i3);
                                }

                                @Override // p000X.C01a
                                public void Can(int i3, int i4, int i5, int i6) {
                                    A00().Can(i3, i4, i5, i6);
                                }

                                @Override // p000X.C01a
                                public void Cao(TraceContext traceContext) {
                                    A00().Cao(traceContext);
                                }

                                @Override // p000X.C0NV
                                public void Cat(TraceContext traceContext, int i3) {
                                    A00().Cat(traceContext, i3);
                                }

                                @Override // p000X.C0NV
                                public void Cau(TraceContext traceContext) {
                                    A00().Cau(traceContext);
                                }

                                @Override // p000X.C0NV
                                public void Cav(TraceContext traceContext, Throwable th) {
                                    A00().Cav(traceContext, th);
                                }

                                @Override // p000X.C0NV
                                public void Caw(TraceContext traceContext) {
                                    A00().Caw(traceContext);
                                }

                                @Override // p000X.C0Kt
                                public void Ccd(File file, int i3) {
                                    A00().Ccd(file, i3);
                                }

                                @Override // p000X.C0Kt
                                public void Cck(File file) {
                                    A00().Cck(file);
                                }

                                @Override // p000X.C01a
                                public void onTraceAbort(TraceContext traceContext) {
                                    A00().onTraceAbort(traceContext);
                                }

                                @Override // p000X.C01a
                                public void onTraceStart(TraceContext traceContext) {
                                    A00().onTraceStart(traceContext);
                                }

                                @Override // p000X.C01a
                                public void onTraceStop(TraceContext traceContext) {
                                    A00().onTraceStop(traceContext);
                                }
                            };
                            final InterfaceC12750aj interfaceC12750aj7 = c1ry.A02;
                            c01aArr = new C01a[]{c01a4, c01a5, new C01a(interfaceC12750aj7) { // from class: X.1Ra
                                public C01a A00;
                                public final InterfaceC12750aj A01;

                                {
                                    this.A01 = interfaceC12750aj7;
                                }

                                private synchronized C01a A00() {
                                    C01a c01a22;
                                    c01a22 = this.A00;
                                    if (c01a22 == null) {
                                        c01a22 = (C01a) this.A01.get();
                                        this.A00 = c01a22;
                                    }
                                    return c01a22;
                                }

                                @Override // p000X.C01a
                                public boolean ADp(TraceContext traceContext, File file) {
                                    return A00().ADp(traceContext, file);
                                }

                                @Override // p000X.C01a
                                public void Bx6() {
                                    A00().Bx6();
                                }

                                @Override // p000X.C01a
                                public void CHC() {
                                    A00().CHC();
                                }

                                @Override // p000X.C01a
                                public void CN5(TraceContext traceContext) {
                                    A00().CN5(traceContext);
                                }

                                @Override // p000X.C01a
                                public void CN6(TraceContext traceContext, int i3) {
                                    A00().CN6(traceContext, i3);
                                }

                                @Override // p000X.C01a
                                public void Can(int i3, int i4, int i5, int i6) {
                                    A00().Can(i3, i4, i5, i6);
                                }

                                @Override // p000X.C01a
                                public void Cao(TraceContext traceContext) {
                                    A00().Cao(traceContext);
                                }

                                @Override // p000X.C0NV
                                public void Cat(TraceContext traceContext, int i3) {
                                    A00().Cat(traceContext, i3);
                                }

                                @Override // p000X.C0NV
                                public void Cau(TraceContext traceContext) {
                                    A00().Cau(traceContext);
                                }

                                @Override // p000X.C0NV
                                public void Cav(TraceContext traceContext, Throwable th) {
                                    A00().Cav(traceContext, th);
                                }

                                @Override // p000X.C0NV
                                public void Caw(TraceContext traceContext) {
                                    A00().Caw(traceContext);
                                }

                                @Override // p000X.C0Kt
                                public void Ccd(File file, int i3) {
                                    A00().Ccd(file, i3);
                                }

                                @Override // p000X.C0Kt
                                public void Cck(File file) {
                                    A00().Cck(file);
                                }

                                @Override // p000X.C01a
                                public void onTraceAbort(TraceContext traceContext) {
                                    A00().onTraceAbort(traceContext);
                                }

                                @Override // p000X.C01a
                                public void onTraceStart(TraceContext traceContext) {
                                    A00().onTraceStart(traceContext);
                                }

                                @Override // p000X.C01a
                                public void onTraceStop(TraceContext traceContext) {
                                    A00().onTraceStop(traceContext);
                                }
                            }};
                        }
                        int length = c01aArr.length;
                        int i3 = 0;
                        do {
                            c01lA00.A07.A00.add(c01aArr[i3]);
                            i3++;
                        } while (i3 < length);
                    }
                    if (!AbstractC055901z.A08()) {
                        C82153rZ c82153rZ = (C82153rZ) C272118f.A01(32866);
                        C01Z.A01().A05("ProfiloBridgeFactoryImpl", "Getting fresh config from MC and retrying");
                        c82153rZ.A01();
                    }
                    Context context = (Context) c1rv.A01.get();
                    c1rv.A02.get();
                    AbstractC064706g.A00(context, String.format("com.facebook.permission.%s.FB_APP_COMMUNICATION", "PROD".toLowerCase()), true);
                    c01lA00.A08();
                    return;
                }
                return;
            case 316:
                AbstractC272018e.A08(onApplicationInitInvoker.A00, null, 65830);
                Context contextA006 = FbInjector.A02 == null ? FbInjector.A00() : FbInjector.A02;
                C24750yX.A0C(contextA006);
                String str2 = C16320gt.A01(contextA006).A31;
                if (str2 == null) {
                    C16390h0.A00(str2);
                    throw C0RU.createAndThrow();
                }
                if (str2.length() > 0) {
                    C1DY.A00 = str2;
                    return;
                }
                return;
            case 317:
                AbstractC272018e.A08(onApplicationInitInvoker.A00, null, 68412);
                c28191Da = new C28191Da();
                long j = Systrace.A00;
                AbstractC23620vY.A01(c28191Da);
                return;
            case 318:
                AbstractC272018e.A08(onApplicationInitInvoker.A00, null, 68474);
                final C1Df c1Df = (C1Df) C272118f.A01(163842);
                C24750yX.A0G(c1Df, 0);
                c28191Da = new InterfaceC16480iN() { // from class: X.1Dg
                    public C3B9 A00;

                    @Override // p000X.InterfaceC16480iN
                    public synchronized void Car() {
                        if (Systrace.A0F(OdexSchemeArtXdex.STATE_PGO_NEEDED)) {
                            Cas();
                            C3B9 c3b9 = (C3B9) C272118f.A01(163920);
                            this.A00 = c3b9;
                            if (c3b9 != null) {
                                synchronized (c3b9) {
                                    if (!c3b9.A00 && Systrace.A0F(OdexSchemeArtXdex.STATE_PGO_NEEDED)) {
                                        c3b9.A01 = false;
                                        C676935e c676935e = (C676935e) c3b9;
                                        c676935e.A01.A00(c676935e.A00);
                                        c3b9.A00 = true;
                                    }
                                }
                            }
                        }
                    }

                    @Override // p000X.InterfaceC16480iN
                    public synchronized void Cas() {
                        C3B9 c3b9 = this.A00;
                        if (c3b9 != null) {
                            synchronized (c3b9) {
                                if (c3b9.A00) {
                                    if (c3b9.A01) {
                                        C0CT.A00(OdexSchemeArtXdex.STATE_PGO_NEEDED, -274685169);
                                    }
                                    C676935e c676935e = (C676935e) c3b9;
                                    c676935e.A01.A01(c676935e.A00);
                                    c3b9.A00 = false;
                                }
                            }
                        }
                        this.A00 = null;
                    }
                };
                long j2 = Systrace.A00;
                AbstractC23620vY.A01(c28191Da);
                return;
            case 319:
                C272118f.A01(16468);
                InterfaceC90234Iy interfaceC90234Iy5 = (InterfaceC90234Iy) AbstractC272018e.A08(FbInjector.A00(), null, 65552);
                FbUserSession fbUserSession5 = C19p.A07;
                C63292tg c63292tg = new C63292tg(C1BN.A06(interfaceC90234Iy5), 1);
                C1Dq c1Dq = new C1Dq((C4DX) ((C49Y) C28231Dh.A01(FbInjector.A00(), 65619)));
                c1Dq.A05(c63292tg, "background_started");
                c1Dq.A02().Cm1();
                return;
            case 325:
                C272118f.A01(16468);
                Context contextA007 = FbInjector.A02 == null ? FbInjector.A00() : FbInjector.A02;
                C24750yX.A0G(contextA007, 0);
                LinkedList linkedList = AppInitReplayBroadcastReceiver.A01;
                synchronized (linkedList) {
                    while (!linkedList.isEmpty()) {
                        C18960nH.A0F("AppInitBroadcast", "Processing broadcast during app init");
                        Intent intent = (Intent) linkedList.pop();
                        if (intent == null) {
                            DirectReports.A03(null, null, null, "", "replay_broadcast_with_null_intent", "Check logcat output to see what receivers we were attempting to replay to", null);
                        } else {
                            C18960nH.A0F("AppInitBroadcast", "Replaying inline");
                            String action = intent.getAction();
                            if (action != null && action.startsWith("android.")) {
                                intent.setAction(new C03L("android\\.").A02(action, "com.facebook.android."));
                            }
                            contextA007.sendBroadcast(intent);
                        }
                        C19510oB.A06(AbstractC19630oQ.A54, "true");
                    }
                }
                return;
            default:
                A14(onApplicationInitInvoker, i);
                return;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:102:0x04ff  */
    /* JADX WARN: Removed duplicated region for block: B:105:0x055f  */
    /* JADX WARN: Removed duplicated region for block: B:108:0x057f  */
    /* JADX WARN: Removed duplicated region for block: B:114:0x05f0  */
    /* JADX WARN: Removed duplicated region for block: B:117:0x0615  */
    /* JADX WARN: Removed duplicated region for block: B:122:0x06f1  */
    /* JADX WARN: Removed duplicated region for block: B:154:0x07cc  */
    /* JADX WARN: Removed duplicated region for block: B:177:0x0811  */
    /* JADX WARN: Removed duplicated region for block: B:280:0x070c A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:77:0x045e  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x047c  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x0484  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x048f  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x04e7 A[LOOP:0: B:97:0x04e1->B:99:0x04e7, LOOP_END] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static void A14(OnApplicationInitInvoker onApplicationInitInvoker, int i) throws Throwable {
        boolean z;
        ReentrantLock reentrantLock;
        C31561Vj c31561Vj;
        Integer num;
        final C31601Vo c31601Vo;
        C1GH c1gh;
        String str;
        String str2;
        switch (i) {
            case 328:
                C28101Ck c28101Ck = (C28101Ck) C272118f.A01(16468);
                Context contextA00 = FbInjector.A00();
                contextA00.getApplicationContext();
                c28101Ck.A00 = AbstractC18730mj.A00();
                Object objA01 = C272118f.A01(67821);
                InterfaceC90234Iy interfaceC90234Iy = (InterfaceC90234Iy) AbstractC272018e.A05(65552);
                FbUserSession fbUserSession = C19p.A07;
                FbUserSession fbUserSessionA06 = C1BN.A06(interfaceC90234Iy);
                C24620yF c24620yF = BackgroundStartupDetector.Companion;
                c24620yF.A04(new C62542sO(fbUserSessionA06, objA01, 0));
                C1ON.A00().Cjl(new OnColdStart(c28101Ck.A00));
                final MessagingPerformanceLogger messagingPerformanceLogger = (MessagingPerformanceLogger) C272118f.A01(66918);
                final FbUserSession fbUserSessionA062 = C1BN.A06((InterfaceC90234Iy) AbstractC272018e.A08(FbInjector.A00(), null, 65552));
                long j = c28101Ck.A00;
                C14370dU c14370dU = AbstractC14450dc.A00;
                String strA00 = null;
                AbstractC14450dc.A00 = null;
                C24750yX.A0G(fbUserSessionA062, 0);
                messagingPerformanceLogger.A01 = j;
                StartupStateMachine startupStateMachineA08 = MessagingPerformanceLogger.A08(messagingPerformanceLogger);
                synchronized (startupStateMachineA08) {
                    startupStateMachineA08.A00 = 3;
                }
                QuickPerformanceLogger quickPerformanceLoggerA09 = MessagingPerformanceLogger.A09(messagingPerformanceLogger);
                TimeUnit timeUnit = TimeUnit.MILLISECONDS;
                quickPerformanceLoggerA09.markerStart(5537534, 0, j, timeUnit);
                long jNow = MessagingPerformanceLogger.A02(messagingPerformanceLogger).now();
                MessagingPerformanceLogger.A09(messagingPerformanceLogger).markerStartForLegacy(5505027, j, timeUnit, c14370dU);
                MessagingPerformanceLogger.A09(messagingPerformanceLogger).markerAnnotate(5537534, "cold_start_marker_start_duration", MessagingPerformanceLogger.A02(messagingPerformanceLogger).now() - jNow);
                MessagingPerformanceLogger.A09(messagingPerformanceLogger).markerPoint(5537534, "on_cold_start");
                MessagingPerformanceLogger.A09(messagingPerformanceLogger).markerPoint(5505027, "on_cold_start");
                MessagingPerformanceLogger.A09(messagingPerformanceLogger).markerStart(5505203, 0, j, timeUnit);
                ((ScheduledExecutorService) messagingPerformanceLogger.A0N.A00.get()).schedule(new Runnable() { // from class: X.1UA
                    public static final String __redex_internal_original_name = "MessagingPerformanceLogger$startMqttInitMarker$1";

                    @Override // java.lang.Runnable
                    public final void run() {
                        MessagingPerformanceLogger messagingPerformanceLogger2 = messagingPerformanceLogger;
                        if (MessagingPerformanceLogger.A09(messagingPerformanceLogger2).isMarkerOn(5505203)) {
                            MessagingPerformanceLogger.A09(messagingPerformanceLogger2).endAllInstancesOfMarker(5505203, (short) 113);
                        }
                    }
                }, 120L, TimeUnit.SECONDS);
                MessagingPerformanceLogger.A09(messagingPerformanceLogger).markerStart(5505190, 0, j, timeUnit);
                MessagingPerformanceLogger.A01(messagingPerformanceLogger).A04(5505027);
                MessagingPerformanceLogger.A0G(messagingPerformanceLogger);
                ((C1SK) messagingPerformanceLogger.A0B.A00.get()).A00(messagingPerformanceLogger.A0O);
                if (StartTimeBlockedRecorder.sTotalCrashesUploaded > 0) {
                    MessagingPerformanceLogger.A09(messagingPerformanceLogger).markerAnnotate(5505027, "crash_upload_blocking_time", StartTimeBlockedRecorder.sDurationStartupBlocked);
                    MessagingPerformanceLogger.A09(messagingPerformanceLogger).markerAnnotate(5505027, "crash_upload_count", StartTimeBlockedRecorder.sTotalCrashesUploaded);
                }
                messagingPerformanceLogger.A0b = AbstractC055801y.A01(5505027);
                MessagingPerformanceLogger.A09(messagingPerformanceLogger).markerAnnotate(5505027, "threads_number_on_start", AbstractC14420dZ.A00());
                messagingPerformanceLogger.A0d = true;
                Context contextA002 = FbInjector.A02 == null ? FbInjector.A00() : FbInjector.A02;
                C24750yX.A0C(contextA002);
                MessagingPerformanceLogger.A09(messagingPerformanceLogger).markerAnnotate(5505027, "is_background_restricted", ((ActivityManager) C28231Dh.A01(contextA002, 131196)).isBackgroundRestricted());
                MobileConfigUnsafeContext mobileConfigUnsafeContext = (MobileConfigUnsafeContext) C1CO.A08();
                MessagingPerformanceLogger.A09(messagingPerformanceLogger).markerAnnotate(5505027, "inbox_subtabs_enabled", mobileConfigUnsafeContext.Ac4(36320257794654340L));
                MessagingPerformanceLogger.A09(messagingPerformanceLogger).markerAnnotate(5505027, "applock_enabled", ((C1UO) messagingPerformanceLogger.A0D.A00.get()).A01());
                if (mobileConfigUnsafeContext.Ac4(2342167415946761767L)) {
                    Context contextA003 = FbInjector.A02 == null ? FbInjector.A00() : FbInjector.A02;
                    QuickPerformanceLogger quickPerformanceLoggerA092 = MessagingPerformanceLogger.A09(messagingPerformanceLogger);
                    String packageName = contextA003.getPackageName();
                    C24750yX.A0C(packageName);
                    File file = new File(AbstractC10760Rg.A0k("/data/local/tmp/build_metadata/", packageName, "/build_uuid.txt"));
                    if (file.exists()) {
                        BufferedReader bufferedReaderA0E = AnonymousClass001.A0E(file);
                        try {
                            strA00 = AnonymousClass063.A00(bufferedReaderA0E);
                            bufferedReaderA0E.close();
                        } catch (Throwable th) {
                            try {
                                throw th;
                            } catch (Throwable th2) {
                                C0GM.A00(bufferedReaderA0E, th);
                                throw th2;
                            }
                        }
                    }
                    quickPerformanceLoggerA092.markerAnnotate(5505027, "build_uuid", strA00);
                }
                final C1P0 c1p0 = (C1P0) C272118f.A01(67814);
                long j2 = c28101Ck.A00;
                c1p0.A0J.clear();
                boolean zA0F = ((C30341Nf) c1p0.A0E.A00.get()).A0F(fbUserSessionA062);
                MobileConfigUnsafeContext mobileConfigUnsafeContext2 = (MobileConfigUnsafeContext) C1CO.A08();
                boolean zAc4 = mobileConfigUnsafeContext2.Ac4(36313660727041576L);
                boolean zAc42 = mobileConfigUnsafeContext2.Ac4(36313660726648359L);
                boolean zAc43 = mobileConfigUnsafeContext2.Ac4(36313660726648359L);
                boolean zAc44 = mobileConfigUnsafeContext2.Ac4(36323938585695163L);
                c1p0.A02 = mobileConfigUnsafeContext2.Ac4(36322993689611945L);
                c1p0.A09(544416960);
                c1p0.A0A.A00.get();
                ExecutionLogger.activeFlowMarkerStart(544416960);
                ((C1VI) c1p0.A0B.A00.get()).A00(c1p0.A0F);
                c1p0.A0E(c1p0.A0H, j2);
                ((C29321Iv) c1p0.A09.A00.get()).A04(544416960);
                QuickPerformanceLogger quickPerformanceLoggerA04 = AbstractC63092tJ.A04(c1p0);
                Integer num2 = ((AbstractC63092tJ) c1p0).A02;
                if (num2 == null) {
                    throw AnonymousClass001.A0O();
                }
                MarkerEditor markerEditorWithMarker = quickPerformanceLoggerA04.withMarker(num2.intValue());
                markerEditorWithMarker.point("on_cold_start");
                markerEditorWithMarker.annotate("dolphin_enabled", true);
                markerEditorWithMarker.annotate("dolphin_expectation_mpl", true);
                markerEditorWithMarker.annotate("armadillo_enabled", zA0F);
                markerEditorWithMarker.annotate("armadillo_expectation_mpl", zAc42);
                markerEditorWithMarker.annotate("contact_list_query_enabled", true);
                markerEditorWithMarker.annotate("echoeb_expectation_mpl", false);
                markerEditorWithMarker.annotate("threads_number_on_start", AbstractC14420dZ.A00());
                markerEditorWithMarker.annotate("armadillo_m3", zAc43);
                markerEditorWithMarker.annotate("cm_has_joined_chats", zAc44);
                C08600Gd c08600Gd = C08600Gd.A00;
                markerEditorWithMarker.annotate("first_component_name", c08600Gd.A09);
                markerEditorWithMarker.annotate("first_component_type", c08600Gd.A0A);
                markerEditorWithMarker.annotate("first_intent_action", c08600Gd.A0B);
                markerEditorWithMarker.annotate("start_reason", c08600Gd.A0C);
                c1p0.A0D.A00.get();
                markerEditorWithMarker.annotate("slimsys", true);
                C0M4 c0m4 = c1p0.A06.A00;
                c0m4.get();
                try {
                    if (!C1GO.A04()) {
                        c0m4.get();
                        str2 = C1GO.A05() ? "first_run_on_upgrade" : "first_run_on_install";
                        markerEditorWithMarker.annotate("is_background_restricted", ((ActivityManager) c1p0.A03.A00.get()).isBackgroundRestricted());
                        markerEditorWithMarker.markerEditingCompleted();
                        if (zAc42) {
                            c1p0.A0Q("thread_list", HucClient.DEFAULT_CONNECT_TIMEOUT_MILLISECONDS, 1L);
                        }
                        c1p0.A0Q("thread_list", 1, System.currentTimeMillis() - SystemClock.elapsedRealtime());
                        if (mobileConfigUnsafeContext2.Ac4(36318827571067517L)) {
                            c1p0.A06();
                        }
                        c1p0.A0M("thread_list");
                        if (zAc4) {
                            c1p0.A0Z(true);
                        }
                        if (c1p0.A0b()) {
                            Integer num3 = ((AbstractC63092tJ) c1p0).A02;
                            if (num3 == null) {
                                throw AnonymousClass001.A0P("Required value was null.");
                            }
                            int iIntValue = num3.intValue();
                            Integer num4 = ((AbstractC63092tJ) c1p0).A01;
                            if (num4 == null) {
                                throw AnonymousClass001.A0P("Required value was null.");
                            }
                            MPLTracker.trackQuery(iIntValue, num4.intValue(), "contact_list");
                        }
                        c1p0.A0M("contact_list");
                        c1p0.A0B(16);
                        c1p0.A0B(EncryptedBlob.ENCRYPTED_DEK_LENGTH_VERSION1);
                        c1p0.A0B(95);
                        c1p0.A0B(2);
                        c1p0.A0B(6);
                        reentrantLock = c1p0.A0K;
                        reentrantLock.lock();
                        List list = c1p0.A0I;
                        List<PRELoggingEvent> listA0m = AbstractC12100Xa.A0m(list);
                        list.clear();
                        reentrantLock.unlock();
                        for (PRELoggingEvent pRELoggingEvent : listA0m) {
                            C1P0.A02(c1p0, Long.valueOf(pRELoggingEvent.A00), pRELoggingEvent.A01, pRELoggingEvent.A02);
                        }
                        if (c1p0.A02) {
                            ((C1SL) c1p0.A08.A00.get()).A03(((FbUserSessionImpl) fbUserSessionA062).A00, 544416960, 0);
                        }
                        ((C1SK) c1p0.A04.A00.get()).A00(c1p0.A0G);
                        c24620yF.A04(new C1VW(new InterfaceC75763da() { // from class: X.1VV
                            @Override // p000X.InterfaceC75763da
                            public final void Bw8(int i2, boolean z2, boolean z3) {
                                C1P0 c1p02 = c1p0;
                                c1p02.A0P("bsdColdStartMode", i2);
                                c1p02.A0X("bsdIsBackground", BackgroundStartupDetector.Companion.A07());
                                if (z2 || z3) {
                                    return;
                                }
                                c1p02.A0F("ui_idle_bg");
                            }
                        }));
                        final C31551Vi c31551Vi = (C31551Vi) C272118f.A01(67599);
                        long j3 = c28101Ck.A00;
                        c31551Vi.A05.A00.get();
                        c31551Vi.A09(114427258);
                        c31561Vj = (C31561Vj) C1C7.A01(null, null, fbUserSessionA062, 68514);
                        C24750yX.A0G(C0RG.A00, 0);
                        if (!c31561Vj.A04) {
                            c31561Vj.A04 = true;
                            c31561Vj.A03 = false;
                            AbstractC272018e.A05(66146);
                            C31561Vj.A00(c31561Vj);
                        }
                        c31551Vi.A0E(new C63142tO(fbUserSessionA062, c31551Vi, 2), j3);
                        QuickPerformanceLogger quickPerformanceLoggerA042 = AbstractC63092tJ.A04(c31551Vi);
                        num = ((AbstractC63092tJ) c31551Vi).A02;
                        if (num != null) {
                            throw AnonymousClass001.A0O();
                        }
                        MarkerEditor markerEditorWithMarker2 = quickPerformanceLoggerA042.withMarker(num.intValue());
                        markerEditorWithMarker2.point("on_cold_start");
                        markerEditorWithMarker2.annotate("dolphin_enabled", true);
                        markerEditorWithMarker2.annotate("dolphin_expectation_mpl", true);
                        markerEditorWithMarker2.annotate("threads_number_on_start", AbstractC14420dZ.A00());
                        markerEditorWithMarker2.annotate("bsdColdStartMode", BackgroundStartupDetector._coldStartMode);
                        markerEditorWithMarker2.annotate("bsdIsBackground", c24620yF.A07());
                        C0M4 c0m42 = c31551Vi.A04.A00;
                        c0m42.get();
                        if (!C1GO.A04()) {
                            c0m42.get();
                            str = C1GO.A05() ? "first_run_on_upgrade" : "first_run_on_install";
                            markerEditorWithMarker2.annotate("is_background_restricted", ((ActivityManager) c31551Vi.A03.A00.get()).isBackgroundRestricted());
                            markerEditorWithMarker2.markerEditingCompleted();
                            c31551Vi.A0Q("thread_list", 1, System.currentTimeMillis() - SystemClock.elapsedRealtime());
                            if (((MobileConfigUnsafeContext) C1CO.A08()).Ac4(36320734536483591L)) {
                                c31551Vi.A06();
                            }
                            c24620yF.A04(new C0KI() { // from class: X.1Vn
                                @Override // p000X.C0KI
                                public final void Bw7(int i2, boolean z2) {
                                    if (z2) {
                                        return;
                                    }
                                    C31551Vi c31551Vi2 = c31551Vi;
                                    if (((MobileConfigUnsafeContext) C1CO.A08()).Ac4(36320734536090370L)) {
                                        c31551Vi2.A0F("ui_idle_bg");
                                    } else {
                                        c31551Vi2.A0G("ui_idle_bg");
                                    }
                                }
                            });
                            c31551Vi.A07.A00(c31551Vi.A06);
                            c31601Vo = (C31601Vo) C272118f.A01(67199);
                            long j4 = c28101Ck.A00;
                            if (c31601Vo.A0c(fbUserSessionA062)) {
                                boolean zA0F2 = ((C30341Nf) c31601Vo.A06.A00.get()).A0F(fbUserSessionA062);
                                boolean zAc45 = ((MobileConfigUnsafeContext) C1CO.A08()).Ac4(36323938585695163L);
                                c31601Vo.A09(544413868);
                                c31601Vo.A0E(new C62192rp(c31601Vo, 3), j4);
                                QuickPerformanceLogger quickPerformanceLoggerA043 = AbstractC63092tJ.A04(c31601Vo);
                                Integer num5 = ((AbstractC63092tJ) c31601Vo).A02;
                                if (num5 == null) {
                                    throw AnonymousClass001.A0O();
                                }
                                MarkerEditor markerEditorWithMarker3 = quickPerformanceLoggerA043.withMarker(num5.intValue());
                                markerEditorWithMarker3.point("on_cold_start");
                                markerEditorWithMarker3.annotate("armadillo_enabled", zA0F2);
                                markerEditorWithMarker3.annotate("applock_enabled", ((C1UO) c31601Vo.A04.A00.get()).A01());
                                markerEditorWithMarker3.annotate("bsdColdStartMode", BackgroundStartupDetector._coldStartMode);
                                markerEditorWithMarker3.annotate("bsdIsBackground", c24620yF.A07());
                                markerEditorWithMarker3.annotate("cm_has_joined_chats", zAc45);
                                markerEditorWithMarker3.markerEditingCompleted();
                                c31601Vo.A0Q("thread_view", 1, System.currentTimeMillis() - SystemClock.elapsedRealtime());
                                c31601Vo.A0Q("thread_view", EncryptedBlob.ENCRYPTED_DEK_LENGTH_VERSION1, System.currentTimeMillis() - SystemClock.elapsedRealtime());
                                ((C29321Iv) c31601Vo.A05.A00.get()).A04(544413868);
                                c24620yF.A04(new C1VW(new InterfaceC75763da() { // from class: X.1Vp
                                    @Override // p000X.InterfaceC75763da
                                    public final void Bw8(int i2, boolean z2, boolean z3) {
                                        if (z2 || z3) {
                                            return;
                                        }
                                        c31601Vo.A0F("ui_idle_bg");
                                    }
                                }));
                                ((C1SK) c31601Vo.A02.A00.get()).A00(c31601Vo.A07);
                            }
                            ((C31621Vq) C272118f.A01(67600)).A01.A00.get();
                            C1RX c1rx = (C1RX) C272118f.A01(67818);
                            long j5 = c28101Ck.A00;
                            if (!((MobileConfigUnsafeContext) C1CO.A08()).Ac4(36323702359544388L)) {
                                C1RX.A00(fbUserSessionA062, c1rx, j5);
                            }
                            c1gh = (C1GH) C272118f.A01(66916);
                            synchronized (c1gh) {
                                c1gh.A00 = true;
                                C0SJ c0sj = c1gh.A02;
                                int size = c0sj.size();
                                for (int i2 = 0; i2 < size; i2++) {
                                    String str3 = (String) c0sj.A04(i2);
                                    Pair pair = (Pair) c0sj.A06(i2);
                                    if (pair != null) {
                                        ((C19p) C272118f.A01(66011)).A02();
                                        MessagingPerformanceLogger messagingPerformanceLogger2 = (MessagingPerformanceLogger) c1gh.A03.A00.get();
                                        Object obj = pair.first;
                                        C24750yX.A0B(obj);
                                        long jLongValue = ((Number) obj).longValue();
                                        Object obj2 = pair.second;
                                        C24750yX.A0B(obj2);
                                        messagingPerformanceLogger2.A0r(str3, (TimeUnit) obj2, jLongValue);
                                    }
                                }
                                c0sj.clear();
                                C0SJ c0sj2 = c1gh.A01;
                                int size2 = c0sj2.size();
                                for (int i3 = 0; i3 < size2; i3++) {
                                    String str4 = (String) c0sj2.A04(i3);
                                    Object objA06 = c0sj2.A06(i3);
                                    if (objA06 == null) {
                                        throw AnonymousClass001.A0O();
                                    }
                                    ((MessagingPerformanceLogger) C273418w.A0D(c1gh.A03)).A0n(str4, (String) objA06);
                                }
                                c0sj2.clear();
                            }
                            C31931Xg c31931Xg = (C31931Xg) AbstractC272018e.A05(67933);
                            long j6 = c28101Ck.A00;
                            if (((MobileConfigUnsafeContext) C1CO.A08()).Ac4(36320038751322036L)) {
                                C31931Xg.A00(c31931Xg).markerStart(91361775, 0, j6, TimeUnit.MILLISECONDS);
                            }
                            ((C31941Xh) C1C7.A04(fbUserSessionA062, 67406)).A05(contextA00, Long.valueOf(c28101Ck.A00));
                            return;
                        }
                        markerEditorWithMarker2.annotate("app_run_state", str);
                        markerEditorWithMarker2.annotate("is_background_restricted", ((ActivityManager) c31551Vi.A03.A00.get()).isBackgroundRestricted());
                        markerEditorWithMarker2.markerEditingCompleted();
                        c31551Vi.A0Q("thread_list", 1, System.currentTimeMillis() - SystemClock.elapsedRealtime());
                        if (((MobileConfigUnsafeContext) C1CO.A08()).Ac4(36320734536483591L)) {
                        }
                        c24620yF.A04(new C0KI() { // from class: X.1Vn
                            @Override // p000X.C0KI
                            public final void Bw7(int i22, boolean z2) {
                                if (z2) {
                                    return;
                                }
                                C31551Vi c31551Vi2 = c31551Vi;
                                if (((MobileConfigUnsafeContext) C1CO.A08()).Ac4(36320734536090370L)) {
                                    c31551Vi2.A0F("ui_idle_bg");
                                } else {
                                    c31551Vi2.A0G("ui_idle_bg");
                                }
                            }
                        });
                        c31551Vi.A07.A00(c31551Vi.A06);
                        c31601Vo = (C31601Vo) C272118f.A01(67199);
                        long j42 = c28101Ck.A00;
                        if (c31601Vo.A0c(fbUserSessionA062)) {
                        }
                        ((C31621Vq) C272118f.A01(67600)).A01.A00.get();
                        C1RX c1rx2 = (C1RX) C272118f.A01(67818);
                        long j52 = c28101Ck.A00;
                        if (!((MobileConfigUnsafeContext) C1CO.A08()).Ac4(36323702359544388L)) {
                        }
                        c1gh = (C1GH) C272118f.A01(66916);
                        synchronized (c1gh) {
                        }
                    }
                    List list2 = c1p0.A0I;
                    List<PRELoggingEvent> listA0m2 = AbstractC12100Xa.A0m(list2);
                    list2.clear();
                    reentrantLock.unlock();
                    while (r13.hasNext()) {
                    }
                    if (c1p0.A02) {
                    }
                    ((C1SK) c1p0.A04.A00.get()).A00(c1p0.A0G);
                    c24620yF.A04(new C1VW(new InterfaceC75763da() { // from class: X.1VV
                        @Override // p000X.InterfaceC75763da
                        public final void Bw8(int i22, boolean z2, boolean z3) {
                            C1P0 c1p02 = c1p0;
                            c1p02.A0P("bsdColdStartMode", i22);
                            c1p02.A0X("bsdIsBackground", BackgroundStartupDetector.Companion.A07());
                            if (z2 || z3) {
                                return;
                            }
                            c1p02.A0F("ui_idle_bg");
                        }
                    }));
                    final C31551Vi c31551Vi2 = (C31551Vi) C272118f.A01(67599);
                    long j32 = c28101Ck.A00;
                    c31551Vi2.A05.A00.get();
                    c31551Vi2.A09(114427258);
                    c31561Vj = (C31561Vj) C1C7.A01(null, null, fbUserSessionA062, 68514);
                    C24750yX.A0G(C0RG.A00, 0);
                    if (!c31561Vj.A04) {
                    }
                    c31551Vi2.A0E(new C63142tO(fbUserSessionA062, c31551Vi2, 2), j32);
                    QuickPerformanceLogger quickPerformanceLoggerA0422 = AbstractC63092tJ.A04(c31551Vi2);
                    num = ((AbstractC63092tJ) c31551Vi2).A02;
                    if (num != null) {
                    }
                } catch (Throwable th3) {
                    reentrantLock.unlock();
                    throw th3;
                }
                markerEditorWithMarker.annotate("app_run_state", str2);
                markerEditorWithMarker.annotate("is_background_restricted", ((ActivityManager) c1p0.A03.A00.get()).isBackgroundRestricted());
                markerEditorWithMarker.markerEditingCompleted();
                if (zAc42) {
                }
                c1p0.A0Q("thread_list", 1, System.currentTimeMillis() - SystemClock.elapsedRealtime());
                if (mobileConfigUnsafeContext2.Ac4(36318827571067517L)) {
                }
                c1p0.A0M("thread_list");
                if (zAc4) {
                }
                if (c1p0.A0b()) {
                }
                c1p0.A0M("contact_list");
                c1p0.A0B(16);
                c1p0.A0B(EncryptedBlob.ENCRYPTED_DEK_LENGTH_VERSION1);
                c1p0.A0B(95);
                c1p0.A0B(2);
                c1p0.A0B(6);
                reentrantLock = c1p0.A0K;
                reentrantLock.lock();
            case 329:
                C272118f.A01(68462);
                Object objA012 = C272118f.A01(131141);
                Context contextA004 = FbInjector.A02 == null ? FbInjector.A00() : FbInjector.A02;
                C24750yX.A0C(contextA004);
                if (objA012 == C02P.A0Q && C16320gt.A01(contextA004).A6a) {
                    C272118f.A01(65777);
                    return;
                }
                return;
            case 330:
                final C32111Yb c32111Yb = (C32111Yb) AbstractC272018e.A08(onApplicationInitInvoker.A00, null, 66839);
                InterfaceC88614Az interfaceC88614Az = (InterfaceC88614Az) C272118f.A01(147528);
                FbUserSession fbUserSession2 = C19p.A07;
                final FbUserSession fbUserSessionA063 = C1BN.A06((InterfaceC90234Iy) c32111Yb.A03.A00.get());
                Runnable runnable = new Runnable() { // from class: X.1Yl
                    public static final String __redex_internal_original_name = "WaitForUIDependenciesInitializer$scheduleLowPriWorkAfterAppInitializationComplete$1";

                    @Override // java.lang.Runnable
                    public final void run() {
                        C96744g0 c96744g0 = (C96744g0) AbstractC272018e.A08(null, c32111Yb.A00.A00.A00, 66834);
                        FbUserSession fbUserSession3 = fbUserSessionA063;
                        C24750yX.A0G(fbUserSession3, 0);
                        C96744g0.A00(fbUserSession3, (InterfaceC163497kY) AbstractC272018e.A08(null, c96744g0.A01.A00.A00, 49158), c96744g0, true);
                        ((C467123s) C272118f.A01(65782)).A00("application_init");
                    }
                };
                Integer num6 = C0RG.A01;
                interfaceC88614Az.DDo(num6, num6, runnable, "ScheduleLowPriWork");
                return;
            case 335:
                C272118f.A01(67723);
                ConditionVariable conditionVariable = C1FW.A01;
                C0DZ.A02 = new InterfaceC09540Lg() { // from class: X.1Rf
                    @Override // p000X.InterfaceC09540Lg
                    public void BiE(String str5, long j7) {
                        C24750yX.A0G(str5, 0);
                        InterfaceC16420iF interfaceC16420iF = (InterfaceC16420iF) C272118f.A01(66013);
                        interfaceC16420iF.Bia("blockingComponentName", str5);
                        interfaceC16420iF.Bic(j7);
                    }
                };
                return;
            case 336:
                AbstractC272018e.A08(onApplicationInitInvoker.A00, null, 68426);
                return;
            case 342:
                C1FW c1fw = (C1FW) C272118f.A01(67723);
                Object objA013 = C272118f.A01(131141);
                if (objA013 == C02P.A0D || objA013 == C02P.A0Q) {
                    z = C056002b.A00(FbInjector.A02 == null ? FbInjector.A00() : FbInjector.A02).A2X;
                }
                C1FS.A00 = z;
                c1fw.A00 = (QuickPerformanceLogger) C1FS.A01.A00();
                if (!z) {
                    Object objA014 = C272118f.A01(16496);
                    if (((QuickPerformanceLoggerGKs) objA014).useEnhancedInit()) {
                        A18(objA014, objA014);
                        return;
                    }
                }
                C1FW.A01.open();
                return;
            case 345:
                synchronized (AbstractC272018e.A08(onApplicationInitInvoker.A00, null, 16388)) {
                    if (((C02P) C272118f.A01(131141)) == C02P.A0D) {
                        Context contextA005 = FbInjector.A00();
                        synchronized (C3DM.class) {
                            try {
                                try {
                                    C24750yX.A0F(contextA005);
                                    GraphServiceAsset.useContext(contextA005);
                                    C24750yX.A0F(GraphServiceAsset.getInstance());
                                } catch (UnsatisfiedLinkError e) {
                                    C18960nH.A0I("StaticGraphServiceFactoryInitializer", "Not able to initialize GraphService Asset", e);
                                }
                            } catch (Exception e2) {
                                C18960nH.A0I("StaticGraphServiceFactoryInitializer", "Not able to initialize GraphService Asset", e2);
                            }
                        }
                    }
                }
                return;
            case 347:
                AbstractC272018e.A08(onApplicationInitInvoker.A00, null, 65582);
                ((C1Ct) C272118f.A01(65575)).A03();
                return;
            case 351:
                C31121Rg c31121Rg = (C31121Rg) C272118f.A01(16614);
                C00z c00zA00 = C00z.A00();
                C4FV c4fv = (C4FV) c31121Rg.A00.get();
                synchronized (c00zA00) {
                    c00zA00.A00 = c4fv;
                    TraceContext traceContext = c00zA00.mEnablingContext;
                    if (traceContext != null && c4fv != null) {
                        c00zA00.A00.DBy(C01l.A06() ? C01l.A00().Anc(c00zA00, traceContext) : null);
                    }
                }
                return;
            case 367:
                C32111Yb c32111Yb2 = (C32111Yb) AbstractC272018e.A08(onApplicationInitInvoker.A00, null, 66839);
                ((C273618z) c32111Yb2.A02.A00.get()).A01();
                ((InterfaceC88544Ar) c32111Yb2.A01.A00.get()).Blf();
                return;
            case 368:
                C3HT c3ht = (C3HT) AbstractC272018e.A08(onApplicationInitInvoker.A00, null, 67492);
                C78353kW.A00();
                ((C273618z) c3ht.A01.A00.get()).A01();
                ((InterfaceC88544Ar) c3ht.A00.A00.get()).Blf();
                return;
            case 369:
                C29181Hz c29181Hz = (C29181Hz) C272118f.A01(65809);
                C272118f.A01(65843);
                Context contextA006 = FbInjector.A02 == null ? FbInjector.A00() : FbInjector.A02;
                C24750yX.A0C(contextA006);
                InterfaceC90234Iy interfaceC90234Iy2 = (InterfaceC90234Iy) AbstractC272018e.A08(contextA006, null, 65552);
                FbUserSession fbUserSession3 = C19p.A07;
                C1BN.A06(interfaceC90234Iy2);
                if (((MobileConfigUnsafeContext) C1CO.A08()).Ac4(36322675861310753L)) {
                    c29181Hz.A00.A01();
                    return;
                }
                return;
            case 370:
                C272118f.A01(16468);
                Context contextA007 = FbInjector.A00();
                InterfaceC90234Iy interfaceC90234Iy3 = (InterfaceC90234Iy) AbstractC272018e.A08(FbInjector.A00(), null, 65552);
                FbUserSession fbUserSession4 = C19p.A07;
                C1BN.A06(interfaceC90234Iy3);
                if (((MobileConfigUnsafeContext) C1CO.A08()).Ac4(36322688746474790L)) {
                    contextA007.sendBroadcast(C18N.A0E(contextA007, ColdStartWarmUpReceiver.class));
                    return;
                }
                return;
            case 371:
                C28341Dv c28341Dv = (C28341Dv) C272118f.A01(114942);
                c28341Dv.A03.A00.get();
                if (AbstractC28351Dx.A01 || EndToEnd.isRunningEndToEndTest()) {
                    return;
                }
                C28341Dv.A00(c28341Dv);
                ((FbSharedPreferences) c28341Dv.A04.A00.get()).CmX(c28341Dv, C1E9.A0O);
                return;
            case 373:
                ZeroSDKServiceProvider zeroSDKServiceProvider = (ZeroSDKServiceProvider) C272118f.A01(16582);
                InterfaceC90234Iy interfaceC90234Iy4 = (InterfaceC90234Iy) AbstractC272018e.A05(65552);
                FbUserSession fbUserSession5 = C19p.A07;
                FbUserSession fbUserSessionA064 = C1BN.A06(interfaceC90234Iy4);
                zeroSDKServiceProvider.A06.get();
                if (C30451Nw.A00(fbUserSessionA064)) {
                    return;
                }
                ZeroSDKServiceProvider.A01(fbUserSessionA064, zeroSDKServiceProvider, false);
                return;
            default:
                switch (i) {
                    case 128:
                        FbSharedPreferenceInitializer fbSharedPreferenceInitializer = (FbSharedPreferenceInitializer) AbstractC272018e.A08(onApplicationInitInvoker.A00, null, 66835);
                        if (((C19A) fbSharedPreferenceInitializer.A00.A00.get()).A01()) {
                            C3T2.A01((C3T2) C273418w.A0D(fbSharedPreferenceInitializer.A02));
                            return;
                        }
                        return;
                    case 129:
                        ((FbSharedPreferences) ((FbSharedPreferenceInitializer) AbstractC272018e.A08(onApplicationInitInvoker.A00, null, 66835)).A01.A00.get()).BTs();
                        return;
                    case 130:
                        C1IY c1iy = (C1IY) C272118f.A01(68475);
                        C0M4 c0m43 = c1iy.A02.A00;
                        if (((FbSharedPreferences) c0m43.get()).Ac7(AbstractC29191Ia.A1M, false)) {
                            C1IY.A00(c1iy);
                            c1iy.A00 = false;
                            return;
                        }
                        Context contextA008 = FbInjector.A00();
                        C24750yX.A0C(contextA008);
                        InterfaceC90234Iy interfaceC90234Iy5 = (InterfaceC90234Iy) AbstractC272018e.A08(contextA008, null, 65552);
                        FbUserSession fbUserSession6 = C19p.A07;
                        C1BN.A06(interfaceC90234Iy5);
                        InterfaceC90164Io interfaceC90164IoA08 = C1CO.A08();
                        if (EndToEnd.isRunningEndToEndTest()) {
                            A16(interfaceC90164IoA08, c0m43, c1iy);
                            return;
                        }
                        return;
                    case 131:
                        C28591Fj c28591Fj = (C28591Fj) C272118f.A01(16533);
                        if (C28591Fj.A00()) {
                            InterfaceC90234Iy interfaceC90234Iy6 = (InterfaceC90234Iy) AbstractC272018e.A05(65552);
                            FbUserSession fbUserSession7 = C19p.A07;
                            C1BN.A06(interfaceC90234Iy6);
                            c28591Fj.A01.set(((C1G6) c28591Fj.A00.get()).A02());
                            return;
                        }
                        return;
                    default:
                        switch (i) {
                            case 133:
                                MessengerFixieOps messengerFixieOps = (MessengerFixieOps) C272118f.A01(67318);
                                C19Z c19z = (C19Z) AbstractC272018e.A05(67317);
                                if (c19z.A03()) {
                                    ((AbstractC23580vO) messengerFixieOps.A01.get()).A02(new C274619l(c19z));
                                    return;
                                }
                                return;
                            case 134:
                                MessengerFixieOps messengerFixieOps2 = (MessengerFixieOps) C272118f.A01(67318);
                                C19Z c19z2 = (C19Z) AbstractC272018e.A05(67317);
                                if (c19z2.A03()) {
                                    ((AbstractC23580vO) messengerFixieOps2.A01.get()).A02(new C1A7(c19z2));
                                    return;
                                }
                                return;
                            case 135:
                                MessengerFixieOps messengerFixieOps3 = (MessengerFixieOps) C272118f.A01(67318);
                                C19Z c19z3 = (C19Z) AbstractC272018e.A05(67317);
                                if (c19z3.A03()) {
                                    ((AbstractC23580vO) messengerFixieOps3.A01.get()).A02(new C1AM(c19z3));
                                    return;
                                }
                                return;
                            case 136:
                                MessengerFixieOps messengerFixieOps4 = (MessengerFixieOps) C272118f.A01(67318);
                                InterfaceC88614Az interfaceC88614Az2 = (InterfaceC88614Az) C272118f.A01(147528);
                                Context context = ((C0K2) AbstractC272018e.A05(67317)).A01;
                                C24750yX.A0G(context, 0);
                                interfaceC88614Az2.DDo(C16320gt.A01(context).ABO ? C0RG.A01 : C0RG.A0C, C0RG.A01, messengerFixieOps4, "M4A Fixie init");
                                return;
                            default:
                                throw new IllegalArgumentException(AbstractC10760Rg.A0V("Unknown id: ", i));
                        }
                }
        }
    }

    public static void A15(C1F8 c1f8) {
        try {
            C0M4 c0m4 = c1f8.A01.A00;
            ((LightweightQuickPerformanceLogger) c0m4.get()).markerStart(13641830);
            c1f8.A01(1);
            C1B0 c1b0 = (C1B0) AbstractC28271Dl.A00.A00();
            if (C1F8.A00(C18P.A0K())) {
                c1b0.A0O(true);
            }
            ((LightweightQuickPerformanceLogger) c0m4.get()).markerEnd(13641830, c1b0.Axm().isValid() ? (short) 2 : (short) 3);
        } catch (Throwable th) {
            ((LightweightQuickPerformanceLogger) c1f8.A01.A00.get()).markerEnd(13641830, (short) 3);
            throw th;
        }
    }

    public static void A16(Object obj, C0M4 c0m4, C1IY c1iy) {
        C71293Pp c71293Pp;
        MobileConfigUnsafeContext mobileConfigUnsafeContext = (MobileConfigUnsafeContext) obj;
        if (mobileConfigUnsafeContext.Ac4(36316070201600529L)) {
            C1IY.A00(c1iy);
            c1iy.A00 = false;
            synchronized (C71293Pp.class) {
                c71293Pp = C71293Pp.A00;
                if (c71293Pp == null) {
                    c71293Pp = new C71293Pp();
                    C71293Pp.A00 = c71293Pp;
                }
            }
            C19510oB.A03(c71293Pp);
            if (mobileConfigUnsafeContext.Ac4(36316070201534992L)) {
                System.setProperty("is_accessibility_enabled", "true");
            }
            if (mobileConfigUnsafeContext.Ac4(36316070201666066L)) {
                C48c c48cA0U = C18P.A0U(c0m4);
                c48cA0U.CkF(C1D9.A00, "fb");
                c48cA0U.commit();
            }
        }
    }

    @NeverInline
    public static void A17(Object obj, Object obj2) {
        C18960nH.A0O("OnApplicationInitInvoker", "Ignored missing AppInit dependency: %d:%s", obj, obj2);
    }

    public static void A18(Object obj, Object obj2) {
        final C28761Gd c28761Gd = (C28761Gd) C272118f.A01(16980);
        c28761Gd.A03();
        if (obj == null) {
            obj2 = C272118f.A01(16496);
        }
        int enhancedInitStageTransitStrategy = ((QuickPerformanceLoggerGKs) obj2).getEnhancedInitStageTransitStrategy();
        if (enhancedInitStageTransitStrategy != 1) {
            if (enhancedInitStageTransitStrategy != 2) {
                C24750yX.A0F(((InterfaceC88614Az) C272118f.A01(147528)).DDo(C0RG.A0C, C0RG.A01, new Runnable() { // from class: X.3XD
                    public static final String __redex_internal_original_name = "QplAppInit$initQpl$2";

                    @Override // java.lang.Runnable
                    public final void run() {
                        c28761Gd.A02();
                    }
                }, "QPL Mature Stage"));
            } else {
                ((C0K3) C272118f.A01(16495)).Ctw(new Runnable() { // from class: X.3XC
                    public static final String __redex_internal_original_name = "QplAppInit$initQpl$1";

                    @Override // java.lang.Runnable
                    public final void run() {
                        c28761Gd.A02();
                    }
                }, TimeUnit.SECONDS);
            }
        }
        C1FW.A01.open();
    }

    @NeverInline
    public static final boolean A19() {
        return (C24620yF.A02(BackgroundStartupDetector._coldStartMode) && BackgroundStartupDetector.backgroundedCount == 0) ? false : true;
    }

    @NeverInline
    public static int[] A1A(InterfaceC16080gS interfaceC16080gS, C16130gX c16130gX) {
        c16130gX.A01(interfaceC16080gS, "AnalyticsLoggerPostInitReplay", new int[]{3}, null, 4, false);
        return null;
    }

    public static int[] A1B(InterfaceC16080gS interfaceC16080gS, C16130gX c16130gX) {
        c16130gX.A01(interfaceC16080gS, "InitPeriodicThreadBooster", new int[]{225}, null, 177, false);
        c16130gX.A01(interfaceC16080gS, "InitPreWarmRsysEngine", new int[]{225}, null, 178, false);
        c16130gX.A01(interfaceC16080gS, "InitPushabilityCheck", new int[]{181}, null, 180, false);
        return null;
    }

    @NeverInline
    public static int[] A1C(InterfaceC16080gS interfaceC16080gS, C16130gX c16130gX) {
        c16130gX.A01(interfaceC16080gS, "INeedInitForGatekeepersListenerRegister", null, null, 147, false);
        return null;
    }

    public static int[] A1D(InterfaceC16080gS interfaceC16080gS, C16130gX c16130gX) {
        c16130gX.A01(interfaceC16080gS, "MessageQueueDoctor", new int[]{225}, null, 209, false);
        c16130gX.A01(interfaceC16080gS, "MessengerBindToFirebaseProcess", new int[]{128}, null, 210, false);
        c16130gX.A01(interfaceC16080gS, "MessengerInstacrashLoopBugReport", null, null, 214, false);
        c16130gX.A01(interfaceC16080gS, "MessengerThemeInitializer", null, null, 219, false);
        c16130gX.A01(interfaceC16080gS, "MprotectCode", null, null, 230, false);
        return null;
    }

    @NeverInline
    public static int[] A1E(InterfaceC16080gS interfaceC16080gS, C16130gX c16130gX) {
        c16130gX.A01(interfaceC16080gS, "InitLogging", null, null, 170, false);
        c16130gX.A01(interfaceC16080gS, "InitMemoryDumpHandler", new int[]{225}, null, 172, false);
        return null;
    }

    @NeverInline
    public static int[] A1F(InterfaceC16080gS interfaceC16080gS, C16130gX c16130gX) {
        c16130gX.A01(interfaceC16080gS, "RunPerfMarkers", new int[]{342}, null, 328, true);
        return null;
    }

    @NeverInline
    public static int[] A1G(InterfaceC16080gS interfaceC16080gS, C16130gX c16130gX, int[] iArr) {
        c16130gX.A01(interfaceC16080gS, "StringResourcesDelegate", iArr, null, 347, true);
        return null;
    }

    @NeverInline
    public static int[] A1H(InterfaceC16080gS interfaceC16080gS, C16130gX c16130gX, int[] iArr) {
        c16130gX.A01(interfaceC16080gS, "WarmFacebookEmojiFont", iArr, null, 369, false);
        c16130gX.A01(interfaceC16080gS, "WarmUpColdStartReceiver", new int[]{367}, null, 370, false);
        return null;
    }

    @NeverInline
    public static int[] A1I(InterfaceC16080gS interfaceC16080gS, C16130gX c16130gX, int[] iArr) {
        c16130gX.A01(interfaceC16080gS, C1B1.__redex_internal_original_name, iArr, null, 212, false);
        return null;
    }

    @NeverInline
    public static int[] A1J(InterfaceC16080gS interfaceC16080gS, C16130gX c16130gX, int[] iArr) {
        c16130gX.A01(interfaceC16080gS, "MobileConfigAdminIdLaterInit", iArr, null, 224, false);
        return null;
    }

    @NeverInline
    public static int[] A1K(InterfaceC16080gS interfaceC16080gS, C16130gX c16130gX, int[] iArr) {
        c16130gX.A01(interfaceC16080gS, "NotifyAppStateManagerOnCreateComplete", iArr, null, 283, false);
        return null;
    }

    @NeverInline
    public static int[] A1L(InterfaceC16080gS interfaceC16080gS, C16130gX c16130gX, int[] iArr) {
        c16130gX.A01(interfaceC16080gS, "PrivacyUiiDetectionLogger", new int[]{225}, iArr, 314, true);
        return new int[9];
    }

    @NeverInline
    public static int[] A1M(InterfaceC16080gS interfaceC16080gS, C16130gX c16130gX, int[] iArr) {
        c16130gX.A01(interfaceC16080gS, "DownloadedFbResources", iArr, null, 112, false);
        return null;
    }

    public static void schedule(Application application, C16130gX c16130gX, ConditionVariable conditionVariable) {
        OnApplicationInitInvoker onApplicationInitInvoker = new OnApplicationInitInvoker(application, conditionVariable);
        int iA00 = 1 << AbstractC16160ga.A00();
        int iA002 = AbstractC16140gY.A00(application);
        switch (iA002) {
            case 0:
                A0U(onApplicationInitInvoker, c16130gX, iA00);
                break;
            case 1:
                A0N(onApplicationInitInvoker, c16130gX, iA00);
                break;
            case 2:
                A0T(onApplicationInitInvoker, c16130gX, iA00);
                break;
            case 3:
                A0S(onApplicationInitInvoker, c16130gX, iA00);
                break;
            case 4:
                A0R(onApplicationInitInvoker, c16130gX, iA00);
                break;
            case 5:
                A0W(onApplicationInitInvoker, c16130gX, iA00);
                break;
            case 6:
            default:
                A0X(onApplicationInitInvoker, c16130gX, iA00, iA002);
                break;
            case 7:
                A0P(onApplicationInitInvoker, c16130gX, iA00);
                break;
            case 8:
                A0Q(onApplicationInitInvoker, c16130gX, iA00);
                break;
            case 9:
                A0O(onApplicationInitInvoker, c16130gX, iA00);
                break;
            case 10:
                A0V(onApplicationInitInvoker, c16130gX, iA00);
                break;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:120:0x02bc  */
    /* JADX WARN: Removed duplicated region for block: B:349:0x0bdd  */
    /* JADX WARN: Removed duplicated region for block: B:520:0x1025  */
    /* JADX WARN: Removed duplicated region for block: B:523:0x102f  */
    /* JADX WARN: Removed duplicated region for block: B:615:? A[RETURN, SYNTHETIC] */
    @Override // p000X.InterfaceC16080gS
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void BUo(int i) throws Throwable {
        ArrayList arrayList;
        int i2;
        Context contextA00;
        int i3;
        boolean z;
        boolean z2;
        boolean z3;
        boolean z4;
        boolean z5;
        int i4;
        boolean zA1X;
        String str;
        Executor executor;
        Runnable runnable;
        int i5;
        ConditionVariable conditionVariable = this.A01;
        if (conditionVariable != null) {
            conditionVariable.block();
        }
        if (i == 1) {
            AbstractC272018e.A08(this.A00, null, 67662);
            C17890lF c17890lFA00 = C17890lF.A00();
            C24750yX.A0C(c17890lFA00);
            String str2 = c17890lFA00.A00;
            if (str2 == null || str2.length() == 0) {
                str2 = LigerHttpResponseHandler.DEFAULT_REASON;
            }
            C21630ry c21630ry = AbstractC19450o5.A00;
            if (c21630ry != null) {
                c21630ry.A01(AbstractC19630oQ.A9M, str2);
                return;
            }
            return;
        }
        if (i == 2) {
            C272118f.A01(65818);
            AbstractC272018e.A05(66224);
            return;
        }
        if (i == 3) {
            C272118f.A01(65818);
            Object objA00 = AnalyticsClientModule.A00.A00();
            C24750yX.A0C(objA00);
            objA00.hashCode();
            return;
        }
        if (i == 4) {
            C28521Fb c28521Fb = (C28521Fb) C272118f.A01(65817);
            do {
                ReentrantLock reentrantLock = c28521Fb.A00;
                reentrantLock.lock();
                try {
                    arrayList = c28521Fb.A01;
                    ArrayList arrayList2 = c28521Fb.A01;
                    c28521Fb.A01 = (arrayList2 == null || arrayList2.isEmpty()) ? null : new ArrayList();
                    if (arrayList == null) {
                        return;
                    }
                    Iterator it = arrayList.iterator();
                    while (it.hasNext()) {
                        C1Fe c1Fe = (C1Fe) it.next();
                        C02M.A05(AbstractC10760Rg.A0Z("AnalyticsReplay:", c1Fe.A01), -296514238);
                        try {
                            c1Fe.A00.run();
                            C02M.A00(253777705);
                        } catch (Throwable th) {
                            th = th;
                            i2 = 1054707684;
                        }
                    }
                } finally {
                    reentrantLock.unlock();
                }
            } while (!arrayList.isEmpty());
            return;
        }
        if (i == 105) {
            C272118f.A01(16534);
            Object objA01 = C272118f.A01(131141);
            C02P c02p = C02P.A0D;
            if (objA01 == c02p || objA01 == C02P.A0Q) {
                C272118f.A01(16535);
                if (((FbUserSessionImpl) C28681Ft.A00()).A04) {
                    return;
                }
                if ((objA01 == c02p && C18N.A1X(C1CO.A08(), 36322194828184206L)) || (objA01 == C02P.A0Q && ((MobileConfigUnsafeContext) C1CO.A08()).Ac4(36322628620930250L))) {
                    ((C36841iS) C272118f.A01(16679)).A00("OnApplicationInit");
                    return;
                }
                return;
            }
            return;
        }
        if (i == 106) {
            C272118f.A01(68451);
            FbUserSession fbUserSessionA02 = ((C19p) C272118f.A01(66011)).A02();
            if (((FbUserSessionImpl) fbUserSessionA02).A04 || !((MobileConfigUnsafeContext) C1CO.A08()).Ac4(36321121087735105L)) {
                return;
            }
            AbstractC29061Hl.A06(fbUserSessionA02, 132604);
            return;
        }
        if (i == 108) {
            C272118f.A01(16468);
            if (FbInjector.A02 != null) {
                contextA00 = FbInjector.A02;
            }
            InterfaceC90234Iy interfaceC90234Iy = (InterfaceC90234Iy) AbstractC272018e.A08(contextA00, null, 65552);
            FbUserSession fbUserSession = C19p.A07;
            C1BN.A06(interfaceC90234Iy);
            ((MessengerApplication) (FbInjector.A02 != null ? FbInjector.A00() : FbInjector.A02)).A0S();
            return;
        }
        if (i != 109) {
            if (i == 152) {
                C18s c18s = (C18s) AbstractC272018e.A08(this.A00, null, 68491);
                C02P c02p2 = c18s.A01;
                if (c02p2 == C02P.A0D) {
                    AnonymousClass023 anonymousClass023A00 = AnonymousClass023.A01.A00(c18s.A00, C273518x.A00(65727));
                    anonymousClass023A00.A07 = C16320gt.A01(C18N.A0D()).ABh;
                    C119705ke.A03 = anonymousClass023A00;
                    return;
                } else {
                    if (c02p2 == C02P.A0Q) {
                        AnonymousClass023 anonymousClass023A002 = AnonymousClass023.A01.A00(c18s.A00, C273518x.A00(65727));
                        Context contextA002 = FbInjector.A00();
                        C24750yX.A0C(contextA002);
                        anonymousClass023A002.A07 = C16320gt.A01(contextA002).ABh;
                        return;
                    }
                    return;
                }
            }
            if (i == 153) {
                C272118f.A01(67651);
                ((C4BJ) C273218q.A01.A00()).BYw();
                ((C19p) C272118f.A01(66011)).A02();
                return;
            }
            if (i == 169) {
                C1B2 c1b2 = (C1B2) AbstractC272018e.A08(this.A00, null, 67674);
                Context applicationContext = (FbInjector.A02 == null ? FbInjector.A00() : FbInjector.A02).getApplicationContext();
                if (applicationContext != null) {
                    Application application = (Application) applicationContext;
                    C24750yX.A0G(application, 0);
                    if (C16320gt.A01(application).A3m) {
                        return;
                    }
                    C24260xT c24260xT = C24310xY.A04;
                    final C24310xY c24310xYA01 = c24260xT.A01(application);
                    synchronized (c24310xYA01) {
                        if (c24310xYA01.A00 == null) {
                            C18960nH.A0F("MessengerLacrimaConfig", "MessengerLacrimaConfig.earlyInit wasn't called.");
                        } else {
                            C18960nH.A0F("MessengerLacrimaConfig", "MessengerLacrimaConfig.laterInit");
                            C14470de c14470deA00 = AbstractC16220gg.A01;
                            if (c14470deA00 == null) {
                                c14470deA00 = AbstractC16220gg.A00();
                            }
                            C14460dd c14460ddA00 = c14470deA00.A00("lacrimaLaterInit");
                            try {
                                C21070r1 c21070r1 = c24310xYA01.A00;
                                if (c21070r1 == null) {
                                    C24750yX.A08();
                                    throw C0RU.createAndThrow();
                                }
                                C21070r1 c21070r12 = C21070r1.A0t;
                                if (c21070r1.A0B != null) {
                                    AbstractC22980uL.A01("LacrimaConfig.laterInitBegin", null);
                                    AbstractC11170Te.A02("laterInit", -932747938);
                                    InterfaceC22950uI interfaceC22950uIA00 = AbstractC23000uN.A00();
                                    int iCJf = interfaceC22950uIA00.CJf("laterInit");
                                    try {
                                        interfaceC22950uIA00.CJh(iCJf, "later_init_list_start");
                                        for (InterfaceC20950qp interfaceC20950qp : c21070r1.A0G) {
                                            EnumC20980qs enumC20980qsB1U = interfaceC20950qp.B1U();
                                            String string = enumC20980qsB1U.toString();
                                            interfaceC22950uIA00.CJh(iCJf, AbstractC10760Rg.A0k("later_init_list_element_", string, "_start"));
                                            c21070r1.A0A = enumC20980qsB1U;
                                            interfaceC20950qp.BTN(c21070r1);
                                            interfaceC22950uIA00.CJh(iCJf, AbstractC10760Rg.A0k("later_init_list_element_", string, "_end"));
                                        }
                                        interfaceC22950uIA00.CJh(iCJf, "later_init_list_end");
                                        interfaceC22950uIA00.CJe(iCJf, null);
                                        AbstractC22980uL.A01("LacrimaConfig.laterInitEnd", null);
                                        AbstractC11170Te.A00(718714739);
                                    } catch (Throwable th2) {
                                        try {
                                            HashMap mapA0w = AnonymousClass001.A0w();
                                            String stackTraceString = Log.getStackTraceString(th2);
                                            if (stackTraceString.length() > 2000) {
                                                stackTraceString = stackTraceString.substring(0, 2000);
                                            }
                                            mapA0w.put("stack trace", stackTraceString);
                                            AbstractC22980uL.A01("LacrimaConfig.laterInitException", mapA0w);
                                            interfaceC22950uIA00.C3q("LaterInitException", th2, null);
                                            C21070r1.A03(c21070r1, "laterInit exception", th2);
                                            throw th2;
                                        } catch (Throwable th3) {
                                            AbstractC11170Te.A00(1794724533);
                                            throw th3;
                                        }
                                    }
                                }
                                c14460ddA00.close();
                            } finally {
                            }
                        }
                    }
                    try {
                        AbstractC11170Te.A02("ErrorReportingLaterInitJob", 904484370);
                        C24310xY c24310xYA00 = c24260xT.A00();
                        if (c24310xYA00 == null) {
                            C18960nH.A0F("lacrima", "MessengerLacrimaConfig wasn't initialized.");
                            i3 = 1748028436;
                        } else {
                            C21070r1 c21070r13 = c24310xYA00.A00;
                            if (c21070r13 == null || c21070r13.A0B == null) {
                                C18960nH.A0F("lacrima", "MessengerLacrimaConfig.earlyJavaInit wasn't called.");
                                i3 = 110855696;
                            } else {
                                C19740oc c19740ocA04 = c21070r13.A09;
                                if (c19740ocA04 == null) {
                                    c19740ocA04 = c21070r13.A04();
                                }
                                C059903x.A00(new InterfaceC13230bV() { // from class: X.04j
                                    @Override // p000X.InterfaceC13230bV
                                    public Integer B1V() {
                                        return C0RG.A18;
                                    }

                                    {
                                        AbstractC060404k.A02 = SystemClock.uptimeMillis();
                                    }

                                    @Override // p000X.InterfaceC13230bV
                                    public void Chi(C19700oY c19700oY, EnumC20320pd enumC20320pd) {
                                        boolean z6;
                                        JSONObject jSONObjectA15 = AnonymousClass001.A15();
                                        try {
                                            jSONObjectA15.put("mqd_collector_populated", SystemClock.uptimeMillis());
                                            jSONObjectA15.put("mqd_collector_created", AbstractC060404k.A02);
                                            jSONObjectA15.put("mqd_collector_looper_initialized", AbstractC060404k.A03);
                                            jSONObjectA15.put("mqd_interceptor_started", AbstractC060404k.A05);
                                            jSONObjectA15.put("mqd_processor_started", AbstractC060404k.A06);
                                            jSONObjectA15.put("mqd_initializer_started", AbstractC060404k.A04);
                                            jSONObjectA15.put("mqd_disabled", AbstractC060404k.A07);
                                            jSONObjectA15.put("should_enable_anr_looper_history", AbstractC060404k.A08);
                                            jSONObjectA15.put("anr_looper_history_created", AbstractC060404k.A01);
                                            jSONObjectA15.put("mqd_observer_count", AbstractC060404k.A00);
                                        } catch (Throwable unused) {
                                        }
                                        long jUptimeMillis = SystemClock.uptimeMillis();
                                        try {
                                            long aNRReceivedUpTime = C059903x.A0B.getANRReceivedUpTime();
                                            C13300bc c13300bc = (C13300bc) C13300bc.A08.get(Looper.getMainLooper());
                                            if (c13300bc != null) {
                                                InterfaceC13250bX[] interfaceC13250bXArr = c13300bc.A05;
                                                int length = interfaceC13250bXArr.length;
                                                int i6 = 0;
                                                while (true) {
                                                    if (i6 >= length) {
                                                        break;
                                                    }
                                                    InterfaceC13250bX interfaceC13250bX = interfaceC13250bXArr[i6];
                                                    if ((interfaceC13250bX instanceof InterfaceC13260bY) && interfaceC13250bX.getName().equals("anr_looper_history")) {
                                                        InterfaceC13260bY interfaceC13260bY = (InterfaceC13260bY) interfaceC13250bX;
                                                        if (interfaceC13260bY != null) {
                                                            String strBFR = interfaceC13260bY.BFR(aNRReceivedUpTime);
                                                            c19700oY.A0A(AbstractC19630oQ.A44, strBFR);
                                                            if (EndToEnd.isRunningEndToEndTest()) {
                                                                C18960nH.A0N("JestE2E", "ANR Detected from MessageQueueDoctor, tracking data: \n%s", strBFR);
                                                            }
                                                            z6 = true;
                                                        }
                                                    } else {
                                                        i6++;
                                                    }
                                                }
                                                z6 = false;
                                                jSONObjectA15.put("missing_anr_looper_history", !z6);
                                                jSONObjectA15.put("mqd_collector_finished_duration", SystemClock.uptimeMillis() - jUptimeMillis);
                                            } else {
                                                z6 = false;
                                                jSONObjectA15.put("missing_anr_looper_history", !z6);
                                                jSONObjectA15.put("mqd_collector_finished_duration", SystemClock.uptimeMillis() - jUptimeMillis);
                                            }
                                        } catch (Throwable unused2) {
                                        }
                                        c19700oY.A0A(AbstractC19630oQ.A7s, jSONObjectA15.toString());
                                    }

                                    @Override // p000X.InterfaceC13230bV
                                    public /* synthetic */ boolean BRP(Integer num) {
                                        return false;
                                    }
                                }, c19740ocA04, EnumC20320pd.LARGE_REPORT);
                                i3 = 1807264334;
                            }
                        }
                        AbstractC11170Te.A00(i3);
                        ((AbstractC89874Hd) c1b2.A00.A00.get()).execute(new Runnable() { // from class: X.1EV
                            public static final String __redex_internal_original_name = "MessengerErrorReportingAppInitLater$initLacrimaLaterInit$1";

                            @Override // java.lang.Runnable
                            public final void run() {
                                C24310xY c24310xY = c24310xYA01;
                                C21070r1 c21070r14 = c24310xY.A00;
                                if (c21070r14 == null || c21070r14.A0B == null) {
                                    C18960nH.A0F("MessengerLacrimaConfig", "Config not initialized.");
                                    return;
                                }
                                C18960nH.A0F("MessengerLacrimaConfig", "FbErrorReportingConfig.postStartupInit");
                                C14460dd c14460ddA002 = AbstractC16220gg.A00().A00("postStartupInit");
                                try {
                                    C21070r1 c21070r15 = c24310xY.A00;
                                    C24750yX.A0F(c21070r15);
                                    if (c21070r15.A0B != null) {
                                        AbstractC22980uL.A01("LacrimaConfig.postStartupBegin", null);
                                        AbstractC11170Te.A02("postStartupInit", 1038805962);
                                        InterfaceC22950uI interfaceC22950uIA002 = AbstractC23000uN.A00();
                                        int iCJf2 = interfaceC22950uIA002.CJf("postStartupInit");
                                        try {
                                            for (InterfaceC20950qp interfaceC20950qp2 : c21070r15.A0H) {
                                                StringBuilder sb = new StringBuilder();
                                                sb.append("post_startup_init_start_");
                                                EnumC20980qs enumC20980qsB1U2 = interfaceC20950qp2.B1U();
                                                sb.append(enumC20980qsB1U2);
                                                interfaceC22950uIA002.CJh(iCJf2, sb.toString());
                                                interfaceC20950qp2.BTN(c21070r15);
                                                StringBuilder sb2 = new StringBuilder();
                                                sb2.append("post_startup_init_end_");
                                                sb2.append(enumC20980qsB1U2);
                                                interfaceC22950uIA002.CJh(iCJf2, sb2.toString());
                                            }
                                            AbstractC22980uL.A01("LacrimaConfig.postStartupEnd", null);
                                            interfaceC22950uIA002.CJe(iCJf2, null);
                                            AbstractC11170Te.A00(-1676931145);
                                        } finally {
                                        }
                                    }
                                    c14460ddA002.close();
                                } finally {
                                }
                            }
                        });
                        return;
                    } catch (Throwable th4) {
                        AbstractC11170Te.A00(1535418624);
                        throw th4;
                    }
                }
                C24750yX.A0K(applicationContext, "null cannot be cast to non-null type com.facebook.base.app.commonapi.ApplicationCommon");
            } else {
                if (i == 170) {
                    AbstractC272018e.A08(this.A00, null, 67642);
                    InterfaceC17310kC interfaceC17310kC = (InterfaceC17310kC) C272118f.A01(65862);
                    List list = C18960nH.A00;
                    synchronized (C18960nH.class) {
                        if (interfaceC17310kC == null) {
                            interfaceC17310kC = C18980nJ.A01;
                            interfaceC17310kC.D1O(C18960nH.A01.B0a());
                            C18960nH.A01 = interfaceC17310kC;
                            AbstractC17300kB.A00 = C18960nH.A01;
                        } else {
                            interfaceC17310kC.D1O(C18960nH.A01.B0a());
                            C18960nH.A01 = interfaceC17310kC;
                            AbstractC17300kB.A00 = C18960nH.A01;
                        }
                    }
                    Context contextA003 = FbInjector.A02 == null ? FbInjector.A00() : FbInjector.A02;
                    C24750yX.A0C(contextA003);
                    AbstractC19000nL.A00 = C16320gt.A01(contextA003).A5d;
                    return;
                }
                if (i == 177) {
                    C1HL c1hl = (C1HL) C272118f.A01(68396);
                    if (C272118f.A01(131141) == C02P.A0Q) {
                        Context contextA004 = FbInjector.A02 == null ? FbInjector.A00() : FbInjector.A02;
                        C24750yX.A0C(contextA004);
                        InterfaceC90234Iy interfaceC90234Iy2 = (InterfaceC90234Iy) AbstractC272018e.A08(contextA004, null, 65552);
                        FbUserSession fbUserSession2 = C19p.A07;
                        C1BN.A06(interfaceC90234Iy2);
                        if (((MobileConfigUnsafeContext) C1CO.A08()).Ac4(36323698064249406L)) {
                            C1HL.A00(c1hl);
                            if (C18N.A1X(C1CO.A08(), 36323698064183869L)) {
                                return;
                            }
                            BackgroundStartupDetector.Companion.A06(c1hl.A02);
                            return;
                        }
                        return;
                    }
                    return;
                }
                if (i == 178) {
                    C272118f.A01(68450);
                    Context contextA005 = FbInjector.A00();
                    C24750yX.A0C(contextA005);
                    InterfaceC90234Iy interfaceC90234Iy3 = (InterfaceC90234Iy) AbstractC272018e.A08(contextA005, null, 65552);
                    FbUserSession fbUserSession3 = C19p.A07;
                    C1BN.A06(interfaceC90234Iy3);
                    InterfaceC90164Io interfaceC90164IoA08 = C1CO.A08();
                    boolean z6 = false;
                    if (!(!C24620yF.A02(BackgroundStartupDetector._coldStartMode)) || !C18N.A1X(interfaceC90164IoA08, 36321486155564673L)) {
                        MobileConfigUnsafeContext mobileConfigUnsafeContext = (MobileConfigUnsafeContext) interfaceC90164IoA08;
                        if (!mobileConfigUnsafeContext.Ac4(36321486155630210L)) {
                            if (!mobileConfigUnsafeContext.Ac4(36323509085753623L)) {
                                return;
                            } else {
                                z6 = true;
                            }
                        }
                    }
                    ((C8Qg) AbstractC272018e.A05(147520)).A02(C18P.A0K(), z6);
                    return;
                }
                switch (i) {
                    case 112:
                        AbstractC272018e.A08(this.A00, null, 65581);
                        HT1 ht1 = (HT1) C272118f.A01(65574);
                        if (ht1 instanceof C1GN) {
                            synchronized (((C1GN) ht1).A01.get()) {
                            }
                            return;
                        }
                        return;
                    case 113:
                        ((FbMobileConfigAppInitRegistrar) C272118f.A01(67555)).onE2ESessionedMobileConfigForcedFetch();
                        return;
                    case 114:
                        ((FbMobileConfigSessionlessAppInitRegistrar) C272118f.A01(67556)).onE2ESessionlessMobileConfigForcedFetch();
                        return;
                    default:
                        switch (i) {
                            case HucClient.BODY_UPLOAD_TIMEOUT_SECONDS /* 120 */:
                                ((AnonymousClass197) AbstractC272018e.A08(this.A00, null, 16389)).A00();
                                return;
                            case 122:
                                final C1FB c1fb = (C1FB) AbstractC272018e.A08(this.A00, null, 16487);
                                ((FbSharedPreferences) c1fb.A01.get()).CmV(new Runnable() { // from class: X.1FD
                                    public static final String __redex_internal_original_name = "ErrorReporterSecondaryInit$$ExternalSyntheticLambda0";

                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        C1FB c1fb2 = c1fb;
                                        C28051Cd c28051Cd = C1FB.A02;
                                        c1fb2.A00.get();
                                        String strA3Y = XplatRemoteAsset.UNKNOWN;
                                        C0M4 c0m4 = c1fb2.A01;
                                        FbSharedPreferences fbSharedPreferences = (FbSharedPreferences) c0m4.get();
                                        C28051Cd c28051Cd2 = C1FB.A02;
                                        if (fbSharedPreferences.BRj(c28051Cd2)) {
                                            C19F c19f = (C19F) ((FbSharedPreferences) c0m4.get());
                                            C24750yX.A0G(c28051Cd2, 1);
                                            strA3Y = c19f.A3Y(c28051Cd2, "DUMMY");
                                            if (strA3Y.equals(BuildConfig.VERSION_NAME)) {
                                                return;
                                            }
                                        }
                                        C48c c48cEdit = ((FbSharedPreferences) c0m4.get()).edit();
                                        c48cEdit.CkF(C1FB.A03, strA3Y);
                                        c48cEdit.CkF(c28051Cd2, BuildConfig.VERSION_NAME);
                                        c48cEdit.commit();
                                    }
                                });
                                return;
                            case 139:
                                AbstractC058102y.A00.add(C272118f.A01(67637));
                                return;
                            case 141:
                                C273018o c273018o = (C273018o) AbstractC272018e.A08(this.A00, null, 67311);
                                C1A9 c1a9 = (C1A9) c273018o.A01.A00.get();
                                synchronized (c1a9) {
                                    C1A9.A01(c1a9);
                                }
                                ((C273618z) c273018o.A00.A00.get()).A01();
                                return;
                            case 144:
                                PreTosAppInit preTosAppInit = (PreTosAppInit) C272118f.A01(279);
                                Context contextA006 = FbInjector.A00();
                                C24750yX.A0C(contextA006);
                                if (C16320gt.A01(contextA006).AAq) {
                                    AnonymousClass030.A01 = preTosAppInit;
                                }
                                AnonymousClass030.A04(contextA006);
                                return;
                            case 145:
                                C1R4 c1r4 = (C1R4) AbstractC272018e.A08(this.A00, null, 66836);
                                C02M.A05("INeedInitForBroadcastReceiverRegister-RegisterActionReceivers", 868174771);
                                try {
                                    C1R6 c1r6 = (C1R6) c1r4.A01.A00.get();
                                    c1r4.A00.A00.get();
                                    Handler handler = (Handler) C272118f.A01(65617);
                                    C1HN c1hn = (C1HN) C272118f.A01(65883);
                                    C1R8 c1r8 = C1R8.LOCAL;
                                    C4DX c4dxA00 = C1R7.A00(c1r8);
                                    IntentFilter intentFilter = new IntentFilter();
                                    intentFilter.addAction("com.facebook.orca.ACTION_NETWORK_CONNECTIVITY_CHANGED");
                                    C02M.A05("BroadcastReceiverRegistryEntry registerReceiver(com.facebook.common.connectiontype.impl.ConnectionTypeMonitorImpl.ConnectivityChangeReceiverRegistration)", -1246847748);
                                    c4dxA00.A01(new C1RA(intentFilter, c1r6.A00, c1hn), intentFilter, null);
                                    C02M.A00(457883682);
                                    C4DX c4dxA002 = C1R7.A00(c1r8);
                                    IntentFilter intentFilter2 = new IntentFilter();
                                    intentFilter2.addAction("com.facebook.ixttriggers.events.ENROLLMENT_CLEARED_EVENT");
                                    C02M.A05("BroadcastReceiverRegistryEntry registerReceiver(com.facebook.interstitial.manager.InterstitialIXTEventListener)", -1232816527);
                                    c4dxA002.A01(new C1RA(intentFilter2, c1r6.A01, c1hn), intentFilter2, null);
                                    C02M.A00(-68119760);
                                    C4DX c4dxA003 = C1R7.A00(c1r8);
                                    IntentFilter intentFilter3 = new IntentFilter();
                                    intentFilter3.addAction("com.facebook.ixttriggers.INTEGRITY_REQUIRED_QP");
                                    C02M.A05("BroadcastReceiverRegistryEntry registerReceiver(com.facebook.ixt.quickpromotion.broadcaster.qpixtbroadcaster.QPIXTBroadcaster.QPIXTBroadcastReceiverRegistration)", 794511151);
                                    c4dxA003.A01(new C1RA(intentFilter3, c1r6.A0C, c1hn), intentFilter3, null);
                                    C02M.A00(-504080000);
                                    C4DX c4dxA004 = C1R7.A00(C1R8.GLOBAL);
                                    IntentFilter intentFilter4 = new IntentFilter();
                                    intentFilter4.addAction("android.intent.action.LOCALE_CHANGED");
                                    C02M.A05("BroadcastReceiverRegistryEntry registerReceiver(com.facebook.languages.switchercommonex.LocaleChangeBroadcastReceiverRegistration)", 1647960077);
                                    c4dxA004.A01(new C1RA(intentFilter4, c1r6.A0E, c1hn), intentFilter4, null);
                                    C02M.A00(1274745548);
                                    C4DX c4dxA005 = C1R7.A00(c1r8);
                                    IntentFilter intentFilter5 = new IntentFilter();
                                    intentFilter5.addAction("com.facebook.checkpoint.USER_IN_WORK_ACCOUNT_CHECKPOINT");
                                    C02M.A05("BroadcastReceiverRegistryEntry registerReceiver(com.facebook.workaccounts.postlogincheckpoints.PostLoginCheckpointBroadcasterImpl.PostLoginCheckpointBroadcasterReceiver)", -1164703881);
                                    c4dxA005.A01(new C1RA(intentFilter5, c1r6.A0F, c1hn), intentFilter5, null);
                                    C02M.A00(-311090344);
                                    C4DX c4dxA006 = C1R7.A00(c1r8);
                                    IntentFilter intentFilter6 = new IntentFilter();
                                    intentFilter6.addAction("com.facebook.zero.ZERO_BALANCE_UPGRADE");
                                    C02M.A05("BroadcastReceiverRegistryEntry registerReceiver(com.facebook.zero.zerobalance.ZeroBalanceResultForAutoFlexController.LocalZeroBalanceRedirectControllerReceiverRegistration)", -700614442);
                                    c4dxA006.A01(new C1RA(intentFilter6, c1r6.A0G, c1hn), intentFilter6, null);
                                    C02M.A00(-1269980166);
                                    C4DX c4dxA007 = C1R7.A00(c1r8);
                                    IntentFilter intentFilter7 = new IntentFilter();
                                    intentFilter7.addAction("com.facebook.http.protocol.AUTH_TOKEN_EXCEPTION");
                                    C02M.A05("BroadcastReceiverRegistryEntry registerReceiver(com.facebook.account.switcher.storage.DeviceBasedLoginSessionPersister.DeviceBasedLoginSessionBroadcastReceiver)", 1091710155);
                                    c4dxA007.A01(new C1RA(intentFilter7, c1r6.A0H, c1hn), intentFilter7, null);
                                    C02M.A00(-1963498622);
                                    C4DX c4dxA008 = C1R7.A00(c1r8);
                                    IntentFilter intentFilter8 = new IntentFilter();
                                    intentFilter8.addAction("com.facebook.common.connectionstatus.FbDataConnectionManager.DATA_CONNECTION_STATE_CHANGE");
                                    C02M.A05("BroadcastReceiverRegistryEntry registerReceiver(com.facebook.analytics.ConnectionStatusLogger.ConnectionStatusLoggerReceiverRegistration)", -1486062367);
                                    c4dxA008.A01(new C1RA(intentFilter8, c1r6.A0I, c1hn), intentFilter8, null);
                                    C02M.A00(-1972114713);
                                    C1R8 c1r82 = C1R8.CROSS_PROCESS;
                                    C4DX c4dxA009 = C1R7.A00(c1r82);
                                    IntentFilter intentFilter9 = new IntentFilter();
                                    intentFilter9.addAction("android.intent.action.TIME_SET");
                                    C02M.A05("BroadcastReceiverRegistryEntry registerReceiver(com.facebook.analytics.timespent.TimeSpentEventReporter.TimeChangeReceiverRegistration)", 13336293);
                                    c4dxA009.A01(new C1RA(intentFilter9, c1r6.A0J, c1hn), intentFilter9, null);
                                    C02M.A00(1559748069);
                                    C4DX c4dxA0010 = C1R7.A00(c1r8);
                                    IntentFilter intentFilter10 = new IntentFilter();
                                    intentFilter10.addAction("com.facebook.common.appstate.AppStateManager.USER_ENTERED_APP");
                                    intentFilter10.addAction("com.facebook.common.appstate.AppStateManager.USER_LEFT_APP");
                                    C02M.A05("BroadcastReceiverRegistryEntry registerReceiver(com.facebook.analytics.timespent.TimeSpentEventReporter.UserActivityReceiverRegistration)", -939291443);
                                    c4dxA0010.A01(new C1RA(intentFilter10, c1r6.A0K, c1hn), intentFilter10, handler);
                                    C02M.A00(1091241321);
                                    C4DX c4dxA0011 = C1R7.A00(c1r8);
                                    IntentFilter intentFilter11 = new IntentFilter();
                                    intentFilter11.addAction("com.facebook.businessintegrity.gdpr.triggers.USER_IN_CONSENTS_FLOW");
                                    C02M.A05("BroadcastReceiverRegistryEntry registerReceiver(com.facebook.businessintegrity.gdpr.triggers.ConsentsFlowBroadcaster.ConsentsFlowBroadcastReceiverRegistration)", -2064516477);
                                    c4dxA0011.A01(new C1RA(intentFilter11, c1r6.A02, c1hn), intentFilter11, null);
                                    C02M.A00(-422048629);
                                    C4DX c4dxA0012 = C1R7.A00(c1r8);
                                    IntentFilter intentFilter12 = new IntentFilter();
                                    C0M4 c0m4 = c1r6.A03;
                                    c0m4.get();
                                    String[] strArr = {"com.facebook.http.protocol.CHECKPOINT_API_EXCEPTION", "com.facebook.orca.ACTION_IN_APP_BROWSER_EXIT"};
                                    int i6 = 0;
                                    do {
                                        intentFilter12.addAction(strArr[i6]);
                                        i6++;
                                    } while (i6 < 2);
                                    C02M.A05("BroadcastReceiverRegistryEntry registerReceiver(com.facebook.checkpoint.CheckpointBroadcaster.CheckpointBroadcasterReceiverRegistration)", -1381411033);
                                    c4dxA0012.A01(new C1RA(intentFilter12, c0m4, c1hn), intentFilter12, null);
                                    C02M.A00(738972952);
                                    C4DX c4dxA0013 = C1R7.A00(c1r8);
                                    IntentFilter intentFilter13 = new IntentFilter();
                                    intentFilter13.addAction("com.facebook.checkpoint.USER_IN_CHECKPOINT");
                                    intentFilter13.addAction("com.facebook.checkpoint.USER_IN_CHECKPOINT_NATIVE");
                                    C02M.A05("BroadcastReceiverRegistryEntry registerReceiver(com.facebook.checkpoint.listener.CheckpointActivityListener.CheckpointBroadcasterReceiverRegistration)", -466501627);
                                    c4dxA0013.A01(new C1RA(intentFilter13, c1r6.A04, c1hn), intentFilter13, null);
                                    C02M.A00(119876431);
                                    C4DX c4dxA0014 = C1R7.A00(c1r8);
                                    IntentFilter intentFilter14 = new IntentFilter();
                                    intentFilter14.addAction("com.facebook.zero.ZERO_RATING_DISABLED_ON_WIFI");
                                    intentFilter14.addAction("com.facebook.zero.ZERO_RATING_STATE_UNREGISTERED_REASON");
                                    intentFilter14.addAction("com.facebook.orca.login.AuthStateMachineMonitor.LOGIN_COMPLETE");
                                    intentFilter14.addAction("com.facebook.zero.ZERO_RATING_STATE_CHANGED");
                                    intentFilter14.addAction("com.facebook.zero.UI_STRINGS_CHANGED");
                                    C02M.A05("BroadcastReceiverRegistryEntry registerReceiver(com.facebook.dialtone.api.DialtoneController.LocalDialtoneControllerReceiverRegistration)", -1911312769);
                                    c4dxA0014.A01(new C1RA(intentFilter14, c1r6.A05, c1hn), intentFilter14, null);
                                    C02M.A00(1534560024);
                                    C4DX c4dxA0015 = C1R7.A00(c1r8);
                                    IntentFilter intentFilter15 = new IntentFilter();
                                    intentFilter15.addAction("com.facebook.ixttriggers.INTEGRITY_REQUIRED");
                                    C02M.A05("BroadcastReceiverRegistryEntry registerReceiver(com.facebook.ixt.broadcaster.IXTBroadcaster.IXTBroadcastReceiverRegistration)", -1571113470);
                                    c4dxA0015.A01(new C1RA(intentFilter15, c1r6.A06, c1hn), intentFilter15, null);
                                    C02M.A00(-1835934368);
                                    C4DX c4dxA0016 = C1R7.A00(c1r8);
                                    IntentFilter intentFilter16 = new IntentFilter();
                                    intentFilter16.addAction("com.facebook.push.mqtt.ACTION_CHANNEL_STATE_CHANGED");
                                    C02M.A05("BroadcastReceiverRegistryEntry registerReceiver(com.facebook.omnistore.module.synchronous.SynchronousOmnistoreBroadcastReceiver)", -350809192);
                                    c4dxA0016.A01(new C1RA(intentFilter16, c1r6.A07, c1hn), intentFilter16, null);
                                    C02M.A00(-1722371494);
                                    C4DX c4dxA0017 = C1R7.A00(c1r8);
                                    IntentFilter intentFilter17 = new IntentFilter();
                                    intentFilter17.addAction("com.facebook.privacyflowtrigger.USER_IN_CONSENTS_FLOW");
                                    C02M.A05("BroadcastReceiverRegistryEntry registerReceiver(com.facebook.privacyflowtrigger.PrivacyFlowTriggerBroadcaster.PrivacyFlowTriggerBroadcastReceiverRegistration)", -686173246);
                                    c4dxA0017.A01(new C1RA(intentFilter17, c1r6.A08, c1hn), intentFilter17, null);
                                    C02M.A00(1206829602);
                                    C4DX c4dxA0018 = C1R7.A00(c1r82);
                                    IntentFilter intentFilter18 = new IntentFilter();
                                    intentFilter18.addAction("android.intent.action.TIME_SET");
                                    C02M.A05("BroadcastReceiverRegistryEntry registerReceiver(com.facebook.xapp.messaging.clockskew.ClockSkewChecker.ClockSkewCheckerOnInitBroadcastReceiverRegistration)", 1608856650);
                                    c4dxA0018.A01(new C1RA(intentFilter18, c1r6.A09, c1hn), intentFilter18, null);
                                    C02M.A00(1650641519);
                                    C4DX c4dxA0019 = C1R7.A00(c1r82);
                                    IntentFilter intentFilter19 = new IntentFilter();
                                    intentFilter19.addAction("com.facebook.zero.ZERO_RATING_CLEAR_SETTINGS");
                                    intentFilter19.addAction("com.facebook.zero.ACTION_ZERO_REFRESH_TOKEN");
                                    C02M.A05("BroadcastReceiverRegistryEntry registerReceiver(com.facebook.zero.CrossProcessZeroTokenManagerReceiverRegistration)", 726754510);
                                    c4dxA0019.A01(new C1RA(intentFilter19, c1r6.A0A, c1hn), intentFilter19, null);
                                    C02M.A00(1036065606);
                                    C4DX c4dxA0020 = C1R7.A00(c1r8);
                                    IntentFilter intentFilter20 = new IntentFilter();
                                    intentFilter20.addAction("com.facebook.orca.ACTION_NETWORK_CONNECTIVITY_CHANGED");
                                    intentFilter20.addAction("com.facebook.zero.ACTION_ZERO_REFRESH_TOKEN");
                                    C02M.A05("BroadcastReceiverRegistryEntry registerReceiver(com.facebook.zero.LocalZeroTokenManagerReceiverRegistration)", 1049067558);
                                    c4dxA0020.A01(new C1RA(intentFilter20, c1r6.A0B, c1hn), intentFilter20, handler);
                                    C02M.A00(395179656);
                                    C4DX c4dxA0021 = C1R7.A00(c1r8);
                                    IntentFilter intentFilter21 = new IntentFilter();
                                    intentFilter21.addAction("com.facebook.zero.ACTION_ZERO_INTERSTITIAL_REFRESH");
                                    intentFilter21.addAction("com.facebook.growth.constants.nux_completed");
                                    intentFilter21.addAction("com.facebook.orca.login.AuthStateMachineMonitor.LOGIN_COMPLETE");
                                    C02M.A05("BroadcastReceiverRegistryEntry registerReceiver(com.facebook.zero.service.ZeroInterstitialEligibilityManager.LocalZeroInterstitialEligibilityManagerReceiverRegistration)", -1295935696);
                                    c4dxA0021.A01(new C1RA(intentFilter21, c1r6.A0D, c1hn), intentFilter21, handler);
                                    C02M.A00(-1940129750);
                                    i4 = -10719087;
                                    C02M.A00(i4);
                                    return;
                                } catch (Throwable th5) {
                                    th = th5;
                                    i2 = -23750951;
                                    break;
                                }
                            case 146:
                                C1AW c1aw = (C1AW) C272118f.A01(66837);
                                C02M.A05("INeedInitForEventBusRegister-RegisterEventBusSubscribers", -1268039904);
                                try {
                                    C02M.A05("INeedInitForEventBusRegister-RegisterEventBusSubscribers#construct", 449869580);
                                    try {
                                        Set<C31A> set = c1aw.A00;
                                        C02M.A00(1264703301);
                                        for (C31A c31a : set) {
                                            c31a.A00.A09(c31a);
                                        }
                                        i4 = 1406397149;
                                        C02M.A00(i4);
                                        return;
                                    } catch (Throwable th6) {
                                        C02M.A00(1032633993);
                                        throw th6;
                                    }
                                } catch (Throwable th7) {
                                    th = th7;
                                    i2 = 2032162314;
                                    break;
                                }
                            case 147:
                                C1AY c1ay = (C1AY) C272118f.A01(67312);
                                C47H c47h = (C47H) c1ay.A01.A00.get();
                                C1BV c1bv = (C1BV) c1ay.A00.A00.get();
                                C27561Aa c27561Aa = (C27561Aa) c47h;
                                for (int[] iArr : c27561Aa.A00) {
                                    c1bv.A00(c27561Aa, iArr);
                                }
                                return;
                            case 148:
                                C272118f.A01(66838);
                                Set setA0A = AbstractC272018e.A0A(103);
                                C24750yX.A0C(setA0A);
                                Set setA02 = C272118f.A02(66);
                                C24750yX.A0C(setA02);
                                C28961Hb<C4CN> c28961HbA00 = C28961Hb.A00(setA0A, setA02);
                                FbSharedPreferences fbSharedPreferences = (FbSharedPreferences) C272118f.A01(65663);
                                for (C4CN c4cn : c28961HbA00) {
                                    if (!c4cn.A01.getAndSet(true)) {
                                        C28051Cd c28051Cd = c4cn.A00;
                                        if (c28051Cd == null) {
                                            throw new IllegalArgumentException();
                                        }
                                        fbSharedPreferences.CmZ(c4cn, c28051Cd);
                                    }
                                }
                                return;
                            case 149:
                                C27691Aq c27691Aq = (C27691Aq) C272118f.A01(67663);
                                try {
                                    final Method declaredMethod = C0Yl.class.getDeclaredMethod("discoverAndInitialize", Bundle.class);
                                    declaredMethod.setAccessible(true);
                                    final Context context = c27691Aq.A00;
                                    new Handler(Looper.getMainLooper()).postAtFrontOfQueue(new Runnable() { // from class: X.1Ay
                                        public static final String __redex_internal_original_name = "AndroidxExplicitInitializer$init$1";

                                        @Override // java.lang.Runnable
                                        public final void run() {
                                            if (!C24750yX.areEqual(Looper.getMainLooper(), Looper.myLooper())) {
                                                throw C18N.A0k();
                                            }
                                            C24750yX.A0C(AbstractC16310gs.A02);
                                        }
                                    });
                                    return;
                                } catch (NoSuchMethodException e) {
                                    throw AnonymousClass001.A0U(e);
                                }
                            case MapboxConstants.ANIMATION_DURATION_SHORT /* 150 */:
                                ((InterfaceC88544Ar) C272118f.A01(147530)).start();
                                return;
                            case 162:
                                AbstractC272018e.A08(this.A00, null, 67676);
                                if (C272118f.A01(131141) != C02P.A0X) {
                                    AnonymousClass192.A00.A00();
                                    executor = (Executor) C272118f.A01(16422);
                                    runnable = RunnableC27891Bk.A00;
                                    executor.execute(runnable);
                                    return;
                                }
                                return;
                            case 164:
                                AbstractC272018e.A08(this.A00, null, 16538);
                                Context contextA007 = FbInjector.A02 == null ? FbInjector.A00() : FbInjector.A02;
                                boolean zAc4 = true;
                                if (EndToEnd.isRunningEndToEndTest()) {
                                    Fury.A05 = true;
                                    Fury.A04 = true;
                                    Fury.A03 = true;
                                    z = false;
                                    z2 = false;
                                    z3 = true;
                                    z4 = true;
                                    z5 = true;
                                } else {
                                    C24750yX.A0G(contextA007, 0);
                                    C16390h0 c16390h0A01 = C16320gt.A01(contextA007);
                                    if (c16390h0A01.A58) {
                                        int i7 = c16390h0A01.A0S;
                                        boolean z7 = Fury.A04;
                                        if (i7 >= 1) {
                                            boolean z8 = new Random().nextInt(i7) == 0;
                                            Fury.A04 = z8;
                                            if (!c16390h0A01.A5C || (!Fury.A04 && !c16390h0A01.A5D)) {
                                                zAc4 = false;
                                            }
                                            Fury.A05 = zAc4;
                                            Fury.A03 = c16390h0A01.A53;
                                            InterfaceC90234Iy interfaceC90234Iy4 = (InterfaceC90234Iy) AbstractC272018e.A08(FbInjector.A02 == null ? FbInjector.A00() : FbInjector.A02, null, 65552);
                                            FbUserSession fbUserSession4 = C19p.A07;
                                            C1BN.A06(interfaceC90234Iy4);
                                            zAc4 = ((MobileConfigUnsafeContext) C1CO.A08()).Ac4(2342160754452476759L);
                                            z = c16390h0A01.A57;
                                            z2 = c16390h0A01.A54;
                                            z3 = c16390h0A01.A55;
                                            z4 = c16390h0A01.A5B;
                                            z5 = c16390h0A01.A5A;
                                        }
                                    }
                                }
                                Fury.A00(contextA007, zAc4, z, z2, z3, z4, z5);
                                return;
                            case 166:
                                C272118f.A01(68479);
                                Context contextA008 = FbInjector.A02 == null ? FbInjector.A00() : FbInjector.A02;
                                C24750yX.A0C(contextA008);
                                InterfaceC90234Iy interfaceC90234Iy5 = (InterfaceC90234Iy) AbstractC272018e.A08(contextA008, null, 65552);
                                FbUserSession fbUserSession5 = C19p.A07;
                                C1BN.A06(interfaceC90234Iy5);
                                return;
                            case 172:
                                AbstractC272018e.A08(this.A00, null, 67675);
                                Context contextA009 = FbInjector.A02 == null ? FbInjector.A00() : FbInjector.A02;
                                C24750yX.A0C(contextA009);
                                InterfaceC90234Iy interfaceC90234Iy6 = (InterfaceC90234Iy) AbstractC272018e.A08(contextA009, null, 65552);
                                FbUserSession fbUserSession6 = C19p.A07;
                                C1BN.A06(interfaceC90234Iy6);
                                MobileConfigUnsafeContext mobileConfigUnsafeContext2 = (MobileConfigUnsafeContext) C1CO.A08();
                                if (mobileConfigUnsafeContext2.Ac4(36313875475210124L)) {
                                    final C1HI c1hi = (C1HI) C272118f.A01(16539);
                                    int iAxI = (int) mobileConfigUnsafeContext2.AxI(36595350452177652L);
                                    boolean zAc42 = mobileConfigUnsafeContext2.Ac4(36313875475668881L);
                                    int iAxI2 = (int) mobileConfigUnsafeContext2.AxI(36595350452505333L);
                                    if (iAxI > 0) {
                                        c1hi.mBuffer = new byte[iAxI];
                                    }
                                    c1hi.A01 = zAc42;
                                    c1hi.A00 = iAxI2;
                                    if (iAxI2 != 3 && zAc42) {
                                        C17000jT.A03(new InterfaceC17040jX() { // from class: X.3OS
                                            @Override // p000X.InterfaceC17040jX
                                            public void BR5(Thread thread, Throwable th8) {
                                                c1hi.A00(th8);
                                            }
                                        }, SimpleTrafficTransportMonitor.INSTANCE_KEY_CACHE_SIZE);
                                    }
                                    C17000jT.A03(new InterfaceC17040jX() { // from class: X.1HK
                                        @Override // p000X.InterfaceC17040jX
                                        public void BR5(Thread thread, Throwable th8) {
                                            c1hi.A00(th8);
                                        }
                                    }, -100);
                                    return;
                                }
                                return;
                            case 174:
                                C272118f.A01(16468);
                                if (AbstractC272018e.A05(66263) == TriState.YES) {
                                    C272118f.A01(49713);
                                    return;
                                }
                                return;
                            case 180:
                                final C32131Yd c32131Yd = (C32131Yd) AbstractC272018e.A08(this.A00, null, 67003);
                                Context contextA0010 = FbInjector.A02 == null ? FbInjector.A00() : FbInjector.A02;
                                C24750yX.A0C(contextA0010);
                                InterfaceC90234Iy interfaceC90234Iy7 = (InterfaceC90234Iy) AbstractC272018e.A08(contextA0010, null, 65552);
                                FbUserSession fbUserSession7 = C19p.A07;
                                final FbUserSession fbUserSessionA06 = C1BN.A06(interfaceC90234Iy7);
                                InterfaceC90164Io interfaceC90164IoA082 = C1CO.A08();
                                final Context contextA0011 = FbInjector.A02 == null ? FbInjector.A00() : FbInjector.A02;
                                C24750yX.A0C(contextA0011);
                                final C273418w c273418wA00 = C273518x.A00(66087);
                                final C273418w c273418wA002 = C273518x.A00(49268);
                                final C32141Yf c32141Yf = (C32141Yf) C272118f.A01(16639);
                                final C32171Yi c32171YiA00 = c32141Yf.A00(EnumC32161Yh.FCM);
                                final C1Z5 c1z5 = new C1Z5(interfaceC90164IoA082);
                                final String str3 = C30851Pw.A00((C30851Pw) C272118f.A01(114698)).A01;
                                ((InterfaceC88614Az) C272118f.A01(147528)).DDo(C0RG.A0C, C0RG.A01, new Runnable() { // from class: X.1Z6
                                    public static final String __redex_internal_original_name = "InitPushabilityCheck$init$registerRunnable$1";

                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        FbUserSession fbUserSession8 = fbUserSessionA06;
                                        C4JT c4jt = (C4JT) AbstractC29061Hl.A06(fbUserSession8, 16586);
                                        C1Z5 c1z52 = c1z5;
                                        Context context2 = contextA0011;
                                        String str4 = str3;
                                        Boolean boolValueOf = Boolean.valueOf(BackgroundStartupDetector.Companion.A07());
                                        C32141Yf c32141Yf2 = c32141Yf;
                                        C99014ju c99014ju = new C99014ju(fbUserSession8, c273418wA00, c273418wA002, c32171YiA00, c32141Yf2);
                                        C24750yX.A0I(c4jt, c1z52);
                                        MobileConfigUnsafeContext mobileConfigUnsafeContext3 = (MobileConfigUnsafeContext) c1z52.A00;
                                        if (mobileConfigUnsafeContext3.Ac4(36322074566216233L)) {
                                            long jAxI = mobileConfigUnsafeContext3.AxI(36603549544225682L);
                                            C46079Lpg c46079Lpg = new C46079Lpg();
                                            c46079Lpg.A00 = c4jt;
                                            c46079Lpg.A02 = c1z52;
                                            c46079Lpg.A01 = c99014ju;
                                            c46079Lpg.A04 = str4;
                                            c46079Lpg.A03 = boolValueOf;
                                            c46079Lpg.A05 = "FCM";
                                            c46079Lpg.A06 = "IRIS";
                                            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                            MNT.A00 = c46079Lpg;
                                            C101894pN c101894pN = new C101894pN(PushabilityCheckerWorker.class);
                                            c101894pN.A01(jAxI, TimeUnit.MILLISECONDS);
                                            C44L.A00(context2).A03(c101894pN.A00());
                                        }
                                        if (mobileConfigUnsafeContext3.Ac4(36322074567002669L)) {
                                            long jAxI2 = mobileConfigUnsafeContext3.AxI(36603549544225682L);
                                            C46079Lpg c46079Lpg2 = new C46079Lpg();
                                            c46079Lpg2.A00 = c4jt;
                                            c46079Lpg2.A02 = c1z52;
                                            c46079Lpg2.A01 = c99014ju;
                                            c46079Lpg2.A04 = str4;
                                            c46079Lpg2.A03 = boolValueOf;
                                            c46079Lpg2.A05 = "FBNS";
                                            c46079Lpg2.A06 = "IRIS";
                                            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                            MNT.A00 = c46079Lpg2;
                                            C101894pN c101894pN2 = new C101894pN(PushabilityCheckerWorker.class);
                                            c101894pN2.A01(jAxI2, TimeUnit.MILLISECONDS);
                                            C44L.A00(context2).A03(c101894pN2.A00());
                                        }
                                    }
                                }, "Initiate pushability healthcheck");
                                return;
                            case 181:
                                C1YP c1yp = (C1YP) AbstractC272018e.A08(this.A00, null, 67002);
                                InterfaceC76673fl interfaceC76673fl = c1yp.A01.A00.A00;
                                AbstractC272018e.A08(null, interfaceC76673fl, 66486);
                                FbUserSession fbUserSession8 = c1yp.A00;
                                final InterfaceC90164Io interfaceC90164IoA083 = C1CO.A08();
                                Context contextA0012 = FbInjector.A00();
                                C24750yX.A0C(contextA0012);
                                A02(contextA0012, fbUserSession8, interfaceC76673fl, new C271918d(interfaceC76673fl, 66216), c1yp, new C4DV() { // from class: X.1YS
                                    @Override // p000X.C4DV
                                    public int B8E() {
                                        return C18N.A08(interfaceC90164IoA083, 36603549542980496L);
                                    }

                                    @Override // p000X.C4DV
                                    public boolean BDf() {
                                        return ((MobileConfigUnsafeContext) interfaceC90164IoA083).Ac4(36322074566806059L);
                                    }

                                    @Override // p000X.C4DV
                                    public boolean BDg() {
                                        return C18N.A1X(interfaceC90164IoA083, 36322074567264817L);
                                    }

                                    @Override // p000X.C4DV
                                    public boolean BDh() {
                                        return ((MobileConfigUnsafeContext) interfaceC90164IoA083).Ac4(36322074566085160L);
                                    }

                                    @Override // p000X.C4DV
                                    public boolean BDu() {
                                        return C18N.A1X(interfaceC90164IoA083, 36322074566478378L);
                                    }

                                    @Override // p000X.C4DV
                                    public int BKC() {
                                        return (int) ((MobileConfigUnsafeContext) interfaceC90164IoA083).AxI(36603549542849423L);
                                    }
                                }, interfaceC90164IoA083, new C63922v0(c1yp, contextA0012, 4));
                                return;
                            case 182:
                                C272118f.A01(148127);
                                C272118f.A01(66100);
                                Context contextA0013 = FbInjector.A02 == null ? FbInjector.A00() : FbInjector.A02;
                                C24750yX.A0C(contextA0013);
                                if (C16320gt.A01(contextA0013).A8D && ((C4BJ) C272118f.A01(66262)).BYw()) {
                                    C02M.A05("FBReliableMediaInitializer", 464633622);
                                    try {
                                        FBReliableMediaMonitor fBReliableMediaMonitor = (FBReliableMediaMonitor) C272118f.A01(131470);
                                        Context contextA0H = C18P.A0H();
                                        C24750yX.A0C(contextA0H);
                                        boolean z9 = C16320gt.A01(contextA0H).A8E;
                                        synchronized (fBReliableMediaMonitor) {
                                            ((ReliableMediaMonitor) fBReliableMediaMonitor.A05.getValue()).initializeTigonRMDService(z9);
                                        }
                                        i4 = 1559516377;
                                        C02M.A00(i4);
                                        return;
                                    } catch (Throwable th8) {
                                        th = th8;
                                        i2 = 774828978;
                                        break;
                                    }
                                } else {
                                    return;
                                }
                            case 189:
                                AbstractC272018e.A08(this.A00, null, 68474);
                                C1CY.A00();
                                return;
                            case 195:
                                C29231Ie c29231Ie = (C29231Ie) C272118f.A01(67721);
                                InterfaceC90234Iy interfaceC90234Iy8 = (InterfaceC90234Iy) AbstractC272018e.A05(65552);
                                FbUserSession fbUserSession9 = C19p.A07;
                                C1BN.A06(interfaceC90234Iy8);
                                ((C29251Ig) c29231Ie.A00.A00.get()).A02();
                                return;
                            case 198:
                                ((C28581Fi) C272118f.A01(67726)).A00();
                                return;
                            case 203:
                                C272118f.A01(16544);
                                InterfaceC90234Iy interfaceC90234Iy9 = (InterfaceC90234Iy) AbstractC272018e.A08(FbInjector.A02 == null ? FbInjector.A00() : FbInjector.A02, null, 65552);
                                FbUserSession fbUserSession10 = C19p.A07;
                                C1BN.A06(interfaceC90234Iy9);
                                ((MobileConfigUnsafeContext) C1CO.A08()).Ac4(36314163236118655L);
                                return;
                            case 204:
                                C1CZ.A00((C1CZ) C272118f.A01(67729));
                                return;
                            case 206:
                                AbstractC272018e.A08(this.A00, null, 68490);
                                C18960nH.A0F("HalfnosisInitializer", "Halfnosis is not enabled!");
                                C18960nH.A0O("LongtailVoltronAppInit", "HalfnosisInitializer: %s", "fail");
                                return;
                            case 209:
                                M4aMessageQueueDoctorInitializer m4aMessageQueueDoctorInitializer = (M4aMessageQueueDoctorInitializer) C272118f.A01(0);
                                if (((Boolean) m4aMessageQueueDoctorInitializer.A00.get()).booleanValue()) {
                                    m4aMessageQueueDoctorInitializer.A01();
                                    return;
                                }
                                return;
                            case 210:
                                C272118f.A01(16468);
                                ((C4FF) C272118f.A01(66087)).BjB();
                                return;
                            case 212:
                                AbstractC272018e.A08(this.A00, null, 67491);
                                if (C272118f.A01(131141) == C02P.A0Q) {
                                    Context contextA0014 = FbInjector.A02 == null ? FbInjector.A00() : FbInjector.A02;
                                    C24750yX.A0C(contextA0014);
                                    InterfaceC90234Iy interfaceC90234Iy10 = (InterfaceC90234Iy) AbstractC272018e.A08(contextA0014, null, 65552);
                                    FbUserSession fbUserSession11 = C19p.A07;
                                    FbUserSession fbUserSessionA062 = C1BN.A06(interfaceC90234Iy10);
                                    ReqContext reqContextA04 = C03H.A04(C1B1.__redex_internal_original_name, 0);
                                    try {
                                        C27881Bj c27881Bj = (C27881Bj) C272118f.A01(68223);
                                        C0Js c0Js = (C0Js) C272118f.A01(65750);
                                        c27881Bj.A01 = c0Js.now();
                                        C02M.A05(C1B1.__redex_internal_original_name, -1946318627);
                                        try {
                                            Context contextA0015 = FbInjector.A00();
                                            C24750yX.A0F(contextA0015);
                                            C24750yX.A0G(contextA0015, 0);
                                            C16390h0 c16390h0A012 = C16320gt.A01(contextA0015);
                                            if (contextA0015 instanceof InterfaceC24200xI) {
                                                MessengerApplication messengerApplication = (MessengerApplication) ((InterfaceC24200xI) contextA0015);
                                                c27881Bj.A03 = messengerApplication.A00;
                                                c27881Bj.A04 = messengerApplication.A02;
                                            }
                                            c27881Bj.A00 = BackgroundStartupDetector._coldStartMode;
                                            boolean zA07 = true;
                                            if (c16390h0A012.ABL) {
                                                if (C24620yF.A02(BackgroundStartupDetector._coldStartMode)) {
                                                    zA07 = false;
                                                }
                                            } else if (c16390h0A012.ABG) {
                                                zA07 = BackgroundStartupDetector.Companion.A07();
                                            } else {
                                                Boolean bool = C14310dO.A04.A01;
                                                if (bool == null || !bool.booleanValue()) {
                                                }
                                            }
                                            c27881Bj.A05 = zA07;
                                            if (!(c16390h0A012.A5O && zA07) && (!c16390h0A012.A43 || AbstractC27921Bn.A00())) {
                                                ((C27971Bt) AbstractC272018e.A05(67490)).A00(fbUserSessionA062, CallerContext.A09(C1B1.class, "fg_prefetch"), (BlueServiceOperationFactory) AbstractC272018e.A05(65947), EnumC28011By.A0M);
                                                i5 = 1090340858;
                                            } else {
                                                i5 = 474719564;
                                            }
                                            C02M.A00(i5);
                                            c27881Bj.A02 = c0Js.now();
                                            if (reqContextA04 != null) {
                                                reqContextA04.close();
                                                return;
                                            }
                                            return;
                                        } catch (Throwable th9) {
                                            C02M.A00(-181585630);
                                            c27881Bj.A02 = c0Js.now();
                                            throw th9;
                                        }
                                    } catch (Throwable th10) {
                                        try {
                                            throw th10;
                                        } catch (Throwable th11) {
                                            C0GM.A00(reqContextA04, th10);
                                            throw th11;
                                        }
                                    }
                                }
                                return;
                            case 213:
                                C272118f.A01(67948);
                                if (C272118f.A01(131141) == C02P.A0Q) {
                                    Context contextA0016 = FbInjector.A02 == null ? FbInjector.A00() : FbInjector.A02;
                                    if (contextA0016 != null) {
                                        if (C16320gt.A01(contextA0016).AB0) {
                                            final FbUserSession fbUserSessionA022 = ((C19p) C272118f.A01(66011)).A02();
                                            executor = (Executor) C272118f.A01(16414);
                                            runnable = new Runnable() { // from class: X.3ti
                                                public static final String __redex_internal_original_name = "MessengerCloseConnectionsAppInit$initCloseConnectionsFetchLater$1";

                                                @Override // java.lang.Runnable
                                                public final void run() {
                                                    C57072h1 c57072h1 = (C57072h1) AbstractC29061Hl.A06(fbUserSessionA022, 67950);
                                                    C02M.A05("CloseConnectionsPrefetcher.prefetchRankingScores", -507679711);
                                                    try {
                                                        C57072h1.A07 = (int) ((MobileConfigUnsafeContext) C31991Xn.A01((C31991Xn) c57072h1.A04.A00.get())).AxI(72624439527540354L);
                                                        ((C1RX) c57072h1.A06.A00.get()).A0I("inbox_tray/fetch_rs/start");
                                                        C1ON.A00().Cjl(new PrefetchRankScoreStart());
                                                        ListenableFuture listenableFutureA03 = ((C36001gz) c57072h1.A05.A00.get()).A03(C57072h1.A07);
                                                        C24750yX.A0C(listenableFutureA03);
                                                        C1E6.A0E(new C4NI(c57072h1, 1), listenableFutureA03, (Executor) C272118f.A01(16414));
                                                        C02M.A00(-1217943868);
                                                    } catch (Throwable th12) {
                                                        C02M.A00(-338738147);
                                                        throw th12;
                                                    }
                                                }
                                            };
                                            executor.execute(runnable);
                                            return;
                                        }
                                        return;
                                    }
                                    C24750yX.A08();
                                    break;
                                } else {
                                    return;
                                }
                            case 214:
                                C272118f.A01(16468);
                                if (C0y3.A00() <= 0 || AbstractC272018e.A05(66263) != TriState.YES) {
                                    return;
                                }
                                C47937Mqo c47937Mqo = new C47937Mqo(FbInjector.A00());
                                Context context2 = c47937Mqo.A00;
                                context2.bindService(C18N.A0E(context2, MessengerInstacrashLoopBugReportService.class), c47937Mqo.A01, 513);
                                return;
                            case 230:
                                final Application application2 = this.A00;
                                AbstractC272018e.A08(application2, null, 281);
                                C24750yX.A0G(application2, 0);
                                executor = (Executor) C272118f.A01(16437);
                                runnable = new Runnable() { // from class: X.03d
                                    public static final String __redex_internal_original_name = "MprotectMessengerAppInit$mprotectCode$1";

                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        String str4;
                                        String str5;
                                        Object[] objArr;
                                        String str6;
                                        Object[] objArrA1Z;
                                        Application application3 = application2;
                                        C16390h0 c16390h0A013 = C16320gt.A01(application3);
                                        if (!C0w6.A03(application3, Experiments.IS_MLOCK_TEST_ENABLED) || !c16390h0A013.A5G) {
                                            DalvikInternals.mprotectExecCode();
                                            return;
                                        }
                                        application3.getPackageName();
                                        Object obj = AbstractC16650im.A01;
                                        synchronized (obj) {
                                            if (AbstractC16650im.A00 != null) {
                                                AbstractC16560id.A01("ExperimentConfigurator", "Experiment already running, skipping");
                                                return;
                                            }
                                            String str7 = c16390h0A013.A2V;
                                            if (str7 == null) {
                                                C16390h0.A00(str7);
                                                throw C0RU.createAndThrow();
                                            }
                                            if (str7.isEmpty()) {
                                                str4 = "ExperimentConfigurator";
                                                str6 = "No json config found, nothing to do";
                                            } else {
                                                int length = str7.length();
                                                str4 = "ExperimentConfigurator";
                                                if (length > 10000) {
                                                    str6 = "JSON config too large (%d bytes), skipping";
                                                    objArrA1Z = AnonymousClass001.A1Z(length);
                                                    AbstractC16560id.A03(str4, str6, objArrA1Z);
                                                }
                                                AbstractC16560id.A03("ExperimentConfigurator", "Running experiment with config: %s", str7);
                                                ArrayList arrayListA0t = AnonymousClass001.A0t();
                                                try {
                                                    JSONArray jSONArray = new JSONArray(str7);
                                                    for (int i8 = 0; i8 < jSONArray.length(); i8++) {
                                                        try {
                                                            C0HF c0hfA00 = AbstractC16650im.A00(jSONArray.getJSONObject(i8));
                                                            if (c0hfA00 != null) {
                                                                arrayListA0t.add(c0hfA00);
                                                            }
                                                        } catch (JSONException e2) {
                                                            AbstractC16560id.A03("ExperimentConfigurator", "Error parsing config object at index %d: %s", Integer.valueOf(i8), e2.getMessage());
                                                        }
                                                    }
                                                } catch (Exception e3) {
                                                    AbstractC16560id.A02("ExperimentConfigurator", "Error parsing JSON array: %s", e3.getMessage());
                                                }
                                                if (!arrayListA0t.isEmpty()) {
                                                    synchronized (obj) {
                                                        if (AbstractC16650im.A00 == null) {
                                                            C0HG c0hg = new C0HG(arrayListA0t);
                                                            AbstractC16650im.A00 = c0hg;
                                                            str5 = "Experiment completed: %d configs executed";
                                                            objArr = new Object[]{Integer.valueOf(C0HG.A01(c0hg, false).size())};
                                                        } else {
                                                            str5 = "Experiment already running, skipping";
                                                            objArr = new Object[0];
                                                        }
                                                        AbstractC16560id.A03("ExperimentConfigurator", str5, objArr);
                                                    }
                                                    return;
                                                }
                                                str6 = " No valid optimization configs parsed from JSON";
                                            }
                                            objArrA1Z = new Object[0];
                                            AbstractC16560id.A03(str4, str6, objArrA1Z);
                                        }
                                    }
                                };
                                executor.execute(runnable);
                                return;
                            case 283:
                                AbstractC272018e.A08(this.A00, null, 67671);
                                if (C17890lF.A00().A05()) {
                                    C24750yX.A0K(FbInjector.A00(), "null cannot be cast to non-null type com.facebook.base.app.commonapi.ApplicationCommon");
                                    final C1GO c1go = (C1GO) C272118f.A01(65725);
                                    long jA00 = AbstractC18730mj.A00();
                                    C02M.A05("AppStateManager.notifyApplicationOnCreateComplete", -1344909247);
                                    try {
                                        c1go.A0Y = jA00;
                                        ((FbSharedPreferences) c1go.A0D.A00.get()).CmV(new Runnable() { // from class: X.1IV
                                            public static final String __redex_internal_original_name = "AppStateManager$notifyApplicationOnCreateComplete$1";

                                            @Override // java.lang.Runnable
                                            public final void run() {
                                                C1GO.A02(c1go);
                                            }
                                        });
                                        ((C273618z) c1go.A06.A00.get()).A03(new AbstractC68673Co() { // from class: X.1IW
                                            @Override // p000X.AbstractC68673Co
                                            public Executor A00() {
                                                C1GO c1go2 = c1go;
                                                C28051Cd c28051Cd2 = C1GO.A0q;
                                                return (Executor) c1go2.A0A.A00.get();
                                            }

                                            @Override // p000X.AbstractC68673Co
                                            public void A01() {
                                                C1GO c1go2 = c1go;
                                                long jNow = C1GO.A00(c1go2).now();
                                                c1go2.A0X = jNow;
                                                AbstractC32191Yk.A00 = jNow;
                                            }
                                        });
                                        i4 = 514270071;
                                        C02M.A00(i4);
                                        return;
                                    } catch (Throwable th12) {
                                        th = th12;
                                        i2 = -1459104595;
                                        break;
                                    }
                                } else {
                                    return;
                                }
                            case 299:
                                C272118f.A01(49295);
                                ((C19p) C272118f.A01(66011)).A02();
                                if (((MobileConfigUnsafeContext) C1CO.A03()).Ac4(72343136349726305L)) {
                                    A01();
                                    return;
                                }
                                if (!((MobileConfigUnsafeContext) C1CO.A03()).Ac4(72339885076778458L) || A19() || EndToEnd.isRunningEndToEndTest()) {
                                    if (!((MobileConfigUnsafeContext) C1CO.A03()).Ac4(72343136349791842L)) {
                                        return;
                                    }
                                    zA1X = A19();
                                    if (!zA1X) {
                                        return;
                                    }
                                }
                                ((FbVpsController) C272118f.A01(49291)).A0C();
                                return;
                            case 311:
                                C272118f.A01(49295);
                                if (A19() || EndToEnd.isRunningEndToEndTest() || (str = C08660Gj.A01.A00) == null || !str.equals("com.facebook.katana.IntentUriHandler")) {
                                    return;
                                }
                                ((FbVpsController) C272118f.A01(49291)).A0C();
                                return;
                            case 312:
                                C272118f.A01(49295);
                                ((C19p) C272118f.A01(66011)).A02();
                                String str4 = C08660Gj.A01.A00;
                                if (str4 == null || !str4.equals(C31531Us.A00)) {
                                    return;
                                }
                                zA1X = C18N.A1X(C1CO.A03(), 72339885071732133L);
                                if (!zA1X) {
                                }
                                ((FbVpsController) C272118f.A01(49291)).A0C();
                                return;
                            case 343:
                                QuickPerformanceLogger quickPerformanceLogger = ((C1FW) C272118f.A01(67723)).A00;
                                if (quickPerformanceLogger != null) {
                                    C02M.A05("QplAppInit.doReplayQpl", -1291911971);
                                    try {
                                        AbstractC25100zr.A00.A00(quickPerformanceLogger);
                                        i4 = -1760557996;
                                        C02M.A00(i4);
                                        return;
                                    } catch (Throwable th13) {
                                        th = th13;
                                        i2 = 1926187958;
                                        break;
                                    }
                                } else {
                                    return;
                                }
                            case 344:
                                C272118f.A01(67723);
                                ConditionVariable conditionVariable2 = C1FW.A01;
                                if (C1FS.A00) {
                                    return;
                                }
                                Object objA012 = C272118f.A01(16496);
                                if (((QuickPerformanceLoggerGKs) objA012).useEnhancedInit()) {
                                    if (objA012 == null) {
                                        objA012 = C272118f.A01(16496);
                                    }
                                    if (((QuickPerformanceLoggerGKs) objA012).getEnhancedInitStageTransitStrategy() == 1) {
                                        executor = (Executor) C272118f.A01(16422);
                                        runnable = new Runnable() { // from class: X.3aM
                                            public static final String __redex_internal_original_name = "QplAppInit$transitQPLToMatureStage$1";

                                            @Override // java.lang.Runnable
                                            public final void run() {
                                                ((C28761Gd) C272118f.A01(16980)).A02();
                                            }
                                        };
                                        executor.execute(runnable);
                                        return;
                                    }
                                    return;
                                }
                                return;
                            default:
                                A13(this, i);
                                return;
                        }
                }
            }
            throw C0RU.createAndThrow();
        }
        C272118f.A01(16468);
        ((C273618z) C272118f.A01(67309)).A01();
        contextA00 = FbInjector.A00();
        InterfaceC90234Iy interfaceC90234Iy11 = (InterfaceC90234Iy) AbstractC272018e.A08(contextA00, null, 65552);
        FbUserSession fbUserSession12 = C19p.A07;
        C1BN.A06(interfaceC90234Iy11);
        ((MessengerApplication) (FbInjector.A02 != null ? FbInjector.A00() : FbInjector.A02)).A0S();
        return;
        C02M.A00(i2);
        throw th;
    }
}
