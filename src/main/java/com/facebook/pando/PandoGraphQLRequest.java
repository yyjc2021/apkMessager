package com.facebook.pando;

import com.facebook.jni.HybridData;
import com.facebook.nativeutil.NativeMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.jvm.functions.Function1;
import p000X.AbstractC12100Xa;
import p000X.AnonymousClass001;
import p000X.C05A;
import p000X.C0RU;
import p000X.C17700kr;
import p000X.C18P;
import p000X.C20050pB;
import p000X.C24750yX;
import p000X.C29978E3t;
import p000X.C4SC;
import p000X.C4TR;
import p000X.C4WR;
import p000X.C4ZM;
import p000X.C92234Sw;
import p000X.C92254Sz;
import p000X.EnumC84823wx;
import p000X.InterfaceC161427h6;
import p000X.InterfaceC76663fk;
import p000X.InterfaceC89604Fx;
import p000X.InterfaceC93164Yc;
import p000X.InterfaceC93174Yd;
import redex.C$StoreFenceHelper;

/* loaded from: classes3.dex */
public final class PandoGraphQLRequest implements InterfaceC89604Fx, InterfaceC76663fk {
    public static final C4TR Companion = new C4TR();
    public static final int INJECT_ACTOR_ID = 4;
    public static final int INJECT_CLIENT_MUTATION_ID = 8;
    public static final int INJECT_CLIENT_SUBSCRIPTION_ID = 16;
    public static final int OPTIONAL_ACTOR_ID = 32;
    public static final int OPTIONAL_CLIENT_MUTATION_ID = 64;
    public static final int REQUIRE_ACS_TOKEN = 128;
    public static final int REQUIRE_OHAI_CONFIG = 256;
    public boolean _hasAcsToken;
    public boolean _hasOhaiConfig;
    public final List analyticsTags;
    public final String buildConfigName;
    public PandoError error;
    public Function1 graphQLDataWrapper_EXPERIMENTAL;
    public final int injectionCapabilities;
    public final HybridData mHybridData;
    public final Map params;
    public final String queryName;
    public final Function1 responseConstructor;
    public final String rootCallVariable;
    public final String rootFieldName;
    public String schemaName;
    public final Map transientParams;

    static {
        C20050pB.loadLibrary("pando-graphql-jni");
    }

    public PandoGraphQLRequest(C4ZM c4zm, String str, Map map, Map map2, Class cls, Function1 function1, boolean z, PandoRealtimeInfoJNI pandoRealtimeInfoJNI, int i, String str2, String str3, List list) {
        List list2 = list;
        Map map3 = map2;
        Map map4 = map;
        C18P.A1I(c4zm, str);
        C24750yX.A0G(cls, 5);
        this.responseConstructor = function1;
        this.injectionCapabilities = i;
        this.rootCallVariable = str2;
        this.rootFieldName = str3;
        this.analyticsTags = AnonymousClass001.A0t();
        String strClientDocIdForQuery = c4zm.clientDocIdForQuery(str);
        String strPersistIdForQuery = strClientDocIdForQuery == null ? c4zm.persistIdForQuery(str) : null;
        this.queryName = str;
        this.schemaName = c4zm.schemaForQuery(str);
        this.buildConfigName = "";
        if (list != null) {
            Iterator it = list2.iterator();
            while (it.hasNext()) {
                ((PandoGraphQLConnectionConfig) it.next()).setGeneratedPaginationQueryClientDocId(c4zm);
            }
        }
        this.params = map4;
        this.transientParams = map3;
        strPersistIdForQuery = strPersistIdForQuery == null ? "" : strPersistIdForQuery;
        strClientDocIdForQuery = strClientDocIdForQuery == null ? "" : strClientDocIdForQuery;
        String str4 = this.rootFieldName;
        str4 = str4 == null ? "" : str4;
        String str5 = this.buildConfigName;
        NativeMap nativeMap = NativeMap.$redex_init_class;
        NativeMap nativeMap2 = new NativeMap(map == null ? C05A.A0E() : map4);
        NativeMap nativeMap3 = new NativeMap(map2 == null ? C05A.A0E() : map3);
        list2 = list == null ? C17700kr.A00 : list2;
        String str6 = this.schemaName;
        this.mHybridData = initHybridData(strPersistIdForQuery, strClientDocIdForQuery, str, str4, z, str5, nativeMap2, nativeMap3, cls, pandoRealtimeInfoJNI, list2, str6 == null ? "" : str6);
    }

