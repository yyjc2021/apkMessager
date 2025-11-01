package com.facebook.traffic.monitor.impl;

import com.facebook.traffic.monitor.api.ITrafficTransportMonitor;
import dalvik.annotation.optimization.NeverInline;
import java.util.UUID;
import p000X.C45U;

/* loaded from: classes10.dex */
public class TrafficTransportMonitor implements ITrafficTransportMonitor {
    public final ITrafficTransportMonitor delegate = SimpleTrafficTransportMonitor.getInstance();

    @NeverInline
    public TrafficTransportMonitor() {
    }

    /* renamed from: _UL__ULSEP_com_facebook_traffic_monitor_impl_TrafficTransportMonitor_ULSEP_FACTORY_METHOD */
    public static final TrafficTransportMonitor m358xbb9d32aa(int i, C45U c45u, Object obj) {
        return new TrafficTransportMonitor();
    }

    @Override // com.facebook.traffic.monitor.api.ITrafficTransportMonitor
    public UUID getMarkerInstanceUuid(int i, int i2) {
        return this.delegate.getMarkerInstanceUuid(i, i2);
    }

    @Override // com.facebook.traffic.monitor.api.ITrafficTransportMonitor
    public UUID getOrGenerateQplMarker(int i, int i2) {
        return this.delegate.getOrGenerateQplMarker(i, i2);
    }

    @Override // com.facebook.traffic.monitor.api.ITrafficTransportMonitor
    public UUID registerQplMarkerInstance(int i, int i2) {
        return this.delegate.registerQplMarkerInstance(i, i2);
    }
}
