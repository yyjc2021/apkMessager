package p000X;

import android.util.ArrayMap;
import com.facebook.quicklog.LightweightQuickPerformanceLogger;
import java.util.Map;
import java.util.concurrent.TimeUnit;

/* loaded from: classes9.dex */
public final class OFC implements Runnable {
    public static final String __redex_internal_original_name = "VideoPrefetchFb4aMarkerStateHelper$enqueueMarkerStart$1";
    public final /* synthetic */ int A00;
    public final /* synthetic */ long A01;
    public final /* synthetic */ C139446fu A02;
    public final /* synthetic */ String A03;

    public OFC(C139446fu c139446fu, String str, int i, long j) {
        this.A02 = c139446fu;
        this.A00 = i;
        this.A01 = j;
        this.A03 = str;
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x008b A[Catch: all -> 0x00c4, TryCatch #1 {all -> 0x00c4, blocks: (B:3:0x0010, B:6:0x0019, B:8:0x0025, B:11:0x0031, B:13:0x0039, B:18:0x0063, B:20:0x0073, B:22:0x007b, B:24:0x0084, B:25:0x008a, B:26:0x008b, B:28:0x0091, B:30:0x0099, B:32:0x00a1, B:34:0x00a9, B:35:0x00ad, B:14:0x0050, B:17:0x0058), top: B:46:0x0010, inners: #0 }] */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() {
        int i;
        ArrayMap arrayMap;
        Integer num;
        int i2;
        ArrayMap arrayMap2;
        C139446fu c139446fu = this.A02;
        int i3 = this.A00;
        long j = this.A01;
        String str = this.A03;
        C02M.A05("VideoPrefetchFb4aMarkerStateHelper.markerStartInternal", 86206129);
        try {
            if (c139446fu.A05) {
                Map map = c139446fu.A02;
                Integer numValueOf = Integer.valueOf(i3);
                if (map.get(numValueOf) == null) {
                    map.put(numValueOf, new ArrayMap());
                }
                if (i3 != -1) {
                    Map map2 = c139446fu.A03;
                    if (map2.containsKey(numValueOf)) {
                        if (str.length() != 0 && (arrayMap = (ArrayMap) map.get(numValueOf)) != null) {
                            ArrayMap arrayMap3 = (ArrayMap) map.get(numValueOf);
                            arrayMap.put(str, Integer.valueOf(((arrayMap3 == null || (num = (Integer) arrayMap3.get(str)) == null) ? 0 : num.intValue()) + 1));
                        }
                        i = -659053423;
                    } else {
                        LightweightQuickPerformanceLogger lightweightQuickPerformanceLogger = c139446fu.A01;
                        TimeUnit timeUnit = TimeUnit.MILLISECONDS;
                        lightweightQuickPerformanceLogger.markerStart(1906462, i3, j, timeUnit);
                        OCO oco = new OCO(c139446fu, i3);
                        C02M.A05("VideoPrefetchFb4aMarkerStateHelper.enqueueDelayed", -429153484);
                        try {
                            if (c139446fu.A05) {
                                c139446fu.A04.schedule(oco, 60000L, timeUnit);
                                i2 = -1560361373;
                            } else {
                                i2 = -1999308622;
                            }
                            C02M.A00(i2);
                            map2.put(numValueOf, AnonymousClass001.A0x());
                            if (str.length() != 0 && (arrayMap2 = (ArrayMap) map.get(numValueOf)) != null) {
                                arrayMap2.put(str, 1);
                            }
                            i = 1874213387;
                        } catch (Throwable th) {
                            C02M.A00(-1597526755);
                            throw th;
                        }
                    }
                }
            } else {
                i = -110026500;
            }
            C02M.A00(i);
        } catch (Throwable th2) {
            C02M.A00(1176078813);
            throw th2;
        }
    }
}