    private final native void addAdditionalHttpHeaderNative(String str, String str2);

    private final native void addAdditionalHttpRequestParamNative(String str, String str2);

    private final native void addTrackedHttpResponseHeaderNative(String str);

    private final native void enableStreamBatchingNative();

    private final native boolean getIsStreamBatchingEnabledNative();

    public static /* synthetic */ void getSchemaName$annotations() {
    }

    private final native int getTimeoutSeconds();

    private final native boolean hasRealtimeSubscriptionInfo();

    private final native HybridData initHybridData(String str, String str2, String str3, String str4, boolean z, String str5, NativeMap nativeMap, NativeMap nativeMap2, Class cls, PandoRealtimeInfoJNI pandoRealtimeInfoJNI, List list, String str6);

    private final native boolean isOhaiStreamedNative();

    private final native void removeAdditionalHttpHeaderNative(String str);

    private final native void setAcsTokenNative(String str, String str2, String str3, String str4, String str5, String str6);

    private final native void setCacheFallbackByDuration_EXPERIMENTALNative(long j);

    private final native void setCacheTtlMs(long j);

    private final native void setEnableCacheReadWriteOnCallerThreadNative(boolean z);

    private final native void setEnsureCacheWriteNative(boolean z);

    private final native void setFreshCacheTtlMs(long j);

    private final native void setIsPeakNative(boolean z);

    private final native void setLogNamespaceNative(String str);

    private final native void setOhaiConfigNative(int i, String str, int i2, int i3, int i4);

    private final native void setOhaiStreamedNative(boolean z);

    private final native void setOptimisticUpdater(TreeUpdaterJNI treeUpdaterJNI);

    private final native void setOverrideRequestURLNative(String str);

    private final native void setPublishMode(int i);

    private final native void setQueryVariablesNative(NativeMap nativeMap, NativeMap nativeMap2);

    private final native void setRealtimeBackgroundPolicyNative(int i);

    private final native void setRenderFromStorePolicyNative(int i);

    private final native void setRequestPurposeNative(int i);

    private final native void setTimeoutSeconds(int i);

    /* renamed from: addAdditionalHttpHeader */
    public PandoGraphQLRequest m561addAdditionalHttpHeader(String str, String str2) {
        C24750yX.A0G(str, 0);
        if (str2 != null) {
            addAdditionalHttpHeaderNative(str, str2);
            return this;
        }
        removeAdditionalHttpHeaderNative(str);
        return this;
    }

    /* renamed from: addAdditionalHttpRequestParam */
    public PandoGraphQLRequest m562addAdditionalHttpRequestParam(String str, String str2) {
        C24750yX.A0G(str, 0);
        if (str2 != null) {
            addAdditionalHttpRequestParamNative(str, str2);
        }
        return this;
    }

    public InterfaceC89604Fx addAnalyticTag(String str) {
        C24750yX.A0G(str, 0);
        this.analyticsTags.add(str);
        return this;
    }

    /* renamed from: addTrackedHttpResponseHeader */
    public PandoGraphQLRequest m563addTrackedHttpResponseHeader(String str) {
        C24750yX.A0G(str, 0);
        addTrackedHttpResponseHeaderNative(str);
        return this;
    }

    public InterfaceC89604Fx enableFullConsistency() {
        throw AnonymousClass001.A0p();
    }

