package com.facebook.video.common.livestreaming.protocol;

import com.facebook.common.json.FbJsonDeserializer;
import com.facebook.common.json.FbJsonField;
import com.google.common.base.Throwables;
import java.util.Map;
import p000X.AbstractC44814L6t;
import p000X.AbstractC56225RyY;
import p000X.AnonymousClass001;
import p000X.C0RU;
import p000X.C18Q;
import p000X.ECJ;

/* loaded from: classes11.dex */
public class VideoBroadcastInitResponseDeserializer extends FbJsonDeserializer {
    public static Map A00;

    public VideoBroadcastInitResponseDeserializer() {
        this.A00 = VideoBroadcastInitResponse.class;
    }

    /* JADX WARN: Failed to find 'out' block for switch in B:12:0x001b. Please report as an issue. */
    @Override // com.facebook.common.json.FbJsonDeserializer
    public FbJsonField A0Z(String str) {
        FbJsonField fbJsonFieldA0B;
        synchronized (VideoBroadcastInitResponseDeserializer.class) {
            Map map = A00;
            try {
                if (map == null) {
                    A00 = AnonymousClass001.A0w();
                } else {
                    fbJsonFieldA0B = ECJ.A0B(str, map);
                    if (fbJsonFieldA0B == null) {
                    }
                }
                switch (str.hashCode()) {
                    case -2041168456:
                        if (str.equals("streamNetworkShouldProbeRttWithPings")) {
                            fbJsonFieldA0B = AbstractC56225RyY.A0e("streamNetworkShouldProbeRttWithPings");
                            A00.put(str, fbJsonFieldA0B);
                            break;
                        }
                        fbJsonFieldA0B = null;
                        break;
                    case -2036971626:
                        if (str.equals("isReceivingStarsEnabled")) {
                            fbJsonFieldA0B = AbstractC56225RyY.A0e("isReceivingStarsEnabled");
                            A00.put(str, fbJsonFieldA0B);
                            break;
                        }
                        fbJsonFieldA0B = null;
                        break;
                    case -1996448119:
                        if (str.equals("streamNetworkQueueCapacityInBytes")) {
                            fbJsonFieldA0B = AbstractC56225RyY.A0e("streamNetworkQueueCapacityInBytes");
                            A00.put(str, fbJsonFieldA0B);
                            break;
                        }
                        fbJsonFieldA0B = null;
                        break;
                    case -1962574392:
                        if (str.equals("streamNetworkQueueVideoCapacityInSeconds")) {
                            fbJsonFieldA0B = AbstractC56225RyY.A0e("streamNetworkQueueVideoCapacityInSeconds");
                            A00.put(str, fbJsonFieldA0B);
                            break;
                        }
                        fbJsonFieldA0B = null;
                        break;
                    case -1953242922:
                        if (str.equals("isEligibleMonetizationOnboardingInLive")) {
                            fbJsonFieldA0B = AbstractC56225RyY.A0e("isEligibleMonetizationOnboardingInLive");
                            A00.put(str, fbJsonFieldA0B);
                            break;
                        }
                        fbJsonFieldA0B = null;
                        break;
                    case -1802903752:
                        if (str.equals("latencySensitive")) {
                            fbJsonFieldA0B = AbstractC56225RyY.A0e("latencySensitive");
                            A00.put(str, fbJsonFieldA0B);
                            break;
                        }
                        fbJsonFieldA0B = null;
                        break;
                    case -1650809000:
                        if (str.equals("streamNetworkQueuePercentageOfCapacityToDrop")) {
                            fbJsonFieldA0B = AbstractC56225RyY.A0e("streamNetworkQueuePercentageOfCapacityToDrop");
                            A00.put(str, fbJsonFieldA0B);
                            break;
                        }
                        fbJsonFieldA0B = null;
                        break;
                    case -1620635397:
                        if (str.equals("streamNetworkSpeedTestPayloadChunkSizeInBytes")) {
                            fbJsonFieldA0B = AbstractC56225RyY.A0e("streamNetworkSpeedTestPayloadChunkSizeInBytes");
                            A00.put(str, fbJsonFieldA0B);
                            break;
                        }
                        fbJsonFieldA0B = null;
                        break;
                    case -1584948758:
                        if (str.equals("isARGiftingEnabled")) {
                            fbJsonFieldA0B = AbstractC56225RyY.A0e("isARGiftingEnabled");
                            A00.put(str, fbJsonFieldA0B);
                            break;
                        }
                        fbJsonFieldA0B = null;
                        break;
                    case -1396609092:
                        if (str.equals("minBroadcastDurationSeconds")) {
                            fbJsonFieldA0B = AbstractC56225RyY.A0e("minBroadcastDurationSeconds");
                            A00.put(str, fbJsonFieldA0B);
                            break;
                        }
                        fbJsonFieldA0B = null;
                        break;
                    case -1161623056:
                        if (str.equals("actorId")) {
                            fbJsonFieldA0B = AbstractC56225RyY.A0e("actorId");
                            A00.put(str, fbJsonFieldA0B);
                            break;
                        }
                        fbJsonFieldA0B = null;
                        break;
                    case -1135443843:
                        if (str.equals("isPreLiveBoostingEnabled")) {
                            fbJsonFieldA0B = AbstractC56225RyY.A0e("isPreLiveBoostingEnabled");
                            A00.put(str, fbJsonFieldA0B);
                            break;
                        }
                        fbJsonFieldA0B = null;
                        break;
                    case -1122334557:
                        if (str.equals("isViewerClippingEnabled")) {
                            fbJsonFieldA0B = AbstractC56225RyY.A0e("isViewerClippingEnabled");
                            A00.put(str, fbJsonFieldA0B);
                            break;
                        }
                        fbJsonFieldA0B = null;
                        break;
                    case -1111046135:
                        if (str.equals("latencyTargetType")) {
                            fbJsonFieldA0B = AbstractC56225RyY.A0e("latencyTargetType");
                            A00.put(str, fbJsonFieldA0B);
                            break;
                        }
                        fbJsonFieldA0B = null;
                        break;
                    case -1016336876:
                        if (str.equals("audioOnlyFormatBitRate")) {
                            fbJsonFieldA0B = AbstractC56225RyY.A0e("audioOnlyFormatBitRate");
                            A00.put(str, fbJsonFieldA0B);
                            break;
                        }
                        fbJsonFieldA0B = null;
                        break;
                    case -999743699:
                        if (str.equals("passThroughEnabled")) {
                            fbJsonFieldA0B = AbstractC56225RyY.A0e("passThroughEnabled");
                            A00.put(str, fbJsonFieldA0B);
                            break;
                        }
                        fbJsonFieldA0B = null;
                        break;
                    case -995752950:
                        if (str.equals("pageId")) {
                            fbJsonFieldA0B = AbstractC56225RyY.A0e("pageId");
                            A00.put(str, fbJsonFieldA0B);
                            break;
                        }
                        fbJsonFieldA0B = null;
                        break;
                    case -961886788:
                        if (str.equals("broadcastId")) {
                            fbJsonFieldA0B = AbstractC56225RyY.A0e("broadcastId");
                            A00.put(str, fbJsonFieldA0B);
                            break;
                        }
                        fbJsonFieldA0B = null;
                        break;
                    case -942024498:
                        if (str.equals("maxBroadcastDurationSeconds")) {
                            fbJsonFieldA0B = AbstractC56225RyY.A0e("maxBroadcastDurationSeconds");
                            A00.put(str, fbJsonFieldA0B);
                            break;
                        }
                        fbJsonFieldA0B = null;
                        break;
                    case -907596817:
                        if (str.equals("speedTestMinimumBandwidthThreshold")) {
                            fbJsonFieldA0B = AbstractC56225RyY.A0e("speedTestMinimumBandwidthThreshold");
                            A00.put(str, fbJsonFieldA0B);
                            break;
                        }
                        fbJsonFieldA0B = null;
                        break;
                    case -869241970:
                        if (str.equals("audioStreamingConfig")) {
                            fbJsonFieldA0B = AbstractC56225RyY.A0e("audioStreamingConfig");
                            A00.put(str, fbJsonFieldA0B);
                            break;
                        }
                        fbJsonFieldA0B = null;
                        break;
                    case -853241710:
                        if (str.equals("rawJsonConfig")) {
                            fbJsonFieldA0B = AbstractC56225RyY.A0e("rawJsonConfig");
                            A00.put(str, fbJsonFieldA0B);
                            break;
                        }
                        fbJsonFieldA0B = null;
                        break;
                    case -839177260:
                        if (str.equals("streamThroughputDecayConstant")) {
                            fbJsonFieldA0B = AbstractC56225RyY.A0e("streamThroughputDecayConstant");
                            A00.put(str, fbJsonFieldA0B);
                            break;
                        }
                        fbJsonFieldA0B = null;
                        break;
                    case -765109355:
                        if (str.equals("streamNetworkSendCheckTimeoutMs")) {
                            fbJsonFieldA0B = AbstractC56225RyY.A0e("streamNetworkSendCheckTimeoutMs");
                            A00.put(str, fbJsonFieldA0B);
                            break;
                        }
                        fbJsonFieldA0B = null;
                        break;
                    case -736787438:
                        if (str.equals("defaultShareToGroupIds")) {
                            fbJsonFieldA0B = AbstractC44814L6t.A0E(VideoBroadcastInitResponse.class.getDeclaredField("defaultShareToGroupIds"), String.class);
                            A00.put(str, fbJsonFieldA0B);
                            break;
                        }
                        fbJsonFieldA0B = null;
                        break;
                    case -616627109:
                        if (str.equals("liveTraceConfig")) {
                            fbJsonFieldA0B = AbstractC56225RyY.A0e("liveTraceConfig");
                            A00.put(str, fbJsonFieldA0B);
                            break;
                        }
                        fbJsonFieldA0B = null;
                        break;
                    case -583345507:
                        if (str.equals("liveOnlineEventConfig")) {
                            fbJsonFieldA0B = AbstractC56225RyY.A0e("liveOnlineEventConfig");
                            A00.put(str, fbJsonFieldA0B);
                            break;
                        }
                        fbJsonFieldA0B = null;
                        break;
                    case -535019213:
                        if (str.equals("resolutionMappingString")) {
                            fbJsonFieldA0B = AbstractC56225RyY.A0e("resolutionMappingString");
                            A00.put(str, fbJsonFieldA0B);
                            break;
                        }
                        fbJsonFieldA0B = null;
                        break;
                    case -439159735:
                        if (str.equals("videoStreamingConfig")) {
                            fbJsonFieldA0B = AbstractC56225RyY.A0e("videoStreamingConfig");
                            A00.put(str, fbJsonFieldA0B);
                            break;
                        }
                        fbJsonFieldA0B = null;
                        break;
                    case -362085926:
                        if (str.equals("videoBroadcastLiveWithConfig")) {
                            fbJsonFieldA0B = AbstractC56225RyY.A0e("videoBroadcastLiveWithConfig");
                            A00.put(str, fbJsonFieldA0B);
                            break;
                        }
                        fbJsonFieldA0B = null;
                        break;
                    case -319085127:
                        if (str.equals("isPreLiveBoostingApplied")) {
                            fbJsonFieldA0B = AbstractC56225RyY.A0e("isPreLiveBoostingApplied");
                            A00.put(str, fbJsonFieldA0B);
                            break;
                        }
                        fbJsonFieldA0B = null;
                        break;
                    case -316008333:
                        if (str.equals("streamNetworkConnectionRetryCount")) {
                            fbJsonFieldA0B = AbstractC56225RyY.A0e("streamNetworkConnectionRetryCount");
                            A00.put(str, fbJsonFieldA0B);
                            break;
                        }
                        fbJsonFieldA0B = null;
                        break;
                    case -271674120:
                        if (str.equals("initialBitratePrediction")) {
                            fbJsonFieldA0B = AbstractC56225RyY.A0e("initialBitratePrediction");
                            A00.put(str, fbJsonFieldA0B);
                            break;
                        }
                        fbJsonFieldA0B = null;
                        break;
                    case -263165724:
                        if (str.equals("hasProfessionalFeaturesForWatch")) {
                            fbJsonFieldA0B = AbstractC56225RyY.A0e("hasProfessionalFeaturesForWatch");
                            A00.put(str, fbJsonFieldA0B);
                            break;
                        }
                        fbJsonFieldA0B = null;
                        break;
                    case -252378808:
                        if (str.equals("isLiveShoppingProductPinningOnMobileEnabled")) {
                            fbJsonFieldA0B = C18Q.A0A(VideoBroadcastInitResponse.class, "isLiveShoppingProductPinningEnabled");
                            A00.put(str, fbJsonFieldA0B);
                            break;
                        }
                        fbJsonFieldA0B = null;
                        break;
                    case -142925192:
                        if (str.equals("iBPHybridModelConfig")) {
                            fbJsonFieldA0B = AbstractC56225RyY.A0e("iBPHybridModelConfig");
                            A00.put(str, fbJsonFieldA0B);
                            break;
                        }
                        fbJsonFieldA0B = null;
                        break;
                    case -76706183:
                        if (str.equals("lvaCouponExperimentPostCouponNudgeDue")) {
                            fbJsonFieldA0B = AbstractC56225RyY.A0e("lvaCouponExperimentPostCouponNudgeDue");
                            A00.put(str, fbJsonFieldA0B);
                            break;
                        }
                        fbJsonFieldA0B = null;
                        break;
                    case -65759451:
                        if (str.equals("rtmpPublishUrl")) {
                            fbJsonFieldA0B = AbstractC56225RyY.A0e("rtmpPublishUrl");
                            A00.put(str, fbJsonFieldA0B);
                            break;
                        }
                        fbJsonFieldA0B = null;
                        break;
                    case 28937317:
                        if (str.equals("networkLagStopThreshold")) {
                            fbJsonFieldA0B = AbstractC56225RyY.A0e("networkLagStopThreshold");
                            A00.put(str, fbJsonFieldA0B);
                            break;
                        }
                        fbJsonFieldA0B = null;
                        break;
                    case 35269798:
                        if (str.equals("fbLiveQuicPublishUrl")) {
                            fbJsonFieldA0B = AbstractC56225RyY.A0e("fbLiveQuicPublishUrl");
                            A00.put(str, fbJsonFieldA0B);
                            break;
                        }
                        fbJsonFieldA0B = null;
                        break;
                    case 105377053:
                        if (str.equals("fbLiveTransportHeaderBase64")) {
                            fbJsonFieldA0B = AbstractC56225RyY.A0e("fbLiveTransportHeaderBase64");
                            A00.put(str, fbJsonFieldA0B);
                            break;
                        }
                        fbJsonFieldA0B = null;
                        break;
                    case 121765745:
                        if (str.equals("disableSpeedTest")) {
                            fbJsonFieldA0B = AbstractC56225RyY.A0e("disableSpeedTest");
                            A00.put(str, fbJsonFieldA0B);
                            break;
                        }
                        fbJsonFieldA0B = null;
                        break;
                    case 217505192:
                        if (str.equals("broadcasterUpdateLogIntervalInSeconds")) {
                            fbJsonFieldA0B = AbstractC56225RyY.A0e("broadcasterUpdateLogIntervalInSeconds");
                            A00.put(str, fbJsonFieldA0B);
                            break;
                        }
                        fbJsonFieldA0B = null;
                        break;
                    case 259769754:
                        if (str.equals("networkLagResumeThreshold")) {
                            fbJsonFieldA0B = AbstractC56225RyY.A0e("networkLagResumeThreshold");
                            A00.put(str, fbJsonFieldA0B);
                            break;
                        }
                        fbJsonFieldA0B = null;
                        break;
                    case 375570330:
                        if (str.equals("starsCreatorARSettingsID")) {
                            fbJsonFieldA0B = AbstractC56225RyY.A0e("starsCreatorARSettingsID");
                            A00.put(str, fbJsonFieldA0B);
                            break;
                        }
                        fbJsonFieldA0B = null;
                        break;
                    case 395645579:
                        if (str.equals("savedFeaturedLinksCount")) {
                            fbJsonFieldA0B = AbstractC56225RyY.A0e("savedFeaturedLinksCount");
                            A00.put(str, fbJsonFieldA0B);
                            break;
                        }
                        fbJsonFieldA0B = null;
                        break;
                    case 452782838:
                        if (str.equals("videoId")) {
                            fbJsonFieldA0B = AbstractC56225RyY.A0e("videoId");
                            A00.put(str, fbJsonFieldA0B);
                            break;
                        }
                        fbJsonFieldA0B = null;
                        break;
                    case 484039380:
                        if (str.equals("allowBFrame")) {
                            fbJsonFieldA0B = AbstractC56225RyY.A0e("allowBFrame");
                            A00.put(str, fbJsonFieldA0B);
                            break;
                        }
                        fbJsonFieldA0B = null;
                        break;
                    case 541657498:
                        if (str.equals("riskModel")) {
                            fbJsonFieldA0B = AbstractC56225RyY.A0e("riskModel");
                            A00.put(str, fbJsonFieldA0B);
                            break;
                        }
                        fbJsonFieldA0B = null;
                        break;
                    case 544223893:
                        if (str.equals("streamNetworkMeasurementsIntervalInMs")) {
                            fbJsonFieldA0B = AbstractC56225RyY.A0e("streamNetworkMeasurementsIntervalInMs");
                            A00.put(str, fbJsonFieldA0B);
                            break;
                        }
                        fbJsonFieldA0B = null;
                        break;
                    case 620453746:
                        if (str.equals("latencySetting")) {
                            fbJsonFieldA0B = AbstractC56225RyY.A0e("latencySetting");
                            A00.put(str, fbJsonFieldA0B);
                            break;
                        }
                        fbJsonFieldA0B = null;
                        break;
                    case 636249203:
                        if (str.equals("streamNetworkConnectionRetryDelayInSeconds")) {
                            fbJsonFieldA0B = AbstractC56225RyY.A0e("streamNetworkConnectionRetryDelayInSeconds");
                            A00.put(str, fbJsonFieldA0B);
                            break;
                        }
                        fbJsonFieldA0B = null;
                        break;
                    case 709820490:
                        if (str.equals("fbLiveFallbackPublishUrl")) {
                            fbJsonFieldA0B = AbstractC56225RyY.A0e("fbLiveFallbackPublishUrl");
                            A00.put(str, fbJsonFieldA0B);
                            break;
                        }
                        fbJsonFieldA0B = null;
                        break;
                    case 804735964:
                        if (str.equals("streamNetworkSpeedTestPayloadTimeoutInSeconds")) {
                            fbJsonFieldA0B = AbstractC56225RyY.A0e("streamNetworkSpeedTestPayloadTimeoutInSeconds");
                            A00.put(str, fbJsonFieldA0B);
                            break;
                        }
                        fbJsonFieldA0B = null;
                        break;
                    case 822272317:
                        if (str.equals("canViewerSeeCommunityModerationTools")) {
                            fbJsonFieldA0B = AbstractC56225RyY.A0e("canViewerSeeCommunityModerationTools");
                            A00.put(str, fbJsonFieldA0B);
                            break;
                        }
                        fbJsonFieldA0B = null;
                        break;
                    case 957095511:
                        if (str.equals("streamNetworkUseSslFactory")) {
                            fbJsonFieldA0B = AbstractC56225RyY.A0e("streamNetworkUseSslFactory");
                            A00.put(str, fbJsonFieldA0B);
                            break;
                        }
                        fbJsonFieldA0B = null;
                        break;
                    case 1027081876:
                        if (str.equals("shouldShowNotifySubscriberPlugin")) {
                            fbJsonFieldA0B = AbstractC56225RyY.A0e("shouldShowNotifySubscriberPlugin");
                            A00.put(str, fbJsonFieldA0B);
                            break;
                        }
                        fbJsonFieldA0B = null;
                        break;
                    case 1058706371:
                        if (str.equals("videoBroadcastEndscreenConfig")) {
                            fbJsonFieldA0B = AbstractC56225RyY.A0e("videoBroadcastEndscreenConfig");
                            A00.put(str, fbJsonFieldA0B);
                            break;
                        }
                        fbJsonFieldA0B = null;
                        break;
                    case 1098297194:
                        if (str.equals("llDesiredLatencyMs")) {
                            fbJsonFieldA0B = AbstractC56225RyY.A0e("llDesiredLatencyMs");
                            A00.put(str, fbJsonFieldA0B);
                            break;
                        }
                        fbJsonFieldA0B = null;
                        break;
                    case 1103538255:
                        if (str.equals("rtcActorId")) {
                            fbJsonFieldA0B = AbstractC56225RyY.A0e("rtcActorId");
                            A00.put(str, fbJsonFieldA0B);
                            break;
                        }
                        fbJsonFieldA0B = null;
                        break;
                    case 1105175658:
                        if (str.equals("canViewerAdminister")) {
                            fbJsonFieldA0B = AbstractC56225RyY.A0e("canViewerAdminister");
                            A00.put(str, fbJsonFieldA0B);
                            break;
                        }
                        fbJsonFieldA0B = null;
                        break;
                    case 1173582466:
                        if (str.equals("streamNetworkSpeedTestPayloadSizeInBytes")) {
                            fbJsonFieldA0B = AbstractC56225RyY.A0e("streamNetworkSpeedTestPayloadSizeInBytes");
                            A00.put(str, fbJsonFieldA0B);
                            break;
                        }
                        fbJsonFieldA0B = null;
                        break;
                    case 1176571543:
                        if (str.equals("use1RTTConnectionSetup")) {
                            fbJsonFieldA0B = AbstractC56225RyY.A0e("use1RTTConnectionSetup");
                            A00.put(str, fbJsonFieldA0B);
                            break;
                        }
                        fbJsonFieldA0B = null;
                        break;
                    case 1340658178:
                        if (str.equals("isGamingVideo")) {
                            fbJsonFieldA0B = AbstractC56225RyY.A0e("isGamingVideo");
                            A00.put(str, fbJsonFieldA0B);
                            break;
                        }
                        fbJsonFieldA0B = null;
                        break;
                    case 1373632294:
                        if (str.equals("roiType")) {
                            fbJsonFieldA0B = AbstractC56225RyY.A0e("roiType");
                            A00.put(str, fbJsonFieldA0B);
                            break;
                        }
                        fbJsonFieldA0B = null;
                        break;
                    case 1395497349:
                        if (str.equals("videoQualityModel")) {
                            fbJsonFieldA0B = AbstractC56225RyY.A0e("videoQualityModel");
                            A00.put(str, fbJsonFieldA0B);
                            break;
                        }
                        fbJsonFieldA0B = null;
                        break;
                    case 1418849698:
                        if (str.equals("profileIdIfViewerCanSeeStarsDefaultOnUpsell")) {
                            fbJsonFieldA0B = AbstractC56225RyY.A0e("profileIdIfViewerCanSeeStarsDefaultOnUpsell");
                            A00.put(str, fbJsonFieldA0B);
                            break;
                        }
                        fbJsonFieldA0B = null;
                        break;
                    case 1527748552:
                        if (str.equals("fbLivePublishUrl")) {
                            fbJsonFieldA0B = AbstractC56225RyY.A0e("fbLivePublishUrl");
                            A00.put(str, fbJsonFieldA0B);
                            break;
                        }
                        fbJsonFieldA0B = null;
                        break;
                    case 1566004466:
                        if (str.equals("liveWithMaxParticipants")) {
                            fbJsonFieldA0B = AbstractC56225RyY.A0e("liveWithMaxParticipants");
                            A00.put(str, fbJsonFieldA0B);
                            break;
                        }
                        fbJsonFieldA0B = null;
                        break;
                    case 1665099749:
                        if (str.equals("broadcastInterruptionLimitInSeconds")) {
                            fbJsonFieldA0B = AbstractC56225RyY.A0e("broadcastInterruptionLimitInSeconds");
                            A00.put(str, fbJsonFieldA0B);
                            break;
                        }
                        fbJsonFieldA0B = null;
                        break;
                    case 1721520993:
                        if (str.equals("canHostInviteGuestsWhileLive")) {
                            fbJsonFieldA0B = AbstractC56225RyY.A0e("canHostInviteGuestsWhileLive");
                            A00.put(str, fbJsonFieldA0B);
                            break;
                        }
                        fbJsonFieldA0B = null;
                        break;
                    case 1725745867:
                        if (str.equals("canHostInviteGuestAudioOnly")) {
                            fbJsonFieldA0B = AbstractC56225RyY.A0e("canHostInviteGuestAudioOnly");
                            A00.put(str, fbJsonFieldA0B);
                            break;
                        }
                        fbJsonFieldA0B = null;
                        break;
                    case 1844971355:
                        if (str.equals("mobilePreLiveBoostingImprovementsExperimentEnabled")) {
                            fbJsonFieldA0B = AbstractC56225RyY.A0e("mobilePreLiveBoostingImprovementsExperimentEnabled");
                            A00.put(str, fbJsonFieldA0B);
                            break;
                        }
                        fbJsonFieldA0B = null;
                        break;
                    case 1873061351:
                        if (str.equals("availableTabs")) {
                            fbJsonFieldA0B = AbstractC44814L6t.A0E(VideoBroadcastInitResponse.class.getDeclaredField("availableTabs"), LiveWithSocialTab.class);
                            A00.put(str, fbJsonFieldA0B);
                            break;
                        }
                        fbJsonFieldA0B = null;
                        break;
                    case 1933396294:
                        if (str.equals("rtmpPublishHeaderBase64")) {
                            fbJsonFieldA0B = AbstractC56225RyY.A0e("rtmpPublishHeaderBase64");
                            A00.put(str, fbJsonFieldA0B);
                            break;
                        }
                        fbJsonFieldA0B = null;
                        break;
                    case 2040977419:
                        if (str.equals("audioOnlyVideoStreamingConfig")) {
                            fbJsonFieldA0B = AbstractC56225RyY.A0e("audioOnlyVideoStreamingConfig");
                            A00.put(str, fbJsonFieldA0B);
                            break;
                        }
                        fbJsonFieldA0B = null;
                        break;
                    case 2056118302:
                        if (str.equals("streamVideoAdaptiveBitrateConfig")) {
                            fbJsonFieldA0B = AbstractC56225RyY.A0e("streamVideoAdaptiveBitrateConfig");
                            A00.put(str, fbJsonFieldA0B);
                            break;
                        }
                        fbJsonFieldA0B = null;
                        break;
                    default:
                        fbJsonFieldA0B = null;
                        break;
                }
            } catch (Exception e) {
                Throwables.propagate(e);
                throw C0RU.createAndThrow();
            }
        }
        return fbJsonFieldA0B;
    }
}
