package com.facebook.graphql.rtgql.graphqllivequeriessdk.p015di;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.graphql.rtgql.graphqllivequeriessdk.api.GraphQLLiveQueriesSDKProviderAPI;
import com.facebook.graphql.rtgql.graphqllivequeriessdk.base.GraphQLLiveQueriesSDKProviderBase;
import p000X.C1C7;
import p000X.C24750yX;
import p000X.C5FJ;

/* loaded from: classes4.dex */
public final class GraphQLLiveQueriesSDKProviderDI implements GraphQLLiveQueriesSDKProviderAPI {
    @Override // com.facebook.graphql.rtgql.graphqllivequeriessdk.api.GraphQLLiveQueriesSDKProviderAPI
    public GraphQLLiveQueriesSDKProviderBase getGraphQLLiveQueriesSDKProvider(FbUserSession fbUserSession) {
        C24750yX.A0G(fbUserSession, 0);
        return ((C5FJ) C1C7.A05(fbUserSession, 132579)).A00;
    }
}
