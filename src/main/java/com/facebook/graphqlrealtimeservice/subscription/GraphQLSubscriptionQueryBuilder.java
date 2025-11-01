package com.facebook.graphqlrealtimeservice.subscription;

import com.facebook.graphservice.GraphQLQueryBuilder;
import com.facebook.graphservice.interfaces.GraphQLQuery;
import com.facebook.jni.HybridData;
import p000X.C17950lL;
import p000X.C18Q;
import p000X.C48448N5n;

/* loaded from: classes9.dex */
public final class GraphQLSubscriptionQueryBuilder {
    public static final C48448N5n Companion = new C48448N5n();
    public final HybridData mHybridData;

    static {
        C17950lL.loadLibrary("graphqlrt-subscription-jni");
    }

    public GraphQLSubscriptionQueryBuilder(GraphQLQueryBuilder graphQLQueryBuilder, String str, String str2, int i) {
        C18Q.A0W(graphQLQueryBuilder, str, str2);
        this.mHybridData = initHybridData(graphQLQueryBuilder, str, str2, i);
    }

    public static final native HybridData initHybridData(GraphQLQueryBuilder graphQLQueryBuilder, String str, String str2, int i);

    public final native GraphQLQuery getResult();
}
