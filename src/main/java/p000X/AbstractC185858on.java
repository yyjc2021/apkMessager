package p000X;

import android.net.ConnectivityManager;
import java.util.HashMap;
import org.webrtc.NetworkMonitorAutoDetect;

/* renamed from: X.8on, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public abstract class AbstractC185858on {
    public static ConnectivityManager A00;
    public static HashMap A01 = new HashMap();

    public static final void A00(boolean z) {
        int i = z ? 1 : -1;
        HashMap map = A01;
        Object obj = map.get(NetworkMonitorAutoDetect.TAG);
        if (obj == null) {
            obj = 0;
        }
        map.put(NetworkMonitorAutoDetect.TAG, Integer.valueOf(((Number) obj).intValue() + i));
    }
}
