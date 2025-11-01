package com.facebook.traffic.tasosvideobwe;

import com.facebook.exoplayer.bandwidthestimator.estimate.VideoBandwidthEstimate;
import com.facebook.secure.strictmodedi.StrictModeDI;
import com.facebook.traffic.nts.tasos.bwemanager.VideoEstimateSnapshot;
import kotlin.jvm.internal.DefaultConstructorMarker;
import p000X.AbstractC50863Ofy;
import p000X.C03R;
import p000X.C05A;
import p000X.C115365bj;
import p000X.C18N;
import p000X.C18O;
import p000X.C24750yX;
import p000X.InterfaceC164157lg;

/* loaded from: classes10.dex */
public final class TasosVideoBandwidthEstimateSimplified implements InterfaceC164157lg {
    public String bandwidthEstimateUid;
    public final VideoBandwidthEstimate clientBandwidthEstimate;
    public final C115365bj heroPlayerBandwidthSetting;
    public final boolean isOnWifi;
    public final boolean isPrefetch;
    public boolean isTrackingLoop;
    public final VideoEstimateSnapshot snapshot;
    public Long trackedClientEstimate;
    public Long trackedTasosEstimate;
    public final Long unscaledBwe;

    public /* synthetic */ TasosVideoBandwidthEstimateSimplified(VideoEstimateSnapshot videoEstimateSnapshot, VideoBandwidthEstimate videoBandwidthEstimate, C115365bj c115365bj, Long l, boolean z, boolean z2, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(videoEstimateSnapshot, videoBandwidthEstimate, (i & 4) != 0 ? null : c115365bj, (i & 8) != 0 ? null : l, (i & 16) != 0 ? false : z, (i & 32) != 0 ? false : z2);
    }

