package com.facebook.graphqlrealtimeservice.fbsubscription;

import com.facebook.graphql.rtgql.graphqlsubscriptionssdk.base.GraphQLSubscriptionsSDKProviderBase;
import com.facebook.graphqlrealtimeservice.interfaces.GraphQLRealtimeService;
import com.facebook.graphservice.asset.GraphServiceAsset;
import com.facebook.graphservice.interfaces.GraphQLQuery;
import com.facebook.graphservice.p016fb.GraphQLConsistencyJNI;
import com.facebook.jni.HybridData;
import com.facebook.realtime.config.RealtimeConfigSourceProxy;
import java.util.concurrent.Executor;
import java.util.concurrent.ScheduledExecutorService;
import p000X.AbstractC22363AkO;
import p000X.AbstractC93764aE;
import p000X.C02M;
import p000X.C17950lL;
import p000X.C24750yX;
import p000X.C47159MdO;
import p000X.LAN;

/* loaded from: classes9.dex */
public abstract class FbGraphQLRealtimeSubscriptionServiceBase {
    public static final C47159MdO Companion = new C47159MdO();
    public final HybridData mHybridData;

    static {
        C17950lL.loadLibrary("fb-graphqlrt-subscription-jni");
    }

    public FbGraphQLRealtimeSubscriptionServiceBase(String str, GraphQLSubscriptionsSDKProviderBase graphQLSubscriptionsSDKProviderBase, GraphServiceAsset graphServiceAsset, ScheduledExecutorService scheduledExecutorService, RealtimeConfigSourceProxy realtimeConfigSourceProxy, GraphQLConsistencyJNI graphQLConsistencyJNI) {
        AbstractC22363AkO.A1U(str, graphQLSubscriptionsSDKProviderBase, graphServiceAsset, scheduledExecutorService);
        C24750yX.A0G(realtimeConfigSourceProxy, 5);
        this.mHybridData = initHybridData(str, graphQLSubscriptionsSDKProviderBase, graphServiceAsset, scheduledExecutorService, realtimeConfigSourceProxy, graphQLConsistencyJNI);
    }

    public static /* synthetic */ void getMHybridData$annotations() {
    }

    private final native GraphQLRealtimeService.Token handleQueryJNI(GraphQLQuery graphQLQuery, GraphQLRealtimeService.RealtimeDataCallbacks realtimeDataCallbacks, Executor executor);

    public static final native HybridData initHybridData(String str, GraphQLSubscriptionsSDKProviderBase graphQLSubscriptionsSDKProviderBase, GraphServiceAsset graphServiceAsset, ScheduledExecutorService scheduledExecutorService, RealtimeConfigSourceProxy realtimeConfigSourceProxy, GraphQLConsistencyJNI graphQLConsistencyJNI);

    public final GraphQLRealtimeService.Token handleQueryImpl(GraphQLQuery graphQLQuery, GraphQLRealtimeService.RealtimeDataCallbacks realtimeDataCallbacks, Executor executor) {
        AbstractC93764aE.A13(graphQLQuery, realtimeDataCallbacks, executor);
        C02M.A07("GSRT.handleQuery(%s)", graphQLQuery.queryName(), 1008717353);
        try {
            GraphQLRealtimeService.Token tokenHandleQueryJNI = handleQueryJNI(graphQLQuery, new LAN(realtimeDataCallbacks, graphQLQuery), executor);
            C02M.A00(-965698950);
            return tokenHandleQueryJNI;
        } catch (Throwable th) {
            C02M.A00(-1945035541);
            throw th;
        }
    }
}
