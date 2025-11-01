package com.facebook.quicklog;

import p000X.C31081Rc;

/* loaded from: classes3.dex */
public interface QuickPerformanceLoggerGKs {
    boolean aggregateCrashEvents();

    long aggregationCachingIntervalMs();

    boolean enableCrashReporting();

    boolean enableCrashResiliencyHigherGuaranteeStorage();

    boolean enableHealthCounters();

    boolean enableHealthCountersBgUpdate();

    boolean enableInstrumentationErrorDetection();

    boolean enableInstrumentationErrorDetectionV2();

    boolean enableSamplingBasisFixForNonRandomSampleMethod();

    boolean enableTracing();

    int getEnhancedInitStageTransitStrategy();

    int getHealthCountersBufferSize();

    int getHealthCountersInitStage();

    int getHealthCountersSessionSamplingRate();

    int[] getHoldoutAllowedMarkerIds();

    int getInstrumentationMistakesStackTraceSamplingRate();

    int[] getMarkerLossTrackingOverrides();

    C31081Rc getMetadataGKs();

    int getOrangeBoxV2DataBufferSize();

    int getOrangeBoxV2EventsTableSize();

    int getOrangeBoxV3AnnotationsTableSize();

    int getOrangeBoxV3EventsTableSize();

    int getOrangeBoxVersion();

    long getScrollHealthSampleRate();

    long getUpdatePeriodMs();

    boolean isAggregationDiskCacheEnabled();

    boolean isAppIdBasedConfigWithSamplingFallbackEnabled();

    boolean isFrameCounterEnabled();

    boolean isHealthMonitoringEnabled();

    boolean isLocalAggregationEnabled();

    boolean isMetadataProvidersFixEnabled();

    boolean isMethodTracerEnabled();

    boolean isMethodTracerInjectionEnabled();

    boolean isSamplingFallbackEnabled();

    boolean isScrollHealthTracingEnabled();

    int localAggregationEventLimit();

    boolean replayEarlyEventsToCrashResiliency();

    boolean setLoggerOnMarkerStart();

    boolean shouldAllowTracer();

    boolean shouldCheckIsTracing();

    boolean shouldDelayXplatQPL();

    boolean shouldProcessPerfEventsOnIdle();

    boolean shouldReportTriggerSourceAsCrucial();

    boolean shouldSendAggregatedEventsOnBackground();

    boolean shouldTrackOrangeBoxDataLossRatio();

    boolean useEarlyConfiguration();

    boolean useEnhancedInit();

    boolean useLazyAnalytics2LoggerForQplEvent();

    boolean useNativeHealthCounters();

    boolean useSelectedMarkersHoldout();
}
