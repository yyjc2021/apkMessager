package com.meta.foa.performancelogging.aibot;

import com.meta.foa.performancelogging.FOAMessagingPerformanceLogger;
import com.meta.metaai.shared.model.MetaAILoggingParams;
import p000X.CQB;
import p000X.CZ8;
import p000X.TUi;

/* loaded from: classes6.dex */
public interface FOAMessagingAiVoiceLogger extends FOAMessagingPerformanceLogger {
    public static final TUi Companion = TUi.A01;

    void annotateAppSessionId(String str);

    void annotateConnectionEndReason(String str);

    void annotateConnectionEndSubreason(String str);

    void annotateEndCallFromBanner();

    void annotateEntryPoint(String str);

    void annotateFabAppSessionId(String str);

    void annotateHasMicPermissionFlowTriggered(boolean z);

    void annotateIsConnectionDropped(boolean z);

    void annotateIsConsentFlow(boolean z);

    void annotateIsMicPermissionGranted(boolean z);

    void annotateLocalCallId(String str);

    void annotateShouldPrewarmPrerequisites(boolean z);

    void annotateStartSessionResult(String str);

    boolean isFirstUserPrompt();

    boolean isInitialConnectionConnected();

    void isPermissionGranted(boolean z);

    void markerPoint(String str);

    void markerPointClickBannerEndCall();

    void markerPointClickMiniModeEndCall();

    void markerPointConsentFlowCancel();

    void markerPointConsentFlowStart();

    void markerPointConsentFlowSuccess();

    void markerPointEndObservingSession();

    void markerPointInitialConnectionStart();

    void markerPointInitialConnectionSuccess();

    void markerPointMicAccepted();

    void markerPointMicDenied();

    void markerPointMicPermissionFlowStart();

    void markerPointMiniModeDidAppear();

    void markerPointMiniModeDidDisappear();

    void markerPointNewVoiceNuxVoiceSelector();

    void markerPointObserverInitialConnectionConnected();

    void markerPointShowNewVoiceNux();

    void markerPointShowVoiceNux();

    void markerPointStartConnectFunnel();

    void markerPointStartObservingSession();

    void markerPointStartSessionWithRsysSdk();

    void markerPointUserPerceivedConnectionConnected();

    void markerPointUserScrollOnScreenToHideMiniMode();

    void markerPointVoiceBannerClicked();

    void markerPointVoiceBannerDidAppear();

    void markerPointVoiceBannerDidDisappear();

    void markerPointVoiceSessionStatus(CZ8 cz8);

    void markerPointVoiceSheetDidAppear();

    void markerPointVoiceSheetDidDisappear();

    void onEndFlowSucceed();

    void onStartFlow(Long l);

    void setIsFirstUserPrompt(boolean z);

    void trackVoiceResponse(CQB cqb, String str);

    void updateLoggingParams(MetaAILoggingParams metaAILoggingParams);
}
