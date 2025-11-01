package com.facebook.react.internal.featureflags;

/* loaded from: classes11.dex */
public interface ReactNativeFeatureFlagsProvider {
    boolean cdpInteractionMetricsEnabled();

    boolean commonTestFlag();

    boolean cxxNativeAnimatedEnabled();

    boolean cxxNativeAnimatedRemoveJsSync();

    boolean disableEarlyViewCommandExecution();

    boolean disableFabricCommitInCXXAnimated();

    boolean disableMountItemReorderingAndroid();

    boolean disableOldAndroidAttachmentMetricsWorkarounds();

    boolean disableTextLayoutManagerCacheAndroid();

    boolean enableAccessibilityOrder();

    boolean enableAccumulatedUpdatesInRawPropsAndroid();

    boolean enableAndroidLinearText();

    boolean enableAndroidTextMeasurementOptimizations();

    boolean enableBridgelessArchitecture();

    boolean enableCppPropsIteratorSetter();

    boolean enableCustomFocusSearchOnClippedElementsAndroid();

    boolean enableDestroyShadowTreeRevisionAsync();

    boolean enableDoubleMeasurementFixAndroid();

    boolean enableEagerMainQueueModulesOnIOS();

    boolean enableEagerRootViewAttachment();

    boolean enableFabricLogs();

    boolean enableFabricRenderer();

    boolean enableFontScaleChangesUpdatingLayout();

    boolean enableIOSTextBaselineOffsetPerLine();

    boolean enableIOSViewClipToPaddingBox();

    boolean enableImagePrefetchingAndroid();

    boolean enableImagePrefetchingJNIBatchingAndroid();

    boolean enableImagePrefetchingOnUiThreadAndroid();

    boolean enableImmediateUpdateModeForContentOffsetChanges();

    boolean enableImperativeFocus();

    boolean enableInteropViewManagerClassLookUpOptimizationIOS();

    boolean enableLayoutAnimationsOnAndroid();

    boolean enableLayoutAnimationsOnIOS();

    boolean enableMainQueueCoordinatorOnIOS();

    boolean enableModuleArgumentNSNullConversionIOS();

    boolean enableNativeCSSParsing();

    boolean enableNetworkEventReporting();

    boolean enablePreparedTextLayout();

    boolean enablePropsUpdateReconciliationAndroid();

    boolean enableResourceTimingAPI();

    boolean enableSwiftUIBasedFilters();

    boolean enableViewCulling();

    boolean enableViewRecycling();

    boolean enableViewRecyclingForImage();

    boolean enableViewRecyclingForScrollView();

    boolean enableViewRecyclingForText();

    boolean enableViewRecyclingForView();

    boolean enableVirtualViewDebugFeatures();

    boolean enableVirtualViewRenderState();

    boolean enableVirtualViewWindowFocusDetection();

    boolean enableWebPerformanceAPIsByDefault();

    boolean fixMappingOfEventPrioritiesBetweenFabricAndReact();

    boolean fuseboxEnabledRelease();

    boolean fuseboxNetworkInspectionEnabled();

    boolean hideOffscreenVirtualViewsOnIOS();

    boolean overrideBySynchronousMountPropsAtMountingAndroid();

    boolean perfMonitorV2Enabled();

    double preparedTextCacheSize();

    boolean preventShadowTreeCommitExhaustion();

    boolean shouldPressibilityUseW3CPointerEventsForHover();

    boolean shouldTriggerResponderTransferOnScrollAndroid();

    boolean skipActivityIdentityAssertionOnHostPause();

    boolean sweepActiveTouchOnChildNativeGesturesAndroid();

    boolean traceTurboModulePromiseRejectionsOnAndroid();

    boolean updateRuntimeShadowNodeReferencesOnCommit();

    boolean useAlwaysAvailableJSErrorHandling();

    boolean useFabricInterop();

    boolean useNativeEqualsInNativeReadableArrayAndroid();

    boolean useNativeTransformHelperAndroid();

    boolean useNativeViewConfigsInBridgelessMode();

    boolean useOptimizedEventBatchingOnAndroid();

    boolean useRawPropsJsiValue();

    boolean useShadowNodeStateOnClone();

    boolean useSharedAnimatedBackend();

    boolean useTraitHiddenOnAndroid();

    boolean useTurboModuleInterop();

    boolean useTurboModules();

    double viewCullingOutsetRatio();

    double virtualViewHysteresisRatio();

    double virtualViewPrerenderRatio();
}
