package p000X;

import com.facebook.quicklog.QuickPerformanceLogger;
import com.facebook.video.common.playerorigin.PlayerOrigin;
import java.util.Iterator;
import java.util.Map;

/* renamed from: X.8vP */
/* loaded from: classes5.dex */
public final class C188988vP {
    public final C273418w A00 = AbstractC165607oQ.A0L();

    public final void A00(PlayerOrigin playerOrigin, String str, Map map, int i) {
        C02M.A05("FbGrootTransitionPerfLogger.startTransitionMarker", -847169685);
        try {
            C0M4 c0m4 = this.A00.A00;
            QuickPerformanceLogger quickPerformanceLoggerA0W = C18N.A0W(c0m4);
            int length = str.length();
            if (!quickPerformanceLoggerA0W.isMarkerOn(i, length == 0 ? 0 : str.hashCode())) {
                C18N.A0W(c0m4).markerStart(i, length == 0 ? 0 : str.hashCode());
            }
            Iterator itA12 = AnonymousClass001.A12(map);
            while (itA12.hasNext()) {
                Map.Entry entryA13 = AnonymousClass001.A13(itA12);
                C18N.A0W(c0m4).markerAnnotate(i, length == 0 ? 0 : str.hashCode(), AnonymousClass001.A0j(entryA13), AnonymousClass001.A0i(entryA13));
            }
            if (!map.containsKey("upstreamPlayerSource")) {
                C18N.A0W(c0m4).markerAnnotate(i, length == 0 ? 0 : str.hashCode(), "upstreamPlayerSource", playerOrigin.A00);
            }
            C02M.A00(-1413377814);
        } catch (Throwable th) {
            C02M.A00(1879090623);
            throw th;
        }
    }
}