    @Override // p000X.InterfaceC89604Fx
    public /* bridge */ /* synthetic */ InterfaceC89604Fx enableStreamBatching() {
        enableStreamBatchingNative();
        return this;
    }

    @Override // p000X.InterfaceC89604Fx
    public Map getAdaptiveFetchClientParams() {
        throw AnonymousClass001.A0p();
    }

    @Override // p000X.InterfaceC89604Fx
    public String getAdditionalCacheKeyValue() {
        return getAdditionalCacheKeyValueNative();
    }

    public final native String getAdditionalCacheKeyValueNative();

    @Override // p000X.InterfaceC89604Fx
    public Map getAdditionalHttpHeaders() {
        throw AnonymousClass001.A0p();
    }

    public Map getAdditionalHttpRequestParams() {
        throw AnonymousClass001.A0p();
    }

    @Override // p000X.InterfaceC89604Fx
    public List getAnalyticTags() {
        return AbstractC12100Xa.A0m(this.analyticsTags);
    }

    public final String getBuildConfigName() {
        return this.buildConfigName;
    }

    public native long getCacheFallbackByDuration_EXPERIMENTAL();

    public String getCallName() {
        return this.queryName;
    }

    @Override // p000X.InterfaceC89604Fx
    public String getClientTraceId() {
        throw AnonymousClass001.A0p();
    }

    @Override // p000X.InterfaceC89604Fx
    public boolean getDidSetEnsureCacheWrite() {
        return false;
    }

    @Override // p000X.InterfaceC89604Fx
    public boolean getEnableOfflineCaching() {
        throw AnonymousClass001.A0p();
    }

    @Override // p000X.InterfaceC89604Fx
    public native boolean getEnsureCacheWrite();

    public final PandoError getError$fbandroid_libraries_pando_graphql_pando_graphql() {
        return this.error;
    }

    @Override // p000X.InterfaceC89604Fx
    public native long getFreshCacheAgeMs();

    @Override // p000X.InterfaceC89604Fx
    public String getFriendlyName() {
        return getFriendlyNameNative();
    }

    public final native String getFriendlyNameNative();

    public final Function1 getGraphQLDataWrapper_EXPERIMENTAL() {
        return this.graphQLDataWrapper_EXPERIMENTAL;
    }

    public boolean getIgnoreNonCriticalErrors() {
        return true;
    }

    @Override // p000X.InterfaceC89604Fx
    public boolean getIsStreamBatchingEnabled() {
        return getIsStreamBatchingEnabledNative();
    }

    @Override // p000X.InterfaceC89604Fx
    public boolean getMarkHttpRequestAsReplaySafe() {
        throw AnonymousClass001.A0p();
    }

    @Override // p000X.InterfaceC89604Fx
    public native long getMaxToleratedCacheAgeMs();

    @Override // p000X.InterfaceC89604Fx
    public int getNetworkTimeoutSeconds() {
        return getTimeoutSeconds();
    }

    @Override // p000X.InterfaceC89604Fx
    public boolean getOnlyCacheInitialNetworkResponse() {
        throw AnonymousClass001.A0p();
    }

    @Override // p000X.InterfaceC89604Fx
    public native String getOverrideRequestURL();

    public final Map getParams() {
        return this.params;
    }

    @Override // p000X.InterfaceC89604Fx
    public boolean getParseOnClientExecutor() {
        throw AnonymousClass001.A0p();
    }

    @Override // p000X.InterfaceC76663fk
    public List getQueriesToClearFromCache() {
        throw AnonymousClass001.A0p();
    }

    @Override // p000X.InterfaceC89604Fx
    public InterfaceC93174Yd getQuery() {
        throw AnonymousClass001.A0p();
    }

