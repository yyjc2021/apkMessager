package com.facebook.traffic.monitor.impl;

import android.util.LruCache;
import com.facebook.traffic.monitor.api.ITrafficTransportMonitor;
import com.google.common.base.Preconditions;
import java.util.UUID;
import p000X.AbstractC066106z;

/* loaded from: classes10.dex */
public class SimpleTrafficTransportMonitor implements ITrafficTransportMonitor {
    public static final int INSTANCE_KEY_CACHE_SIZE = 1000;
    public static final int MARKER_ID_CACHE_SIZE = 100;
    public static SimpleTrafficTransportMonitor instance;
    public final int instanceKeyCacheSize;
    public final LruCache qplMarkerUuids;

    public SimpleTrafficTransportMonitor(int i, int i2) {
        this.qplMarkerUuids = new LruCache(i);
        this.instanceKeyCacheSize = i2;
    }

    public static synchronized SimpleTrafficTransportMonitor getInstance() {
        SimpleTrafficTransportMonitor simpleTrafficTransportMonitor;
        simpleTrafficTransportMonitor = instance;
        if (simpleTrafficTransportMonitor == null) {
            simpleTrafficTransportMonitor = new SimpleTrafficTransportMonitor();
            instance = simpleTrafficTransportMonitor;
        }
        return simpleTrafficTransportMonitor;
    }

    @Override // com.facebook.traffic.monitor.api.ITrafficTransportMonitor
    public synchronized UUID getMarkerInstanceUuid(int i, int i2) {
        LruCache lruCache = this.qplMarkerUuids;
        Integer numValueOf = Integer.valueOf(i);
        if (lruCache.get(numValueOf) == null) {
            return null;
        }
        return (UUID) ((LruCache) this.qplMarkerUuids.get(numValueOf)).get(Integer.valueOf(i2));
    }

    @Override // com.facebook.traffic.monitor.api.ITrafficTransportMonitor
    public synchronized UUID getOrGenerateQplMarker(int i, int i2) {
        UUID markerInstanceUuid;
        markerInstanceUuid = getMarkerInstanceUuid(i, i2);
        if (markerInstanceUuid == null) {
            markerInstanceUuid = registerQplMarkerInstance(i, i2);
        }
        return markerInstanceUuid;
    }

    @Override // com.facebook.traffic.monitor.api.ITrafficTransportMonitor
    public synchronized UUID registerQplMarkerInstance(int i, int i2) {
        UUID uuidA00;
        LruCache lruCache = this.qplMarkerUuids;
        Integer numValueOf = Integer.valueOf(i);
        if (lruCache.get(numValueOf) == null) {
            this.qplMarkerUuids.put(numValueOf, new LruCache(this.instanceKeyCacheSize));
        }
        uuidA00 = AbstractC066106z.A00();
        LruCache lruCache2 = (LruCache) this.qplMarkerUuids.get(numValueOf);
        Preconditions.checkNotNull(lruCache2);
        lruCache2.put(Integer.valueOf(i2), uuidA00);
        return uuidA00;
    }

    public SimpleTrafficTransportMonitor() {
        this(100, INSTANCE_KEY_CACHE_SIZE);
    }
}
