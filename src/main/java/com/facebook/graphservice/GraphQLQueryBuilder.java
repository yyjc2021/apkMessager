package com.facebook.graphservice;

import com.facebook.graphservice.asset.GraphServiceAsset;
import com.facebook.graphservice.interfaces.GraphQLQuery;
import com.facebook.jni.HybridData;
import com.facebook.nativeutil.NativeMap;
import com.google.common.base.Optional;
import p000X.C02M;
import p000X.C17950lL;
import p000X.C272118f;
import p000X.C2TX;
import p000X.C85063xM;

/* loaded from: classes3.dex */
public class GraphQLQueryBuilder {
    public static final GraphQLQueryBuilder $redex_init_class = null;
    public final HybridData mHybridData;

    static {
        C17950lL.loadLibrary("graphservice-jni");
    }

    public GraphQLQueryBuilder(C85063xM c85063xM, String str, String str2, long j, NativeMap nativeMap, Class cls, int i, GraphServiceAsset graphServiceAsset, boolean z) {
        C02M.A07("GraphQLQueryBuilder(%s)", str2, 2067294751);
        String string = null;
        try {
            Optional optionalA00 = ((C2TX) C272118f.A01(16795)).A00();
            if (optionalA00.isPresent()) {
                string = optionalA00.get().toString();
            }
        } catch (IllegalStateException unused) {
        }
        GraphQLConfigHintsJNI graphQLConfigHintsJNI = new GraphQLConfigHintsJNI();
        graphQLConfigHintsJNI.mHybridData = GraphQLConfigHintsJNI.initHybridData(c85063xM.cacheTtlSeconds, c85063xM.freshCacheTtlSeconds, c85063xM.additionalHttpHeaders, c85063xM.networkTimeoutSeconds, c85063xM.retryPolicy, c85063xM.terminateAfterFreshResponse, c85063xM.friendlyNameOverride, c85063xM.locale, c85063xM.parseOnClientExecutor, c85063xM.analyticTags, c85063xM.requestPurpose, c85063xM.ensureCacheWrite, c85063xM.onlyCacheInitialNetworkResponse, c85063xM.enableOfflineCaching, c85063xM.markHttpRequestReplaySafe, c85063xM.adaptiveFetchClientParams, c85063xM.clientTraceId, c85063xM.overrideRequestURL, c85063xM.sequencingKey, c85063xM.additionalCacheKeyValue, c85063xM.queriesToClearFromCache, c85063xM.isBackground, c85063xM.shouldBatchStream, c85063xM.isOhaiStreamed);
        this.mHybridData = initHybridData(graphQLConfigHintsJNI, str, str2, j, nativeMap, cls, i, graphServiceAsset, z, string == null ? "" : string);
        C02M.A00(190937289);
    }

    public static native HybridData initHybridData(GraphQLConfigHintsJNI graphQLConfigHintsJNI, String str, String str2, long j, NativeMap nativeMap, Class cls, int i, GraphServiceAsset graphServiceAsset, boolean z, String str3);

    public native GraphQLQuery getResult();

    public native void setAcsToken(String str, String str2, String str3, String str4, String str5, String str6);

    public native void setOhaiConfig(int i, int i2, int i3, int i4, String str);
}
