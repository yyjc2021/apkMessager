package com.facebook.exoplayer.bandwidthestimator.estimate;

import com.facebook.exoplayer.formatevaluator.configuration.AbrContextAwareConfiguration;
import com.facebook.messenger.plugins.channelhealthapphttpproberplugin.ChannelHealthAppHttpProberPluginPostmailbox;
import java.util.Map;
import p000X.AbstractC10760Rg;
import p000X.C111335Jx;
import p000X.C115315be;
import p000X.C24750yX;
import p000X.C5Jz;
import p000X.InterfaceC164157lg;
import p000X.L8I;

/* loaded from: classes4.dex */
public class VideoBandwidthEstimate implements InterfaceC164157lg {
    public static final float DEFAULT_BW_DAMPENING_WEIGHT_LIMIT = 800.0f;
    public static final int DEFAULT_CONFIDENCE_PERCENTILE = 80;
    public static final float DEFAULT_MAX_BANDWIDTH_MULTIPLIER = 2.0f;
    public static final float DEFAULT_MAX_TTFB_MULTIPLIER = 3.0f;
    public static final float DEFAULT_MIN_BANDWIDTH_MULTIPLIER = 0.3f;
    public static final int DEFAULT_MIN_SAMPLES_FOR_PERCENTILE_ESTIMATE_ERROR = 30;
    public static final float DEFAULT_MIN_TTFB_MULTIPLIER = 0.5f;
    public static final float DEFAULT_TTFB_DAMPENING_WEIGHT_LIMIT = 300.0f;
    public static final int INVALID_CONFIDENCE_PERCENTILE = -1;
    public static final long INVALID_ESTIMATION_ERROR = Long.MIN_VALUE;
    public AbrContextAwareConfiguration abrConfig;
    public long bandwidthBps;
    public C5Jz bandwidthMeter;
    public final long bandwidthStdDev;
    public final long bandwidthWeight;
    public String bweModel;
    public String debugString;
    public final int numSamples;
    public final long ttfbMs;
    public final long ttfbStdDev;
    public final long ttfbWeight;
    public static final C111335Jx Companion = new C111335Jx();
    public static final Map PERCENTILE_ZSCORE_MAP = new L8I(0);

    public VideoBandwidthEstimate(VideoBandwidthEstimate videoBandwidthEstimate) {
        C24750yX.A0G(videoBandwidthEstimate, 1);
        this.bweModel = "ewma";
        this.ttfbMs = videoBandwidthEstimate.ttfbMs;
        this.ttfbWeight = videoBandwidthEstimate.ttfbWeight;
        this.ttfbStdDev = videoBandwidthEstimate.ttfbStdDev;
        this.bandwidthBps = videoBandwidthEstimate.bandwidthBps;
        this.bandwidthWeight = videoBandwidthEstimate.bandwidthWeight;
        this.bandwidthStdDev = videoBandwidthEstimate.bandwidthStdDev;
        this.numSamples = videoBandwidthEstimate.numSamples;
        this.bweModel = videoBandwidthEstimate.bweModel;
        this.abrConfig = videoBandwidthEstimate.abrConfig;
        this.bandwidthMeter = videoBandwidthEstimate.bandwidthMeter;
        this.debugString = videoBandwidthEstimate.debugString;
    }

    public static final boolean isValidConfidencePct(int i) {
        return i > 0 && i < 100;
    }

