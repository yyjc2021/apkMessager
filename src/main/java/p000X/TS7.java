package p000X;

import android.content.Context;
import android.os.Handler;
import android.os.SystemClock;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.modularsync.networkfetcher.MessengerMsysDbNetworkFetcher;
import com.facebook.messaging.modularsync.networkfetcher.MsysSnapshotWaiter;
import com.facebook.messenger.msys.provider.MessengerPerUserMsysMailbox;
import com.facebook.msys.mci.AccountSession;
import com.facebook.perf.background.BackgroundStartupDetector;
import com.facebook.privacy.e2ee.EncryptedBlob;
import com.facebook.quicklog.LightweightQuickPerformanceLogger;
import com.instagram.direct.modularsync.manager.intf.MDCoreSyncConfig;
import com.instagram.direct.modularsync.manager.intf.MDCoreSyncEngineTarget;
import com.instagram.direct.modularsync.orchestrator.MDCoreCommandHandler;
import com.instagram.direct.modularsync.orchestrator.MDCoreDataFetcher;
import com.instagram.direct.modularsync.orchestrator.MDCoreDeltaHandlingOrchestrator;
import com.instagram.direct.modularsync.orchestrator.MDCoreDeltaProcessor;
import com.instagram.direct.modularsync.orchestrator.MDCoreResnapshotHandler;
import com.instagram.direct.modularsync.persistence.impl.C0418x94aaf16f;
import com.instagram.direct.modularsync.persistence.impl.MDCoreAuthoritativeStoreV1Impl;
import com.instagram.direct.modularsync.sploader.MDCoreSpLoader;
import com.instagram.direct.modularsync.subscriptionservice.impl.MDCoreSubscriptionServiceImpl;
import com.messagingclient.deliverykit.mdcore.syncengine.MDCoreSyncEngineMCFBridgejniDispatcher;
import com.meta.common.appcontext.AppContext;
import com.msys.mci.executionMCFBridgejniDispatcher;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineExceptionHandler;
import redex.C$StoreFenceHelper;

/* loaded from: classes11.dex */
public final class TS7 {
    public FbUserSession A00;
    public C273418w A01;
    public C57213Siw A02;
    public C57213Siw A03;
    public C57213Siw A04;
    public C0K4 A05;
    public C0K4 A06;

