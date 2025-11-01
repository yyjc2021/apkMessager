package com.facebook.graphql.rtgql.graphqlsubscriptionssdk;

import com.facebook.graphql.rtgql.graphqlsubscriptionssdk.base.GraphQLSubscriptionsSDKProviderBase;
import com.facebook.graphql.rtgql.sdk.base.RealtimeGraphQLSDKProviderBase;
import com.facebook.jni.HybridData;
import com.facebook.realtime.config.RealtimeConfigSourceProxy;
import com.facebook.realtime.requeststream.api.BaseRequestStreamClient;
import com.facebook.xanalytics.XAnalyticsHolder;
import p000X.AbstractC22363AkO;
import p000X.C20050pB;
import p000X.C24750yX;
import p000X.InterfaceC50848OfK;
import p000X.InterfaceC873644t;
import p000X.MdM;

/* loaded from: classes9.dex */
public final class GraphQLSubscriptionsSDKProvider extends GraphQLSubscriptionsSDKProviderBase {
    public static final MdM Companion = new MdM();

    static {
        C20050pB.loadLibrary("graphqlsubscriptionssdk");
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public GraphQLSubscriptionsSDKProvider(String str, RealtimeGraphQLSDKProviderBase realtimeGraphQLSDKProviderBase, BaseRequestStreamClient baseRequestStreamClient, InterfaceC50848OfK interfaceC50848OfK, InterfaceC873644t interfaceC873644t) {
        AbstractC22363AkO.A1U(str, realtimeGraphQLSDKProviderBase, baseRequestStreamClient, interfaceC50848OfK);
        C24750yX.A0G(interfaceC873644t, 5);
        XAnalyticsHolder xAnalyticsHolderBP9 = interfaceC873644t.BP9();
        C24750yX.A0C(xAnalyticsHolderBP9);
        super(initHybrid(realtimeGraphQLSDKProviderBase, baseRequestStreamClient, xAnalyticsHolderBP9, new RealtimeConfigSourceProxy(interfaceC50848OfK), str));
    }

    public static final native HybridData initHybrid(RealtimeGraphQLSDKProviderBase realtimeGraphQLSDKProviderBase, BaseRequestStreamClient baseRequestStreamClient, XAnalyticsHolder xAnalyticsHolder, RealtimeConfigSourceProxy realtimeConfigSourceProxy, String str);
}