    private final long applyScaling(long j, int i) {
        int i2;
        int i3;
        C115365bj c115365bj = this.heroPlayerBandwidthSetting;
        if (c115365bj != null) {
            i2 = c115365bj.minBandwidthConfidencePctRationalGambler;
            i3 = c115365bj.maxBandwidthConfidencePctRationalGambler;
        } else {
            i2 = 50;
            i3 = 80;
        }
        C03R scaleFactors = getScaleFactors(j);
        double dA01 = AbstractC50863Ofy.A01(scaleFactors.first);
        double dA012 = AbstractC50863Ofy.A01(scaleFactors.second);
        if (i > i2) {
            if (i >= i3) {
                dA01 = dA012;
            } else {
                dA01 += (i - i2) * ((dA012 - dA01) / (i3 - i2));
            }
        }
        return (long) (j * dA01);
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x0020  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0011  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private final C03R getScaleFactors(long j) {
        Double dValueOf;
        double d;
        double d2;
        C115365bj c115365bj = this.heroPlayerBandwidthSetting;
        if (c115365bj != null) {
            long j2 = c115365bj.badNetworkQualityScaleFactorThresholdBps;
            if (j2 > 0) {
                boolean z = j < j2;
                boolean z2 = c115365bj.enableSSBweScaleFactorVodWifi;
                boolean z3 = this.isOnWifi;
                if (z2 && z3) {
                    d2 = c115365bj.ssBweMinScaleFactorVodWifi;
                } else {
                    d2 = c115365bj.unscaledBweMinScaleFactor;
                    if (!z2 || !z3) {
                        d = c115365bj.unscaledBweMaxScaleFactor;
                    }
                    if (z) {
                        d = c115365bj.badNetworkQualityHighConfScaleFactor;
                    }
                    dValueOf = Double.valueOf(d2);
                }
                d = c115365bj.ssBweMaxScaleFactorVodWifi;
                if (z) {
                }
                dValueOf = Double.valueOf(d2);
            }
        } else {
            dValueOf = Double.valueOf(0.8d);
            d = 0.5d;
        }
        return C18N.A17(dValueOf, Double.valueOf(d));
    }

    private final void logTasosBweEstimates(long j, Long l, int i, String str) {
        String string;
        C115365bj c115365bj = this.heroPlayerBandwidthSetting;
        if (c115365bj == null || !c115365bj.enableTasosClientBweAppLayerLogging) {
            return;
        }
        try {
            C03R c03rA17 = C18N.A17("clientEstimate", String.valueOf(j));
            if (l == null || (string = l.toString()) == null) {
                string = StrictModeDI.empty;
            }
            C03R c03rA172 = C18N.A17("tasosEstimate", string);
            C03R c03rA173 = C18N.A17("confidencePercentile", String.valueOf(i));
            String str2 = this.bandwidthEstimateUid;
            if (str2 == null) {
                str2 = StrictModeDI.empty;
            }
            C03R c03rA174 = C18N.A17("bandwidthEstimateUid", str2);
            if (str == null) {
                str = StrictModeDI.empty;
            }
            C24750yX.A0I(C05A.A0D(c03rA17, c03rA172, c03rA173, c03rA174, C18N.A17("hostName", str), C18N.A17("isPrefetch", String.valueOf(this.isPrefetch))), "TasosBweEstimates");
        } catch (Exception unused) {
        }
    }

    private final boolean shouldLogAndReset(int i) {
        C115365bj c115365bj = this.heroPlayerBandwidthSetting;
        return i == (c115365bj != null ? c115365bj.minBandwidthConfidencePctRationalGambler : 50) && this.isTrackingLoop;
    }

    private final boolean shouldStartTracking(int i) {
        C115365bj c115365bj = this.heroPlayerBandwidthSetting;
        return i == (c115365bj != null ? c115365bj.maxBandwidthConfidencePctRationalGambler : 80);
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x002a  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x0034  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x0054  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x0062  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x007f  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x0084 A[ADDED_TO_REGION] */
    @Override // p000X.InterfaceC164157lg
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public long getEstimatedBitrate(long j, int i, String str) {
        Long lValueOf;
        C115365bj c115365bj;
        C115365bj c115365bj2;
        VideoEstimateSnapshot videoEstimateSnapshot;
        long estimatedBitrate;
        Long l;
        long estimatedBitrate2 = this.clientBandwidthEstimate.getEstimatedBitrate(j, i, str);
        if (i >= 0) {
            C115365bj c115365bj3 = this.heroPlayerBandwidthSetting;
            if (c115365bj3 == null) {
                lValueOf = null;
                c115365bj = this.heroPlayerBandwidthSetting;
                if (c115365bj != null && c115365bj.enableTasosClientBweAppLayerLogging) {
                    if (shouldStartTracking(i)) {
                        if (this.isTrackingLoop) {
                            Long l2 = this.trackedClientEstimate;
                            long jLongValue = l2 != null ? l2.longValue() : estimatedBitrate2;
                            Long l3 = this.trackedTasosEstimate;
                            if (l3 == null) {
                                l3 = lValueOf;
                            }
                            logTasosBweEstimates(jLongValue, l3, i, str);
                        }
                        this.isTrackingLoop = true;
                        this.bandwidthEstimateUid = C18O.A0e();
                    }
                    if (this.isTrackingLoop) {
                        this.trackedClientEstimate = Long.valueOf(estimatedBitrate2);
                        this.trackedTasosEstimate = lValueOf;
                    }
                    if (shouldLogAndReset(i)) {
                        Long l4 = this.trackedClientEstimate;
                        long jLongValue2 = l4 != null ? l4.longValue() : estimatedBitrate2;
                        Long l5 = this.trackedTasosEstimate;
                        if (l5 == null) {
                            l5 = lValueOf;
                        }
                        logTasosBweEstimates(jLongValue2, l5, i, str);
                        this.isTrackingLoop = false;
                        this.trackedClientEstimate = null;
                        this.trackedTasosEstimate = null;
                        this.bandwidthEstimateUid = null;
                    }
                }
                c115365bj2 = this.heroPlayerBandwidthSetting;
                if ((c115365bj2 == null || !c115365bj2.useClientEstimate) && lValueOf != null) {
                }
            } else {
                if (!c115365bj3.useUnscaledBweApiFromTasos || (l = this.unscaledBwe) == null) {
                    if (c115365bj3.enableTasosBweComputation && (videoEstimateSnapshot = this.snapshot) != null) {
                        estimatedBitrate = videoEstimateSnapshot.getEstimatedBitrate(j, C18N.A0l(i));
                    }
                    lValueOf = null;
                    c115365bj = this.heroPlayerBandwidthSetting;
                    if (c115365bj != null) {
                        if (shouldStartTracking(i)) {
                        }
                        if (this.isTrackingLoop) {
                        }
                        if (shouldLogAndReset(i)) {
                        }
                    }
                    c115365bj2 = this.heroPlayerBandwidthSetting;
                    return c115365bj2 == null ? lValueOf.longValue() : lValueOf.longValue();
                }
                estimatedBitrate = applyScaling(l.longValue(), i);
                lValueOf = Long.valueOf(estimatedBitrate);
                c115365bj = this.heroPlayerBandwidthSetting;
                if (c115365bj != null) {
                }
                c115365bj2 = this.heroPlayerBandwidthSetting;
                if (c115365bj2 == null) {
                }
            }
        }
        return estimatedBitrate2;
    }

    @Override // p000X.InterfaceC164157lg
    public long getEstimatedRequestTTFBMs(int i, String str) {
        return this.clientBandwidthEstimate.getEstimatedRequestTTFBMs(i, str);
    }

    public long getEstimatedRequestTTLBMs(long j, int i, String str) {
        return this.clientBandwidthEstimate.getEstimatedRequestTTLBMs(j, i, str);
    }

    @Override // p000X.InterfaceC164157lg
    public long getEstimatedThroughput(int i, String str) {
        return this.clientBandwidthEstimate.getEstimatedThroughput(i, str);
    }

    public TasosVideoBandwidthEstimateSimplified(VideoEstimateSnapshot videoEstimateSnapshot, VideoBandwidthEstimate videoBandwidthEstimate, C115365bj c115365bj, Long l, boolean z, boolean z2) {
        C24750yX.A0G(videoBandwidthEstimate, 2);
        this.snapshot = videoEstimateSnapshot;
        this.clientBandwidthEstimate = videoBandwidthEstimate;
        this.heroPlayerBandwidthSetting = c115365bj;
        this.unscaledBwe = l;
        this.isOnWifi = z;
        this.isPrefetch = z2;
    }
}
