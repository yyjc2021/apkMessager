package p000X;

import java.util.List;
import java.util.Map;

/* renamed from: X.4Fx */
/* loaded from: classes3.dex */
public interface InterfaceC89604Fx {
    InterfaceC89604Fx enableStreamBatching();

    Map getAdaptiveFetchClientParams();

    String getAdditionalCacheKeyValue();

    Map getAdditionalHttpHeaders();

    List getAnalyticTags();

    String getClientTraceId();

    boolean getDidSetEnsureCacheWrite();

    boolean getEnableOfflineCaching();

    boolean getEnsureCacheWrite();

    long getFreshCacheAgeMs();

    String getFriendlyName();

    boolean getIsStreamBatchingEnabled();

    boolean getMarkHttpRequestAsReplaySafe();

    long getMaxToleratedCacheAgeMs();

    int getNetworkTimeoutSeconds();

    boolean getOnlyCacheInitialNetworkResponse();

    String getOverrideRequestURL();

    boolean getParseOnClientExecutor();

    InterfaceC93174Yd getQuery();

    int getRequestPurpose();

    int getRetryPolicy();

    String getSequencingKey();

    boolean getTerminateAfterFreshResponse();

    boolean hasAcsToken();

    boolean hasOhaiConfig();

    boolean isMutation();

    Boolean isOhaiStreamed();

    InterfaceC89604Fx setAcsToken(C92254Sz c92254Sz);

    InterfaceC89604Fx setEnsureCacheWrite(boolean z);

    InterfaceC89604Fx setFreshCacheAgeMs(long j);

    InterfaceC89604Fx setMaxToleratedCacheAgeMs(long j);

    InterfaceC89604Fx setNetworkTimeoutSeconds(int i);

    InterfaceC89604Fx setOhaiConfig(C92234Sw c92234Sw);

    InterfaceC89604Fx setOverrideRequestURL(EnumC84823wx enumC84823wx);

    InterfaceC89604Fx setRequestPurpose(int i);

    InterfaceC89604Fx setRetryPolicy(int i);
}