    @Override // p000X.InterfaceC164157lg
    public long getEstimatedBitrate(long j, int i, String str) {
        long estimatedRequestTTLBMs = getEstimatedRequestTTLBMs(j, i, str);
        if (estimatedRequestTTLBMs <= 0 || j <= 0) {
            return -1L;
        }
        return (ChannelHealthAppHttpProberPluginPostmailbox.PROBE_TIMEOUT_MS * j) / estimatedRequestTTLBMs;
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x0021  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x0025 A[PHI: r6
      0x0025: PHI (r6v5 float) = (r6v0 float), (r6v6 float) binds: [B:17:0x0023, B:15:0x001f] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:20:0x002d A[PHI: r6
      0x002d: PHI (r6v4 float) = (r6v0 float), (r6v5 float) binds: [B:17:0x0023, B:19:0x002b] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:22:0x0031 A[PHI: r5 r6
      0x0031: PHI (r5v0 float) = (r5v3 float), (r5v4 float) binds: [B:21:0x002f, B:19:0x002b] A[DONT_GENERATE, DONT_INLINE]
      0x0031: PHI (r6v1 float) = (r6v4 float), (r6v5 float) binds: [B:21:0x002f, B:19:0x002b] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0039 A[PHI: r5 r6
      0x0039: PHI (r5v2 float) = (r5v0 float), (r5v3 float) binds: [B:23:0x0037, B:21:0x002f] A[DONT_GENERATE, DONT_INLINE]
      0x0039: PHI (r6v3 float) = (r6v1 float), (r6v4 float) binds: [B:23:0x0037, B:21:0x002f] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // p000X.InterfaceC164157lg
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public long getEstimatedRequestTTFBMs(int i, String str) {
        float maxTTFBMultiplier;
        float minTTFBMultiplier;
        float f;
        AbrContextAwareConfiguration abrContextAwareConfiguration;
        int i2;
        if (this.bandwidthMeter != null && (abrContextAwareConfiguration = this.abrConfig) != null) {
            C115315be c115315be = abrContextAwareConfiguration.abrSetting;
            if (c115315be.shouldUseServerSideGoodput && (i2 = c115315be.ttfbMsecWithServerSideGoodput) >= 0) {
                return i2;
            }
        }
        AbrContextAwareConfiguration abrContextAwareConfiguration2 = this.abrConfig;
        if (abrContextAwareConfiguration2 != null) {
            maxTTFBMultiplier = abrContextAwareConfiguration2.getMaxTTFBMultiplier();
            if (maxTTFBMultiplier <= 0.0f) {
                maxTTFBMultiplier = 3.0f;
                if (abrContextAwareConfiguration2 != null) {
                    minTTFBMultiplier = abrContextAwareConfiguration2.getMinTTFBMultiplier();
                    if (minTTFBMultiplier <= 0.0f) {
                        minTTFBMultiplier = 0.5f;
                        if (abrContextAwareConfiguration2 != null) {
                            f = abrContextAwareConfiguration2.abrSetting.ttfbWeightLimitForBWEDampening;
                            if (f <= 0.0f) {
                                f = 300.0f;
                            }
                        }
                    }
                }
            }
        }
        long j = this.ttfbMs;
        if (i <= 0 || i >= 100 || j <= 0) {
            return j;
        }
        int i3 = 1;
        if (i < 50) {
            i = 100 - i;
            i3 = -1;
        }
        Number number = (Number) PERCENTILE_ZSCORE_MAP.get(Integer.valueOf(i));
        if (number == null) {
            return j;
        }
        float fFloatValue = i3 * number.floatValue() * this.ttfbStdDev;
        float f2 = j;
        float f3 = (fFloatValue / f2) + 1.0f;
        return (long) (f2 * ((float) Math.max((float) Math.min(f3 + (this.ttfbWeight > 0 ? (float) Math.max(1.0f - (r1 / f), 0.0d) : 0.0f), maxTTFBMultiplier), minTTFBMultiplier)));
    }

    public long getEstimatedRequestTTLBMs(long j, int i, String str) {
        if (j < 0) {
            return -1L;
        }
        long estimatedThroughput = getEstimatedThroughput(i, str);
        long estimatedRequestTTFBMs = getEstimatedRequestTTFBMs(i, str);
        if (estimatedThroughput <= 0 || estimatedRequestTTFBMs < 0) {
            return -1L;
        }
        return (long) (((j * 8000.0d) / estimatedThroughput) + estimatedRequestTTFBMs);
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x001a A[PHI: r6
      0x001a: PHI (r6v4 float) = (r6v0 float), (r6v5 float) binds: [B:7:0x0010, B:9:0x0018] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:12:0x001e A[PHI: r5 r6
      0x001e: PHI (r5v0 float) = (r5v3 float), (r5v4 float) binds: [B:11:0x001c, B:9:0x0018] A[DONT_GENERATE, DONT_INLINE]
      0x001e: PHI (r6v1 float) = (r6v4 float), (r6v5 float) binds: [B:11:0x001c, B:9:0x0018] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:14:0x0026 A[PHI: r5 r6
      0x0026: PHI (r5v2 float) = (r5v0 float), (r5v3 float) binds: [B:13:0x0024, B:11:0x001c] A[DONT_GENERATE, DONT_INLINE]
      0x0026: PHI (r6v3 float) = (r6v1 float), (r6v4 float) binds: [B:13:0x0024, B:11:0x001c] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:6:0x000d  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0012 A[PHI: r6
      0x0012: PHI (r6v5 float) = (r6v0 float), (r6v6 float) binds: [B:7:0x0010, B:5:0x000b] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // p000X.InterfaceC164157lg
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public long getEstimatedThroughput(int i, String str) {
        float minBandwidthMultiplier;
        float maxBandwidthMultiplier;
        float f;
        AbrContextAwareConfiguration abrContextAwareConfiguration = this.abrConfig;
        if (abrContextAwareConfiguration != null) {
            minBandwidthMultiplier = abrContextAwareConfiguration.getMinBandwidthMultiplier();
            if (minBandwidthMultiplier <= 0.0f) {
                minBandwidthMultiplier = 0.3f;
                if (abrContextAwareConfiguration != null) {
                    maxBandwidthMultiplier = abrContextAwareConfiguration.getMaxBandwidthMultiplier();
                    if (maxBandwidthMultiplier <= 0.0f) {
                        maxBandwidthMultiplier = 2.0f;
                        if (abrContextAwareConfiguration != null) {
                            f = abrContextAwareConfiguration.abrSetting.bwWeightLimitForBWEDampening;
                            if (f <= 0.0f) {
                                f = 800.0f;
                            }
                        }
                    }
                }
            }
        }
        long j = this.bandwidthBps;
        if (i <= 0 || i >= 100 || j <= 0) {
            return j;
        }
        int i2 = 1;
        if (i < 50) {
            i = 100 - i;
            i2 = -1;
        }
        Number number = (Number) PERCENTILE_ZSCORE_MAP.get(Integer.valueOf(i));
        if (number == null) {
            return j;
        }
        float fFloatValue = i2 * number.floatValue() * this.bandwidthStdDev;
        float f2 = j;
        float f3 = 1.0f - (fFloatValue / f2);
        return (long) (f2 * ((float) Math.min((float) Math.max(f3 - (this.bandwidthWeight > 0 ? (float) Math.max(1.0f - (r1 / f), 0.0d) : 0.0f), minBandwidthMultiplier), maxBandwidthMultiplier)));
    }

    public boolean isValid() {
        return this.bandwidthBps > 0;
    }

    public String toString() {
        String strA12 = AbstractC10760Rg.A12(AbstractC10760Rg.A0W("ttfb=", this.ttfbMs), AbstractC10760Rg.A0W(", bw=", this.bandwidthBps / 1000), AbstractC10760Rg.A0W(", ttfb_s=", this.ttfbStdDev), AbstractC10760Rg.A0W(", bw_s=", this.bandwidthStdDev / 1000), AbstractC10760Rg.A0V(", s=", this.numSamples));
        C24750yX.A0C(strA12);
        return strA12;
    }

    public VideoBandwidthEstimate(VideoBandwidthEstimate videoBandwidthEstimate, long j, long j2) {
        C24750yX.A0G(videoBandwidthEstimate, 1);
        this.bweModel = "ewma";
        this.ttfbMs = j2;
        this.ttfbWeight = videoBandwidthEstimate.ttfbWeight;
        this.ttfbStdDev = videoBandwidthEstimate.ttfbStdDev;
        this.bandwidthBps = j;
        this.bandwidthWeight = videoBandwidthEstimate.bandwidthWeight;
        this.bandwidthStdDev = videoBandwidthEstimate.bandwidthStdDev;
        this.numSamples = videoBandwidthEstimate.numSamples;
        this.abrConfig = videoBandwidthEstimate.abrConfig;
        this.bandwidthMeter = videoBandwidthEstimate.bandwidthMeter;
        this.debugString = videoBandwidthEstimate.debugString;
    }

    public VideoBandwidthEstimate(long j, long j2, long j3, long j4, long j5, long j6, int i, AbrContextAwareConfiguration abrContextAwareConfiguration) {
        this.bweModel = "ewma";
        this.ttfbMs = j;
        this.ttfbWeight = j2;
        this.ttfbStdDev = j3;
        this.bandwidthBps = j4;
        this.bandwidthWeight = j5;
        this.bandwidthStdDev = j6;
        this.numSamples = i;
        this.abrConfig = abrContextAwareConfiguration;
        this.bandwidthMeter = null;
        this.debugString = null;
    }

    public VideoBandwidthEstimate(long j, long j2, long j3, long j4, long j5, long j6) {
        this.bweModel = "ewma";
        this.ttfbMs = j;
        this.ttfbWeight = j2;
        this.ttfbStdDev = j3;
        this.bandwidthBps = j4;
        this.bandwidthWeight = j5;
        this.bandwidthStdDev = j6;
        this.numSamples = -1;
        this.abrConfig = null;
        this.bandwidthMeter = null;
        this.debugString = null;
    }

    public VideoBandwidthEstimate() {
        this.bweModel = "ewma";
        this.ttfbMs = -1L;
        this.ttfbWeight = -1L;
        this.ttfbStdDev = -1L;
        this.bandwidthBps = -1L;
        this.bandwidthWeight = -1L;
        this.bandwidthStdDev = -1L;
        this.numSamples = -1;
        this.abrConfig = null;
        this.bandwidthMeter = null;
    }
}
