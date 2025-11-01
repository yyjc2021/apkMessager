package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.auth.usersession.manager.FbUserSessionImpl;
import com.facebook.graphservice.asset.GraphServiceAsset;
import com.facebook.graphservice.config.GraphQLConsistencyConfig;
import com.facebook.graphservice.config.GraphQLServiceConfig;
import com.facebook.graphservice.p016fb.GraphQLConsistencyJNI;
import com.facebook.graphservice.p016fb.GraphQLObserverExecutor;
import com.facebook.graphservice.p016fb.GraphQLServiceJNI;
import com.facebook.inject.FbInjector;
import com.facebook.livequery.core.common.LiveQueryServiceFactory;
import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;
import com.facebook.pando.ConnectionManager;
import com.facebook.pando.IPandoGraphQLService;
import com.facebook.pando.PandoConsistencyServiceJNI;
import com.facebook.pando.PandoGraphQLConsistencyJNI;
import com.facebook.pando.PandoGraphQLServiceJNI;
import com.facebook.pando.PandoPrimaryExecution;
import com.facebook.pando.primaryexecution.async.PandoAsyncManager;
import com.facebook.reactivesocket.flipper.common.FlipperLiveDataProviderFactory;
import com.facebook.realtime.config.RealtimeConfigSourceProxy;
import com.facebook.stash.core.FileStash;
import com.facebook.tigon.iface.TigonServiceHolder;
import com.facebook.wearable.common.comms.hera.shared.engine.consts.ConstantsKt;
import dalvik.annotation.optimization.NeverInline;
import java.util.Set;
import java.util.concurrent.Callable;
import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.ScheduledExecutorService;

/* renamed from: X.1PV */
/* loaded from: classes2.dex */
public final class C1PV {
    public final FbUserSession A00;
    public final C273418w A01;
    public final C0SJ A02;
    public final C0SJ A03;
    public final C0SJ A04;

    public C1PV(FbUserSession fbUserSession) {
        C24750yX.A0G(fbUserSession, 1);
        this.A00 = fbUserSession;
        this.A01 = C273318u.A00(66216);
        this.A02 = new C0SJ(1);
        this.A03 = new C0SJ(1);
        this.A04 = new C0SJ(1);
        C1Ed c1EdA06 = C1CO.A06();
        if (c1EdA06.Ac4(2324147532764035813L)) {
            int iAxI = (int) c1EdA06.AxI(18585998527108455L);
            C1CL.A02(fbUserSession);
            String str = C1CL.A02(fbUserSession).mAuthToken;
            if (str == null || str.length() == 0) {
                C18P.A0O().DBJ("GraphQLEmptyTokenException", "The Session used to create an FBGraphServiceFactory has a null authToken.", iAxI);
            }
        }
    }