    public InterfaceC93164Yc getQueryParams() {
        Map mapA0E = this.params;
        if (mapA0E == null) {
            mapA0E = C05A.A0E();
        }
        Map mapA0E2 = this.transientParams;
        if (mapA0E2 == null) {
            mapA0E2 = C05A.A0E();
        }
        LinkedHashMap linkedHashMapA05 = C05A.A05(mapA0E, mapA0E2);
        C4WR c4wr = new C4WR();
        c4wr.A00 = linkedHashMapA05;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c4wr;
    }

    @Override // p000X.InterfaceC89604Fx
    public native int getRequestPurpose();

    public String getResolvedBuildConfigName() {
        return this.buildConfigName;
    }

    public final Function1 getResponseBuilder() {
        Function1 function1 = this.responseConstructor;
        if (function1 == null) {
            return null;
        }
        Function1 function12 = this.graphQLDataWrapper_EXPERIMENTAL;
        return function12 == null ? function1 : new C29978E3t(10, function12, this);
    }

    public final Function1 getResponseConstructor() {
        return this.responseConstructor;
    }

    @Override // p000X.InterfaceC89604Fx
    public native int getRetryPolicy();

    public native boolean getRetryable();

    public final String getRootCallVariable() {
        return this.rootCallVariable;
    }

    public String getSchema() {
        return this.schemaName;
    }

    @Override // p000X.InterfaceC89604Fx
    public String getSequencingKey() {
        throw AnonymousClass001.A0p();
    }

    @Override // p000X.InterfaceC89604Fx
    public boolean getTerminateAfterFreshResponse() {
        throw AnonymousClass001.A0p();
    }

    public final Map getTransientParams() {
        return this.transientParams;
    }

    public Class getTreeModelType() {
        throw AnonymousClass001.A0p();
    }

    public native boolean getUseSafeStack();

    public final boolean get_hasAcsToken() {
        return this._hasAcsToken;
    }

    public final boolean get_hasOhaiConfig() {
        return this._hasOhaiConfig;
    }

    @Override // p000X.InterfaceC89604Fx
    public boolean hasAcsToken() {
        return this._hasAcsToken;
    }

    @Override // p000X.InterfaceC89604Fx
    public boolean hasOhaiConfig() {
        return this._hasOhaiConfig;
    }

    @Override // p000X.InterfaceC89604Fx
    public native boolean isMutation();

    @Override // p000X.InterfaceC89604Fx
    public /* bridge */ /* synthetic */ Boolean isOhaiStreamed() {
        return Boolean.valueOf(isOhaiStreamedNative());
    }

    public final boolean isSubscription() {
        return hasRealtimeSubscriptionInfo();
    }

    public final boolean optionalActorId() {
        return (this.injectionCapabilities & 32) == 32;
    }

    public final boolean optionalClientMutationId() {
        return (this.injectionCapabilities & 64) == 64;
    }

    public final boolean requireAcsToken() {
        return (this.injectionCapabilities & 128) == 128;
    }

    public final boolean requireOhaiConfig() {
        return (this.injectionCapabilities & 256) == 256;
    }

    @Override // p000X.InterfaceC89604Fx
    public PandoGraphQLRequest setAcsToken(C92254Sz c92254Sz) {
        C24750yX.A0G(c92254Sz, 0);
        this._hasAcsToken = true;
        setAcsTokenNative(c92254Sz.A03, c92254Sz.A01, c92254Sz.A00, c92254Sz.A02, c92254Sz.A04, c92254Sz.A05);
        return this;
    }

    /* renamed from: setAdditionalCacheKeyValue */
    public PandoGraphQLRequest m565setAdditionalCacheKeyValue(String str) {
        C24750yX.A0G(str, 0);
        setAdditionalCacheKeyValueNative(str);
        return this;
    }

    public final native void setAdditionalCacheKeyValueNative(String str);

    public /* bridge */ /* synthetic */ InterfaceC89604Fx setCacheFallbackByDuration_EXPERIMENTAL(long j) {
        setCacheFallbackByDuration_EXPERIMENTALNative(j);
        return this;
    }

