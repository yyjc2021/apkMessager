package com.facebook.exoplayer.formatevaluator.configuration;

import android.net.ConnectivityManager;
import com.facebookpay.offsite.models.message.OffsiteInitAvailabilityRequestKt;
import org.json.JSONException;
import org.json.JSONObject;
import p000X.AbstractC19000nL;
import p000X.C115315be;
import p000X.C115825ca;
import p000X.C116015cw;
import p000X.C116025cy;
import p000X.C116145dC;
import p000X.C116175dF;
import p000X.C18N;
import p000X.C24750yX;
import p000X.C57219Sj4;
import p000X.C7Z7;
import p000X.EnumC115515by;
import p000X.EnumC57652i8;
import p000X.InterfaceC162137iF;

/* loaded from: classes4.dex */
public final class AbrContextAwareConfiguration {
    public static final C116025cy Companion = new C116025cy();
    public static final String TAG = "AbrContextAwareConfiguration";
    public final C115315be abrSetting;
    public final C115825ca connectivityManagerHolder;
    public final boolean enableForegroundPrefetchQualityExperimentation;
    public final boolean isBackgroundPrefetch;
    public final boolean isIGStory;
    public final boolean isLive;
    public final boolean isPrefetch;
    public final boolean isSponsored;
    public final boolean isStory;
    public final boolean isThumbnail;
    public final C116015cw playbackPreferences;
    public final InterfaceC162137iF tasosSignalsInterface;

    public AbrContextAwareConfiguration(C115315be c115315be, C115825ca c115825ca, InterfaceC162137iF interfaceC162137iF, C116015cw c116015cw, boolean z, boolean z2) {
        C24750yX.A0G(c115315be, 1);
        C24750yX.A0G(interfaceC162137iF, 3);
        C24750yX.A0G(c116015cw, 4);
        this.abrSetting = c115315be;
        this.connectivityManagerHolder = c115825ca;
        this.tasosSignalsInterface = interfaceC162137iF;
        this.playbackPreferences = c116015cw;
        this.isLive = z;
        String str = c116015cw.A05;
        String str2 = c116015cw.A06;
        this.isStory = "fb_stories".equalsIgnoreCase(str) || (c115315be.treatShortFormAsStories && ("fb_shorts_viewer".equalsIgnoreCase(str2) || "fb_shorts_native_in_feed_unit".equalsIgnoreCase(str2)));
        this.isIGStory = "reel_feed_timeline".equalsIgnoreCase(str);
        this.isThumbnail = c116015cw.A0E;
        this.isSponsored = c116015cw.A0D;
        this.isBackgroundPrefetch = c116015cw.A0B;
        this.enableForegroundPrefetchQualityExperimentation = c116015cw.A09;
        this.isPrefetch = z2;
    }

    private final boolean getEnableInitialBitrateBoosterByNetworkQuality() {
        boolean z = this.isLive;
        C115315be c115315be = this.abrSetting;
        return z ? c115315be.liveEnableInitialBitrateBoosterByNetworkQuality : c115315be.enableInitialBitrateBoosterByNetworkQuality;
    }

    private final float getInitialBitrateBoosterByNetworkQuality() {
        boolean z = this.isLive;
        C115315be c115315be = this.abrSetting;
        return z ? c115315be.liveInitialBitrateBoosterByNetworkQuality : c115315be.initialBitrateBoosterByNetworkQuality;
    }

    private final float getSignalBasedStallRiskFactor(C57219Sj4 c57219Sj4) {
        C115315be c115315be = this.abrSetting;
        return Math.min(((!c115315be.enableManifestBasedABRTuning || c57219Sj4 == null) ? (float) c115315be.systemicRiskFactor : getStaticSignalBasedStallRiskFactor(c57219Sj4)) + (this.abrSetting.enableDynamicClientSignalBasedABRTuning ? getDynamicSignalBasedStallRiskFactor() : 0.0f), (float) this.abrSetting.signalBasedStallRiskFactorUpperBound);
    }

    public final boolean enableAndroidAPIBitrate() {
        return this.abrSetting.enableAndroidAPIBitrate;
    }

    public final boolean enableConfRiskBwCache() {
        return this.abrSetting.enableConfRiskBwCache;
    }

    public final boolean enableMosOverride() {
        boolean z = this.isLive;
        C115315be c115315be = this.abrSetting;
        return z ? c115315be.enableMosOverrideLive : c115315be.enableMosOverride;
    }

    public final boolean enableQoERationalGamblerAbr(boolean z) {
        if (this.isLive) {
            return false;
        }
        C115315be c115315be = this.abrSetting;
        return z ? c115315be.enableQoERationalGamblerABRForAudio : c115315be.enableQoERationalGamblerABR;
    }

    public final boolean enableSmartCacheOverride(boolean z) {
        if (!this.isLive && z && this.isStory) {
            return this.abrSetting.enableSmartCacheOverride;
        }
        return false;
    }

    public final boolean enableSmartCacheOverrideForPrefetch() {
        if (this.isLive || !this.isStory) {
            return false;
        }
        return this.abrSetting.enableSmartCachePrefetchOverride;
    }

    public final boolean enableWifiBasedRewardSidnee() {
        return this.abrSetting.enableWifiBasedSidneeRewardTuning && isOnWifi();
    }

    public final boolean enableXPlatBweParity() {
        return this.abrSetting.enableXPlatBweParity;
    }

    public final long getAbrDurationForIntentional() {
        boolean z = this.isLive;
        C115315be c115315be = this.abrSetting;
        return z ? c115315be.liveAbrDurationForIntentional : c115315be.abrDurationForIntentional;
    }

