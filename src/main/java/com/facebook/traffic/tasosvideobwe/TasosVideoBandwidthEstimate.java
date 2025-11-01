package com.facebook.traffic.tasosvideobwe;

import com.facebook.exoplayer.bandwidthestimator.estimate.VideoBandwidthEstimate;
import com.facebook.secure.strictmodedi.StrictModeDI;
import com.facebook.traffic.nts.tasos.bwemanager.VideoEstimateSnapshot;
import kotlin.jvm.internal.DefaultConstructorMarker;
import p000X.AbstractC066207a;
import p000X.AbstractC08010Dg;
import p000X.C03R;
import p000X.C05A;
import p000X.C066307b;
import p000X.C115365bj;
import p000X.C18N;
import p000X.C24750yX;
import p000X.InterfaceC164157lg;

/* loaded from: classes10.dex */
public final class TasosVideoBandwidthEstimate implements InterfaceC164157lg {
    public final VideoBandwidthEstimate clientBandwidthEstimate;
    public final C115365bj heroPlayerBandwidthSetting;
    public final VideoEstimateSnapshot snapshot;

    public TasosVideoBandwidthEstimate(VideoEstimateSnapshot videoEstimateSnapshot, VideoBandwidthEstimate videoBandwidthEstimate, C115365bj c115365bj) {
        C24750yX.A0G(videoBandwidthEstimate, 2);
        this.snapshot = videoEstimateSnapshot;
        this.clientBandwidthEstimate = videoBandwidthEstimate;
        this.heroPlayerBandwidthSetting = c115365bj;
    }

    private final void logDifference(long j, Long l, long j2, int i, String str, String str2) {
        String string;
        String str3 = str2;
        String str4 = str;
        C115365bj c115365bj = this.heroPlayerBandwidthSetting;
        if (c115365bj != null && c115365bj.enableTasosClientBweDifferenceLogging && c115365bj.enableTasosBweComputation) {
            if (l != null) {
                try {
                    if (j == l.longValue()) {
                        return;
                    }
                } catch (Exception unused) {
                    return;
                }
            }
            C03R c03rA17 = C18N.A17("clientEstimate", String.valueOf(j));
            if (l == null || (string = l.toString()) == null) {
                string = StrictModeDI.empty;
            }
            C03R c03rA172 = C18N.A17("tasosEstimate", string);
            C03R c03rA173 = C18N.A17("expectedResponseSizeBytes", String.valueOf(j2));
            C03R c03rA174 = C18N.A17("confidencePercentile", String.valueOf(i));
            if (str == null) {
                str4 = StrictModeDI.empty;
            }
            C03R c03rA175 = C18N.A17("clientUid", str4);
            if (str2 == null) {
                str3 = StrictModeDI.empty;
            }
            C24750yX.A0I(C05A.A0D(c03rA17, c03rA172, c03rA173, c03rA174, c03rA175, C18N.A17("tasosUid", str3)), "EstimateDifference");
        }
    }

    private final void logStackTraceIfEnabled(String str) {
        C115365bj c115365bj = this.heroPlayerBandwidthSetting;
        if (c115365bj == null || !c115365bj.enableStackTraceLogging) {
            return;
        }
        if (AbstractC066207a.A03(AbstractC08010Dg.A00, new C066307b(1, c115365bj.stackTraceLoggingFrequency)) != 1 || LoggingUtils.INSTANCE.createStackTrace(str) == null) {
            return;
        }
        C24750yX.A0G(str, 1);
    }

    @Override // p000X.InterfaceC164157lg
    public long getEstimatedBitrate(long j, int i, String str) {
        VideoEstimateSnapshot videoEstimateSnapshot;
        if (i < 0) {
            logStackTraceIfEnabled("getEstimatedBitrateWithNegativePercentile");
            C115365bj c115365bj = this.heroPlayerBandwidthSetting;
            if (c115365bj == null || !c115365bj.forwardTasosUnsupportedConfidenceValuesToClient) {
                return 0L;
            }
            return this.clientBandwidthEstimate.getEstimatedBitrate(j, i, str);
        }
        long estimatedBitrate = this.clientBandwidthEstimate.getEstimatedBitrate(j, i, str);
        C115365bj c115365bj2 = this.heroPlayerBandwidthSetting;
        Long lValueOf = null;
        if (c115365bj2 != null && c115365bj2.enableTasosBweComputation && (videoEstimateSnapshot = this.snapshot) != null) {
            lValueOf = Long.valueOf(videoEstimateSnapshot.getEstimatedBitrate(j, C18N.A0l(i)));
        }
        logDifference(estimatedBitrate, lValueOf, j, i, null, null);
        C115365bj c115365bj3 = this.heroPlayerBandwidthSetting;
        return ((c115365bj3 == null || !c115365bj3.useClientEstimate) && lValueOf != null) ? lValueOf.longValue() : estimatedBitrate;
    }

    @Override // p000X.InterfaceC164157lg
    public long getEstimatedRequestTTFBMs(int i, String str) {
        logStackTraceIfEnabled("getEstimatedRequestTTFBMs");
        C115365bj c115365bj = this.heroPlayerBandwidthSetting;
        if (c115365bj == null || !c115365bj.forwardTasosUnsupportedApisToClient) {
            return 0L;
        }
        return this.clientBandwidthEstimate.getEstimatedRequestTTFBMs(i, str);
    }

    public long getEstimatedRequestTTLBMs(long j, int i, String str) {
        logStackTraceIfEnabled("getEstimatedRequestTTLBMs");
        C115365bj c115365bj = this.heroPlayerBandwidthSetting;
        if (c115365bj == null || !c115365bj.forwardTasosUnsupportedApisToClient) {
            return 0L;
        }
        return this.clientBandwidthEstimate.getEstimatedRequestTTLBMs(j, i, str);
    }

    @Override // p000X.InterfaceC164157lg
    public long getEstimatedThroughput(int i, String str) {
        logStackTraceIfEnabled("getEstimatedThroughput");
        C115365bj c115365bj = this.heroPlayerBandwidthSetting;
        if (c115365bj == null || !c115365bj.forwardTasosUnsupportedApisToClient) {
            return 0L;
        }
        return this.clientBandwidthEstimate.getEstimatedThroughput(i, str);
    }

    public /* synthetic */ TasosVideoBandwidthEstimate(VideoEstimateSnapshot videoEstimateSnapshot, VideoBandwidthEstimate videoBandwidthEstimate, C115365bj c115365bj, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(videoEstimateSnapshot, videoBandwidthEstimate, (i & 4) != 0 ? null : c115365bj);
    }
}
