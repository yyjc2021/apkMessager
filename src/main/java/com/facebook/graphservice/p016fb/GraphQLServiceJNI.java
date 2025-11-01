package com.facebook.graphservice.p016fb;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.graphservice.asset.GraphServiceAsset;
import com.facebook.graphservice.config.GraphQLServiceConfig;
import com.facebook.graphservice.interfaces.GraphQLQuery;
import com.facebook.graphservice.interfaces.GraphQLService;
import com.facebook.graphservice.interfaces.Tree;
import com.facebook.graphservice.tree.TreeJNI;
import com.facebook.jni.HybridData;
import com.facebook.livequery.core.common.LiveQueryServiceFactory;
import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;
import com.facebook.nativeutil.NativeMap;
import com.facebook.pando.ConnectionManager;
import com.facebook.pando.IPandoGraphQLService;
import com.facebook.pando.PandoGraphQLConsistencyJNI;
import com.facebook.pando.PandoGraphQLServiceJNI;
import com.facebook.pando.PandoPrimaryExecution;
import com.facebook.pando.primaryexecution.async.PandoAsyncManager;
import com.facebook.reactivesocket.flipper.common.FlipperLiveDataProviderFactory;
import com.facebook.realtime.config.RealtimeConfigSourceProxy;
import com.facebook.stash.core.FileStash;
import com.facebook.tigon.iface.TigonServiceHolder;
import com.facebook.tigon.nativeservice.authed.NativeAuthedTigonServiceHolder;
import com.facebook.xanalytics.XAnalyticsHolder;
import java.io.File;
import java.io.IOException;
import java.util.Map;
import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.ScheduledExecutorService;
import p000X.AbstractC056702i;
import p000X.AbstractC29061Hl;
import p000X.AnonymousClass001;
import p000X.C02M;
import p000X.C072509z;
import p000X.C0K8;
import p000X.C0M4;
import p000X.C17950lL;
import p000X.C18960nH;
import p000X.C18O;
import p000X.C18P;
import p000X.C1CO;
import p000X.C24750yX;
import p000X.C273418w;
import p000X.C273518x;
import p000X.C4WT;
import p000X.C85033xJ;
import p000X.C85173xi;
import p000X.C94344bF;
import p000X.InterfaceC90164Io;

/* loaded from: classes3.dex */
public final class GraphQLServiceJNI implements GraphQLService {
    public static final /* synthetic */ C0K8[] $$delegatedProperties = {new C072509z(GraphQLServiceJNI.class, "fbErrorReporter", "getFbErrorReporter()Lcom/facebook/common/errorreporting/FbErrorReporter;")};
    public static final C85173xi Companion = new C85173xi();
    public final String authToken;
    public final C273418w fbErrorReporter$delegate;
    public final FbUserSession fbUserSession;
    public final HybridData mHybridData;
    public final NativeAuthedTigonServiceHolder nativeAuthedTigonServiceHolder;
    public boolean pandoPrimaryExecutionInitialized;
    public final C0M4 sessionlessMC;

    static {
        C17950lL.loadLibrary("graphservice-jni-facebook");
    }