    public final float getAbrStallRiskFactor(boolean z, C57219Sj4 c57219Sj4, EnumC115515by enumC115515by) {
        C24750yX.A0G(enumC115515by, 2);
        if (!this.isLive) {
            if (!z) {
                return getSignalBasedStallRiskFactor(c57219Sj4);
            }
            if (this.abrSetting.enableAudioManifestBasedABRTuning && c57219Sj4 != null) {
                return getStaticSignalBasedAudioStallRiskFactor(c57219Sj4);
            }
        }
        return (float) getSystemicRiskFactor(z, enumC115515by);
    }

    public final int getAndroidBandwidthFallbackNumberOfSamples() {
        return this.abrSetting.androidBandwidthFallbackNumberOfSamples;
    }

    public final long getAocDefaultLimitIntentionalKbps() {
        if (this.isLive) {
            return this.abrSetting.liveAocDefaultLimitIntentionalKbps;
        }
        return 0L;
    }

    public final long getAocDefaultLimitUnintentionalKbps() {
        if (this.isLive) {
            return this.abrSetting.liveAocDefaultLimitUnintentionalKbps;
        }
        return 0L;
    }

    public final float getBWWeightLimitForBWEDampening() {
        return this.abrSetting.bwWeightLimitForBWEDampening;
    }

    public final boolean getBypassWidthLimitsSponsoredVerticalVideos() {
        if (this.isLive) {
            return false;
        }
        return this.abrSetting.bypassWidthLimitsSponsoredVerticalVideos;
    }

    public final boolean getBypassWidthLimitsStories() {
        if (this.isLive) {
            return false;
        }
        return this.abrSetting.bypassWidthLimitsStories;
    }

    public final boolean getBypassWidthLimitsStoriesPrefetch() {
        if (this.isLive) {
            return false;
        }
        return this.abrSetting.bypassWidthLimitsStoriesPrefetch;
    }

    public final ConnectivityManager getConnectivityManager() {
        C115825ca c115825ca = this.connectivityManagerHolder;
        if (c115825ca != null) {
            return c115825ca.A00();
        }
        return null;
    }

    public final String getDataConnectionQuality() {
        String str;
        C115825ca c115825ca = this.connectivityManagerHolder;
        return (c115825ca == null || (str = c115825ca.A01) == null) ? OffsiteInitAvailabilityRequestKt.DEFAULT_PARTNER_ID : str;
    }

    public final int getDefaultBwRiskConfPct() {
        boolean z = this.isLive;
        C115315be c115315be = this.abrSetting;
        return z ? c115315be.liveDefaultBwRiskConfPct : c115315be.defaultBwRiskConfPct;
    }

    public final long getDefaultInitialBitrateWhenNoEstimate() {
        return this.abrSetting.defaultInitialBitrateWhenNoEstimate;
    }

    public final float getDropRenderFrameRatioForPreventAbrUp() {
        return this.abrSetting.dropRenderFrameRatioForPreventAbrUp;
    }

    public final float getDynamicSignalBasedStallRiskFactor() {
        if (!this.tasosSignalsInterface.isNetworkCongested()) {
            return 0.0f;
        }
        boolean zIsOnWifi = isOnWifi();
        C115315be c115315be = this.abrSetting;
        return (float) (zIsOnWifi ? c115315be.stallRiskFactorForCongestionOnWifi : c115315be.stallRiskFactorForCongestionOnCell);
    }

    public final boolean getEnableDeviceHealthPenalty() {
        return this.abrSetting.enableDeviceHealthPenalty;
    }

    public final boolean getEnableLandscapeDisplayFix() {
        return this.abrSetting.enableLandscapeDisplayFix;
    }

    public final boolean getEnableOverallMOSRewardSidnee() {
        return this.abrSetting.enableOverallMOSBasedRewardSidnee;
    }

    public final boolean getEnablePhysicalDisplaySize() {
        return this.abrSetting.enablePhysicalDisplaySize;
    }

    public final boolean getEnableSegmentBitrate() {
        if (this.isLive) {
            return false;
        }
        return this.abrSetting.enableSegmentBitrate;
    }

    public final boolean getEnableUseLastPreCacheAudioFormat() {
        return this.abrSetting.enableUseLastPreCacheAudioFormat;
    }

    public final boolean getForceCurrentNoWatchableFormatFrameDrop() {
        return this.abrSetting.forceCurrentNoWatchableFormatFrameDrop;
    }

    public final float getFrameDropFactor() {
        return this.abrSetting.frameDropFactor;
    }

    public final boolean getHashUrlForUnique() {
        return this.abrSetting.hashUrlForUnique;
    }

    public final int getHighBwRiskConfPct(EnumC115515by enumC115515by) {
        int i;
        int i2;
        C24750yX.A0G(enumC115515by, 0);
        if (this.isLive) {
            EnumC115515by enumC115515by2 = EnumC115515by.A05;
            C115315be c115315be = this.abrSetting;
            return enumC115515by == enumC115515by2 ? c115315be.liveHighBwRiskConfPctUltraLowLatency : c115315be.liveHighBwRiskConfPct;
        }
        if (this.isBackgroundPrefetch && (i2 = this.abrSetting.backgroundPrefetchHighBwRiskConfPct) > 0) {
            return i2;
        }
        if (this.isSponsored) {
            C115315be c115315be2 = this.abrSetting;
            int i3 = c115315be2.adHighBwRiskConfPct;
            if (i3 > 0) {
                return i3;
            }
            int i4 = this.isPrefetch ? c115315be2.adHighBwRiskConfPctPrefetch : c115315be2.adHighBwRiskConfPctOnScreen;
            if (i4 > 0) {
                return i4;
            }
        }
        return (this.isPrefetch && this.enableForegroundPrefetchQualityExperimentation && (i = this.abrSetting.foregroundPrefetchHighBwRiskConfPct) > 0) ? i : this.abrSetting.highBwRiskConfPct;
    }

