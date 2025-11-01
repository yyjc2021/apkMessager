package p000X;

import android.content.Context;
import android.os.Handler;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.auth.viewercontext.ViewerContext;
import com.facebook.djinni.msys.infra.McfReference;
import com.facebook.inject.FbInjector;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;
import com.facebook.msys.config.infranosqlite.MsysInfraNoSqliteObjectHolder;
import com.facebook.msys.mca.Mailbox;
import com.facebook.msys.mci.AccountSession;
import com.facebook.msys.mci.NetworkSession;
import com.facebook.msys.mci.RedactedString;
import com.facebook.p104rp.platform.metaai.rsys.pregeneratesdp.gen.PregenerateSdp;
import com.facebook.rsys.appdrivenaudio.gen.AudioStateManagerProxy;
import com.facebook.rsys.appinfo.gen.AppInfo;
import com.facebook.rsys.audio.gen.AudioProxy;
import com.facebook.rsys.audiomixerholder.gen.AudioMixerHolder;
import com.facebook.rsys.audiomodule.gen.AudioModule;
import com.facebook.rsys.base.gen.FeatureHolder;
import com.facebook.rsys.call.datamessage.gen.DataMessage;
import com.facebook.rsys.callcontext.gen.CallContext;
import com.facebook.rsys.callintent.gen.CallIntent;
import com.facebook.rsys.callintent.gen.CallIntentCreationResult;
import com.facebook.rsys.callintent.gen.CallIntentFactoryListener;
import com.facebook.rsys.callmanager.callclient.gen.CallClient;
import com.facebook.rsys.callmanager.callclient.gen.CallManagerCallClient;
import com.facebook.rsys.callmanager.callclient.gen.CallManagerCallClientCallbacks;
import com.facebook.rsys.callmanager.callintentcommon.gen.InitCallCallback;
import com.facebook.rsys.callmanager.callintentcommon.gen.InitCallConfig;
import com.facebook.rsys.callmanager.gen.AppModelListener;
import com.facebook.rsys.callmanager.gen.Call;
import com.facebook.rsys.callmanager.gen.CallApi;
import com.facebook.rsys.callmanager.gen.CallManagerClient;
import com.facebook.rsys.callmanager.gen.CallManagerConfig;
import com.facebook.rsys.callmanager.gen.UserContext;
import com.facebook.rsys.camera.gen.CameraProxy;
import com.facebook.rsys.corefeature.gen.CoreFeatureFactory;
import com.facebook.rsys.crypto.gen.CryptoContextHolder;
import com.facebook.rsys.cryptocontextfactory.gen.CryptoContextFactory;
import com.facebook.rsys.devicestats.gen.BatteryStatsReader;
import com.facebook.rsys.devicestats.gen.DeviceStatsApi;
import com.facebook.rsys.devxcallagent.gen.DevXAgentCallApi;
import com.facebook.rsys.devxcallagent.gen.DevXAgentCallConfig;
import com.facebook.rsys.environmentvariables.gen.EnvironmentVariablesProxy;
import com.facebook.rsys.execution.gen.Task;
import com.facebook.rsys.execution.gen.TaskExecutor;
import com.facebook.rsys.filelogging.gen.LogFile;
import com.facebook.rsys.groupexpansion.gen.GroupExpansionProxy;
import com.facebook.rsys.groupexpansion.msys.gen.GroupExpansionMsysProxy;
import com.facebook.rsys.legacyvideorenderer.gen.LegacyVideoRenderer;
import com.facebook.rsys.log.gen.LogPersistenceProxy;
import com.facebook.rsys.mediastats.gen.MediaStatsApi;
import com.facebook.rsys.outgoingcallconfig.gen.OutgoingCallConfig;
import com.facebook.rsys.overlayconfigmanager.OverlayConfigManagerHolder;
import com.facebook.rsys.transport.gen.SignalingMessage;
import com.facebook.rsys.transport.gen.SignalingTransportProxy;
import com.facebook.rsys.turnallocation.gen.TurnAllocationProxy;
import com.facebook.rsys.turnallocation.msys.gen.TurnAllocationMsysProxy;
import com.facebook.rsys.videorender.gen.VideoRenderApi;
import com.facebook.rsys.videorender.gen.VideoRenderProxy;
import com.facebook.rsys.videosubscriptions.gen.VideoSubscriptionsApi;
import com.facebook.rtc.fbwebrtc.overlayconfig.overlayconfiglayer.OverlayConfigLayerInterface;
import com.facebook.webrtc.config.WebrtcConfigInterface;
import com.facebook.webrtc.models.FbWebrtcDataMessage;
import com.facebook.webrtc.models.FbWebrtcGenericDataMessage;
import com.facebook.xanalytics.XAnalyticsAdapterHolder;
import com.google.common.util.concurrent.SettableFuture;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CancellationException;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Executor;
import java.util.function.Supplier;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import org.webrtc.ContextUtils;
import redex.C$StoreFenceHelper;

/* renamed from: X.8SP, reason: invalid class name */
/* loaded from: classes5.dex */
public final class C8SP implements InterfaceC22226Ai4 {
    public static final C8SP $redex_init_class = null;
    public C8SH A00;
    public C199979cr A01;
    public CallManagerCallClient A02;
    public final Handler A03;
    public final FbUserSession A04;
    public final C273418w A05;
    public final AppInfo A06;
    public final CallManagerCallClientCallbacks A07;
    public final TaskExecutor A08;
    public final SignalingTransportProxy A09;
    public final Map A0A;
    public final Map A0B;
    public final Map A0C;
    public final C0K4 A0D;
    public final Context A0E;
    public final WebrtcConfigInterface A0F;
    public final Map A0G;