    public /* bridge */ /* synthetic */ InterfaceC89604Fx setEnableCacheReadWriteOnCallerThread_DO_NOT_USE(boolean z) {
        setEnableCacheReadWriteOnCallerThreadNative(z);
        return this;
    }

    @Override // p000X.InterfaceC89604Fx
    public /* bridge */ /* synthetic */ InterfaceC89604Fx setEnsureCacheWrite(boolean z) {
        setEnsureCacheWriteNative(z);
        return this;
    }

    public final void setError$fbandroid_libraries_pando_graphql_pando_graphql(PandoError pandoError) {
        this.error = pandoError;
    }

    @Override // p000X.InterfaceC89604Fx
    public /* bridge */ /* synthetic */ InterfaceC89604Fx setFreshCacheAgeMs(long j) {
        setFreshCacheTtlMs(j);
        return this;
    }

    /* renamed from: setFriendlyName */
    public PandoGraphQLRequest m568setFriendlyName(String str) {
        C24750yX.A0G(str, 0);
        setFriendlyNameNative(str);
        return this;
    }

    public final native void setFriendlyNameNative(String str);

    public final void setGraphQLDataWrapper_EXPERIMENTAL(Function1 function1) {
        this.graphQLDataWrapper_EXPERIMENTAL = function1;
    }

    public /* bridge */ /* synthetic */ InterfaceC89604Fx setIgnoreNonCriticalErrors(boolean z) {
        throw AnonymousClass001.A0p();
    }

    public final PandoGraphQLRequest setIsPeak(boolean z) {
        setIsPeakNative(z);
        return this;
    }

    public final native void setLocale(String str);

    public final PandoGraphQLRequest setLogNamespace(String str) {
        C24750yX.A0G(str, 0);
        setLogNamespaceNative(str);
        return this;
    }

    public final native void setManuallyManageActiveFieldUpdates(boolean z);

    @Override // p000X.InterfaceC89604Fx
    public /* bridge */ /* synthetic */ InterfaceC89604Fx setMaxToleratedCacheAgeMs(long j) {
        setCacheTtlMs(j);
        return this;
    }

    @Override // p000X.InterfaceC89604Fx
    public PandoGraphQLRequest setNetworkTimeoutSeconds(int i) {
        setTimeoutSeconds(Math.max(i, 0));
        return this;
    }

    @Override // p000X.InterfaceC89604Fx
    public PandoGraphQLRequest setOhaiConfig(C92234Sw c92234Sw) {
        C24750yX.A0G(c92234Sw, 0);
        this._hasOhaiConfig = true;
        setOhaiConfigNative(c92234Sw.A03, c92234Sw.A04, c92234Sw.A02, c92234Sw.A01, c92234Sw.A00);
        return this;
    }

    public /* bridge */ /* synthetic */ InterfaceC89604Fx setOhaiStreamed(Boolean bool) {
        setOhaiStreamedNative(bool.booleanValue());
        return this;
    }

    /* renamed from: setOptimisticBuilder */
    public PandoGraphQLRequest m570setOptimisticBuilder(InterfaceC161427h6 interfaceC161427h6) {
        C24750yX.A0G(interfaceC161427h6, 0);
        StringBuilder sbA0k = AnonymousClass001.A0k();
        AnonymousClass001.A1D(interfaceC161427h6, "Unsupported builder type: ", sbA0k);
        throw AnonymousClass001.A0L(sbA0k.toString());
    }

    @Override // p000X.InterfaceC89604Fx
    public InterfaceC89604Fx setOverrideRequestURL(EnumC84823wx enumC84823wx) {
        C24750yX.A0G(enumC84823wx, 0);
        setOverrideRequestURLNative(enumC84823wx.url);
        return this;
    }

    public final native void setPerformOptimisticMerge(boolean z);

    public final PandoGraphQLRequest setPublishMode(C4SC c4sc) {
        C24750yX.A0G(c4sc, 0);
        setPublishMode(c4sc.intMode);
        return this;
    }