    public final double getHighOrBetterMosThreshold() {
        return this.abrSetting.highOrBetterMosThreshold;
    }

    public final boolean getHonorDefaultBandwidthForSR() {
        return this.abrSetting.honorDefaultBandwidthSR;
    }

    public final boolean getHonorDefaultBandwidthWhenNoEstimate() {
        return this.abrSetting.honorDefaultBandwidthWhenNoEstimate;
    }

    public final int getInitSegmentBandwidthExclusionLimitBytes() {
        return this.abrSetting.initSegmentBandwidthExclusionLimitBytes;
    }

    public final boolean getIsPrefetch() {
        return this.isPrefetch;
    }

    public final int getLatencyAdjustedLowestQualityIndex(int i, EnumC115515by enumC115515by) {
        int i2;
        C24750yX.A0G(enumC115515by, 1);
        return (enumC115515by != EnumC115515by.A05 || (i2 = this.abrSetting.ultraLowLatencyAdjustedLowestQualityIndex) < 0) ? i - 1 : Math.min(i2, i - 1);
    }

    public final int getLatencyBasedAbrTargetBufferSizeMs() {
        boolean z = this.isLive;
        C115315be c115315be = this.abrSetting;
        return z ? c115315be.liveAbrLatencyBasedAbrTargetBufferSizeMs : c115315be.latencyBasedTargetBufferSizeMs;
    }

    public final double getMaxAlphaLowPassEMABwDown() {
        boolean z = this.isLive;
        C115315be c115315be = this.abrSetting;
        return z ? c115315be.liveMaxAlphaLowPassEMABwDown : c115315be.maxAlphaLowPassEMABwDown;
    }

    public final double getMaxAlphaLowPassEMABwUp() {
        boolean z = this.isLive;
        C115315be c115315be = this.abrSetting;
        return z ? c115315be.liveMaxAlphaLowPassEMABwUp : c115315be.maxAlphaLowPassEMABwUp;
    }

    public final double getMaxAlphaLowPassEMABwVol() {
        boolean z = this.isLive;
        C115315be c115315be = this.abrSetting;
        return z ? c115315be.liveMaxAlphaLowPassEMABwVol : c115315be.maxAlphaLowPassEMABwVol;
    }

    public final double getMaxAlphaLowPassEMATtfbDown() {
        boolean z = this.isLive;
        C115315be c115315be = this.abrSetting;
        return z ? c115315be.liveMaxAlphaLowPassEMATtfbDown : c115315be.maxAlphaLowPassEMATtfbDown;
    }

    public final double getMaxAlphaLowPassEMATtfbUp() {
        boolean z = this.isLive;
        C115315be c115315be = this.abrSetting;
        return z ? c115315be.liveMaxAlphaLowPassEMATtfbUp : c115315be.maxAlphaLowPassEMATtfbUp;
    }

    public final double getMaxAlphaLowPassEMATtfbVol() {
        boolean z = this.isLive;
        C115315be c115315be = this.abrSetting;
        return z ? c115315be.liveMaxAlphaLowPassEMATtfbVol : c115315be.maxAlphaLowPassEMATtfbVol;
    }

    public final float getMaxBandwidthMultiplier() {
        if (this.isLive) {
            return this.abrSetting.liveMaxBandwidthMultiplier;
        }
        boolean z = this.isStory;
        C115315be c115315be = this.abrSetting;
        return z ? c115315be.storiesMaxBandwidthMultiplier : c115315be.maxBandwidthMultiplier;
    }

