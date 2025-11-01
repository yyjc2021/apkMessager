package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.graphql.rtgql.graphqllivequeriessdk.api.GraphQLLiveQueriesSDKProviderAPI;
import com.facebook.graphql.rtgql.graphqllivequeriessdk.base.GraphQLLiveQueriesSDKProviderBase;
import com.facebook.nativeutil.NativeMap;
import com.facebook.pando.ConnectionManager;
import com.facebook.pando.PandoConnectionService;
import com.facebook.pando.PandoGraphQLConsistencyJNI;
import com.facebook.pando.PandoGraphQLServiceJNI;
import com.facebook.pando.PandoParseConfig;
import com.facebook.pando.PandoPrimaryExecution;
import com.facebook.pando.primaryexecution.adaptive.PandoAdaptiveService;
import com.facebook.pando.primaryexecution.analytics.PandoAnalyticsService;
import com.facebook.pando.primaryexecution.async.PandoAsyncManager;
import com.facebook.pando.primaryexecution.async.PandoAsyncService;
import com.facebook.pando.primaryexecution.cache.PandoCacheService;
import com.facebook.pando.primaryexecution.cache.PandoResponseCache;
import com.facebook.pando.primaryexecution.cancelledcallbacks.PandoCancelledCallbacksService;
import com.facebook.pando.primaryexecution.livequery.PandoLiveQueryService;
import com.facebook.pando.primaryexecution.networksequencing.PandoNetworkSequencingService;
import com.facebook.pando.primaryexecution.runtimedefaults.PandoRuntimeDefaultsService;
import com.facebook.realtime.config.RealtimeConfigSourceProxy;
import com.facebook.stash.core.FileStash;
import com.facebook.tigon.iface.TigonServiceHolder;
import java.util.Map;
import java.util.concurrent.Executor;
import redex.C$StoreFenceHelper;

/* renamed from: X.LpG */
/* loaded from: classes9.dex */
public abstract class AbstractC46067LpG extends AbstractC878046y {
    public static final PandoGraphQLServiceJNI A00() {
        TigonServiceHolder tigonServiceHolder = (TigonServiceHolder) C272118f.A01(131883);
        C1AL c1alA00 = ((C1AX) C272118f.A01(16450)).A00(EnumC275319x.A03, "pando.parsing");
        C24750yX.A0C(c1alA00);
        PandoAnalyticsService pandoAnalyticsService = new PandoAnalyticsService(PandoAnalyticsService.initHybridData(new PandoCancelledCallbacksService(PandoCancelledCallbacksService.initHybridData(AbstractC47269MfI.A00(c1alA00, tigonServiceHolder))), 3211329));
        C27254CrS c27254CrS = (C27254CrS) C272118f.A01(132582);
        C4TS c4ts = PandoGraphQLServiceJNI.Companion;
        return new PandoGraphQLServiceJNI(pandoAnalyticsService, null, c27254CrS, false, null, AbstractC22357AkI.A1a(c27254CrS), new PandoParseConfig(false, false, null), null, false, false);
    }

    public static final PandoGraphQLServiceJNI A01(Object obj) {
        AnonymousClass473 anonymousClass473 = (AnonymousClass473) obj;
        C24750yX.A0G(anonymousClass473, 0);
        PandoPrimaryExecution pandoPrimaryExecution = (PandoPrimaryExecution) C1C7.A02(null, anonymousClass473, 132583);
        C85193xm c85193xm = (C85193xm) C1C7.A02(null, anonymousClass473, 132592);
        C27254CrS c27254CrS = (C27254CrS) C272118f.A01(132582);
        C4TS c4ts = PandoGraphQLServiceJNI.Companion;
        return new PandoGraphQLServiceJNI(pandoPrimaryExecution, c85193xm.A00, c27254CrS, false, null, AbstractC22357AkI.A1a(c27254CrS), new PandoParseConfig(false, false, null), null, false, false);
    }

    public static final C49674Ntj A02(Object obj) {
        AnonymousClass473 anonymousClass473 = (AnonymousClass473) obj;
        C24750yX.A0G(anonymousClass473, 0);
        PandoPrimaryExecution pandoPrimaryExecution = (PandoPrimaryExecution) C1C7.A02(null, anonymousClass473, 132583);
        C85193xm c85193xm = (C85193xm) C1C7.A02(null, anonymousClass473, 132592);
        C27254CrS c27254CrS = (C27254CrS) C272118f.A01(132582);
        C4TS c4ts = PandoGraphQLServiceJNI.Companion;
        PandoGraphQLConsistencyJNI pandoGraphQLConsistencyJNI = c85193xm.A00;
        PandoParseConfig pandoParseConfig = new PandoParseConfig(false, false, null);
        boolean zA1Z = AbstractC22357AkI.A1Z(c27254CrS);
        PandoGraphQLServiceJNI pandoGraphQLServiceJNI = new PandoGraphQLServiceJNI(pandoPrimaryExecution, pandoGraphQLConsistencyJNI, c27254CrS, zA1Z, null, zA1Z, pandoParseConfig, null, false, false);
        C49674Ntj c49674Ntj = new C49674Ntj();
        c49674Ntj.A00 = pandoGraphQLServiceJNI;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c49674Ntj;
    }