    public GraphQLServiceJNI(GraphServiceAsset graphServiceAsset, TigonServiceHolder tigonServiceHolder, ScheduledExecutorService scheduledExecutorService, ScheduledExecutorService scheduledExecutorService2, LiveQueryServiceFactory liveQueryServiceFactory, FlipperLiveDataProviderFactory flipperLiveDataProviderFactory, FileStash fileStash, ExecutorService executorService, GraphQLConsistencyJNI graphQLConsistencyJNI, RealtimeConfigSourceProxy realtimeConfigSourceProxy, GraphQLServiceConfig graphQLServiceConfig, XAnalyticsHolder xAnalyticsHolder, GraphQLObserverExecutor graphQLObserverExecutor, PandoPrimaryExecution pandoPrimaryExecution, PandoGraphQLConsistencyJNI pandoGraphQLConsistencyJNI, ConnectionManager connectionManager, PandoGraphQLServiceJNI pandoGraphQLServiceJNI, IPandoGraphQLService iPandoGraphQLService, PandoAsyncManager pandoAsyncManager, FbUserSession fbUserSession, String str, String str2, boolean z, boolean z2, boolean z3, boolean z4, boolean z5, boolean z6) {
        C24750yX.A0G(graphServiceAsset, 1);
        C24750yX.A0G(tigonServiceHolder, 2);
        C24750yX.A0G(scheduledExecutorService, 3);
        C24750yX.A0G(scheduledExecutorService2, 4);
        C24750yX.A0G(graphQLObserverExecutor, 13);
        C24750yX.A0G(fbUserSession, 20);
        C24750yX.A0G(str, 21);
        C24750yX.A0G(str2, 22);
        this.authToken = str;
        this.nativeAuthedTigonServiceHolder = tigonServiceHolder instanceof NativeAuthedTigonServiceHolder ? (NativeAuthedTigonServiceHolder) tigonServiceHolder : null;
        this.fbErrorReporter$delegate = C273518x.A00(65727);
        this.sessionlessMC = C273518x.A00(131090);
        this.pandoPrimaryExecutionInitialized = pandoPrimaryExecution != null;
        this.fbUserSession = fbUserSession;
        C02M.A05("Companion.tracedInitHybridData", 384457649);
        try {
            HybridData hybridDataInitHybridData = initHybridData(graphServiceAsset, tigonServiceHolder, scheduledExecutorService, scheduledExecutorService2, liveQueryServiceFactory, flipperLiveDataProviderFactory, fileStash, executorService, graphQLConsistencyJNI, realtimeConfigSourceProxy, graphQLServiceConfig, xAnalyticsHolder, graphQLObserverExecutor, pandoPrimaryExecution, pandoGraphQLConsistencyJNI, connectionManager, pandoGraphQLServiceJNI, (PandoGraphQLServiceJNI) iPandoGraphQLService, pandoAsyncManager, str, str2, z, z2, z3, z4, z5, z6);
            C02M.A00(-1096645695);
            this.mHybridData = hybridDataInitHybridData;
        } catch (Throwable th) {
            C02M.A00(-1159151994);
            throw th;
        }
    }

    private final native void appendEdgeForKey(String str, TreeJNI treeJNI);

    private final native void consumeBugReportToFile(String str);

    private final native GraphQLService.Token handleQueryJNI(GraphQLQuery graphQLQuery, GraphQLService.DataCallbacks dataCallbacks, Executor executor);

    private final native GraphQLService.Token handleQueryPandoJNI(GraphQLQuery graphQLQuery, GraphQLService.DataCallbacks dataCallbacks, Executor executor);

    private final native GraphQLService.Token handleRefetchQueryJNI(TreeJNI treeJNI, long j, Executor executor);

    public static final native HybridData initHybridData(GraphServiceAsset graphServiceAsset, TigonServiceHolder tigonServiceHolder, ScheduledExecutorService scheduledExecutorService, ScheduledExecutorService scheduledExecutorService2, LiveQueryServiceFactory liveQueryServiceFactory, FlipperLiveDataProviderFactory flipperLiveDataProviderFactory, FileStash fileStash, ExecutorService executorService, GraphQLConsistencyJNI graphQLConsistencyJNI, RealtimeConfigSourceProxy realtimeConfigSourceProxy, GraphQLServiceConfig graphQLServiceConfig, XAnalyticsHolder xAnalyticsHolder, GraphQLObserverExecutor graphQLObserverExecutor, PandoPrimaryExecution pandoPrimaryExecution, PandoGraphQLConsistencyJNI pandoGraphQLConsistencyJNI, ConnectionManager connectionManager, PandoGraphQLServiceJNI pandoGraphQLServiceJNI, PandoGraphQLServiceJNI pandoGraphQLServiceJNI2, PandoAsyncManager pandoAsyncManager, String str, String str2, boolean z, boolean z2, boolean z3, boolean z4, boolean z5, boolean z6);

    private final native GraphQLService.Token loadNextPageForKey(String str, int i, int i2, boolean z, NativeMap nativeMap, GraphQLService.OperationCallbacks operationCallbacks, Executor executor, String str2, boolean z2);