    /* JADX WARN: Removed duplicated region for block: B:32:0x0023  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final int getMaxInitialBitrate() {
        double dPow;
        EnumC57652i8 enumC57652i8ValueOf;
        int iOrdinal;
        if (getEnableInitialBitrateBoosterByNetworkQuality()) {
            EnumC57652i8 enumC57652i8 = EnumC57652i8.A07;
            try {
                enumC57652i8ValueOf = EnumC57652i8.valueOf(getDataConnectionQuality());
            } catch (IllegalArgumentException e) {
                AbstractC19000nL.A03(TAG, "Failed to parse connection quality: %s", e, getDataConnectionQuality());
            }
            dPow = (enumC57652i8ValueOf == enumC57652i8 || (iOrdinal = enumC57652i8ValueOf.ordinal()) <= 2) ? 1.0d : Math.pow(getInitialBitrateBoosterByNetworkQuality(), iOrdinal - 2);
        }
        boolean z = this.isLive;
        C115315be c115315be = this.abrSetting;
        return (int) ((z ? c115315be.liveInitialBitrate : c115315be.maxInitialBitrate) * dPow);
    }

    public final int getMaxNumberSmallBwSamplesIgnored() {
        return this.abrSetting.maxNumberSmallBwSamplesIgnored;
    }

    public final long getMaxRationalGamblerABREvaluationDurationMs() {
        return this.abrSetting.maxRationalGamblerABREvaluationDurationMs;
    }

    public final double getMaxRationalGamblerMultiplier() {
        return this.abrSetting.maxRationalGamblerMultiplier;
    }

    public final float getMaxTTFBMultiplier() {
        if (this.isLive) {
            return this.abrSetting.liveMaxTTFBMultiplier;
        }
        boolean z = this.isStory;
        C115315be c115315be = this.abrSetting;
        return z ? c115315be.storiesMaxTTFBMultiplier : c115315be.maxTTFBMultiplier;
    }

    public final int getMaxWidthCell() {
        boolean z = this.isLive;
        C115315be c115315be = this.abrSetting;
        return z ? c115315be.liveMaxWidthCell : c115315be.maxWidthCell;
    }

    public final int getMaxWidthInlinePlayer() {
        boolean z = this.isLive;
        C115315be c115315be = this.abrSetting;
        return z ? c115315be.liveMaxWidthInlinePlayer : c115315be.maxWidthInlinePlayer;
    }

    public final int getMaxWidthSphericalVideo() {
        return this.abrSetting.maxWidthSphericalVideo;
    }

    public final int getMaxWidthToPrefetch() {
        C115315be c115315be = this.abrSetting;
        if (c115315be.bypassPrefetchWidthLimits) {
            return Integer.MAX_VALUE;
        }
        if (this.playbackPreferences.A0C) {
            return c115315be.maxWidthSphericalVideo;
        }
        boolean z = this.isLive;
        boolean zIsOnWifi = isOnWifi();
        if (z) {
            C115315be c115315be2 = this.abrSetting;
            return zIsOnWifi ? c115315be2.liveMaxWidthToPrefetchWifi : c115315be2.liveMaxWidthToPrefetchCell;
        }
        C115315be c115315be3 = this.abrSetting;
        return zIsOnWifi ? c115315be3.maxWidthToPrefetchAbr : c115315be3.maxWidthToPrefetchAbrCell;
    }

    public final float getMinBandwidthMultiplier() {
        if (this.isLive) {
            return this.abrSetting.liveMinBandwidthMultiplier;
        }
        boolean z = this.isStory;
        C115315be c115315be = this.abrSetting;
        return z ? c115315be.storiesMinBandwidthMultiplier : c115315be.minBandwidthMultiplier;
    }

    public final long getMinBufferDurationMsRationalGambler() {
        return this.abrSetting.minBufferDurationMsRationalGambler;
    }

    public final int getMinBufferedDurationMsForMosAwareCache() {
        if (this.isLive) {
            return 0;
        }
        return this.abrSetting.minBufferedDurationMsForMosAwareCache;
    }

    public final int getMinFramesDropForPreventAbrUp() {
        return this.abrSetting.minFramesDropForPreventAbrUp;
    }

    public final int getMinFramesRenderedForPreventAbrUp() {
        return this.abrSetting.minFramesRenderedForPreventAbrUp;
    }

    public final int getMinMosConstraintLimit() {
        return this.abrSetting.minMosConstraintLimit;
    }

    public final int getMinMosForCachedQuality() {
        if (this.isLive) {
            return 0;
        }
        boolean z = this.isStory;
        C115315be c115315be = this.abrSetting;
        return z ? c115315be.storiesMinMosForCachedQuality : c115315be.minMosForCachedQuality;
    }

    public final double getMinOverallMosForABR() {
        return this.abrSetting.minOverallMosForABR;
    }

    public final float getMinPartiallyCachedSpan() {
        return this.abrSetting.minPartiallyCachedSpan;
    }

    public final double getMinRationalGamblerMultiplier() {
        return this.abrSetting.minRationalGamblerMultiplier;
    }

    public final float getMinTTFBMultiplier() {
        if (this.isLive) {
            return this.abrSetting.liveMinTTFBMultiplier;
        }
        boolean z = this.isStory;
        C115315be c115315be = this.abrSetting;
        return z ? c115315be.storiesMinTTFBMultiplier : c115315be.minTTFBMultiplier;
    }

    public final int getMinWatchableMos() {
        return this.abrSetting.minWatchableMos;
    }

    public final float getMinWidthMultiplierFrameDrop() {
        return this.abrSetting.minWidthMultiplierFrameDrop;
    }

    public final int getModBwRiskConfPct() {
        return this.abrSetting.modBwRiskConfPct;
    }

    public final double getModOverallMosForABR() {
        return this.abrSetting.modOverallMosForABR;
    }

    public final int getModWatchableMos() {
        if (this.isLive) {
            return 0;
        }
        return this.abrSetting.modWatchableMos;
    }

    public final int getMosDiffPctForCachedQuality() {
        if (this.isLive) {
            return 0;
        }
        boolean z = this.isStory;
        C115315be c115315be = this.abrSetting;
        return z ? c115315be.storiesMosDiffPctForCachedQuality : c115315be.mosDiffPctForCachedQuality;
    }

    public final long getPersonalizedAggressiveStallDuration() {
        return this.abrSetting.personalizedAggressiveStallDuration;
    }

    public final int getPersonalizedBWRiskConfPctAggressive() {
        boolean z = this.isLive;
        C115315be c115315be = this.abrSetting;
        return z ? c115315be.livePersonalizedBWRiskConfPctAggressive : c115315be.personalizedBWRiskConfPctAggressive;
    }

    public final int getPersonalizedBWRiskConfPctConservative() {
        boolean z = this.isLive;
        C115315be c115315be = this.abrSetting;
        return z ? c115315be.livePersonalizedBWRiskConfPctConservative : c115315be.personalizedBWRiskConfPctConservative;
    }

    public final int getPersonalizedBWRiskConfPctNormal() {
        boolean z = this.isLive;
        C115315be c115315be = this.abrSetting;
        return z ? c115315be.livePersonalizedBWRiskConfPctNormal : c115315be.personalizedBWRiskConfPctNormal;
    }

    public final int getPersonalizedBWRiskConfPctVeryAggressive() {
        boolean z = this.isLive;
        C115315be c115315be = this.abrSetting;
        return z ? c115315be.livePersonalizedBWRiskConfPctVeryAggressive : c115315be.personalizedBWRiskConfPctVeryAggressive;
    }

    public final int getPersonalizedBWRiskConfPctVeryConservative() {
        boolean z = this.isLive;
        C115315be c115315be = this.abrSetting;
        return z ? c115315be.livePersonalizedBWRiskConfPctVeryConservative : c115315be.personalizedBWRiskConfPctVeryConservative;
    }

    public final long getPersonalizedConservativeStallDuration() {
        return this.abrSetting.personalizedConservativeStallDuration;
    }

    public final double getPersonalizedRiskMultiplierAggressive() {
        boolean z = this.isLive;
        C115315be c115315be = this.abrSetting;
        return z ? c115315be.livePersonalizedRiskMultiplierAggressive : c115315be.personalizedRiskMultiplierAggressive;
    }

    public final double getPersonalizedRiskMultiplierConservative() {
        boolean z = this.isLive;
        C115315be c115315be = this.abrSetting;
        return z ? c115315be.livePersonalizedRiskMultiplierConservative : c115315be.personalizedRiskMultiplierConservative;
    }

    public final double getPersonalizedRiskMultiplierVeryAggressive() {
        boolean z = this.isLive;
        C115315be c115315be = this.abrSetting;
        return z ? c115315be.livePersonalizedRiskMultiplierVeryAggressive : c115315be.personalizedRiskMultiplierVeryAggressive;
    }

    public final double getPersonalizedRiskMultiplierVeryConservative() {
        boolean z = this.isLive;
        C115315be c115315be = this.abrSetting;
        return z ? c115315be.livePersonalizedRiskMultiplierVeryConservative : c115315be.personalizedRiskMultiplierVeryConservative;
    }

    public final long getPersonalizedVeryAggressiveStallDuration() {
        return this.abrSetting.personalizedVeryAggressiveStallDuration;
    }

    public final double getPersonalizedVirtualBufferPercent() {
        boolean z = this.isLive;
        C115315be c115315be = this.abrSetting;
        return z ? c115315be.livePersonalizedVirtualBufferPercent : c115315be.personalizedVirtualBufferPercent;
    }

    public final C116015cw getPlaybackPreferences() {
        return this.playbackPreferences;
    }

    public final C116145dC getRationalGamblerConfig() {
        C115315be c115315be = this.abrSetting;
        return (c115315be.enableAdsTuningSidnee && this.isSponsored) ? c115315be.adsRationalGamblerConfig : c115315be.rationalGamblerConfig;
    }

    public final double getRiskAdjFactor(boolean z, EnumC115515by enumC115515by) {
        C24750yX.A0G(enumC115515by, 1);
        boolean z2 = this.isLive;
        if (z) {
            C115315be c115315be = this.abrSetting;
            return z2 ? c115315be.liveAudioRiskAdjFactor : c115315be.audioRiskAdjFactor;
        }
        if (!z2) {
            return this.abrSetting.riskAdjFactor;
        }
        if (enumC115515by == EnumC115515by.A02) {
            return this.abrSetting.liveUserLowLatencyRiskAdjFactor;
        }
        EnumC115515by enumC115515by2 = EnumC115515by.A05;
        C115315be c115315be2 = this.abrSetting;
        return enumC115515by == enumC115515by2 ? c115315be2.liveUserUltraLowLatencyRiskAdjFactor : c115315be2.liveRiskAdjFactor;
    }

    /* JADX WARN: Removed duplicated region for block: B:55:0x001f A[PHI: r1 r3
      0x001f: PHI (r1v5 long) = (r1v3 long), (r1v8 long) binds: [B:71:0x0048, B:54:0x001d] A[DONT_GENERATE, DONT_INLINE]
      0x001f: PHI (r3v1 long) = (r3v0 long), (r3v2 long) binds: [B:71:0x0048, B:54:0x001d] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Long getRiskRewardRatioPrecisionDigits(boolean z, C57219Sj4 c57219Sj4) {
        long j;
        long j2;
        C115315be c115315be = this.abrSetting;
        if (z) {
            if (c115315be.enableAudioManifestBasedABRTuning && c57219Sj4 != null) {
                j = c57219Sj4.A05;
                if (Long.valueOf(j) != null) {
                    j2 = c57219Sj4.A04;
                    if (j2 > 1 && j > 1) {
                        if (!isOnWifi()) {
                            j = j2;
                        }
                    }
                }
            }
            C116145dC c116145dC = c115315be.rationalGamblerConfig;
            if (c116145dC != null) {
                j = c116145dC.A0E;
            }
            return null;
        }
        if (c115315be.enableManifestBasedABRTuning && c57219Sj4 != null) {
            j = c57219Sj4.A07;
            if (Long.valueOf(j) != null) {
                j2 = c57219Sj4.A06;
                if (j2 <= 1 || j <= 1) {
                }
            }
        }
        if (isOnWifi()) {
            C115315be c115315be2 = this.abrSetting;
            if (c115315be2.enableWifiBasedSidneeRewardTuning) {
                C116145dC c116145dC2 = c115315be2.rationalGamblerConfig;
                if (c116145dC2 != null) {
                    j = c116145dC2.A0G;
                }
                return null;
            }
        }
        C116145dC c116145dC3 = this.abrSetting.rationalGamblerConfig;
        if (c116145dC3 != null) {
            j = c116145dC3.A0F;
        }
        return null;
        return Long.valueOf(j);
    }

    public final float getRiskRewardRatioUpperBound() {
        if (this.isLive) {
            return this.abrSetting.liveRiskRewardRatioUpperBound;
        }
        if (this.isStory) {
            float f = this.abrSetting.riskRewardRatioUpperBoundSfv;
            if (f > 0.0d) {
                return f;
            }
        }
        return this.abrSetting.riskRewardRatioUpperBound;
    }

    public final float getScreenWidthMultiplierLandscapeVideo() {
        boolean z = this.isLive;
        C115315be c115315be = this.abrSetting;
        return z ? c115315be.liveScreenWidthMultiplierLandscapeVideo : c115315be.screenWidthMultiplierLandscapeVideo;
    }

    public final float getScreenWidthMultiplierPortraitVideo() {
        boolean z = this.isLive;
        C115315be c115315be = this.abrSetting;
        return z ? c115315be.liveScreenWidthMultiplierPortraitVideo : c115315be.screenWidthMultiplierPortraitVideo;
    }

    public final boolean getShouldAvoidOnCellular() {
        boolean z = this.isLive;
        C115315be c115315be = this.abrSetting;
        return z ? c115315be.liveShouldAvoidOnCellular : c115315be.enableAvoidOnCellular;
    }

    public final boolean getShouldCountFirstChunkOnly() {
        return this.abrSetting.shouldCountFirstChunkOnly;
    }

    public final boolean getShouldEnableAudioIbrCache() {
        boolean z = this.isLive;
        C115315be c115315be = this.abrSetting;
        return z ? c115315be.liveEnableAudioIbrCache : c115315be.enableAudioIbrCache;
    }

    public final boolean getShouldEnableBwOnlyEstimationForLongPoll() {
        return this.abrSetting.enableBwOnlyEstimationForLongPoll;
    }

    public final boolean getShouldEnableTtfbOnlyEstimation() {
        return this.abrSetting.enableTtfbOnlyEstimation;
    }

    public final boolean getShouldTreatShortFormAsStories() {
        return this.abrSetting.treatShortFormAsStories;
    }

    public final boolean getShouldUseServerSideGoodput() {
        return this.abrSetting.shouldUseServerSideGoodput;
    }

    /* JADX WARN: Removed duplicated region for block: B:78:0x0075  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x0086  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final C116175dF getSidneeDeviceAwareAbrManagerConfig() {
        boolean z;
        boolean z2;
        boolean z3;
        try {
            JSONObject jSONObjectA18 = C18N.A18(this.abrSetting.deviceAwareAbrConfig);
            int i = jSONObjectA18.has("max_penalty") ? jSONObjectA18.getInt("max_penalty") : 0;
            int i2 = jSONObjectA18.has("thermal_penalty") ? jSONObjectA18.getInt("thermal_penalty") : 0;
            int i3 = jSONObjectA18.has("battery_penalty") ? jSONObjectA18.getInt("battery_penalty") : 0;
            int i4 = jSONObjectA18.has("memory_penalty") ? jSONObjectA18.getInt("memory_penalty") : 0;
            int i5 = jSONObjectA18.has("battery_threshold") ? jSONObjectA18.getInt("battery_threshold") : 0;
            if (jSONObjectA18.has("enable_thermal_penalty")) {
                z = jSONObjectA18.getBoolean("enable_thermal_penalty");
            }
            if (jSONObjectA18.has("enable_battery_penalty")) {
                z2 = jSONObjectA18.getBoolean("enable_battery_penalty");
            }
            if (jSONObjectA18.has("enable_memory_penalty")) {
                z3 = jSONObjectA18.getBoolean("enable_memory_penalty");
            }
            C116175dF c116175dF = new C116175dF();
            c116175dF.A02 = i;
            c116175dF.A04 = i2;
            c116175dF.A00 = i3;
            c116175dF.A03 = i4;
            c116175dF.A01 = i5;
            c116175dF.A07 = z;
            c116175dF.A05 = z2;
            c116175dF.A06 = z3;
            return c116175dF;
        } catch (ExceptionInInitializerError | RuntimeException | JSONException unused) {
            C116175dF c116175dF2 = new C116175dF();
            c116175dF2.A02 = 0;
            c116175dF2.A04 = 0;
            c116175dF2.A00 = 0;
            c116175dF2.A03 = 0;
            c116175dF2.A01 = 0;
            c116175dF2.A07 = false;
            c116175dF2.A05 = false;
            c116175dF2.A06 = false;
            return c116175dF2;
        }
    }

    public final boolean getSkipCachedAsCurrent() {
        return this.abrSetting.skipCachedAsCurrent;
    }

    public final double getSmartCacheOverrideThreshold() {
        return this.abrSetting.smartCacheOverrideThreshold;
    }

    public final double getSmartCacheOverrideThresholdForPrefetch() {
        return this.abrSetting.smartCacheOverridePrefetchThreshold;
    }

    public final int getSsAbrSampleMaxValidTimeAcrossVideosMs() {
        return this.abrSetting.ssAbrSampleMaxValidTimeAcrossVideosMs;
    }

    public final int getSsAbrSampleMaxValidTimeMs() {
        return this.abrSetting.ssAbrSampleMaxValidTimeMs;
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x0014  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final float getStaticSignalBasedAudioStallRiskFactor(C57219Sj4 c57219Sj4) {
        float f;
        C24750yX.A0G(c57219Sj4, 0);
        if (isOnWifi()) {
            f = c57219Sj4.A01;
            if (f < 1.0d) {
                f = c57219Sj4.A00;
                if (f < 1.0d) {
                    return (float) this.abrSetting.systemicRiskAudioFactor;
                }
            }
        }
        return f;
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x0014  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final float getStaticSignalBasedStallRiskFactor(C57219Sj4 c57219Sj4) {
        float f;
        C24750yX.A0G(c57219Sj4, 0);
        if (isOnWifi()) {
            f = c57219Sj4.A03;
            if (f < 1.0d) {
                f = c57219Sj4.A02;
                if (f < 1.0d) {
                    return (float) this.abrSetting.systemicRiskFactor;
                }
            }
        }
        return f;
    }

    public final int getSystemicRiskAvgSegmentDurationMs() {
        boolean z = this.isLive;
        C115315be c115315be = this.abrSetting;
        return z ? c115315be.liveSystemicRiskAvgSegmentDurationMs : c115315be.systemicRiskAvgSegmentDurationMs;
    }

    public final double getSystemicRiskBitrateBoostFactor(boolean z) {
        if (!z) {
            return 1.0d;
        }
        boolean z2 = this.isLive;
        C115315be c115315be = this.abrSetting;
        return z2 ? c115315be.liveSystemicRiskAudioBitrateBoostFactor : c115315be.systemicRiskAudioBitrateBoostFactor;
    }

    public final boolean getSystemicRiskEnableDynamicOtherBitrate(boolean z) {
        if (!z) {
            return false;
        }
        boolean z2 = this.isLive;
        C115315be c115315be = this.abrSetting;
        return z2 ? c115315be.liveSystemicRiskAudioEnableDynOtherBitrate : c115315be.systemicRiskAudioEnableDynOtherBitrate;
    }

    public final double getSystemicRiskFactor(boolean z, EnumC115515by enumC115515by) {
        C24750yX.A0G(enumC115515by, 1);
        boolean z2 = this.isLive;
        if (z) {
            C115315be c115315be = this.abrSetting;
            return z2 ? c115315be.liveSystemicRiskAudioFactor : c115315be.systemicRiskAudioFactor;
        }
        if (!z2) {
            return this.abrSetting.systemicRiskFactor;
        }
        if (enumC115515by == EnumC115515by.A02) {
            return this.abrSetting.liveUserLowLatencySystemicRiskFactor;
        }
        EnumC115515by enumC115515by2 = EnumC115515by.A05;
        C115315be c115315be2 = this.abrSetting;
        return enumC115515by == enumC115515by2 ? c115315be2.liveUserUltraLowLatencySystemicRiskFactor : c115315be2.liveSystemicRiskFactor;
    }

    public final double getSystemicRiskLowMosFactor(boolean z) {
        boolean z2 = this.isLive;
        if (z) {
            C115315be c115315be = this.abrSetting;
            return z2 ? c115315be.liveSystemicRiskAudioLowMosFactor : c115315be.systemicRiskAudioLowMosFactor;
        }
        if (z2) {
            return this.abrSetting.liveSystemicRiskLowMosFactor;
        }
        if (isOnWifi() && this.isBackgroundPrefetch) {
            double d = this.abrSetting.systemicRiskLowMosFactorForBgPrefetch;
            if (d > 0.0d) {
                return d;
            }
        }
        return this.abrSetting.systemicRiskLowMosFactor;
    }

    public final int getSystemicRiskMaxLookaheadDurationMs() {
        boolean z = this.isLive;
        C115315be c115315be = this.abrSetting;
        return z ? c115315be.liveSystemicRiskMaxLookaheadDurationMs : c115315be.systemicRiskMaxLookaheadDurationMs;
    }

    public final double getSystemicRiskModMosFactor() {
        return this.abrSetting.systemicRiskModMosFactor;
    }

    public final int getSystemicRiskOtherBitrate(boolean z) {
        if (!z) {
            return 0;
        }
        boolean z2 = this.isLive;
        C115315be c115315be = this.abrSetting;
        return z2 ? c115315be.liveSystemicRiskAudioOtherBitrate : c115315be.systemicRiskAudioOtherBitrate;
    }

    public final float getTTFBWeightLimitForBWEDampening() {
        return this.abrSetting.ttfbWeightLimitForBWEDampening;
    }

    public final boolean getTreatCurrentNullAsLowBuffer() {
        boolean z = this.isLive;
        C115315be c115315be = this.abrSetting;
        return z ? c115315be.liveTreatCurrentNullAsLowBuffer : c115315be.treatCurrentNullAsLowBuffer;
    }

    public final int getTtfbMsecWithServerSideGoodput() {
        return this.abrSetting.ttfbMsecWithServerSideGoodput;
    }

    public final boolean getUseDefaultFormatForScreenWidthConstraints() {
        return this.abrSetting.useDefaultFormatAsBackupForScreenWidthConstraints;
    }

    public final boolean getUsePlaybackCsvqm() {
        return this.abrSetting.usePlaybackCsvqm;
    }

    public final boolean getUsePlaybackMosForLowMosABR() {
        return this.abrSetting.usePlaybackMosForLowMosABR;
    }

    public final C7Z7 getViewportAwareAbrConfig() {
        return this.abrSetting.viewportAwareAbrConfig;
    }

    public final double getVirtualBufferPercent(EnumC115515by enumC115515by) {
        C24750yX.A0G(enumC115515by, 0);
        if (enumC115515by == EnumC115515by.A02) {
            return this.abrSetting.liveLSBVirtualBufferPercent;
        }
        if (enumC115515by == EnumC115515by.A05) {
            return this.abrSetting.liveULSBVirtualBufferPercent;
        }
        boolean z = this.isLive;
        C115315be c115315be = this.abrSetting;
        return z ? c115315be.liveVirtualBufferPercent : c115315be.virtualBufferPercent;
    }

    public final boolean isLive() {
        return this.isLive;
    }

    public final boolean isOnWifi() {
        C115825ca c115825ca = this.connectivityManagerHolder;
        if (c115825ca != null) {
            return c115825ca.A02();
        }
        return false;
    }

    public final boolean isSystemicRiskIBR(boolean z, C57219Sj4 c57219Sj4) {
        if (!z) {
            return false;
        }
        boolean z2 = this.isLive;
        C115315be c115315be = this.abrSetting;
        if (z2) {
            if (c115315be.liveSystemicRiskAudioEnableABR) {
                return false;
            }
        } else if (c115315be.systemicRiskAudioEnableABR && c57219Sj4 != null && c57219Sj4.A0C) {
            return false;
        }
        return true;
    }

    public final boolean overrideCacheWhenHighMos() {
        return this.isStory && this.abrSetting.overrideCacheWhenHighMos;
    }

    public final boolean overrideCacheWhenHighMosForPrefetch() {
        return this.isStory && this.abrSetting.overrideCacheWhenHighMosForPrefetch;
    }

    public final boolean shouldAlwaysPlayCachedData() {
        boolean z = this.isLive;
        C115315be c115315be = this.abrSetting;
        return z ? c115315be.alwaysPlayLiveCachedData : c115315be.alwaysPlayVodCachedData;
    }

    public final boolean shouldAvoidOnABR() {
        if (this.isLive) {
            return false;
        }
        return this.abrSetting.shouldEnableAvoidOnABR;
    }

    public final boolean shouldDeprecateLiveInitialABR() {
        return this.abrSetting.shouldDeprecateLiveInitialABR;
    }

    public final boolean shouldExcludeCDNResponseTimeForLongPoll() {
        return this.abrSetting.removeCDNResponseTimeForLongPoll;
    }

    public final boolean shouldLogInbandTelemetryBweDebugString() {
        return this.abrSetting.shouldLogInbandTelemetryBweDebugString;
    }

    public final boolean shouldLowestSelectorIgnoreCurrent() {
        return this.isThumbnail;
    }

    public final boolean shouldUseLogarithmicRisk() {
        return this.abrSetting.useLogarithmicRisk;
    }

    public final boolean shouldUseLowPassEMAAsymmetryForBWEstimation() {
        boolean z = this.isLive;
        C115315be c115315be = this.abrSetting;
        return z ? c115315be.liveShouldUseLowPassEMAAsymmetryForBWEstimation : c115315be.shouldUseLowPassEMAAsymmetryForBWEstimation;
    }

    public final boolean shouldUseLowPassEMAForBWEstimation() {
        boolean z = this.isLive;
        C115315be c115315be = this.abrSetting;
        return z ? c115315be.liveShouldUseLowPassEMAForBWEstimation : c115315be.shouldUseLowPassEMAForBWEstimation;
    }

    public final boolean shouldUseLowPassWithWeightedEMAForBWEstimation() {
        boolean z = this.isLive;
        C115315be c115315be = this.abrSetting;
        return z ? c115315be.liveShouldUseLowPassWithWeightedEMAForBWEstimation : c115315be.shouldUseLowPassWithWeightedEMAForBWEstimation;
    }

    public final boolean shouldUseMosAwareCachedSelection() {
        if (this.isLive) {
            return false;
        }
        return this.abrSetting.useMosAwareCachedSelection;
    }

    public final boolean shouldUseRiskRewardRatio(boolean z) {
        if (z) {
            return false;
        }
        boolean z2 = this.isLive;
        C115315be c115315be = this.abrSetting;
        return z2 ? c115315be.liveUseRiskRewardRatio : c115315be.useRiskRewardRatio;
    }

    public final String tryToGetRewardCurveFromManifest(C57219Sj4 c57219Sj4) {
        String str;
        if (!this.abrSetting.enableManifestBasedABRQualityRewardCurveTuning || c57219Sj4 == null || (str = c57219Sj4.A0A) == null || str.equals("")) {
            return null;
        }
        return !isOnWifi() ? c57219Sj4.A09 : str;
    }

    public final boolean updateFormatsWithIntentionChange() {
        boolean z = this.isLive;
        C115315be c115315be = this.abrSetting;
        return z ? c115315be.liveUpdateFormatsWithIntentionChange : c115315be.updateFormatsWithIntentionChange;
    }

    public final boolean useMaxBitrateForABRIfLower() {
        if (this.isLive) {
            return this.abrSetting.liveUseMaxBitrateForABRIfLower;
        }
        return false;
    }

    public final boolean useMaxBitrateForAOCIfLower() {
        if (this.isLive) {
            return this.abrSetting.liveUseMaxBitrateForAOCIfLower;
        }
        return false;
    }

    public final boolean useOverallMosForABR() {
        if (this.isLive) {
            return false;
        }
        return this.abrSetting.useOverallMosForABR;
    }

    public final boolean usePersonalizedBWRiskConfPcts() {
        boolean z = this.isLive;
        C115315be c115315be = this.abrSetting;
        return z ? c115315be.liveUsePersonalizedBWRiskConfPcts : c115315be.usePersonalizedBWRiskConfPcts;
    }

    public final boolean usePersonalizedRiskMultipliers() {
        boolean z = this.isLive;
        C115315be c115315be = this.abrSetting;
        return z ? c115315be.liveUsePersonalizedRiskMultipliers : c115315be.usePersonalizedRiskMultipliers;
    }

    public final boolean usePersonalizedVirtualBuffer() {
        boolean z = this.isLive;
        C115315be c115315be = this.abrSetting;
        return z ? c115315be.liveUsePersonalizedVirtualBuffer : c115315be.usePersonalizedVirtualBuffer;
    }
}