    public static final PandoAnalyticsService A03(Object obj) {
        GraphQLLiveQueriesSDKProviderBase graphQLLiveQueriesSDKProvider;
        FbUserSession fbUserSession = (FbUserSession) obj;
        C24750yX.A0G(fbUserSession, 0);
        TigonServiceHolder tigonServiceHolder = (TigonServiceHolder) C1C7.A05(fbUserSession, 16851);
        C271918d c271918dA00 = C271918d.A00(131269);
        C29931Lm c29931Lm = new C29931Lm(fbUserSession, 132581);
        C29931Lm c29931Lm2 = new C29931Lm(fbUserSession, 131222);
        PandoPrimaryExecution pandoNetworkSequencingService = new PandoNetworkSequencingService(PandoNetworkSequencingService.initHybridData(AbstractC47269MfI.A00(((C1AX) C272118f.A01(16450)).A01(EnumC275319x.A03, "pando.parsing"), tigonServiceHolder)));
        GraphQLLiveQueriesSDKProviderAPI graphQLLiveQueriesSDKProviderAPI = (GraphQLLiveQueriesSDKProviderAPI) c271918dA00.get();
        boolean zA1X = C18N.A1X(C1CO.A08(), 36310400845283627L);
        if (graphQLLiveQueriesSDKProviderAPI != null && (graphQLLiveQueriesSDKProvider = graphQLLiveQueriesSDKProviderAPI.getGraphQLLiveQueriesSDKProvider(fbUserSession)) != null) {
            M0U m0u = new M0U(zA1X);
            C47281MfU c47281MfU = PandoLiveQueryService.Companion;
            pandoNetworkSequencingService = new PandoLiveQueryService(PandoLiveQueryService.initHybridData(pandoNetworkSequencingService, graphQLLiveQueriesSDKProvider, new RealtimeConfigSourceProxy(m0u)));
        }
        C02M.A05("PandoResponseCacheModule.providePandoResponseCacheHelper", 205046301);
        try {
            FileStash fileStashA09 = ((C50722Lj) C272118f.A01(67578)).A09(C18P.A0K(), 165347775);
            C02M.A00(-641586806);
            if (fileStashA09 != null) {
                pandoNetworkSequencingService = new PandoCacheService(PandoCacheService.initHybridData(pandoNetworkSequencingService, new PandoResponseCache((Executor) AbstractC272018e.A05(16415), fileStashA09)));
            }
            PandoAdaptiveService pandoAdaptiveService = new PandoAdaptiveService(PandoAdaptiveService.initHybridData(pandoNetworkSequencingService));
            C4TV c4tv = PandoAsyncService.Companion;
            PandoAsyncService pandoAsyncService = new PandoAsyncService(pandoAdaptiveService, (PandoAsyncManager) c29931Lm2.get());
            C47283MfW c47283MfW = PandoRuntimeDefaultsService.Companion;
            Map mapA0x = C18O.A0x("is_pando", true);
            C08540Fu c08540FuA0E = C05A.A0E();
            C24750yX.A0G(c08540FuA0E, 2);
            PandoRuntimeDefaultsService pandoRuntimeDefaultsService = new PandoRuntimeDefaultsService(PandoRuntimeDefaultsService.initHybridData(pandoAsyncService, new NativeMap(c08540FuA0E), new NativeMap(c08540FuA0E), new NativeMap(mapA0x)));
            C47271MfK c47271MfK = PandoConnectionService.Companion;
            ConnectionManager connectionManager = (ConnectionManager) c29931Lm.get();
            C24750yX.A0G(connectionManager, 2);
            return new PandoAnalyticsService(PandoAnalyticsService.initHybridData(new PandoCancelledCallbacksService(PandoCancelledCallbacksService.initHybridData(new PandoConnectionService(PandoConnectionService.initHybridData(pandoRuntimeDefaultsService, connectionManager, true)))), 3211329));
        } catch (Throwable th) {
            C02M.A00(-1658013121);
            throw th;
        }
    }
}
