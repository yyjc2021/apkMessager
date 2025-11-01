package p000X;

import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.traffic.monitor.impl.SimpleTrafficTransportMonitor;

/* renamed from: X.5QO, reason: invalid class name */
/* loaded from: classes4.dex */
public abstract class C5QO {
    public static Integer A00(ThreadKey threadKey) {
        int i;
        Integer numValueOf = Integer.valueOf(SimpleTrafficTransportMonitor.INSTANCE_KEY_CACHE_SIZE);
        if (threadKey == null) {
            return numValueOf;
        }
        if (!threadKey.A1W()) {
            switch (threadKey.A06.ordinal()) {
                case 0:
                    i = 1001;
                    break;
                case 1:
                    i = 1002;
                    break;
                case 2:
                    i = 1006;
                    break;
                case 3:
                    i = 1008;
                    break;
                case 4:
                    i = 1024;
                    break;
                case 5:
                    i = 1003;
                    break;
                case 6:
                    i = 1023;
                    break;
                case 7:
                    i = 1025;
                    break;
                case 8:
                case 10:
                case 11:
                case 14:
                case 15:
                case 17:
                case 18:
                case 19:
                case 20:
                case 21:
                case 22:
                default:
                    return numValueOf;
                case 9:
                    i = 1013;
                    break;
                case 12:
                    i = 1015;
                    break;
                case 13:
                    i = 1016;
                    break;
                case 16:
                    i = 1018;
                    break;
                case 23:
                    i = 1005;
                    break;
            }
        } else {
            i = 1026;
        }
        return Integer.valueOf(i);
    }
}