    private final native void pandoAppendEdgeForKeyNative(String str, TreeJNI treeJNI);

    private final native IPandoGraphQLService.Token pandoHandleRefetchQueryJNI(TreeJNI treeJNI, long j);

    private final native IPandoGraphQLService.Token pandoLoadNextPageForKeyNative(String str, int i, int i2, boolean z, NativeMap nativeMap, GraphQLService.OperationCallbacks operationCallbacks, String str2, Executor executor);

    private final native IPandoGraphQLService.Token pandoLoadPreviousPageForKeyNative(String str, int i, String str2, NativeMap nativeMap, GraphQLService.OperationCallbacks operationCallbacks, Executor executor);

    private final native void pandoPrependEdgeForKeyNative(String str, TreeJNI treeJNI);

    private final native void prependEdgeForKey(String str, TreeJNI treeJNI);

    private final native void replaceEdgeForKey(String str, TreeJNI treeJNI, String str2);

    @Override // com.facebook.graphservice.interfaces.GraphQLService
    public void appendEdgeForKey(String str, Tree tree) {
        C24750yX.A0G(tree, 1);
        appendEdgeForKey(str, (TreeJNI) tree);
    }

    @Override // com.facebook.graphservice.interfaces.GraphQLService
    public void consumeBugReportToFile(File file) throws IOException {
        String canonicalPath = file.getCanonicalPath();
        C24750yX.A0C(canonicalPath);
        consumeBugReportToFile(canonicalPath);
    }

    public native void deleteEdgeForKey(String str, String str2);

    public native GraphQLService.Token experimentalResetForKey(String str, boolean z, GraphQLService.OperationCallbacks operationCallbacks, Executor executor);

    @Override // com.facebook.graphservice.interfaces.GraphQLService
    public GraphQLService.Token handleQuery(GraphQLQuery graphQLQuery, GraphQLService.DataCallbacks dataCallbacks, Executor executor) {
        C24750yX.A0G(graphQLQuery, 0);
        C24750yX.A0G(executor, 2);
        return handleQuery(graphQLQuery, dataCallbacks, executor, null);
    }

    @Override // com.facebook.graphservice.interfaces.GraphQLService
    public GraphQLService.Token loadNextPageForKey(String str, int i, int i2, boolean z, Map map, GraphQLService.OperationCallbacks operationCallbacks, Executor executor, String str2, boolean z2) {
        C18P.A1K(map, operationCallbacks);
        C18O.A1P(executor, 6, str2);
        return loadNextPageForKey(str, i, i2, false, C85173xi.A00(map), operationCallbacks, executor, str2, false);
    }

    public final native GraphQLService.Token loadPreviousPageForKey(String str, int i, NativeMap nativeMap, GraphQLService.OperationCallbacks operationCallbacks, Executor executor, String str2, boolean z);

    @Override // com.facebook.graphservice.interfaces.GraphQLService
    public GraphQLService.Token loadPreviousPageForKey(String str, int i, Map map, GraphQLService.OperationCallbacks operationCallbacks, Executor executor, String str2, boolean z) {
        C24750yX.A0J(map, operationCallbacks);
        C18P.A1K(executor, str2);
        return loadPreviousPageForKey(str, i, C85173xi.A00(map), operationCallbacks, executor, str2, false);
    }

    @Override // com.facebook.graphservice.interfaces.GraphQLService
    public void pandoAppendEdgeForKey(String str, Tree tree) {
        C24750yX.A0G(tree, 1);
        pandoAppendEdgeForKeyNative(str, (TreeJNI) tree);
    }

    @Override // com.facebook.graphservice.interfaces.GraphQLService
    public GraphQLService.Token pandoLoadNextPageForKey(String str, int i, int i2, boolean z, Map map, GraphQLService.OperationCallbacks operationCallbacks, String str2, Executor executor) {
        C18P.A1K(map, operationCallbacks);
        C18O.A1P(str2, 6, executor);
        return new C4WT(this, pandoLoadNextPageForKeyNative(str, i, i2, false, C85173xi.A00(map), operationCallbacks, str2, executor));
    }

