package p000X;

import com.facebook.traffic.monitor.impl.SimpleTrafficTransportMonitor;
import com.mapbox.mapboxsdk.constants.MapboxConstants;

/* loaded from: classes8.dex */
public abstract class JCN {
    public static int A00(Integer num) {
        switch (num.intValue()) {
            case 1:
            case 2:
                return 100;
            case 3:
            case 6:
                return 200;
            case 4:
                return MapboxConstants.ANIMATION_DURATION_SHORT;
            case 5:
                return 280;
            case 7:
                return 400;
            case 8:
            case 10:
                return 350;
            case 9:
                return 500;
            case 11:
            case 12:
                return SimpleTrafficTransportMonitor.INSTANCE_KEY_CACHE_SIZE;
            default:
                return 0;
        }
    }
}
