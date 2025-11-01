package com.facebook.graphservice.config;

import kotlin.jvm.internal.DefaultConstructorMarker;
import p000X.C4TE;
import p000X.C4TF;

/* loaded from: classes3.dex */
public final class GraphQLConsistencyConfig {
    public static final C4TE Companion = new C4TE();
    public boolean disableGBNS;
    public boolean disableQueueHealthCheck;
    public boolean enableCacheOnPaginationLoads;
    public boolean enableGlobalFullConsistency;
    public int minFlushesToSkip;
    public int prunePersistentStoreStrategy;
    public int queueHealthCheckInterval;
    public int writeBufferColdAge;
    public int writeBufferMandatoryFlushAge;

    public /* synthetic */ GraphQLConsistencyConfig(DefaultConstructorMarker defaultConstructorMarker) {
    }

    public static final C4TF Builder() {
        return new C4TF();
    }

    public final boolean disableGBNS() {
        return this.disableGBNS;
    }

    public final boolean disableQueueHealthCheck() {
        return this.disableQueueHealthCheck;
    }

    public final boolean enableCacheOnPaginationLoads() {
        return this.enableCacheOnPaginationLoads;
    }

    public final boolean enableGlobalFullConsistency() {
        return this.enableGlobalFullConsistency;
    }

    public final int getMinFlushesToSkip() {
        return this.minFlushesToSkip;
    }

    public final int getWriteBufferColdAge() {
        return this.writeBufferColdAge;
    }

    public final int getWriteBufferMandatoryFlushAge() {
        return this.writeBufferMandatoryFlushAge;
    }

    public final int prunePersistentStoreStrategy() {
        return this.prunePersistentStoreStrategy;
    }

    public final int queueHealthCheckInterval() {
        return this.queueHealthCheckInterval;
    }

    public GraphQLConsistencyConfig() {
    }
}
