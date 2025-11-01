package p000X;

import java.io.Serializable;

/* renamed from: X.5bV, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C115245bV implements Serializable {
    public static final long serialVersionUID = 97435743598597292L;
    public final String cacheDirectory;
    public final int cacheInstrumentationEventBatchPeriodS;
    public final boolean cacheManagerWaitForCacheInitialization;
    public final int cacheSizeInBytes;
    public final boolean disableInitConditionVariable;
    public final boolean disableSyncReadWrite;
    public final boolean enableCacheInstrumentation;
    public final boolean enableDynamicCacheFileSizeInV2;
    public final boolean enableInitSegmentFix;
    public final boolean enableOnlyCacheEvictionInstrumentation;
    public final boolean enableShardCachedFiles;
    public final boolean fixReadWriteBlock;
    public final boolean initCacheImmediatelyForPrefetch;
    public final String oldCacheDirectory;
    public final double perVideoLRUMaxPercent;
    public final int perVideoLRUMinOffset;
    public final double protectPrefetchCacheMaxPercent;
    public final int protectPrefetchCacheMinOffset;
    public final boolean skipCacheBeforeInited;
    public final long skipDeadSpanLockThresholdMs;
    public final long timeToLiveEvictionIntervalBackgroundMs;
    public final long timeToLiveEvictionIntervalForegroundMs;
    public final long timeToLiveMs;
    public final boolean trackLruEvictionsFix;
    public final boolean useExoV2Cache;
    public final boolean usePerVideoLruCache;
    public final boolean usePerVideoLruProtectPrefetchCacheEvictor;
    public final boolean useSimpleLocks;
    public final boolean allowOldCacheCleanup = false;
    public final boolean useFbLruCacheEvictor = true;
    public final boolean delayInitCache = false;
    public final int cacheInstrumentationLowRamItemLimit = -1;
    public final int cacheInstrumentationHighRamItemLimit = -1;
    public final int numSubDirectory = 10;
    public final boolean skipCacheQueriesForEvictionsOnlyLogging = false;
    public final boolean enableUtilisationInstrumentation = false;
    public final int cacheInstrumentationSamplingRate = 1;
    public final boolean enableCacheBlockWithoutTimeout = true;
    public final boolean enableCacheEfficiencyLoggingExtraCheck = false;
    public final boolean skipInitInGetCache = false;
    public final boolean onlyRunStartupCriticalCacheInit = false;

    public C115245bV(String str, String str2, double d, double d2, int i, int i2, int i3, int i4, long j, long j2, long j3, long j4, boolean z, boolean z2, boolean z3, boolean z4, boolean z5, boolean z6, boolean z7, boolean z8, boolean z9, boolean z10, boolean z11, boolean z12, boolean z13, boolean z14, boolean z15, boolean z16) {
        this.cacheDirectory = str;
        this.oldCacheDirectory = str2;
        this.cacheSizeInBytes = i;
        this.usePerVideoLruProtectPrefetchCacheEvictor = z;
        this.protectPrefetchCacheMinOffset = i2;
        this.protectPrefetchCacheMaxPercent = d;
        this.usePerVideoLruCache = z2;
        this.initCacheImmediatelyForPrefetch = z3;
        this.perVideoLRUMinOffset = i3;
        this.perVideoLRUMaxPercent = d2;
        this.timeToLiveMs = j;
        this.timeToLiveEvictionIntervalForegroundMs = j2;
        this.timeToLiveEvictionIntervalBackgroundMs = j3;
        this.fixReadWriteBlock = z4;
        this.enableCacheInstrumentation = z5;
        this.cacheInstrumentationEventBatchPeriodS = i4;
        this.enableShardCachedFiles = z6;
        this.skipCacheBeforeInited = z7;
        this.enableOnlyCacheEvictionInstrumentation = z8;
        this.skipDeadSpanLockThresholdMs = j4;
        this.cacheManagerWaitForCacheInitialization = z9;
        this.enableInitSegmentFix = z10;
        this.useExoV2Cache = z11;
        this.trackLruEvictionsFix = z12;
        this.disableSyncReadWrite = z13;
        this.useSimpleLocks = z14;
        this.enableDynamicCacheFileSizeInV2 = z15;
        this.disableInitConditionVariable = z16;
    }
}
