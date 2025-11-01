package com.facebook.graphql.rtgql.graphqlsubscriptionssdk;

import com.facebook.graphql.rtgql.sdk.SessionToken;
import com.facebook.jni.HybridData;
import p000X.C20050pB;
import p000X.C24750yX;
import p000X.C47157MdL;

/* loaded from: classes9.dex */
public final class GraphQLSubscriptionsSDK {
    public static final C47157MdL Companion = new C47157MdL();
    public final HybridData mHybridData;

    static {
        C20050pB.loadLibrary("graphqlsubscriptionssdk");
    }

    public GraphQLSubscriptionsSDK(GraphQLSubscriptionsSDKProvider graphQLSubscriptionsSDKProvider) {
        C24750yX.A0G(graphQLSubscriptionsSDKProvider, 1);
        this.mHybridData = initHybrid(graphQLSubscriptionsSDKProvider);
    }

    public static /* synthetic */ void getMHybridData$annotations() {
    }

    public static final native HybridData initHybrid(GraphQLSubscriptionsSDKProvider graphQLSubscriptionsSDKProvider);

    public final native SessionToken subscribe(String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, int i, GraphQLSDKRequestStreamDataCallbacks graphQLSDKRequestStreamDataCallbacks);
}