    /* JADX WARN: In static synchronized method top region not synchronized by class const: (r50v0 X.1PV) */
    /* JADX WARN: Removed duplicated region for block: B:114:0x007b A[Catch: all -> 0x02b1, TryCatch #1 {all -> 0x02b1, blocks: (B:96:0x0011, B:98:0x001c, B:100:0x002b, B:102:0x0038, B:103:0x003e, B:166:0x02b0, B:112:0x006d, B:114:0x007b, B:115:0x0085, B:123:0x013f, B:125:0x015a, B:128:0x016c, B:132:0x0192, B:133:0x019a, B:135:0x019e, B:137:0x01a2, B:146:0x01f5, B:148:0x020a, B:150:0x0222, B:153:0x0270, B:155:0x027d, B:154:0x0277, B:159:0x028b, B:160:0x0292, B:162:0x0294, B:140:0x01b5, B:142:0x01c0, B:143:0x01cb, B:145:0x01ea, B:147:0x0202, B:164:0x02a2, B:104:0x0047, B:106:0x0056, B:108:0x0063, B:165:0x02a9, B:116:0x00f8, B:118:0x0104, B:120:0x010b, B:122:0x0118), top: B:176:0x0011, outer: #2, inners: #0, #3 }] */
    /* JADX WARN: Removed duplicated region for block: B:121:0x0116  */
    /* JADX WARN: Removed duplicated region for block: B:125:0x015a A[Catch: all -> 0x02b1, TryCatch #1 {all -> 0x02b1, blocks: (B:96:0x0011, B:98:0x001c, B:100:0x002b, B:102:0x0038, B:103:0x003e, B:166:0x02b0, B:112:0x006d, B:114:0x007b, B:115:0x0085, B:123:0x013f, B:125:0x015a, B:128:0x016c, B:132:0x0192, B:133:0x019a, B:135:0x019e, B:137:0x01a2, B:146:0x01f5, B:148:0x020a, B:150:0x0222, B:153:0x0270, B:155:0x027d, B:154:0x0277, B:159:0x028b, B:160:0x0292, B:162:0x0294, B:140:0x01b5, B:142:0x01c0, B:143:0x01cb, B:145:0x01ea, B:147:0x0202, B:164:0x02a2, B:104:0x0047, B:106:0x0056, B:108:0x0063, B:165:0x02a9, B:116:0x00f8, B:118:0x0104, B:120:0x010b, B:122:0x0118), top: B:176:0x0011, outer: #2, inners: #0, #3 }] */
    /* JADX WARN: Removed duplicated region for block: B:127:0x016a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static synchronized GraphQLServiceJNI A00(final C1PV c1pv, final String str, final boolean z) {
        GraphQLServiceJNI graphQLServiceJNI;
        int i;
        C16130gX c16130gX;
        String str2;
        boolean z2;
        MobileConfigUnsafeContext mobileConfigUnsafeContext;
        C85193xm c85193xm;
        PandoGraphQLConsistencyJNI pandoGraphQLConsistencyJNI;
        PandoPrimaryExecution pandoPrimaryExecution;
        ConnectionManager connectionManager;
        IPandoGraphQLService iPandoGraphQLService;
        PandoGraphQLServiceJNI pandoGraphQLServiceJNI;
        C0SJ c0sj;
        String str3;
        int length;
        synchronized (c1pv) {
            C24750yX.A0G(str, 0);
            C02M.A05("FBGraphServiceFactory.getGraphQLService", -958780180);
            try {
                GraphServiceAsset graphServiceAsset = GraphServiceAsset.getInstance(str);
                C24750yX.A0C(graphServiceAsset);
                if (z) {
                    C0SJ c0sj2 = c1pv.A04;
                    String str4 = graphServiceAsset.mConfig.rootBuildConfigName;
                    C24750yX.A0C(str4);
                    if (c0sj2.containsKey(str4)) {
                        String str5 = graphServiceAsset.mConfig.rootBuildConfigName;
                        C24750yX.A0C(str5);
                        Object obj = c0sj2.get(str5);
                        if (obj == null) {
                            throw new IllegalStateException("Required value was null.");
                        }
                        graphQLServiceJNI = (GraphQLServiceJNI) obj;
                        i = -1926094161;
                        C02M.A00(i);
                        return graphQLServiceJNI;
                    }
                    Callable callable = new Callable(c1pv) { // from class: X.3xN
                        public final /* synthetic */ C1PV A00;

                        {
                            this.A00 = c1pv;
                        }

