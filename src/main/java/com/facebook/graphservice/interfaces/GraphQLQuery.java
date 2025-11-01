package com.facebook.graphservice.interfaces;

import com.facebook.jni.HybridData;
import p000X.C17950lL;

/* loaded from: classes3.dex */
public class GraphQLQuery {
    public final HybridData mHybridData;

    static {
        C17950lL.loadLibrary("graphservice-jni");
    }

    public GraphQLQuery(HybridData hybridData) {
        this.mHybridData = hybridData;
    }

    public native int cacheTtlSeconds();

    public native int freshCacheTtlSeconds();

    public native boolean hasAnalyticsHints();

    public native boolean isLiveQuery();

    public native String queryName();

    public native void setIncrementalResponseSuppressionHandlers(Iterable iterable);

    public native boolean terminateAfterFreshResponse();
}
