package p000X;

import android.os.SystemClock;
import android.util.LruCache;
import android.util.Pair;
import com.facebook.traffic.monitor.impl.SimpleTrafficTransportMonitor;

/* renamed from: X.AQy */
/* loaded from: classes5.dex */
public final class RunnableC21548AQy implements Runnable {
    public static final String __redex_internal_original_name = "PlaybackMLController$runnable$1";
    public final /* synthetic */ A4a A00;

    public RunnableC21548AQy(A4a a4a) {
        this.A00 = a4a;
    }

    @Override // java.lang.Runnable
    public final void run() {
        Pair pair;
        A4a a4a = this.A00;
        if (A4a.A0E) {
            LruCache lruCache = a4a.A06;
            int iA07 = a4a.A00;
            String str = a4a.A05;
            if (str != null && (pair = (Pair) lruCache.get(str)) != null && AnonymousClass001.A07(pair.second) < 0) {
                long jElapsedRealtime = SystemClock.elapsedRealtime();
                Object obj = pair.first;
                C24750yX.A0B(obj);
                iA07 += (int) (jElapsedRealtime - AnonymousClass001.A07(obj));
            }
            int i = A4a.A0C * SimpleTrafficTransportMonitor.INSTANCE_KEY_CACHE_SIZE;
            if (iA07 < i) {
                A4a.A00(a4a, i);
            } else if (a4a.A0B != -1) {
                throw AnonymousClass001.A0O();
            }
        }
    }
}