                        @Override // java.util.concurrent.Callable
                        public /* bridge */ /* synthetic */ Object call() {
                            return AbstractC29061Hl.A06(this.A00.A00, z ? 32939 : 32938);
                        }
                    };
                    Callable callable2 = new Callable() { // from class: X.3xO
                        @Override // java.util.concurrent.Callable
                        public /* bridge */ /* synthetic */ Object call() {
                            return this.A00.A02(str, z);
                        }
                    };
                    c16130gX = C16130gX.A0M;
                    if (c16130gX != null) {
                        c16130gX.A03("InjectTigonServiceHolder", callable);
                        c16130gX.A03("InjectGraphQLConsistencyJNI", callable2);
                    }
                    ScheduledExecutorService scheduledExecutorService = (ScheduledExecutorService) C272118f.A01(66229);
                    ScheduledExecutorService scheduledExecutorService2 = (ScheduledExecutorService) C272118f.A01(16431);
                    Context contextA00 = FbInjector.A00();
                    C24750yX.A0C(contextA00);
                    LiveQueryServiceFactory liveQueryServiceFactory = (LiveQueryServiceFactory) AbstractC272018e.A08(contextA00, null, 67116);
                    FlipperLiveDataProviderFactory flipperLiveDataProviderFactory = (FlipperLiveDataProviderFactory) AbstractC272018e.A05(68946);
                    RealtimeConfigSourceProxy realtimeConfigSourceProxy = (RealtimeConfigSourceProxy) AbstractC272018e.A05(32897);
                    GraphQLServiceConfig graphQLServiceConfig = (GraphQLServiceConfig) AbstractC272018e.A05(98326);
                    InterfaceC873644t interfaceC873644t = (InterfaceC873644t) AbstractC272018e.A05(66224);
                    GraphQLObserverExecutor graphQLObserverExecutor = (GraphQLObserverExecutor) C272118f.A01(131224);
                    C02M.A05("FBGraphServiceFactory.<get-authToken>", 1968039068);
                    try {
                        FbUserSession fbUserSession = c1pv.A00;
                        String strSubstring = "No Auth Token";
                        str2 = C1CL.A02(fbUserSession).mAuthToken;
                        if (str2 != null || (length = str2.length()) <= 5) {
                            z2 = true;
                        } else {
                            strSubstring = str2.substring(length - 5);
                            C24750yX.A0C(strSubstring);
                            z2 = false;
                        }
                        C0L4 c0l4 = (C0L4) AbstractC272018e.A05(131144);
                        c0l4.AZO();
                        c0l4.AZU();
                        String strA06 = AbstractC29281Ij.A06("|", c0l4.AZO(), c0l4.AZU());
                        C24750yX.A0G(strA06, 2);
                        C02M.A00(225746369);
                        C4A5 c4a5A03 = C1CO.A03();
                        InterfaceC90164Io interfaceC90164IoA08 = C1CO.A08();
                        mobileConfigUnsafeContext = (MobileConfigUnsafeContext) c4a5A03;
                        if (mobileConfigUnsafeContext.Ac4(72340494943786266L)) {
                            boolean z3 = ((MobileConfigUnsafeContext) interfaceC90164IoA08).Ac4(36324922129143820L);
                            boolean zAc4 = mobileConfigUnsafeContext.Ac4(72340649562609310L);
                            boolean zAc42 = ((MobileConfigUnsafeContext) interfaceC90164IoA08).Ac4(36315829685201202L);
                            C85033xJ c85033xJ = (C85033xJ) AbstractC29061Hl.A06(fbUserSession, 81959);
                            if (zAc42) {
                                c85193xm = (C85193xm) AbstractC29061Hl.A06(fbUserSession, 132592);
                                pandoGraphQLConsistencyJNI = c85193xm.A00;
                            } else {
                                c85193xm = null;
                                pandoGraphQLConsistencyJNI = null;
                            }
                            if (c85033xJ.A04 || c85033xJ.A03 || !((Set) c85033xJ.A00.getValue()).isEmpty()) {
                                pandoPrimaryExecution = (PandoPrimaryExecution) AbstractC29061Hl.A06(fbUserSession, 132583);
                                if (c85193xm == null) {
                                    pandoGraphQLConsistencyJNI = ((C85193xm) AbstractC29061Hl.A06(fbUserSession, 132592)).A00;
                                }
                                connectionManager = (ConnectionManager) AbstractC29061Hl.A06(fbUserSession, 132581);
                                IPandoGraphQLService iPandoGraphQLService2 = (IPandoGraphQLService) AbstractC29061Hl.A06(fbUserSession, 132586);
                                iPandoGraphQLService = (IPandoGraphQLService) AbstractC29061Hl.A06(fbUserSession, 132585);
                                if (iPandoGraphQLService2 instanceof C49674Ntj) {
                                    IPandoGraphQLService iPandoGraphQLService3 = ((C49674Ntj) iPandoGraphQLService2).A00;
                                    C24750yX.A0K(iPandoGraphQLService3, "null cannot be cast to non-null type com.facebook.pando.PandoGraphQLServiceJNI");
                                    pandoGraphQLServiceJNI = (PandoGraphQLServiceJNI) iPandoGraphQLService3;
                                } else {
                                    C24750yX.A0K(iPandoGraphQLService2, "null cannot be cast to non-null type com.facebook.pando.PandoGraphQLServiceJNI");
                                    pandoGraphQLServiceJNI = (PandoGraphQLServiceJNI) iPandoGraphQLService2;
                                }
                            } else {
                                pandoPrimaryExecution = null;
                                connectionManager = null;
                                pandoGraphQLServiceJNI = null;
                                iPandoGraphQLService = null;
                            }
                            PandoAsyncManager pandoAsyncManager = (PandoAsyncManager) AbstractC29061Hl.A06(fbUserSession, 131222);
                            try {
                                FileStash fileStash = ((C85163xh) AbstractC272018e.A05(66207)).A00;
                                C273418w c273418wA00 = C273318u.A00(16420);
                                C0K8[] c0k8Arr = GraphQLServiceJNI.$$delegatedProperties;
                                Object objCall = callable.call();
                                if (objCall == null) {
                                    throw new IllegalStateException("Required value was null.");
                                }
                                GraphQLServiceJNI graphQLServiceJNI2 = new GraphQLServiceJNI(graphServiceAsset, (TigonServiceHolder) objCall, scheduledExecutorService, scheduledExecutorService2, liveQueryServiceFactory, flipperLiveDataProviderFactory, fileStash, (ExecutorService) c273418wA00.A00.get(), (GraphQLConsistencyJNI) callable2.call(), realtimeConfigSourceProxy, graphQLServiceConfig, interfaceC873644t.BP9(), graphQLObserverExecutor, pandoPrimaryExecution, pandoGraphQLConsistencyJNI, connectionManager, pandoGraphQLServiceJNI, iPandoGraphQLService, pandoAsyncManager, fbUserSession, strSubstring, strA06, ((FbUserSessionImpl) fbUserSession).A04, z2, z, z3, zAc4, zAc42);
                                if (!z || z2) {
                                    c0sj = c1pv.A03;
                                    str3 = graphServiceAsset.mConfig.rootBuildConfigName;
                                } else {
                                    c0sj = c1pv.A04;
                                    str3 = graphServiceAsset.mConfig.rootBuildConfigName;
                                }
                                C24750yX.A0C(str3);
                                c0sj.put(str3, graphQLServiceJNI2);
                                C02M.A00(-428620675);
                                return graphQLServiceJNI2;
                            } catch (Exception e) {
                                C18960nH.A0S("graph_service_initialize", e, "Failed to create GraphQLService");
                                throw new RuntimeException(e);
                            }
                        }
                    } catch (Throwable th) {
                        C02M.A00(754851629);
                        throw th;
                    }
                } else {
                    C0SJ c0sj3 = c1pv.A03;
                    String str6 = graphServiceAsset.mConfig.rootBuildConfigName;
                    C24750yX.A0C(str6);
                    if (c0sj3.containsKey(str6)) {
                        String str7 = graphServiceAsset.mConfig.rootBuildConfigName;
                        C24750yX.A0C(str7);
                        Object obj2 = c0sj3.get(str7);
                        if (obj2 == null) {
                            throw new IllegalStateException("Required value was null.");
                        }
                        graphQLServiceJNI = (GraphQLServiceJNI) obj2;
                        i = 1761598178;
                        C02M.A00(i);
                        return graphQLServiceJNI;
                    }
                    Callable callable3 = new Callable(c1pv) { // from class: X.3xN
                        public final /* synthetic */ C1PV A00;

                        {
                            this.A00 = c1pv;
                        }

                        @Override // java.util.concurrent.Callable
                        public /* bridge */ /* synthetic */ Object call() {
                            return AbstractC29061Hl.A06(this.A00.A00, z ? 32939 : 32938);
                        }
                    };
                    Callable callable22 = new Callable() { // from class: X.3xO
                        @Override // java.util.concurrent.Callable
                        public /* bridge */ /* synthetic */ Object call() {
                            return this.A00.A02(str, z);
                        }
                    };
                    c16130gX = C16130gX.A0M;
                    if (c16130gX != null) {
                    }
                    ScheduledExecutorService scheduledExecutorService3 = (ScheduledExecutorService) C272118f.A01(66229);
                    ScheduledExecutorService scheduledExecutorService22 = (ScheduledExecutorService) C272118f.A01(16431);
                    Context contextA002 = FbInjector.A00();
                    C24750yX.A0C(contextA002);
                    LiveQueryServiceFactory liveQueryServiceFactory2 = (LiveQueryServiceFactory) AbstractC272018e.A08(contextA002, null, 67116);
                    FlipperLiveDataProviderFactory flipperLiveDataProviderFactory2 = (FlipperLiveDataProviderFactory) AbstractC272018e.A05(68946);
                    RealtimeConfigSourceProxy realtimeConfigSourceProxy2 = (RealtimeConfigSourceProxy) AbstractC272018e.A05(32897);
                    GraphQLServiceConfig graphQLServiceConfig2 = (GraphQLServiceConfig) AbstractC272018e.A05(98326);
                    InterfaceC873644t interfaceC873644t2 = (InterfaceC873644t) AbstractC272018e.A05(66224);
                    GraphQLObserverExecutor graphQLObserverExecutor2 = (GraphQLObserverExecutor) C272118f.A01(131224);
                    C02M.A05("FBGraphServiceFactory.<get-authToken>", 1968039068);
                    FbUserSession fbUserSession2 = c1pv.A00;
                    String strSubstring2 = "No Auth Token";
                    str2 = C1CL.A02(fbUserSession2).mAuthToken;
                    if (str2 != null) {
                        z2 = true;
                        C0L4 c0l42 = (C0L4) AbstractC272018e.A05(131144);
                        c0l42.AZO();
                        c0l42.AZU();
                        String strA062 = AbstractC29281Ij.A06("|", c0l42.AZO(), c0l42.AZU());
                        C24750yX.A0G(strA062, 2);
                        C02M.A00(225746369);
                        C4A5 c4a5A032 = C1CO.A03();
                        InterfaceC90164Io interfaceC90164IoA082 = C1CO.A08();
                        mobileConfigUnsafeContext = (MobileConfigUnsafeContext) c4a5A032;
                        if (mobileConfigUnsafeContext.Ac4(72340494943786266L)) {
                        }
                    }
                }
            } catch (Throwable th2) {
                C02M.A00(-561520210);
                throw th2;
            }
        }
    }

    public synchronized GraphQLConsistencyJNI A01(String str) {
        GraphQLConsistencyJNI graphQLConsistencyJNIA02;
        C02M.A05("FBGraphServiceFactory.getGraphQLConsistency", 1802099141);
        try {
            graphQLConsistencyJNIA02 = A02(str, false);
            C02M.A00(1063186807);
        } catch (Throwable th) {
            C02M.A00(-2038297541);
            throw th;
        }
        return graphQLConsistencyJNIA02;
    }

    public synchronized GraphQLConsistencyJNI A02(String str, boolean z) throws Throwable {
        int i;
        int i2;
        int length;
        C02M.A05("FBGraphServiceFactory.getGraphQLConsistency", 637196250);
        try {
            GraphServiceAsset graphServiceAsset = GraphServiceAsset.getInstance(str);
            C24750yX.A0C(graphServiceAsset);
            C0SJ c0sj = this.A02;
            String str2 = graphServiceAsset.mConfig.rootBuildConfigName;
            C24750yX.A0C(str2);
            if (c0sj.containsKey(str2)) {
                String str3 = graphServiceAsset.mConfig.rootBuildConfigName;
                C24750yX.A0C(str3);
                Object obj = c0sj.get(str3);
                if (obj == null) {
                    throw AnonymousClass001.A0O();
                }
                GraphQLConsistencyJNI graphQLConsistencyJNI = (GraphQLConsistencyJNI) obj;
                C02M.A00(-761747394);
                return graphQLConsistencyJNI;
            }
            Executor executor = (Executor) AbstractC272018e.A05(16420);
            ScheduledExecutorService scheduledExecutorService = (ScheduledExecutorService) C272118f.A01(16431);
            GraphQLConsistencyConfig graphQLConsistencyConfig = (GraphQLConsistencyConfig) AbstractC272018e.A05(98327);
            InterfaceC09250Jq interfaceC09250JqACl = ((C0NX) this.A01.A00.get()).ACl("pando_consistency_mismatch_user_error", 817905517);
            FbUserSession fbUserSession = this.A00;
            FbUserSessionImpl fbUserSessionImpl = (FbUserSessionImpl) fbUserSession;
            boolean z2 = fbUserSessionImpl.A04;
            interfaceC09250JqACl.A8c("factory_userId_hash", z2 ? ConstantsKt.CAMERA_ID_FRONT : String.valueOf(fbUserSessionImpl.A02.hashCode()));
            interfaceC09250JqACl.A8c("local_userId_hash", z2 ? ConstantsKt.CAMERA_ID_FRONT : String.valueOf(fbUserSessionImpl.A02.hashCode()));
            interfaceC09250JqACl.A8d("isPropagatingSession", z);
            interfaceC09250JqACl.report();
            C85193xm c85193xm = (C85193xm) AbstractC29061Hl.A06(fbUserSession, 132592);
            C02M.A05("FBGraphServiceFactory.getPandoConsistencyService", -395174981);
            PandoConsistencyServiceJNI pandoConsistencyServiceJNI = null;
            if (c85193xm != null) {
                try {
                    pandoConsistencyServiceJNI = c85193xm.A00.consistencyService;
                    i2 = 851903617;
                } catch (Throwable th) {
                    th = th;
                    i = -1761626749;
                    C02M.A00(i);
                    throw th;
                }
            } else {
                i2 = 1296899416;
            }
            C02M.A00(i2);
            Executor executor2 = (Executor) AbstractC272018e.A05(16419);
            C02M.A05("FBGraphServiceFactory.<get-authToken>", 1968039068);
            try {
                String strSubstring = "No Auth Token";
                String str4 = C1CL.A02(fbUserSession).mAuthToken;
                if (str4 != null && (length = str4.length()) > 5) {
                    strSubstring = str4.substring(length - 5);
                    C24750yX.A0C(strSubstring);
                }
                C0L4 c0l4 = (C0L4) AbstractC272018e.A05(131144);
                c0l4.AZO();
                c0l4.AZU();
                C24750yX.A0G(AbstractC29281Ij.A06("|", c0l4.AZO(), c0l4.AZU()), 2);
                C02M.A00(225746369);
                try {
                    GraphQLConsistencyJNI graphQLConsistencyJNI2 = new GraphQLConsistencyJNI(graphServiceAsset, executor, scheduledExecutorService, graphQLConsistencyConfig, pandoConsistencyServiceJNI, false, strSubstring, executor2);
                    C02M.A05("Companion.registerDiskTrimmable", -1057543477);
                    try {
                        ((C2EW) C272118f.A01(65993)).CmE(graphQLConsistencyJNI2);
                        C02M.A00(1554769071);
                        String str5 = graphServiceAsset.mConfig.rootBuildConfigName;
                        C24750yX.A0C(str5);
                        c0sj.put(str5, graphQLConsistencyJNI2);
                        if (!((C85033xJ) AbstractC29061Hl.A06(fbUserSession, 81959)).A02 && pandoConsistencyServiceJNI != null) {
                            C02M.A05("Companion.setPublishPostProcessor", 1157473691);
                            try {
                                pandoConsistencyServiceJNI.setPublishPostProcessor(graphQLConsistencyJNI2);
                                C02M.A00(1427595825);
                            } catch (Throwable th2) {
                                th = th2;
                                i = -1465108520;
                                C02M.A00(i);
                                throw th;
                            }
                        }
                        C02M.A00(267699191);
                        return graphQLConsistencyJNI2;
                    } catch (Throwable th3) {
                        th = th3;
                        i = 1465588320;
                    }
                } catch (Exception e) {
                    C18960nH.A0S("graph_store_initialize", e, "Failed to create GraphQLConsistency");
                    throw e;
                }
            } catch (Throwable th4) {
                th = th4;
                i = 754851629;
            }
        } catch (Throwable th5) {
            C02M.A00(-525124056);
            throw th5;
        }
    }

    @NeverInline
    public synchronized GraphQLServiceJNI A03(String str) {
        GraphQLServiceJNI graphQLServiceJNIA00;
        C02M.A05("FBGraphServiceFactory.getGraphQLService", -148019243);
        try {
            graphQLServiceJNIA00 = A00(this, str, false);
            C02M.A00(173169123);
        } catch (Throwable th) {
            C02M.A00(1063455027);
            throw th;
        }
        return graphQLServiceJNIA00;
    }
}
