package com.facebook.graphqlrealtimeservice.fbsubscription;

import com.facebook.graphql.rtgql.graphqlsubscriptionssdk.base.GraphQLSubscriptionsSDKProviderBase;
import com.facebook.graphqlrealtimeservice.interfaces.GraphQLRealtimeService;
import com.facebook.graphservice.asset.GraphServiceAsset;
import com.facebook.graphservice.interfaces.GraphQLQuery;
import com.facebook.graphservice.p016fb.GraphQLConsistencyJNI;
import com.facebook.realtime.config.RealtimeConfigSourceProxy;
import dalvik.annotation.optimization.NeverInline;
import java.util.concurrent.Executor;
import java.util.concurrent.ScheduledExecutorService;
import p000X.AbstractC22363AkO;
import p000X.AbstractC93754aD;
import p000X.C24750yX;

/* loaded from: classes9.dex */
public final class FbGraphQLRealtimeSubscriptionService extends FbGraphQLRealtimeSubscriptionServiceBase implements GraphQLRealtimeService {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @NeverInline
    public FbGraphQLRealtimeSubscriptionService(String str, GraphQLSubscriptionsSDKProviderBase graphQLSubscriptionsSDKProviderBase, GraphServiceAsset graphServiceAsset, ScheduledExecutorService scheduledExecutorService, RealtimeConfigSourceProxy realtimeConfigSourceProxy, GraphQLConsistencyJNI graphQLConsistencyJNI) {
        super(str, graphQLSubscriptionsSDKProviderBase, graphServiceAsset, scheduledExecutorService, realtimeConfigSourceProxy, graphQLConsistencyJNI);
        AbstractC22363AkO.A1U(str, graphQLSubscriptionsSDKProviderBase, graphServiceAsset, scheduledExecutorService);
        C24750yX.A0G(realtimeConfigSourceProxy, 5);
    }

    @Override // com.facebook.graphqlrealtimeservice.interfaces.GraphQLRealtimeService
    public GraphQLRealtimeService.Token handleQuery(GraphQLQuery graphQLQuery, GraphQLRealtimeService.RealtimeDataCallbacks realtimeDataCallbacks, Executor executor) {
        AbstractC93754aD.A1K(graphQLQuery, executor);
        return handleQueryImpl(graphQLQuery, realtimeDataCallbacks, executor);
    }
}