    private final C03R A00(FbUserSession fbUserSession, SZM szm, C57187SiI c57187SiI, U6v u6v, MDCoreSyncConfig mDCoreSyncConfig, String str, String str2, int i) {
        boolean zBooleanValue;
        QLO qlo = new QLO();
        C27545Cx7 c27545Cx7 = new C27545Cx7();
        c27545Cx7.A00 = "INBOX";
        c27545Cx7.A01 = new LinkedHashMap();
        c27545Cx7.A02 = new LinkedHashMap();
        c27545Cx7.A03 = new LinkedHashMap();
        c27545Cx7.A04 = new ConcurrentLinkedQueue();
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        C4GJ c4gj = (C4GJ) C273418w.A0D(this.A01);
        AccountSession accountSession = (AccountSession) this.A05.getValue();
        C18Q.A0W(c4gj, accountSession, fbUserSession);
        MessengerMsysDbNetworkFetcher messengerMsysDbNetworkFetcher = new MessengerMsysDbNetworkFetcher();
        messengerMsysDbNetworkFetcher.A05 = c4gj;
        messengerMsysDbNetworkFetcher.A06 = accountSession;
        messengerMsysDbNetworkFetcher.A01 = fbUserSession;
        messengerMsysDbNetworkFetcher.A08 = u6v;
        messengerMsysDbNetworkFetcher.A00 = i;
        Integer num = C0RG.A00;
        C43081up c43081upA01 = AbstractC43061un.A01(AbstractC43031uk.A02(num));
        C57137Sgj c57137Sgj = new C57137Sgj();
        c57137Sgj.A00 = c4gj;
        c57137Sgj.A02 = c43081upA01;
        c57137Sgj.A01 = new ConcurrentLinkedQueue();
        AbstractC45281yp.A00(new LCT(c57137Sgj), c4gj);
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        messengerMsysDbNetworkFetcher.A03 = c57137Sgj;
        messengerMsysDbNetworkFetcher.A07 = new C1TG(c4gj);
        MessengerPerUserMsysMailbox messengerPerUserMsysMailbox = (MessengerPerUserMsysMailbox) C1C7.A02(null, fbUserSession, 16585);
        messengerMsysDbNetworkFetcher.A04 = messengerPerUserMsysMailbox;
        C24750yX.A0G(messengerPerUserMsysMailbox, 2);
        MsysSnapshotWaiter msysSnapshotWaiter = new MsysSnapshotWaiter();
        msysSnapshotWaiter.A00 = i;
        C2Vx c2Vx = new C2Vx(messengerPerUserMsysMailbox);
        msysSnapshotWaiter.A01 = c2Vx;
        msysSnapshotWaiter.A02 = new C2C4();
        c2Vx.A01(new C58963Tfq(msysSnapshotWaiter), accountSession);
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        messengerMsysDbNetworkFetcher.A02 = msysSnapshotWaiter;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        MDCoreAuthoritativeStoreV1Impl mDCoreAuthoritativeStoreV1Impl = new MDCoreAuthoritativeStoreV1Impl();
        mDCoreAuthoritativeStoreV1Impl.A09 = AbstractC50863Ofy.A15();
        mDCoreAuthoritativeStoreV1Impl.A08 = AbstractC50863Ofy.A15();
        mDCoreAuthoritativeStoreV1Impl.A06 = AbstractC50863Ofy.A15();
        mDCoreAuthoritativeStoreV1Impl.A07 = AbstractC50863Ofy.A15();
        C08540Fu c08540FuA0E = C05A.A0E();
        mDCoreAuthoritativeStoreV1Impl.A0H = AbstractC07270Ab.A00(c08540FuA0E);
        mDCoreAuthoritativeStoreV1Impl.A0G = AbstractC07270Ab.A00(c08540FuA0E);
        mDCoreAuthoritativeStoreV1Impl.A0A = new ConcurrentLinkedQueue();
        mDCoreAuthoritativeStoreV1Impl.A0D = new ConcurrentLinkedQueue();
        mDCoreAuthoritativeStoreV1Impl.A0C = new ConcurrentLinkedQueue();
        mDCoreAuthoritativeStoreV1Impl.A0B = new ConcurrentLinkedQueue();
        C0418x94aaf16f c0418x94aaf16f = new C0418x94aaf16f(CoroutineExceptionHandler.Key, mDCoreAuthoritativeStoreV1Impl);
        mDCoreAuthoritativeStoreV1Impl.A0E = c0418x94aaf16f;
        C42451tj c42451tj = new C42451tj(null);
        AbstractC63382tr abstractC63382tr = AbstractC42501to.A00;
        mDCoreAuthoritativeStoreV1Impl.A0F = AbstractC42831uN.A02(c42451tj.plus(abstractC63382tr));
        if (mDCoreAuthoritativeStoreV1Impl.A03 == null) {
            C43081up c43081upA02 = AbstractC42831uN.A02(new C42451tj(null).plus(C8RU.A01).plus(c0418x94aaf16f));
            C46959MYd c46959MYd = new C46959MYd();
            c46959MYd.A00 = c43081upA02;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            mDCoreAuthoritativeStoreV1Impl.A03 = c46959MYd;
        }
        mDCoreAuthoritativeStoreV1Impl.A05 = str;
        mDCoreAuthoritativeStoreV1Impl.A00 = qlo;
        mDCoreAuthoritativeStoreV1Impl.A01 = u6v;
        mDCoreAuthoritativeStoreV1Impl.A04 = str2;
        mDCoreAuthoritativeStoreV1Impl.A02 = NBH.A00(AppContext.A01(), str, str2).A0H();
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        TE9 te9 = new TE9();
        C22829AsN c22829AsN = new C22829AsN(i, 4, u6v, mDCoreSyncConfig, c57187SiI);
        C43081up c43081upA022 = AbstractC42831uN.A02(abstractC63382tr);
        J8X j8x = new J8X();
        j8x.A00 = c43081upA022;
        C07370Ao c07370AoA00 = C0Am.A00(num, 0, 0);
        j8x.A01 = c07370AoA00;
        j8x.A02 = new C07380Ap(null, c07370AoA00);
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        if (szm != null) {
            j8x.A01(new C29965E3g(szm, 26), new C08O(C59252Tkv.class));
            j8x.A01(new C29965E3g(szm, 27), new C08O(AbstractC59248Tkr.class));
            j8x.A01(new C29965E3g(szm, 28), new C08O(AbstractC59249Tks.class));
            j8x.A01(new C29965E3g(szm, 29), new C08O(AbstractC59250Tkt.class));
        }
        C57248Sjc c57248Sjc = new C57248Sjc();
        c57248Sjc.A00 = te9;
        C03R c03rA01 = A01("SlideUQPPThreadName", C59975U2n.A00, C59983U2v.A00, new C29996E4l(te9, 40));
        C03R c03rA012 = A01("SlideUQPPDeleteThread", U39.A00, U3D.A00, C60020U4g.A00);
        C03R c03rA013 = A01("SlideUQPPBumpThread", U3E.A00, U3F.A00, new C29996E4l(te9, 46));
        C03R c03rA014 = A01("SlideUQPPChangeMuteSettings", C59968U2g.A00, C59969U2h.A00, new C29996E4l(te9, 30));
        C03R c03rA015 = A01("SlideUQPPUpdateThreadFolder", C59970U2i.A00, C59971U2j.A00, new C29996E4l(te9, 31));
        C03R c03rA016 = A01("SlideUQPPMarkRead", C59972U2k.A00, C59973U2l.A00, new C29996E4l(te9, 32));
        C03R c03rA017 = A01("SlideUQPPMarkUnread", C59974U2m.A00, C59976U2o.A00, new C29996E4l(te9, 33));
        C03R c03rA018 = A01("SlideUQPPParticipantsAddedToGroupThread", C59977U2p.A00, C59978U2q.A00, new C29996E4l(te9, 34));
        C03R c03rA019 = A01("SlideUQPPParticipantLeftGroupThread", C59979U2r.A00, C59980U2s.A00, new C29996E4l(te9, 35));
        C03R c03rA0110 = A01("SlideUQPPThreadImage", C59981U2t.A00, C59982U2u.A00, new C29996E4l(te9, 36));
        C03R c03rA0111 = A01("SlideUQPPUpdateThreadEmoji", C59984U2w.A00, C59985U2x.A00, new C29996E4l(te9, 37));
        C03R c03rA0112 = A01("SlideUQPPUpdateThreadTheme", C59986U2y.A00, C59987U2z.A00, new C29996E4l(te9, 38));
        C03R c03rA0113 = A01("SlideUQPPToggleThreadReadReceipts", U30.A00, U31.A00, new C29996E4l(te9, 39));
        C03R c03rA0114 = A01("SlideUQPPToggleTypingIndicator", U32.A00, U33.A00, new C29996E4l(te9, 41));
        C03R c03rA0115 = A01("SlideUQPPJoinRequestApprovalSetting", U34.A00, U35.A00, new C29996E4l(te9, 42));
        C03R c03rA0116 = A01("SlideUQPPToggleThreadJoinApproval", U36.A00, U37.A00, new C29996E4l(te9, 43));
        C03R c03rA0117 = A01("SlideUQPPSetParticipantUpdateMode", U38.A00, U3A.A00, new C29996E4l(te9, 44));
        C03R c03rA0118 = A01("SlideUQPPUpdateDisappearingSetting", U3B.A00, U3C.A00, new C29996E4l(te9, 45));
        SeF seF = new SeF();
        seF.A00 = te9;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        c57248Sjc.A01 = C05A.A0D(c03rA01, c03rA012, c03rA013, c03rA014, c03rA015, c03rA016, c03rA017, c03rA018, c03rA019, c03rA0110, c03rA0111, c03rA0112, c03rA0113, c03rA0114, c03rA0115, c03rA0116, c03rA0117, c03rA0118, C18N.A17("SlideUQPPNewMessage", new C29965E3g(seF, 30)));
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        C57721Stw c57721Stw = new C57721Stw();
        C57213Siw c57213Siw = new C57213Siw();
        c57213Siw.A04 = mDCoreSyncConfig;
        c57213Siw.A08 = c22829AsN;
        c57213Siw.A00 = messengerMsysDbNetworkFetcher;
        c57213Siw.A06 = mDCoreAuthoritativeStoreV1Impl;
        c57213Siw.A07 = c27545Cx7;
        c57213Siw.A02 = j8x;
        c57213Siw.A01 = u6v;
        c57213Siw.A03 = c57721Stw;
        c57213Siw.A09 = AbstractC42831uN.A02(new C42451tj(null).plus(abstractC63382tr));
        C59961U1z c59961U1z = C59961U1z.A00;
        C24750yX.A0G(c59961U1z, 0);
        int iIncrementAndGet = TRd.A00.incrementAndGet();
        LightweightQuickPerformanceLogger lightweightQuickPerformanceLogger = (LightweightQuickPerformanceLogger) c59961U1z.invoke();
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        A02("delta_processed", linkedHashMap);
        A02(AbstractC36434HSp.A00(390), linkedHashMap);
        A02("iris_subscribe_disconnected", linkedHashMap);
        A02("sync_engine_create", linkedHashMap);
        A02("sync_engine_execute_sync", linkedHashMap);
        A02("sync_engine_open_and_configure", linkedHashMap);
        A02(AbstractC36434HSp.A00(394), linkedHashMap);
        A02(AbstractC36434HSp.A00(401), linkedHashMap);
        ST0 st0A00 = AbstractC57722Stx.A00();
        C24750yX.A0G(lightweightQuickPerformanceLogger, 2);
        C56714SSx c56714SSx = new C56714SSx(lightweightQuickPerformanceLogger, st0A00, null, linkedHashMap, 88, false);
        c56714SSx.A09 = st0A00;
        c56714SSx.A07 = c57721Stw;
        C41585Jk1 c41585Jk1A00 = C41585Jk1.A00();
        C24750yX.A0C(c41585Jk1A00);
        c56714SSx.A06 = c41585Jk1A00;
        c56714SSx.A05 = new C39385Io6(new TuC(c56714SSx));
        C142236l4 c142236l4 = new C142236l4(null, PeX.A05, new C142196ky(485102895, "TIME_TO_ONLINE"), EnumC142226l3.A05, EnumC142216l2.A02, C0RG.A01, AbstractC50863Ofy.A15(), iIncrementAndGet, false, false, false);
        c56714SSx.A0A = c142236l4;
        c56714SSx.A0B = AbstractC16250gj.A1E(c142236l4);
        c56714SSx.A08 = new TBO(c56714SSx);
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        synchronized (TKV.A00) {
            Boolean bool = (Boolean) TKV.A01.get(str);
            zBooleanValue = bool != null ? bool.booleanValue() : false;
        }
        String string = (zBooleanValue ? EnumC681538r.A02 : "core_service_init").toString();
        AbstractC56274RzQ abstractC56274RzQ = c56714SSx.A09;
        if (abstractC56274RzQ != null && abstractC56274RzQ.onLoggerStarted(c56714SSx, null)) {
            C142236l4 c142236l42 = c56714SSx.A0A;
            C24750yX.A0G(c142236l42, 0);
            ((AbstractC56275RzR) c56714SSx).A01.startForUserFlow(c142236l42, -1L, c56714SSx);
            C41585Jk1 c41585Jk1 = c56714SSx.A06;
            OGO ogo = c56714SSx.A05;
            Handler handler = c41585Jk1.A00;
            C24750yX.A0G(ogo, 0);
            handler.postAtTime(new MEO(ogo), ogo, SystemClock.uptimeMillis() + 120000);
            BackgroundStartupDetector.Companion.A04(new C59131Tij(c56714SSx));
            if (string != null) {
                c56714SSx.markerAnnotate(c142236l42, C18M.A00(56), string);
            }
            C56714SSx.A01(c56714SSx, "app_startup_type", "COLD_START");
            C56714SSx.A06(c56714SSx, AbstractC44809L6o.A00(450), C24750yX.areEqual(string, "ACCOUNT_SWITCH"));
            if (c56714SSx.A07 != null) {
                C56714SSx.A06(c56714SSx, "is_app_backgrounded_debugging_on_start", false);
            }
            c56714SSx.markerAnnotate(c142236l42, "is_push_notification_start", "not set".equals("push_notification"));
        }
        AbstractC56275RzR.A05(c56714SSx.A0A, "init_core_service", c56714SSx);
        MDCoreResnapshotHandler mDCoreResnapshotHandler = new MDCoreResnapshotHandler();
        mDCoreResnapshotHandler.A00 = messengerMsysDbNetworkFetcher;
        mDCoreResnapshotHandler.A02 = mDCoreAuthoritativeStoreV1Impl;
        mDCoreResnapshotHandler.A01 = u6v;
        mDCoreResnapshotHandler.A06 = AbstractC42831uN.A02(C0AQ.A02(C8RU.A01, new C42451tj(null)));
        mDCoreResnapshotHandler.A05 = new AtomicLong(0L);
        mDCoreResnapshotHandler.A04 = new AtomicBoolean(false);
        mDCoreResnapshotHandler.A03 = new AtomicBoolean(false);
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        MDCoreDeltaProcessor mDCoreDeltaProcessor = new MDCoreDeltaProcessor();
        mDCoreDeltaProcessor.A01 = mDCoreSyncConfig;
        mDCoreDeltaProcessor.A05 = str;
        mDCoreDeltaProcessor.A04 = c27545Cx7;
        mDCoreDeltaProcessor.A00 = u6v;
        MDCoreCommandHandler mDCoreCommandHandler = new MDCoreCommandHandler();
        mDCoreCommandHandler.A02 = mDCoreAuthoritativeStoreV1Impl;
        mDCoreCommandHandler.A00 = qlo;
        mDCoreCommandHandler.A03 = c27545Cx7;
        mDCoreCommandHandler.A01 = u6v;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        mDCoreDeltaProcessor.A02 = mDCoreCommandHandler;
        MDCoreDataFetcher mDCoreDataFetcher = new MDCoreDataFetcher();
        mDCoreDataFetcher.A00 = messengerMsysDbNetworkFetcher;
        mDCoreDataFetcher.A02 = mDCoreAuthoritativeStoreV1Impl;
        mDCoreDataFetcher.A03 = c27545Cx7;
        mDCoreDataFetcher.A01 = qlo;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        mDCoreDeltaProcessor.A03 = mDCoreDataFetcher;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        C40875JWb c40875JWb = new C40875JWb(mDCoreDeltaProcessor, AbstractC42831uN.A02(abstractC63382tr));
        MDCoreDeltaHandlingOrchestrator mDCoreDeltaHandlingOrchestrator = new MDCoreDeltaHandlingOrchestrator();
        mDCoreDeltaHandlingOrchestrator.A03 = mDCoreSyncConfig;
        mDCoreDeltaHandlingOrchestrator.A0B = c22829AsN;
        mDCoreDeltaHandlingOrchestrator.A07 = mDCoreAuthoritativeStoreV1Impl;
        mDCoreDeltaHandlingOrchestrator.A09 = str;
        mDCoreDeltaHandlingOrchestrator.A00 = c57248Sjc;
        mDCoreDeltaHandlingOrchestrator.A06 = c40875JWb;
        mDCoreDeltaHandlingOrchestrator.A05 = mDCoreResnapshotHandler;
        mDCoreDeltaHandlingOrchestrator.A02 = j8x;
        mDCoreDeltaHandlingOrchestrator.A01 = u6v;
        mDCoreDeltaHandlingOrchestrator.A08 = new C41859Jqf(AppContext.A00());
        mDCoreDeltaHandlingOrchestrator.A04 = (InterfaceC44487KxT) c22829AsN.invoke(mDCoreDeltaHandlingOrchestrator);
        mDCoreDeltaHandlingOrchestrator.A0C = AbstractC42831uN.A02(new C42451tj(null).plus(abstractC63382tr));
        mDCoreDeltaHandlingOrchestrator.A0A = new AtomicInteger(0);
        C36872Heh c36872Heh = new C36872Heh(mDCoreDeltaHandlingOrchestrator, 30);
        ConcurrentLinkedQueue concurrentLinkedQueue = mDCoreAuthoritativeStoreV1Impl.A0B;
        synchronized (concurrentLinkedQueue) {
            concurrentLinkedQueue.add(c36872Heh);
        }
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        c57213Siw.A05 = mDCoreDeltaHandlingOrchestrator;
        AbstractC56275RzR.A04(c56714SSx.A0A, "init_core_service", c56714SSx);
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        MDCoreSubscriptionServiceImpl mDCoreSubscriptionServiceImpl = new MDCoreSubscriptionServiceImpl();
        mDCoreSubscriptionServiceImpl.A03 = mDCoreAuthoritativeStoreV1Impl;
        mDCoreSubscriptionServiceImpl.A04 = c27545Cx7;
        mDCoreSubscriptionServiceImpl.A00 = messengerMsysDbNetworkFetcher;
        mDCoreSubscriptionServiceImpl.A01 = qlo;
        mDCoreSubscriptionServiceImpl.A02 = u6v;
        mDCoreAuthoritativeStoreV1Impl.A0D.add(new TBQ(mDCoreSubscriptionServiceImpl));
        mDCoreAuthoritativeStoreV1Impl.A0C.add(new TBP(mDCoreSubscriptionServiceImpl));
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        if (AnonymousClass001.A1U(this.A06.getValue())) {
            EnumC39901Iwk enumC39901Iwk = EnumC39901Iwk.A07;
            C59960U1y c59960U1y = C59960U1y.A00;
            C24750yX.A0G(c59960U1y, 1);
            MDCoreDeltaHandlingOrchestrator.A02(enumC39901Iwk, c57213Siw.A05, c59960U1y, true);
        }
        return C18N.A17(c57213Siw, mDCoreSubscriptionServiceImpl);
    }

