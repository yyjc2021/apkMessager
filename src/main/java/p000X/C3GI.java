package p000X;

import com.facebook.distribgw.client.DGWConnectSchedulerConfig;
import com.facebook.traffic.monitor.impl.SimpleTrafficTransportMonitor;
import com.mapbox.mapboxsdk.constants.MapboxConstants;

/* renamed from: X.3GI, reason: invalid class name */
/* loaded from: classes2.dex */
public final class C3GI {
    public DGWConnectSchedulerConfig A00 = new DGWConnectSchedulerConfig(2, 200, 100, 100, 500, SimpleTrafficTransportMonitor.INSTANCE_KEY_CACHE_SIZE, MapboxConstants.ANIMATION_DURATION, 40000, true, 0);
}
