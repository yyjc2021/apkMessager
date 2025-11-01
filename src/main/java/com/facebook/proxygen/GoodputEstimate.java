package com.facebook.proxygen;

import com.facebook.traffic.knob.InbandTelemetryBweEstimate;
import p000X.AnonymousClass001;

/* loaded from: classes5.dex */
public class GoodputEstimate {
    public final long achievableBps;
    public final long cdfMsSinceLastUpdated;
    public final long cdfSamplesSinceInit;
    public final String cdfSrc;
    public final long ctmNumKnobFrameErrors;
    public final long ctmNumKnobFramesReceived;
    public final long ctmNumSocketObserversAttached;
    public boolean isMaximumAchievableBps;
    public final Long minRttUs;

    public GoodputEstimate(long j, boolean z, Long l, String str, long j2, long j3, long j4, long j5, long j6) {
        this.achievableBps = j;
        this.isMaximumAchievableBps = z;
        this.minRttUs = l;
        this.cdfSrc = str;
        this.cdfMsSinceLastUpdated = j2;
        this.cdfSamplesSinceInit = j3;
        this.ctmNumKnobFramesReceived = j4;
        this.ctmNumKnobFrameErrors = j5;
        this.ctmNumSocketObserversAttached = j6;
    }

    public long getAchievableBps() {
        return this.achievableBps;
    }

    public long getCdfMsSinceLastUpdated() {
        return this.cdfMsSinceLastUpdated;
    }

    public long getCdfSamplesSinceInit() {
        return this.cdfSamplesSinceInit;
    }

    public String getCdfSrc() {
        return this.cdfSrc;
    }

    public long getCtmNumKnobFrameErrors() {
        return this.ctmNumKnobFrameErrors;
    }

    public long getCtmNumKnobFramesReceived() {
        return this.ctmNumKnobFramesReceived;
    }

    public long getCtmNumSocketObserversAttached() {
        return this.ctmNumSocketObserversAttached;
    }

    public String getDebugString(boolean z) {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        if (z) {
            sbA0k.append("achievableBps=");
            sbA0k.append(this.achievableBps);
            sbA0k.append(",isMaximumAchievableBps=");
            sbA0k.append(this.isMaximumAchievableBps ? 1 : 0);
            sbA0k.append(",minRttUs=");
            Long l = this.minRttUs;
            sbA0k.append(l == null ? -1L : l.longValue());
            sbA0k.append(InbandTelemetryBweEstimate.COMPACT_DEBUG_STR_DELIMITER_LEVEL_1);
        }
        sbA0k.append("cdfSrc=");
        sbA0k.append(this.cdfSrc);
        sbA0k.append(",cdfMsSinceLastUpdated=");
        sbA0k.append(this.cdfMsSinceLastUpdated);
        sbA0k.append(",cdfSamplesSinceInit=");
        sbA0k.append(this.cdfSamplesSinceInit);
        sbA0k.append(",ctmNumKnobFramesReceived=");
        sbA0k.append(this.ctmNumKnobFramesReceived);
        sbA0k.append(",ctmNumKnobFrameErrors=");
        sbA0k.append(this.ctmNumKnobFrameErrors);
        sbA0k.append(",ctmNumSocketObserversAttached=");
        sbA0k.append(this.ctmNumSocketObserversAttached);
        return sbA0k.toString();
    }

    public Long getMinRttUs() {
        return this.minRttUs;
    }

    public String getMiniDebugString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("s=");
        sbA0k.append(this.cdfSrc);
        sbA0k.append(",mrttus=");
        Long l = this.minRttUs;
        sbA0k.append(l == null ? -1L : l.longValue());
        sbA0k.append(",mslu=");
        sbA0k.append(this.cdfMsSinceLastUpdated);
        sbA0k.append(",ssi=");
        sbA0k.append(this.cdfSamplesSinceInit);
        sbA0k.append(",nkfr=");
        sbA0k.append(this.ctmNumKnobFramesReceived);
        sbA0k.append(",nkfe=");
        sbA0k.append(this.ctmNumKnobFrameErrors);
        sbA0k.append(",nsoa=");
        sbA0k.append(this.ctmNumSocketObserversAttached);
        return sbA0k.toString();
    }

    public boolean isMaximumAchievableBps() {
        return this.isMaximumAchievableBps;
    }

    public String getDebugString() {
        return getDebugString(false);
    }
}