    public static C03R A01(String str, Function1 function1, Function1 function12, Function2 function2) {
        return new C03R(str, new HK9(function2, function12, function1, str, 4));
    }

    public static void A02(String str, Map map) {
        map.put(str, new C142286l9(str, 5));
    }

    public final synchronized void A03() {
        int i;
        C02M.A05("MessengerMDCoreBootstrap.initialize", -1646167690);
        try {
            Context contextA01 = AppContext.A01();
            synchronized (MDCoreSpLoader.class) {
                try {
                    if (!MDCoreSpLoader.initialized) {
                        C20050pB.loadLibrary("mdcorejnisploader");
                        MDCoreSpLoader.initialized = true;
                    }
                    if (MDCoreSpLoader.context == null) {
                        MDCoreSpLoader.context = contextA01.getApplicationContext();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
            String facebookUserID = ((AccountSession) this.A05.getValue()).getAuthData().getFacebookUserID();
            if (facebookUserID == null) {
                throw AnonymousClass001.A0L("Can't create MDCoreService: User ID is null");
            }
            C59246Tkp c59246Tkp = C59246Tkp.A00;
            MDCoreSyncEngineTarget mDCoreSyncEngineTarget = MDCoreSyncEngineTarget.A02;
            MDCoreSyncConfig mDCoreSyncConfig = new MDCoreSyncConfig();
            mDCoreSyncConfig.A01 = null;
            mDCoreSyncConfig.A04 = true;
            mDCoreSyncConfig.A05 = true;
            mDCoreSyncConfig.A00 = mDCoreSyncEngineTarget;
            mDCoreSyncConfig.A03 = false;
            mDCoreSyncConfig.A02 = false;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            AccountSession accountSession = (AccountSession) this.A05.getValue();
            boolean z = mDCoreSyncConfig.A04;
            int iA04 = AbstractC93754aD.A04(accountSession, c59246Tkp, 1);
            C57187SiI c57187SiI = new C57187SiI();
            c57187SiI.A02 = accountSession;
            c57187SiI.A03 = c59246Tkp;
            c57187SiI.A06 = z;
            c57187SiI.A01 = C273318u.A00(66216);
            c57187SiI.A00 = 51200;
            c57187SiI.A05 = AbstractC50863Ofy.A15();
            C24750yX.A0I("MDCoreSyncEngineRouter", "Configuring syncManager");
            InterfaceC60206UDl interfaceC60206UDlA00 = TRd.A00();
            if (interfaceC60206UDlA00 != null) {
                C56714SSx c56714SSx = (C56714SSx) interfaceC60206UDlA00;
                AbstractC56275RzR.A05(c56714SSx.A0A, "configure_sync_manager_with_account_session", c56714SSx);
            }
            C02M.A05("MDCSM.executionSessionQueued", 964907720);
            try {
                AccountSession accountSession2 = c57187SiI.A02;
                C56699SSi c56699SSi = new C56699SSi(-225111308, executionMCFBridgejniDispatcher.MCIAccountSessionGetMCIExecutionSessionedQueueForDatabaseNative(accountSession2));
                C02M.A00(337359770);
                C02M.A05("MDCSM.spLoader", -940270638);
                try {
                    Object objCreateSpLoaderFunction = MDCoreSpLoader.createSpLoaderFunction();
                    Object objCreateSpLoaderContext = MDCoreSpLoader.createSpLoaderContext(c57187SiI.A00);
                    C02M.A00(1573257032);
                    C02M.A05("MDCSM.SyncEngineCreate", -353508077);
                    if (interfaceC60206UDlA00 != null) {
                        try {
                            C56714SSx c56714SSx2 = (C56714SSx) interfaceC60206UDlA00;
                            AbstractC56275RzR.A05(c56714SSx2.A0A, "sync_engine_create", c56714SSx2);
                        } catch (Throwable th2) {
                            th = th2;
                            i = -2018225679;
                            C02M.A00(i);
                            throw th;
                        }
                    }
                    C56698SSh c56698SSh = new C56698SSh(18887674, MDCoreSyncEngineMCFBridgejniDispatcher.MDCoreSyncEngineCreateNative(accountSession2, c56699SSi, 0, new C56710SSt(c57187SiI), new C56704SSn(c57187SiI), new C56706SSp(c57187SiI), new C56700SSj(c57187SiI), new C56702SSl(c57187SiI), new C56708SSr(c57187SiI), new C56712SSv(c57187SiI), objCreateSpLoaderFunction, objCreateSpLoaderContext, false));
                    C02M.A00(-637370128);
                    if (interfaceC60206UDlA00 != null) {
                        C56714SSx c56714SSx3 = (C56714SSx) interfaceC60206UDlA00;
                        AbstractC56275RzR.A04(c56714SSx3.A0A, "sync_engine_create", c56714SSx3);
                    }
                    C02M.A05("MDCSM.SyncEngineOpen", 812931692);
                    if (interfaceC60206UDlA00 != null) {
                        try {
                            C56714SSx c56714SSx4 = (C56714SSx) interfaceC60206UDlA00;
                            AbstractC56275RzR.A05(c56714SSx4.A0A, "sync_engine_open_and_configure", c56714SSx4);
                        } catch (Throwable th3) {
                            th = th3;
                            i = -159251443;
                            C02M.A00(i);
                            throw th;
                        }
                    }
                    MDCoreSyncEngineMCFBridgejniDispatcher.MDCoreSyncEngineOpenAndConfigureNative(c56698SSh, accountSession2, c57187SiI.A06);
                    C02M.A00(98443780);
                    if (interfaceC60206UDlA00 != null) {
                        C56714SSx c56714SSx5 = (C56714SSx) interfaceC60206UDlA00;
                        AbstractC56275RzR.A04(c56714SSx5.A0A, "sync_engine_open_and_configure", c56714SSx5);
                        if (c56714SSx5.A07 != null) {
                            C56714SSx.A06(c56714SSx5, "is_app_backgrounded_debugging_on_sync_manager", false);
                        }
                        AbstractC56275RzR.A04(c56714SSx5.A0A, "configure_sync_manager_with_account_session", c56714SSx5);
                    }
                    c57187SiI.A04 = c56698SSh;
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    FbUserSession fbUserSession = this.A00;
                    C03R c03rA00 = A00(fbUserSession, null, c57187SiI, c59246Tkp, mDCoreSyncConfig, facebookUserID, "open", 1);
                    SZM szm = new SZM();
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    C03R c03rA002 = A00(fbUserSession, szm, c57187SiI, c59246Tkp, mDCoreSyncConfig, facebookUserID, "e2ee", 95);
                    C03R c03rA003 = A00(fbUserSession, null, c57187SiI, c59246Tkp, mDCoreSyncConfig, facebookUserID, "cm", EncryptedBlob.ENCRYPTED_DEK_LENGTH_VERSION1);
                    this.A04 = (C57213Siw) c03rA00.first;
                    this.A03 = (C57213Siw) c03rA002.first;
                    this.A02 = (C57213Siw) c03rA003.first;
                    C27143Cpa c27143Cpa = (C27143Cpa) AbstractC29061Hl.A06(fbUserSession, 82881);
                    MDCoreSubscriptionServiceImpl mDCoreSubscriptionServiceImpl = (MDCoreSubscriptionServiceImpl) c03rA00.second;
                    MDCoreSubscriptionServiceImpl mDCoreSubscriptionServiceImpl2 = (MDCoreSubscriptionServiceImpl) c03rA002.second;
                    MDCoreSubscriptionServiceImpl mDCoreSubscriptionServiceImpl3 = (MDCoreSubscriptionServiceImpl) c03rA003.second;
                    C18O.A1K(mDCoreSubscriptionServiceImpl, 0, mDCoreSubscriptionServiceImpl2);
                    C24750yX.A0G(mDCoreSubscriptionServiceImpl3, iA04);
                    CTR ctr = new CTR();
                    ctr.A02 = mDCoreSubscriptionServiceImpl;
                    ctr.A01 = mDCoreSubscriptionServiceImpl2;
                    ctr.A00 = mDCoreSubscriptionServiceImpl3;
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    c27143Cpa.A00 = ctr;
                    C02M.A00(1468327343);
                } catch (Throwable th4) {
                    th = th4;
                    i = -1394659169;
                }
            } catch (Throwable th5) {
                th = th5;
                i = 234752207;
            }
        } catch (Throwable th6) {
            C02M.A00(-2111273567);
            throw th6;
        }
    }
}