    public final void setQueryVariables(Map map, Map map2) {
        NativeMap nativeMap = NativeMap.$redex_init_class;
        if (map == null) {
            map = C05A.A0E();
        }
        NativeMap nativeMap2 = new NativeMap(map);
        if (map2 == null) {
            map2 = C05A.A0E();
        }
        setQueryVariablesNative(nativeMap2, new NativeMap(map2));
    }

    public /* bridge */ /* synthetic */ InterfaceC89604Fx setRealtimeBackgroundPolicy(int i) {
        setRealtimeBackgroundPolicyNative(i);
        return this;
    }

    public final native void setRealtimeForceLogContext(String str);

    public final native void setRealtimeResumptionGroupName(String str);

    public /* bridge */ /* synthetic */ InterfaceC89604Fx setRenderFromStorePolicy_EXPERIMENTAL(int i) {
        setRenderFromStorePolicyNative(i);
        return this;
    }

    @Override // p000X.InterfaceC89604Fx
    public /* bridge */ /* synthetic */ InterfaceC89604Fx setRequestPurpose(int i) {
        setRequestPurposeNative(i);
        return this;
    }

    @Override // p000X.InterfaceC89604Fx
    public /* bridge */ /* synthetic */ InterfaceC89604Fx setRetryPolicy(int i) {
        setRetryPolicyNative(i);
        return this;
    }

    public final native void setRetryPolicyNative(int i);

    public /* bridge */ /* synthetic */ InterfaceC89604Fx setRetryable(boolean z) {
        setRetryableNative(z);
        return this;
    }

    public final native void setRetryableNative(boolean z);

    /* renamed from: setSchemaOverride */
    public PandoGraphQLRequest m574setSchemaOverride(String str) {
        C24750yX.A0G(str, 0);
        this.schemaName = str;
        return this;
    }

    public final native void setUseSafeStackNative(boolean z);

    public /* bridge */ /* synthetic */ InterfaceC89604Fx setUseSafeStack_DO_NOT_USE(boolean z) {
        setUseSafeStackNative(z);
        return this;
    }

    public final void set_hasAcsToken(boolean z) {
        this._hasAcsToken = z;
    }

    public final void set_hasOhaiConfig(boolean z) {
        this._hasOhaiConfig = z;
    }

    public final boolean shouldInjectActorId() {
        return (this.injectionCapabilities & 4) == 4;
    }

    public final boolean shouldInjectClientMutationId() {
        return (this.injectionCapabilities & 8) == 8;
    }

    public final boolean shouldInjectClientSubscriptionId() {
        return (this.injectionCapabilities & 16) == 16;
    }

    public /* bridge */ /* synthetic */ InterfaceC89604Fx addAdditionalHttpHeader(String str, String str2) {
        m561addAdditionalHttpHeader(str, str2);
        return this;
    }

    public /* bridge */ /* synthetic */ InterfaceC89604Fx addAdditionalHttpRequestParam(String str, String str2) {
        m562addAdditionalHttpRequestParam(str, str2);
        return this;
    }

    public /* bridge */ /* synthetic */ InterfaceC89604Fx addTrackedHttpResponseHeader(String str) {
        m563addTrackedHttpResponseHeader(str);
        return this;
    }

    @Override // p000X.InterfaceC89604Fx
    public PandoGraphQLRequest enableStreamBatching() {
        enableStreamBatchingNative();
        return this;
    }

    /* renamed from: isOhaiStreamed */
    public boolean m564isOhaiStreamed() {
        return isOhaiStreamedNative();
    }

    @Override // p000X.InterfaceC89604Fx
    public /* bridge */ /* synthetic */ InterfaceC89604Fx setAcsToken(C92254Sz c92254Sz) {
        setAcsToken(c92254Sz);
        return this;
    }

    public /* bridge */ /* synthetic */ InterfaceC89604Fx setAdditionalCacheKeyValue(String str) {
        m565setAdditionalCacheKeyValue(str);
        return this;
    }

