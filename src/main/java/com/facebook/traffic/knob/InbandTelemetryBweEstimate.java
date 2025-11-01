package com.facebook.traffic.knob;

import com.google.common.base.Joiner;
import com.google.common.base.Preconditions;
import com.google.common.base.Predicates;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import p000X.AbstractC10760Rg;
import p000X.AbstractC93734aB;
import p000X.AnonymousClass001;
import p000X.AnonymousClass002;
import p000X.AnonymousClass272;
import p000X.C18N;
import p000X.C18P;
import redex.C$StoreFenceHelper;

/* loaded from: classes4.dex */
public final class InbandTelemetryBweEstimate {
    public static final String COMPACT_DEBUG_STR_DELIMITER_LEVEL_1 = ",";
    public static final String HTTP_HEADER_INBAND_ESTIMATE_PREFIX = "inbandbwe-estimate";
    public static final String KEY_VALUE_SEPARATOR = "=";
    public static final int PRIME = 31;
    public final List alternateEstimates;
    public final Map debugInfo;
    public final long httpBytesMultiplexed;
    public final long httpDelaysMs;
    public final String httpLastRequestAppMarker;
    public final String httpRequestTypeId;
    public final long transportDelaysMs;
    public final Map transportGfrKbps;

    public final class Builder {
        public Map transportGfrKbps = new HashMap();
        public long transportDelaysMs = -1;
        public long httpBytesMultiplexed = -1;
        public long httpDelaysMs = -1;
        public String httpRequestTypeId = "";
        public String httpLastRequestAppMarker = "";
        public Map debugInfo = new HashMap();
        public List alternateEstimates = new ArrayList();

        public Builder alternateEstimates(List list) {
            this.alternateEstimates = list;
            return this;
        }

        public InbandTelemetryBweEstimate build() {
            return new InbandTelemetryBweEstimate(this);
        }

        public Builder debugInfo(Map map) {
            this.debugInfo = map;
            return this;
        }

        public Builder httpBytesMultiplexed(long j) {
            this.httpBytesMultiplexed = j;
            return this;
        }

        public Builder httpDelaysMs(long j) {
            this.httpDelaysMs = j;
            return this;
        }

        public Builder httpLastRequestAppMarker(String str) {
            this.httpLastRequestAppMarker = str;
            return this;
        }

        public Builder httpRequestTypeId(String str) {
            this.httpRequestTypeId = str;
            return this;
        }

        public Builder transportDelaysMs(long j) {
            this.transportDelaysMs = j;
            return this;
        }

        public Builder transportGfrKbps(Map map) {
            this.transportGfrKbps = map;
            return this;
        }
    }

    public InbandTelemetryBweEstimate(Builder builder) {
        this.transportGfrKbps = builder.transportGfrKbps;
        this.transportDelaysMs = builder.transportDelaysMs;
        this.httpBytesMultiplexed = builder.httpBytesMultiplexed;
        this.httpDelaysMs = builder.httpDelaysMs;
        this.httpRequestTypeId = builder.httpRequestTypeId;
        this.httpLastRequestAppMarker = builder.httpLastRequestAppMarker;
        this.debugInfo = builder.debugInfo;
        this.alternateEstimates = builder.alternateEstimates;
    }

    public boolean equals(Object obj) {
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        InbandTelemetryBweEstimate inbandTelemetryBweEstimate = (InbandTelemetryBweEstimate) obj;
        return this.transportGfrKbps.equals(inbandTelemetryBweEstimate.transportGfrKbps) && this.transportDelaysMs == inbandTelemetryBweEstimate.transportDelaysMs && this.httpBytesMultiplexed == inbandTelemetryBweEstimate.httpBytesMultiplexed && this.httpDelaysMs == inbandTelemetryBweEstimate.httpDelaysMs && this.httpRequestTypeId.equals(inbandTelemetryBweEstimate.httpRequestTypeId) && this.httpLastRequestAppMarker.equals(inbandTelemetryBweEstimate.httpLastRequestAppMarker) && this.debugInfo.equals(inbandTelemetryBweEstimate.debugInfo) && this.alternateEstimates.equals(inbandTelemetryBweEstimate.alternateEstimates);
    }

    public List getAlternateEstimates() {
        return this.alternateEstimates;
    }

    public long getBandwidthBps(double d) {
        Number numberA0m = C18N.A0m(Double.valueOf(d), this.transportGfrKbps);
        if (numberA0m == null) {
            return -1L;
        }
        return numberA0m.longValue() * 1000;
    }

    public Map getDebugInfo() {
        return this.debugInfo;
    }

    public String getDebugStr(DebugStrOptions debugStrOptions) {
        Map mapA01;
        Joiner joiner = new Joiner(COMPACT_DEBUG_STR_DELIMITER_LEVEL_1);
        Joiner.MapJoiner mapJoiner = new Joiner.MapJoiner();
        mapJoiner.joiner = joiner;
        mapJoiner.keyValueSeparator = KEY_VALUE_SEPARATOR;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        if (debugStrOptions.allowListByFieldId.size() > 0) {
            Map map = this.debugInfo;
            Set set = debugStrOptions.allowListByFieldId;
            Predicates.InPredicate inPredicate = new Predicates.InPredicate();
            Preconditions.checkNotNull(set);
            inPredicate.target = set;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            mapA01 = AnonymousClass272.A01(inPredicate, map);
        } else {
            mapA01 = this.debugInfo;
        }
        Iterator itA12 = AnonymousClass001.A12(mapA01);
        StringBuilder sbA0k = AnonymousClass001.A0k();
        mapJoiner.appendTo(sbA0k, itA12);
        return sbA0k.toString();
    }

    public long getHttpBytesMultiplexed() {
        return this.httpBytesMultiplexed;
    }

    public long getHttpDelaysMs() {
        return this.httpDelaysMs;
    }

    public Map getHttpHeaders(HttpHeaderOptions httpHeaderOptions) {
        HashMap mapA0w = AnonymousClass001.A0w();
        Set set = httpHeaderOptions.allowListByFieldId;
        DebugStrOptions debugStrOptions = new DebugStrOptions();
        debugStrOptions.allowListByFieldId = set;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        mapA0w.put(AbstractC10760Rg.A0Z(httpHeaderOptions.prependStr, HTTP_HEADER_INBAND_ESTIMATE_PREFIX), getDebugStr(debugStrOptions));
        return mapA0w;
    }

    public String getHttpLastRequestAppMarker() {
        return this.httpLastRequestAppMarker;
    }

    public String getHttpRequestIdType() {
        return this.httpRequestTypeId;
    }

    public long getTransportDelaysMs() {
        return this.transportDelaysMs;
    }

    public Map getTransportGfrKbps() {
        return this.transportGfrKbps;
    }

    public long getTtfbMs() {
        long j = this.httpDelaysMs;
        if (j <= 0) {
            j = 0;
        }
        long j2 = this.transportDelaysMs;
        return j2 > 0 ? j + j2 : j;
    }

    public int hashCode() {
        return ((((((AnonymousClass002.A03(Long.valueOf(this.httpDelaysMs), AnonymousClass002.A03(Long.valueOf(this.httpBytesMultiplexed), AnonymousClass002.A03(Long.valueOf(this.transportDelaysMs), (this.transportGfrKbps.hashCode() + 31) * 31))) + C18P.A05(this.httpRequestTypeId)) * 31) + AbstractC93734aB.A04(this.httpLastRequestAppMarker)) * 31) + this.debugInfo.hashCode()) * 31) + this.alternateEstimates.hashCode();
    }
}
