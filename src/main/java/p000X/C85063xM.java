package p000X;

import java.util.ArrayList;
import java.util.Map;

/* renamed from: X.3xM, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C85063xM {
    public int cacheTtlSeconds = Integer.MAX_VALUE;
    public int freshCacheTtlSeconds = 0;
    public Map additionalHttpHeaders = null;
    public int networkTimeoutSeconds = -1;
    public int retryPolicy = 0;
    public boolean terminateAfterFreshResponse = false;
    public String friendlyNameOverride = "";
    public boolean parseOnClientExecutor = false;
    public String locale = "";
    public String[] analyticTags = new String[0];
    public int requestPurpose = 0;
    public boolean ensureCacheWrite = false;
    public boolean onlyCacheInitialNetworkResponse = false;
    public boolean enableOfflineCaching = false;
    public boolean markHttpRequestReplaySafe = false;
    public Map adaptiveFetchClientParams = null;
    public String clientTraceId = "";
    public String overrideRequestURL = "";
    public boolean shouldBatchStream = false;
    public String sequencingKey = "";
    public String additionalCacheKeyValue = "";
    public boolean isPeak = false;
    public boolean isBackground = false;
    public final ArrayList queriesToClearFromCache = new ArrayList();
    public boolean isOhaiStreamed = false;
}