    /* renamed from: setCacheFallbackByDuration_EXPERIMENTAL */
    public PandoGraphQLRequest m566setCacheFallbackByDuration_EXPERIMENTAL(long j) {
        setCacheFallbackByDuration_EXPERIMENTALNative(j);
        return this;
    }

    /* renamed from: setEnableCacheReadWriteOnCallerThread_DO_NOT_USE */
    public PandoGraphQLRequest m567setEnableCacheReadWriteOnCallerThread_DO_NOT_USE(boolean z) {
        setEnableCacheReadWriteOnCallerThreadNative(z);
        return this;
    }

    @Override // p000X.InterfaceC89604Fx
    public PandoGraphQLRequest setEnsureCacheWrite(boolean z) {
        setEnsureCacheWriteNative(z);
        return this;
    }

    @Override // p000X.InterfaceC89604Fx
    public PandoGraphQLRequest setFreshCacheAgeMs(long j) {
        setFreshCacheTtlMs(j);
        return this;
    }

    public /* bridge */ /* synthetic */ InterfaceC89604Fx setFriendlyName(String str) {
        m568setFriendlyName(str);
        return this;
    }

    /* renamed from: setIgnoreNonCriticalErrors */
    public PandoGraphQLRequest m569setIgnoreNonCriticalErrors(boolean z) {
        throw AnonymousClass001.A0p();
    }

    @Override // p000X.InterfaceC89604Fx
    public PandoGraphQLRequest setMaxToleratedCacheAgeMs(long j) {
        setCacheTtlMs(j);
        return this;
    }

    @Override // p000X.InterfaceC89604Fx
    public /* bridge */ /* synthetic */ InterfaceC89604Fx setNetworkTimeoutSeconds(int i) {
        setNetworkTimeoutSeconds(i);
        return this;
    }

    @Override // p000X.InterfaceC89604Fx
    public /* bridge */ /* synthetic */ InterfaceC89604Fx setOhaiConfig(C92234Sw c92234Sw) {
        setOhaiConfig(c92234Sw);
        return this;
    }

    public PandoGraphQLRequest setOhaiStreamed(boolean z) {
        setOhaiStreamedNative(z);
        return this;
    }

    public /* bridge */ /* synthetic */ InterfaceC76663fk setOptimisticBuilder(InterfaceC161427h6 interfaceC161427h6) {
        m570setOptimisticBuilder(interfaceC161427h6);
        throw C0RU.createAndThrow();
    }

    /* renamed from: setRealtimeBackgroundPolicy */
    public PandoGraphQLRequest m571setRealtimeBackgroundPolicy(int i) {
        setRealtimeBackgroundPolicyNative(i);
        return this;
    }

    /* renamed from: setRenderFromStorePolicy_EXPERIMENTAL */
    public PandoGraphQLRequest m572setRenderFromStorePolicy_EXPERIMENTAL(int i) {
        setRenderFromStorePolicyNative(i);
        return this;
    }

    @Override // p000X.InterfaceC89604Fx
    public PandoGraphQLRequest setRequestPurpose(int i) {
        setRequestPurposeNative(i);
        return this;
    }

    @Override // p000X.InterfaceC89604Fx
    public PandoGraphQLRequest setRetryPolicy(int i) {
        setRetryPolicyNative(i);
        return this;
    }

    /* renamed from: setRetryable */
    public PandoGraphQLRequest m573setRetryable(boolean z) {
        setRetryableNative(z);
        return this;
    }

    public /* bridge */ /* synthetic */ InterfaceC89604Fx setSchemaOverride(String str) {
        m574setSchemaOverride(str);
        return this;
    }

    /* renamed from: setUseSafeStack_DO_NOT_USE */
    public PandoGraphQLRequest m575setUseSafeStack_DO_NOT_USE(boolean z) {
        setUseSafeStackNative(z);
        return this;
    }
}