    static {
        C8RT.A00.A00();
    }

    public C8SP(Context context, Handler handler, FbUserSession fbUserSession, SignalingTransportProxy signalingTransportProxy, WebrtcConfigInterface webrtcConfigInterface) throws ExecutionException, InterruptedException, NumberFormatException {
        Object obj;
        C24750yX.A0G(context, 1);
        this.A0E = context;
        this.A0F = webrtcConfigInterface;
        this.A03 = handler;
        this.A09 = signalingTransportProxy;
        this.A04 = fbUserSession;
        this.A0A = new LinkedHashMap();
        this.A0B = new LinkedHashMap();
        this.A0G = new LinkedHashMap();
        this.A0C = new LinkedHashMap();
        this.A0D = AnonymousClass016.A01(C8SQ.A00);
        this.A05 = C273318u.A01(context, 65789);
        this.A06 = new AppInfo(String.valueOf(webrtcConfigInterface.getAppId()), webrtcConfigInterface.getDeviceId());
        this.A08 = new C191458zp(this, 0);
        this.A07 = new CallManagerCallClientCallbacks() { // from class: X.8SR
            @Override // com.facebook.rsys.callmanager.callclient.gen.CallManagerCallClientCallbacks
            public CallClient createCallClient(String str, UserContext userContext, CallContext callContext) {
                CallClient callClient;
                C24750yX.A0G(str, 0);
                C8SP c8sp = this.A00;
                synchronized (c8sp) {
                    C8SP c8sp2 = C8SP.$redex_init_class;
                    callClient = (CallClient) c8sp.A0C.remove(str);
                }
                if (callClient == null) {
                    C78343kV.A03.A06("OrcaRsysCallManager", "Call client not found for local call id: %s", str);
                }
                return callClient;
            }
        };
        String strValueOf = String.valueOf(webrtcConfigInterface.getUserId());
        C02M.A05("OrcaRsys.createAndInitCallManager", -1249971820);
        Context contextA00 = FbInjector.A02 == null ? FbInjector.A00() : FbInjector.A02;
        C24750yX.A0C(contextA00);
        ContextUtils.initialize(contextA00.getApplicationContext());
        C02M.A05("OrcaRsys.initMsysInfra", 593860616);
        C0M4 c0m4 = this.A05.A00;
        C31891Xb.A01((C1SS) ((C8SS) c0m4.get()).A0C.getValue());
        C02M.A00(2082041465);
        final C8SS c8ss = (C8SS) c0m4.get();
        final TaskExecutor taskExecutor = this.A08;
        final EnvironmentVariablesProxy environmentVariablesProxy = (EnvironmentVariablesProxy) this.A0D.getValue();
        CallManagerCallClientCallbacks callManagerCallClientCallbacks = this.A07;
        SignalingTransportProxy signalingTransportProxy2 = this.A09;
        AppInfo appInfo = this.A06;
        final FbUserSession fbUserSession2 = this.A04;
        final C187898sl c187898sl = new C187898sl(this, 2);
        final C187898sl c187898sl2 = new C187898sl(this, 3);
        final C187898sl c187898sl3 = new C187898sl(this, 4);
        final C187308rY c187308rY = new C187308rY(this, 4);
        C24750yX.A0G(taskExecutor, 0);
        C24750yX.A0G(environmentVariablesProxy, 1);
        C24750yX.A0G(callManagerCallClientCallbacks, 2);
        C24750yX.A0G(appInfo, 5);
        C24750yX.A0G(strValueOf, 0);
        c8ss.A04 = strValueOf;
        c8ss.A02 = signalingTransportProxy2;
        c8ss.A06 = AnonymousClass016.A01(new C186688qS(41, fbUserSession2, c8ss));
        c8ss.A05 = AnonymousClass016.A01(new C186688qS(42, fbUserSession2, c8ss));
        C02M.A05("OrcaRsysIntegration.createCallManager", -319538857);
        InterfaceC76673fl interfaceC76673fl = c8ss.A07.A00.A00;
        final C8SV c8sv = (C8SV) AbstractC272018e.A09(interfaceC76673fl, 66118);
        OverlayConfigManagerHolder overlayConfigManagerHolder = new OverlayConfigManagerHolder(((InterfaceC21976AdZ) AbstractC272018e.A09(interfaceC76673fl, 66082)).B3v());
        C273318u.A06(interfaceC76673fl, 67485);
        c8ss.A00 = C8SY.A00(environmentVariablesProxy, overlayConfigManagerHolder);
        CallManagerClient callManagerClient = new CallManagerClient() { // from class: X.8Sv
            @Override // com.facebook.rsys.callmanager.gen.CallManagerClient
            public AudioMixerHolder getAudioMixerHolder() {
                return null;
            }

            @Override // com.facebook.rsys.callmanager.gen.CallManagerClient
            public AudioModule getAudioModule() {
                return c8ss.A00;
            }

            @Override // com.facebook.rsys.callmanager.gen.CallManagerClient
            public AudioStateManagerProxy getAudioStateManagerProxy() {
                return null;
            }

            @Override // com.facebook.rsys.callmanager.gen.CallManagerClient
            public EnvironmentVariablesProxy getEnvironmentVariables() {
                return environmentVariablesProxy;
            }

            @Override // com.facebook.rsys.callmanager.gen.CallManagerClient
            public TaskExecutor getTaskExecutor() {
                return taskExecutor;
            }
        };
        C272118f.A01(68213);
        final CallManagerCallClient callManagerCallClientCreateCallManager = CallManagerCallClient.CProxy.createCallManager(new CallManagerConfig(false, true), callManagerClient, callManagerCallClientCallbacks, null);
        C24750yX.A0C(callManagerCallClientCreateCallManager);
        C02M.A00(820831312);
        C02M.A05("OrcaRsysIntegration.registerUser", -1795726269);
        ViewerContext viewerContextA00 = C1CL.A00(fbUserSession2);
        LogPersistenceProxy logPersistenceProxy = (LogPersistenceProxy) AbstractC272018e.A09(interfaceC76673fl, 68456);
        C177098Ra c177098Ra = (C177098Ra) AbstractC272018e.A09(interfaceC76673fl, 69055);
        C78413kd c78413kdA00 = C78413kd.A04.A00(C1CO.A08());
        C0M4 c0m42 = c8ss.A0A.A00;
        c0m42.get();
        C03R c03rA01 = C177218Ro.A01(fbUserSession2, strValueOf);
        String str = (String) c03rA01.first;
        C24750yX.A0G(str, 0);
        c8ss.A04 = str;
        c8ss.A03 = (String) c03rA01.second;
        final long j = Long.parseLong(strValueOf);
        InterfaceC90164Io interfaceC90164IoA08 = C1CO.A08();
        Supplier supplier = new Supplier() { // from class: X.8UI
            /* JADX WARN: Removed duplicated region for block: B:11:0x0056  */
            /* JADX WARN: Removed duplicated region for block: B:9:0x0048  */
            @Override // java.util.function.Supplier
            /*
                Code decompiled incorrectly, please refer to instructions dump.
            */
            public /* bridge */ /* synthetic */ Object get() throws ExecutionException, InterruptedException {
                C78353kW c78353kW;
                String str2;
                Object value;
                try {
                    SettableFuture settableFuture = ((C54422bh) AbstractC29061Hl.A05(c8ss.A07.A00.A00, fbUserSession2, 68252)).A00;
                    C24750yX.A0B(settableFuture);
                    settableFuture.get();
                } catch (InterruptedException unused) {
                    c78353kW = C78343kV.A03;
                    str2 = "MEMState wait was interrupted.";
                    c78353kW.A08("OrcaRsysIntegration", str2, new Object[0]);
                    C78353kW c78353kW2 = C78343kV.A03;
                    long j2 = j;
                    c78353kW2.A07("OrcaRsysIntegration", AbstractC10760Rg.A0X("Creating user context for ", j2, " with account session. Ignored if mailbox completed first."), new Object[0]);
                    value = c8ss.A05.getValue();
                    if (value == null) {
                    }
                } catch (CancellationException unused2) {
                    c78353kW = C78343kV.A03;
                    str2 = "MEMState wait was canceled.";
                    c78353kW.A08("OrcaRsysIntegration", str2, new Object[0]);
                    C78353kW c78353kW22 = C78343kV.A03;
                    long j22 = j;
                    c78353kW22.A07("OrcaRsysIntegration", AbstractC10760Rg.A0X("Creating user context for ", j22, " with account session. Ignored if mailbox completed first."), new Object[0]);
                    value = c8ss.A05.getValue();
                    if (value == null) {
                    }
                }
                C78353kW c78353kW222 = C78343kV.A03;
                long j222 = j;
                c78353kW222.A07("OrcaRsysIntegration", AbstractC10760Rg.A0X("Creating user context for ", j222, " with account session. Ignored if mailbox completed first."), new Object[0]);
                value = c8ss.A05.getValue();
                if (value == null) {
                    throw AnonymousClass001.A0O();
                }
                AccountSession accountSession = (AccountSession) value;
                C24750yX.A0G(accountSession, 1);
                CryptoContextHolder cryptoContextHolderCreateContextHolderWithAccountSession = CryptoContextFactory.CProxy.createContextHolderWithAccountSession(j222, accountSession);
                C24750yX.A0C(cryptoContextHolderCreateContextHolderWithAccountSession);
                return cryptoContextHolderCreateContextHolderWithAccountSession;
            }
        };
        C0M4 c0m43 = c8ss.A09.A00;
        CompletableFuture completableFutureSupplyAsync = CompletableFuture.supplyAsync(supplier, (Executor) c0m43.get());
        if (((MobileConfigUnsafeContext) interfaceC90164IoA08).Ac4(36321121086162229L)) {
            obj = completableFutureSupplyAsync.get();
        } else {
            obj = CompletableFuture.anyOf(CompletableFuture.supplyAsync(new Supplier() { // from class: X.8UJ
                @Override // java.util.function.Supplier
                public /* bridge */ /* synthetic */ Object get() {
                    Mailbox mailbox = (Mailbox) c8ss.A06.getValue();
                    if (mailbox == null) {
                        return null;
                    }
                    long j2 = j;
                    C78343kV.A03.A07("OrcaRsysIntegration", AbstractC10760Rg.A0X("Creating user context for ", j2, " with mailbox. Ignored if account session completed first."), new Object[0]);
                    CryptoContextHolder cryptoContextHolderCreateContextHolder = CryptoContextFactory.CProxy.createContextHolder(j2, mailbox);
                    C24750yX.A0C(cryptoContextHolderCreateContextHolder);
                    return cryptoContextHolderCreateContextHolder;
                }
            }, (Executor) c0m43.get()), completableFutureSupplyAsync).get();
            if (obj == null) {
                C24750yX.A0K(obj, "null cannot be cast to non-null type com.facebook.rsys.crypto.gen.CryptoContextHolder");
                throw C0RU.createAndThrow();
            }
        }
        CryptoContextHolder cryptoContextHolder = (CryptoContextHolder) obj;
        C8UK c8ukA02 = ((C177218Ro) c0m42.get()).A02();
        byte[] bArrA02 = c177098Ra.A02(fbUserSession2);
        NetworkSession networkSessionA01 = MsysInfraNoSqliteObjectHolder.A01();
        if (networkSessionA01 == null) {
            throw AnonymousClass001.A0O();
        }
        String str2 = viewerContextA00.mAuthToken;
        C24750yX.A0C(str2);
        TurnAllocationProxy turnAllocationProxyCreate = TurnAllocationMsysProxy.CProxy.create(networkSessionA01, new RedactedString(str2));
        C24750yX.A0C(turnAllocationProxyCreate);
        XAnalyticsAdapterHolder xAnalyticsAdapterHolder = ((C28691Fu) c8ss.A0B.A00.get()).A03;
        C24750yX.A0G(logPersistenceProxy, 6);
        C24750yX.A0G(xAnalyticsAdapterHolder, 11);
        callManagerCallClientCreateCallManager.registerUser(new UserContext(str, null, appInfo, cryptoContextHolder, signalingTransportProxy2, null, logPersistenceProxy, c8ukA02, bArrA02, overlayConfigManagerHolder, turnAllocationProxyCreate, null, null, xAnalyticsAdapterHolder, null, null, c78413kdA00), new CallIntentFactoryListener() { // from class: X.8UR
            @Override // com.facebook.rsys.callintent.gen.CallIntentFactoryListener
            public void onCallIntentDismissed(CallIntent callIntent) {
            }

            @Override // com.facebook.rsys.callintent.gen.CallIntentFactoryListener
            public void onIncomingCallIntent(CallIntent callIntent) {
                C8PI c8pi;
                C24750yX.A0G(callIntent, 0);
                C1CO.A08();
                Function2 function2 = c187898sl;
                String str3 = callIntent.localCallId;
                C24750yX.A0B(str3);
                CallContext callContext = callIntent.callContext;
                C24750yX.A0B(callContext);
                final CallClient callClient = (CallClient) function2.invoke(str3, callContext);
                if (!(callClient instanceof C8NP)) {
                    throw AnonymousClass001.A0P("Call client must be OrcaRsysCallClient!");
                }
                C8NP c8np = (C8NP) callClient;
                ArrayList arrayListCreateFeatureHolders = c8np.A0H.createFeatureHolders();
                AudioProxy audioProxyA00 = c8np.A00();
                CameraProxy cameraProxy = (CameraProxy) c8np.A0O.getValue();
                AccountSession accountSession = c8np.A0I;
                if (accountSession != null) {
                    GroupExpansionProxy groupExpansionProxyCreateWithAccountSession = GroupExpansionMsysProxy.CProxy.createWithAccountSession(accountSession);
                    C24750yX.A0C(groupExpansionProxyCreateWithAccountSession);
                    c8pi = new C8PI(groupExpansionProxyCreateWithAccountSession);
                } else {
                    c8pi = null;
                }
                arrayListCreateFeatureHolders.add(0, CoreFeatureFactory.CProxy.create(audioProxyA00, cameraProxy, c8pi));
                InitCallConfig initCallConfig = new InitCallConfig(callIntent, arrayListCreateFeatureHolders, false);
                CallManagerCallClient callManagerCallClient = callManagerCallClientCreateCallManager;
                final Function2 function22 = c187898sl2;
                final TaskExecutor taskExecutor2 = taskExecutor;
                final Function2 function23 = c187898sl3;
                final Function1 function1 = c187308rY;
                callManagerCallClient.initCall(initCallConfig, new InitCallCallback() { // from class: X.98n
                    @Override // com.facebook.rsys.callmanager.callintentcommon.gen.InitCallCallback
                    public AudioStateManagerProxy getAudioStateManagerProxy(String str4) {
                        return null;
                    }

                    @Override // com.facebook.rsys.callmanager.callintentcommon.gen.InitCallCallback
                    public void onCall(Call call) {
                        C24750yX.A0G(call, 0);
                        Function2 function24 = function22;
                        CallClient callClient2 = callClient;
                        function24.invoke(call, callClient2);
                        taskExecutor2.execute(new C9UA(1, callClient2, function23, call), 0L);
                    }

                    @Override // com.facebook.rsys.callmanager.callintentcommon.gen.InitCallCallback
                    public void onCallRemoved(Call call) {
                        C24750yX.A0G(call, 0);
                        function1.invoke(call);
                    }
                });
            }

            @Override // com.facebook.rsys.callintent.gen.CallIntentFactoryListener
            public void onIncomingCollision(CallIntent callIntent) {
            }

            @Override // com.facebook.rsys.callintent.gen.CallIntentFactoryListener
            public void onMessageError(int i, McfReference mcfReference, String str3) {
            }
        });
        C02M.A00(1597874982);
        c8ss.A01 = callManagerCallClientCreateCallManager;
        this.A02 = callManagerCallClientCreateCallManager;
        C02M.A00(1149065042);
        C8S7.A01 = new C186618qK(this, 31);
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x0024  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final CallClient A00(C8SP c8sp, CallContext callContext, String str) {
        CallClient c8np;
        DevXAgentCallApi devXAgentCallApi;
        Function3 function3;
        DevXAgentCallApi devXAgentCallApi2;
        C199979cr c199979cr = c8sp.A01;
        if (c199979cr == null || (function3 = c199979cr.A01) == null) {
            C8SS c8ss = (C8SS) c8sp.A05.A00.get();
            Handler handler = c8sp.A03;
            FbUserSession fbUserSession = c8sp.A04;
            CallManagerCallClient callManagerCallClient = c8ss.A01;
            DevXAgentCallConfig devXAgentCallConfigCopyCallConfig = null;
            if (callManagerCallClient != null && (devXAgentCallApi = callManagerCallClient.getDevXAgentCallApi()) != null) {
                devXAgentCallConfigCopyCallConfig = devXAgentCallApi.copyCallConfig(null);
            }
            c8ss.A08.A00.get();
            c8np = new C8NP((Context) AbstractC272018e.A09(c8ss.A07.A00.A00, 66026), handler, fbUserSession, (AccountSession) c8ss.A05.getValue(), c8ss.A00, callContext, devXAgentCallConfigCopyCallConfig, str);
        } else {
            CallManagerCallClient callManagerCallClient2 = c8sp.A02;
            DevXAgentCallConfig devXAgentCallConfigCopyCallConfig2 = null;
            if (callManagerCallClient2 != null && (devXAgentCallApi2 = callManagerCallClient2.getDevXAgentCallApi()) != null) {
                devXAgentCallConfigCopyCallConfig2 = devXAgentCallApi2.copyCallConfig(null);
            }
            c8np = (CallClient) function3.invoke(str, callContext, devXAgentCallConfigCopyCallConfig2);
            if (c8np == null) {
            }
        }
        synchronized (c8sp) {
            Map map = c8sp.A0C;
            if (((CallClient) map.get(str)) != null) {
                C78343kV.A03.A06("OrcaRsysCallManager", "Call client already exists for local call id: %s", str);
            }
            map.put(str, c8np);
            c8sp.A0G.put(str, c8np);
        }
        return c8np;
    }

    public static final void A01(C8SP c8sp, CallClient callClient, Call call) {
        String str;
        Function1 function1;
        Object obj = callClient;
        if (callClient == null) {
            synchronized (c8sp) {
                Object obj2 = c8sp.A0G.get(call.getLocalCallId());
                if (obj2 == null) {
                    throw AnonymousClass001.A0O();
                }
                obj = (CallClient) obj2;
            }
        }
        boolean z = obj instanceof C8PU;
        if (z) {
            synchronized (c8sp) {
                c8sp.A0G.remove(((C8PU) obj).A06);
            }
        }
        C199979cr c199979cr = c8sp.A01;
        if (c199979cr != null && (function1 = c199979cr.A00) != null && AbstractC165627oS.A1Z(obj, function1)) {
            if (z) {
                synchronized (c8sp) {
                    c8sp.A0B.put(((C8PU) obj).A06, obj);
                }
            }
            c8sp.A01 = null;
            return;
        }
        if (!(obj instanceof C8NP)) {
            throw C18N.A0k();
        }
        synchronized (c8sp) {
            Map map = c8sp.A0G;
            C8NP c8np = (C8NP) obj;
            str = c8np.A0M;
            map.remove(str);
            Map map2 = c8sp.A0A;
            FbUserSession fbUserSession = c8sp.A04;
            Context contextA0D = C18N.A0D();
            C200589f8 c200589f8 = new C200589f8();
            c200589f8.A01 = fbUserSession;
            c200589f8.A02 = c8np;
            c200589f8.A00 = contextA0D;
            c200589f8.A04 = str;
            Call call2 = c8np.A01;
            if (call2 == null) {
                throw AnonymousClass001.A0P("Used before CallClient is ready");
            }
            c200589f8.A03 = call2;
            c200589f8.A05 = C187098rB.A00(C0RG.A0C, c200589f8, 29);
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            map2.put(str, c200589f8);
        }
        C78343kV.A03.A07("OrcaRsysCallManager", "On Call added for call: %s", str);
        C8SH c8sh = c8sp.A00;
        if (c8sh != null) {
            c8sh.A00((InterfaceC22301AjO) obj);
        }
    }

    public static final void A02(C8SP c8sp, CallClient callClient, Call call) {
        VideoRenderProxy videoRenderProxy;
        C51176Olb c51176Olb;
        C51211Omm c51211OmmA01;
        if (callClient == null) {
            synchronized (c8sp) {
                Object obj = c8sp.A0G.get(call.getLocalCallId());
                if (obj == null) {
                    throw AnonymousClass001.A0O();
                }
                callClient = (CallClient) obj;
            }
        }
        if (callClient instanceof C8PU) {
            final C8PU c8pu = (C8PU) callClient;
            c8pu.A05 = new C8PV(call.getApis().getApis());
            c8pu.A03 = call;
            CallApi call2 = call.getApis().getCall();
            C24750yX.A0C(call2);
            call2.setAppModelListener(new AppModelListener() { // from class: X.9U4
                @Override // com.facebook.rsys.callmanager.gen.AppModelListener
                public void onModels(Map map) {
                    C24750yX.A0G(map, 0);
                    C8PU c8pu2 = c8pu;
                    c8pu2.A00.A00.invoke(c8pu2.A09.invoke(map));
                }
            });
            return;
        }
        if (!(callClient instanceof C8NP)) {
            C78343kV.A03.A06("OrcaRsysCallManager", "Unknown call client type", C18N.A1Z());
            return;
        }
        C8NP c8np = (C8NP) callClient;
        c8np.A01 = call;
        C8PV c8pv = new C8PV(call.getApis().getApis());
        BatteryStatsReader batteryStatsReader = (BatteryStatsReader) c8np.A07.A00.get();
        C24750yX.A0G(batteryStatsReader, 1);
        InterfaceC881448s interfaceC881448s = DeviceStatsApi.CONVERTER;
        C8PW c8pw = c8pv.A00;
        DeviceStatsApi deviceStatsApi = (DeviceStatsApi) c8pw.A01(interfaceC881448s);
        if (deviceStatsApi != null) {
            deviceStatsApi.setBatteryStatsReader(batteryStatsReader);
        }
        c8np.A03 = c8pv;
        MediaStatsApi mediaStatsApi = (MediaStatsApi) c8pw.A01(MediaStatsApi.CONVERTER);
        if (mediaStatsApi != null) {
            c8np.A0K.A00 = mediaStatsApi;
        }
        VideoSubscriptionsApi videoSubscriptionsApi = (VideoSubscriptionsApi) c8pw.A01(VideoSubscriptionsApi.CONVERTER);
        if (videoSubscriptionsApi != null) {
            c8np.A0L.A00 = videoSubscriptionsApi;
        }
        Object objA01 = c8pw.A01(VideoRenderApi.CONVERTER);
        if (objA01 == null) {
            throw AnonymousClass001.A0O();
        }
        VideoRenderApi videoRenderApi = (VideoRenderApi) objA01;
        c8np.A0G.A00.get();
        Context contextA00 = FbInjector.A02 == null ? FbInjector.A00() : FbInjector.A02;
        C24750yX.A0C(contextA00);
        if (!AbstractC95784e6.A00(contextA00) || (c51176Olb = c8np.A00) == null || !c51176Olb.A08() || (c51211OmmA01 = c51176Olb.A01()) == null) {
            videoRenderProxy = ((LegacyVideoRenderer) c8np.A0C.A00.get()).getVideoRenderProxy();
            C24750yX.A0C(videoRenderProxy);
        } else {
            videoRenderProxy = c51211OmmA01.A01;
        }
        videoRenderProxy.setApi(videoRenderApi);
        CallApi call3 = call.getApis().getCall();
        C24750yX.A0C(call3);
        c8np.A02 = call3;
    }

    public static final void A03(C8SP c8sp, Call call) {
        Object obj;
        Object next;
        String str = "";
        synchronized (c8sp) {
            Map map = c8sp.A0A;
            Iterator itA0u = C18O.A0u(map);
            while (true) {
                obj = null;
                if (!itA0u.hasNext()) {
                    next = null;
                    break;
                } else {
                    next = itA0u.next();
                    if (C24750yX.areEqual(((C200589f8) next).A03, call)) {
                        break;
                    }
                }
            }
            C200589f8 c200589f8 = (C200589f8) next;
            if (c200589f8 != null) {
                str = c200589f8.A04;
                map.remove(str);
            }
        }
        if (str.length() > 0) {
            C8SH c8sh = c8sp.A00;
            if (c8sh != null) {
                c8sh.A01(str);
                return;
            }
            return;
        }
        synchronized (c8sp) {
            Map map2 = c8sp.A0B;
            Iterator itA0u2 = C18O.A0u(map2);
            while (true) {
                if (!itA0u2.hasNext()) {
                    break;
                }
                Object next2 = itA0u2.next();
                InterfaceC186928qq interfaceC186928qq = (InterfaceC186928qq) next2;
                C24750yX.A0K(interfaceC186928qq, "null cannot be cast to non-null type com.facebook.rp.platform.metaai.rsys.call.MetaAiCallClient");
                if (C24750yX.areEqual(((C8PU) interfaceC186928qq).A03, call)) {
                    obj = next2;
                    break;
                }
            }
            InterfaceC186928qq interfaceC186928qq2 = (InterfaceC186928qq) obj;
            if (interfaceC186928qq2 != null) {
                map2.remove(interfaceC186928qq2.Awk());
            } else {
                C78343kV.A03.A07("OrcaRsysCallManager", "On Call removed for unknown call", C18N.A1Z());
            }
        }
    }

    @Override // p000X.InterfaceC22226Ai4
    public Object AGD(InterfaceC09350Kg interfaceC09350Kg) {
        return C0Es.A00;
    }

    @Override // p000X.InterfaceC22226Ai4
    public AudioModule Aa3() {
        return ((C8SS) C273418w.A0D(this.A05)).A00;
    }

    @Override // p000X.InterfaceC22226Ai4
    public LogFile Awr(String str) {
        CallManagerCallClient callManagerCallClient = this.A02;
        if (callManagerCallClient != null) {
            return callManagerCallClient.createLogFileForCall(0, str);
        }
        return null;
    }

    @Override // p000X.InterfaceC22226Ai4
    public void CFB(SignalingMessage signalingMessage) {
        SignalingTransportProxy signalingTransportProxy = ((C8SS) this.A05.A00.get()).A02;
        if (signalingTransportProxy == null) {
            C24750yX.A0O("signalingTransportProxy");
            throw C0RU.createAndThrow();
        }
        C8SE c8se = ((C8RC) signalingTransportProxy).A00;
        if (c8se == null) {
            throw AnonymousClass001.A0P("Proxy hasn't registered (registerUser wasn't called)");
        }
        c8se.signalingMessageReceived(signalingMessage, null);
    }

    @Override // p000X.InterfaceC22226Ai4
    public void Cwn(C8SH c8sh) {
        this.A00 = c8sh;
    }

    /* JADX WARN: Removed duplicated region for block: B:8:0x002e  */
    @Override // p000X.InterfaceC22226Ai4
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public String DBv(final C175958Jf c175958Jf) {
        boolean z;
        ArrayList arrayList;
        C8PI c8pi;
        C0M4 c0m4 = this.A05.A00;
        String str = ((C8SS) c0m4.get()).A04;
        if (str == null) {
            C24750yX.A0O("userIdForCallManager");
            throw C0RU.createAndThrow();
        }
        ThreadKey threadKey = c175958Jf.A00;
        String str2 = c175958Jf.A05;
        String str3 = c175958Jf.A04;
        String str4 = c175958Jf.A02;
        String str5 = ((C8SS) c0m4.get()).A03;
        if (threadKey != null) {
            z = threadKey.A13();
        }
        CallContext callContextA00 = AbstractC175988Ji.A00(threadKey, str, str2, str3, str4, str5, z);
        Collection<FbWebrtcDataMessage> collection = c175958Jf.A07;
        if (collection != null) {
            arrayList = new ArrayList(collection.size());
            for (FbWebrtcDataMessage fbWebrtcDataMessage : collection) {
                Collection collection2 = fbWebrtcDataMessage.A00.A02;
                ArrayList arrayList2 = collection2 != null ? new ArrayList(collection2) : new ArrayList(0);
                FbWebrtcGenericDataMessage fbWebrtcGenericDataMessage = fbWebrtcDataMessage.A01;
                arrayList.add(new DataMessage(arrayList2, fbWebrtcGenericDataMessage.A00, fbWebrtcGenericDataMessage.A01));
            }
        } else {
            arrayList = null;
        }
        String str6 = c175958Jf.A03;
        String str7 = this.A06.appId;
        ArrayList arrayList3 = new ArrayList(c175958Jf.A01);
        boolean z2 = c175958Jf.A0A;
        OutgoingCallConfig outgoingCallConfig = new OutgoingCallConfig(str6, str7, callContextA00, arrayList3, true, z2, z2, c175958Jf.A06, arrayList, c175958Jf.A09 ? 2 : 1, 0, 0, null, null, null, null);
        CallManagerCallClient callManagerCallClient = this.A02;
        if (callManagerCallClient == null) {
            throw new IllegalStateException("CallManager must be initialized before starting call!");
        }
        CallIntentCreationResult callIntentCreationResultCreateCallIntent = callManagerCallClient.createCallIntent(outgoingCallConfig);
        C24750yX.A0C(callIntentCreationResultCreateCallIntent);
        if (callIntentCreationResultCreateCallIntent.statusCode == 1) {
            String str8 = callIntentCreationResultCreateCallIntent.collidedLocalCallId;
            if (str8 != null) {
                return str8;
            }
            throw new IllegalStateException("Required value was null.");
        }
        CallIntent callIntent = callIntentCreationResultCreateCallIntent.callIntent;
        if (callIntent == null) {
            throw new IllegalStateException("Required value was null.");
        }
        String str9 = callIntent.localCallId;
        C24750yX.A0B(str9);
        CallContext callContext = callIntent.callContext;
        C24750yX.A0B(callContext);
        final CallClient callClientA00 = A00(this, callContext, str9);
        if (!(callClientA00 instanceof C8NP)) {
            throw new IllegalStateException("Call client must be OrcaRsysCallClient!");
        }
        C8NP c8np = (C8NP) callClientA00;
        ArrayList arrayListCreateFeatureHolders = c8np.A0H.createFeatureHolders();
        AudioProxy audioProxyA00 = c8np.A00();
        CameraProxy cameraProxy = (CameraProxy) c8np.A0O.getValue();
        AccountSession accountSession = c8np.A0I;
        if (accountSession != null) {
            GroupExpansionProxy groupExpansionProxyCreateWithAccountSession = GroupExpansionMsysProxy.CProxy.createWithAccountSession(accountSession);
            C24750yX.A0C(groupExpansionProxyCreateWithAccountSession);
            c8pi = new C8PI(groupExpansionProxyCreateWithAccountSession);
        } else {
            c8pi = null;
        }
        arrayListCreateFeatureHolders.add(0, CoreFeatureFactory.CProxy.create(audioProxyA00, cameraProxy, c8pi));
        callManagerCallClient.initCall(new InitCallConfig(callIntent, arrayListCreateFeatureHolders, true), new InitCallCallback() { // from class: X.8Jl
            @Override // com.facebook.rsys.callmanager.callintentcommon.gen.InitCallCallback
            public AudioStateManagerProxy getAudioStateManagerProxy(String str10) {
                return null;
            }

            /* JADX WARN: Multi-variable type inference failed */
            @Override // com.facebook.rsys.callmanager.callintentcommon.gen.InitCallCallback
            public void onCall(final Call call) {
                C24750yX.A0G(call, 0);
                final C8SP c8sp = this.A00;
                final CallClient callClient = callClientA00;
                C8SP.A02(c8sp, callClient, call);
                InterfaceC22301AjO interfaceC22301AjO = (InterfaceC22301AjO) callClient;
                Map map = c175958Jf.A08;
                if (map != null) {
                    interfaceC22301AjO.D77(map);
                }
                interfaceC22301AjO.AUm();
                c8sp.A08.execute(new Task() { // from class: X.90I
                    @Override // com.facebook.rsys.execution.gen.Task
                    public void run() {
                        C8SP.A01(c8sp, callClient, call);
                    }
                }, 0L);
            }

            @Override // com.facebook.rsys.callmanager.callintentcommon.gen.InitCallCallback
            public void onCallRemoved(Call call) {
                C24750yX.A0G(call, 0);
                C8SP.A03(this.A00, call);
            }
        });
        String str10 = callIntent.localCallId;
        C24750yX.A0B(str10);
        return str10;
    }

    @Override // p000X.InterfaceC22226Ai4
    public Object DCl(C200759fm c200759fm, InterfaceC09350Kg interfaceC09350Kg) {
        String str = C42811uK.__redex_internal_original_name;
        C42811uK c42811uK = new C42811uK(1, C0AV.A02(interfaceC09350Kg));
        c42811uK.A0G();
        if (this.A01 != null) {
            C78343kV.A03.A05("OrcaRsysCallManager", "Already have pending Meta AI session. Not attempting to start another.", new Object[0]);
            c42811uK.resumeWith(null);
        } else {
            C187908sm c187908sm = new C187908sm(c200759fm.A00, 2);
            C22538AnI c22538AnI = new C22538AnI(18, c42811uK, c200759fm);
            C199979cr c199979cr = new C199979cr();
            c199979cr.A01 = c187908sm;
            c199979cr.A00 = c22538AnI;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            this.A01 = c199979cr;
            String str2 = c200759fm.A02;
            String str3 = this.A06.appId;
            CallContext callContext = (CallContext) c200759fm.A06.invoke();
            ArrayList arrayListA1D = AbstractC16250gj.A1D(c200759fm.A03);
            boolean z = !c200759fm.A0C;
            boolean z2 = c200759fm.A0B;
            String str4 = c200759fm.A04;
            List list = c200759fm.A05;
            ArrayList arrayListA0v = list != null ? AnonymousClass001.A0v(list) : null;
            OverlayConfigLayerInterface overlayConfigLayerInterface = c200759fm.A01;
            Function0 function0 = c200759fm.A08;
            OutgoingCallConfig outgoingCallConfig = new OutgoingCallConfig(str2, str3, callContext, arrayListA1D, z, z2, z2, str4, arrayListA0v, 1, 0, 0, overlayConfigLayerInterface, function0 != null ? (PregenerateSdp) function0.invoke() : null, null, null);
            CallManagerCallClient callManagerCallClient = this.A02;
            if (callManagerCallClient == null) {
                throw AnonymousClass001.A0P("Required value was null.");
            }
            CallIntentCreationResult callIntentCreationResultCreateCallIntent = callManagerCallClient.createCallIntent(outgoingCallConfig);
            C24750yX.A0C(callIntentCreationResultCreateCallIntent);
            if (callIntentCreationResultCreateCallIntent.statusCode == 0) {
                CallIntent callIntent = callIntentCreationResultCreateCallIntent.callIntent;
                if (callIntent == null) {
                    throw AnonymousClass001.A0P("Required value was null.");
                }
                String str5 = callIntent.localCallId;
                C24750yX.A0B(str5);
                CallContext callContext2 = callIntent.callContext;
                C24750yX.A0B(callContext2);
                final CallClient callClientA00 = A00(this, callContext2, str5);
                if (!(callClientA00 instanceof C8PU)) {
                    throw AnonymousClass001.A0P("Call client must be MetaAiCallClient!");
                }
                ArrayList arrayListA0v2 = AnonymousClass001.A0v((Collection) c200759fm.A09.invoke());
                C8PU c8pu = (C8PU) callClientA00;
                FeatureHolder featureHolderCreate = CoreFeatureFactory.CProxy.create(c8pu.A01, c8pu.A04, null);
                C24750yX.A0C(featureHolderCreate);
                arrayListA0v2.add(0, featureHolderCreate);
                callManagerCallClient.initCall(new InitCallConfig(callIntent, arrayListA0v2, false), new InitCallCallback() { // from class: X.9U3
                    @Override // com.facebook.rsys.callmanager.callintentcommon.gen.InitCallCallback
                    public AudioStateManagerProxy getAudioStateManagerProxy(String str6) {
                        return null;
                    }

                    @Override // com.facebook.rsys.callmanager.callintentcommon.gen.InitCallCallback
                    public void onCall(Call call) {
                        C24750yX.A0G(call, 0);
                        C8SP c8sp = this.A00;
                        CallClient callClient = callClientA00;
                        C8SP.A02(c8sp, callClient, call);
                        c8sp.A08.execute(new C9UA(0, c8sp, callClient, call), 0L);
                    }

                    @Override // com.facebook.rsys.callmanager.callintentcommon.gen.InitCallCallback
                    public void onCallRemoved(Call call) {
                        C24750yX.A0G(call, 0);
                        C8SP.A03(this.A00, call);
                    }
                });
            }
        }
        return c42811uK.A0F();
    }
}
