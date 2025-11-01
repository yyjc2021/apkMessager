package com.facebook.models.graphql.legacy;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.jniexecutors.AndroidAsyncExecutorFactory;
import com.facebook.graphservice.asset.GraphServiceAsset;
import com.facebook.graphservice.p016fb.GraphQLServiceJNI;
import com.facebook.jni.HybridData;
import com.facebook.models.interfaces.ManifestLoaderBase;
import p000X.C20050pB;
import p000X.C64352vo;

/* loaded from: classes4.dex */
public class GraphQLManifestLoader extends ManifestLoaderBase {
    public static final C64352vo queryString = new C64352vo(86);
    public final FbUserSession mFbUserSession;

    static {
        C20050pB.loadLibrary("models");
    }

    public GraphQLManifestLoader(FbUserSession fbUserSession, GraphQLServiceJNI graphQLServiceJNI, GraphServiceAsset graphServiceAsset, AndroidAsyncExecutorFactory androidAsyncExecutorFactory) {
        super(initHybrid(graphQLServiceJNI, graphServiceAsset, androidAsyncExecutorFactory, queryString.A03, false));
        this.mFbUserSession = fbUserSession;
    }

    public static native HybridData initHybrid(GraphQLServiceJNI graphQLServiceJNI, GraphServiceAsset graphServiceAsset, AndroidAsyncExecutorFactory androidAsyncExecutorFactory, long j, boolean z);
}
