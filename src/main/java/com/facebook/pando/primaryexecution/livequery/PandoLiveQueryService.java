package com.facebook.pando.primaryexecution.livequery;

import com.facebook.graphql.rtgql.graphqllivequeriessdk.base.GraphQLLiveQueriesSDKProviderBase;
import com.facebook.jni.HybridData;
import com.facebook.pando.PandoPrimaryExecution;
import com.facebook.realtime.config.RealtimeConfigSourceProxy;
import p000X.C20050pB;
import p000X.C47281MfU;

/* loaded from: classes9.dex */
public final class PandoLiveQueryService extends PandoPrimaryExecution {
    public static final C47281MfU Companion = new C47281MfU();

    static {
        C20050pB.loadLibrary("pando-client-livequery-jni");
    }

    public static final native HybridData initHybridData(PandoPrimaryExecution pandoPrimaryExecution, GraphQLLiveQueriesSDKProviderBase graphQLLiveQueriesSDKProviderBase, RealtimeConfigSourceProxy realtimeConfigSourceProxy);
}