    @Override // com.facebook.graphservice.interfaces.GraphQLService
    public GraphQLService.Token pandoLoadPreviousPageForKey(String str, int i, String str2, Map map, GraphQLService.OperationCallbacks operationCallbacks, Executor executor) {
        C24750yX.A0J(str2, map);
        C18P.A1K(operationCallbacks, executor);
        return new C4WT(this, pandoLoadPreviousPageForKeyNative(str, i, str2, C85173xi.A00(map), operationCallbacks, executor));
    }

    @Override // com.facebook.graphservice.interfaces.GraphQLService
    public void pandoPrependEdgeForKey(String str, Tree tree) {
        C24750yX.A0G(tree, 1);
        pandoPrependEdgeForKeyNative(str, (TreeJNI) tree);
    }

    @Override // com.facebook.graphservice.interfaces.GraphQLService
    public void prependEdgeForKey(String str, Tree tree) {
        C24750yX.A0G(tree, 1);
        prependEdgeForKey(str, (TreeJNI) tree);
    }

    @Override // com.facebook.graphservice.interfaces.GraphQLService
    public void replaceEdgeForKey(String str, Tree tree, String str2) {
        C18P.A1I(tree, str2);
        replaceEdgeForKey(str, (TreeJNI) tree, str2);
    }

    /* JADX WARN: Removed duplicated region for block: B:42:0x005d A[Catch: all -> 0x006d, TRY_LEAVE, TryCatch #2 {all -> 0x006d, blocks: (B:29:0x0013, B:30:0x002d, B:32:0x003a, B:39:0x004f, B:41:0x0053, B:42:0x005d, B:37:0x0046), top: B:50:0x0013 }] */
    @Override // com.facebook.graphservice.interfaces.GraphQLService
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public GraphQLService.Token handleQuery(GraphQLQuery graphQLQuery, GraphQLService.DataCallbacks dataCallbacks, Executor executor, String str) {
        boolean zA01;
        GraphQLService.Token tokenHandleQueryJNI;
        InterfaceC90164Io interfaceC90164IoA08;
        C24750yX.A0G(executor, 2);
        AbstractC056702i.A00();
        C02M.A07("GS.handleQuery(%s)", graphQLQuery.queryName(), 233063832);
        try {
            try {
                interfaceC90164IoA08 = C1CO.A08();
                C85033xJ c85033xJ = (C85033xJ) AbstractC29061Hl.A06(this.fbUserSession, 81959);
                String strQueryName = graphQLQuery.queryName();
                C24750yX.A0C(strQueryName);
                zA01 = c85033xJ.A01(strQueryName);
            } catch (Throwable th) {
                C02M.A00(-772457875);
                throw th;
            }
        } catch (IllegalStateException e) {
            e = e;
            zA01 = false;
        }
        try {
            if (((MobileConfigUnsafeContext) interfaceC90164IoA08).Ac4(36325781122603780L)) {
                graphQLQuery.setIncrementalResponseSuppressionHandlers(AnonymousClass001.A0t());
            }
        } catch (IllegalStateException e2) {
            e = e2;
            C18960nH.A0H("GraphQLServiceJNI", "Failed to get MC value for enable_full_app_test! This may be due to sessioned mobile config not being initialized.", e);
            if (!zA01) {
                tokenHandleQueryJNI = handleQueryJNI(graphQLQuery, new C94344bF(graphQLQuery, dataCallbacks), executor);
            }
            C02M.A00(-1391374840);
            return tokenHandleQueryJNI;
        }
        if (!zA01 && this.pandoPrimaryExecutionInitialized) {
            tokenHandleQueryJNI = handleQueryPandoJNI(graphQLQuery, new C94344bF(graphQLQuery, dataCallbacks), executor);
        } else {
            tokenHandleQueryJNI = handleQueryJNI(graphQLQuery, new C94344bF(graphQLQuery, dataCallbacks), executor);
        }
        C02M.A00(-1391374840);
        return tokenHandleQueryJNI;
    }
}
