package com.facebook.livequery.core.requeststream;

import com.facebook.graphql.rtgql.graphqllivequeriessdk.GraphQLLiveQueriesSDKProvider;
import com.facebook.jni.HybridData;
import com.facebook.livequery.auxiliary.LiveQueryClientInfo;
import com.facebook.livequery.core.common.LiveQueryService;
import com.facebook.realtime.config.RealtimeConfigSourceProxy;
import com.facebook.realtime.requeststream.RequestStreamClient;
import com.facebook.xanalytics.XAnalyticsHolder;
import p000X.C20050pB;
import p000X.C5F1;

/* loaded from: classes4.dex */
public final class LiveQueryServiceRSImpl extends LiveQueryService {
    public static final C5F1 Companion = new C5F1();

    static {
        C20050pB.loadLibrary("live-query-rs-impl-jni");
    }

    public static final native HybridData initHybrid(LiveQueryClientInfo liveQueryClientInfo, RealtimeConfigSourceProxy realtimeConfigSourceProxy, XAnalyticsHolder xAnalyticsHolder, RequestStreamClient requestStreamClient, GraphQLLiveQueriesSDKProvider graphQLLiveQueriesSDKProvider);
}
