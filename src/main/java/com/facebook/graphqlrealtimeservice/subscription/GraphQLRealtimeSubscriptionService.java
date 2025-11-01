package com.facebook.graphqlrealtimeservice.subscription;

import com.facebook.graphql.rtgql.graphqlsubscriptionssdk.base.GraphQLSubscriptionsSDKProviderBase;
import com.facebook.graphqlrealtimeservice.interfaces.GraphQLRealtimeService;
import com.facebook.graphservice.asset.GraphServiceAsset;
import com.facebook.graphservice.interfaces.GraphQLQuery;
import com.facebook.jni.HybridData;
import com.facebook.realtime.config.RealtimeConfigSourceProxy;
import java.util.concurrent.Executor;
import java.util.concurrent.ScheduledExecutorService;
import p000X.AbstractC22363AkO;
import p000X.AbstractC93754aD;
import p000X.C02M;
import p000X.C17950lL;
import p000X.C24750yX;
import p000X.C48447N5m;
import p000X.LAN;

/* loaded from: classes9.dex */
public final class GraphQLRealtimeSubscriptionService implements GraphQLRealtimeService {
    public static final C48447N5m Companion = new C48447N5m();
    public final HybridData mHybridData;

    static {
        C17950lL.loadLibrary("graphqlrt-subscription-jni");
    }

    public GraphQLRealtimeSubscriptionService(String str, GraphQLSubscriptionsSDKProviderBase graphQLSubscriptionsSDKProviderBase, GraphServiceAsset graphServiceAsset, ScheduledExecutorService scheduledExecutorService, RealtimeConfigSourceProxy realtimeConfigSourceProxy) {
        AbstractC22363AkO.A1U(str, graphQLSubscriptionsSDKProviderBase, graphServiceAsset, scheduledExecutorService);
        C24750yX.A0G(realtimeConfigSourceProxy, 5);
        this.mHybridData = initHybridData(str, graphQLSubscriptionsSDKProviderBase, graphServiceAsset, scheduledExecutorService, realtimeConfigSourceProxy);
    }

    private final native GraphQLRealtimeService.Token handleQueryJNI(GraphQLQuery graphQLQuery, GraphQLRealtimeService.RealtimeDataCallbacks realtimeDataCallbacks, Executor executor);

    public static final native HybridData initHybridData(String str, GraphQLSubscriptionsSDKProviderBase graphQLSubscriptionsSDKProviderBase, GraphServiceAsset graphServiceAsset, ScheduledExecutorService scheduledExecutorService, RealtimeConfigSourceProxy realtimeConfigSourceProxy);

    @Override // com.facebook.graphqlrealtimeservice.interfaces.GraphQLRealtimeService
    public GraphQLRealtimeService.Token handleQuery(GraphQLQuery graphQLQuery, GraphQLRealtimeService.RealtimeDataCallbacks realtimeDataCallbacks, Executor executor) {
        AbstractC93754aD.A1K(graphQLQuery, executor);
        C02M.A07("GSRT.handleQuery(%s)", graphQLQuery.queryName(), 762219547);
        try {
            GraphQLRealtimeService.Token tokenHandleQueryJNI = handleQueryJNI(graphQLQuery, new LAN(realtimeDataCallbacks, graphQLQuery), executor);
            C02M.A00(-87533646);
            return tokenHandleQueryJNI;
        } catch (Throwable th) {
            C02M.A00(-2134090008);
            throw th;
        }
    }
}
