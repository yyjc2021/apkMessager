package com.facebook.graphql.executor.pandographstore;

import com.facebook.graphservice.asset.GraphServiceAsset;
import com.facebook.graphservice.interfaces.GraphQLQuery;
import com.facebook.graphservice.interfaces.GraphQLService;
import com.facebook.graphservice.tree.TreeJNI;
import com.facebook.pando.NativeCallbacks;
import com.facebook.pando.PandoBuildConfigFlatbufferAssetReaderJNI;
import com.facebook.pando.PandoGraphQLConsistencyJNI;
import com.facebook.pando.PandoGraphQLServiceJNI;
import com.facebook.pando.PandoToken;
import java.util.concurrent.Executor;
import p000X.C20050pB;
import p000X.C47153MdH;

/* loaded from: classes9.dex */
public final class FBPandoFromGraphQLQueryJNI {
    public static final C47153MdH Companion = new C47153MdH();

    static {
        C20050pB.loadLibrary("pando-graphstore-jni");
    }

    public static final native PandoToken initiate(GraphQLQuery graphQLQuery, PandoGraphQLServiceJNI pandoGraphQLServiceJNI, NativeCallbacks nativeCallbacks, Executor executor, Class cls, int i, GraphServiceAsset graphServiceAsset, FBPandoOptimisticMutationInfo fBPandoOptimisticMutationInfo, PandoBuildConfigFlatbufferAssetReaderJNI pandoBuildConfigFlatbufferAssetReaderJNI);

    public static final native PandoToken subscribe(PandoGraphQLConsistencyJNI pandoGraphQLConsistencyJNI, TreeJNI treeJNI, GraphQLService.DataCallbacks dataCallbacks, Executor executor, Class cls, int i);
}
