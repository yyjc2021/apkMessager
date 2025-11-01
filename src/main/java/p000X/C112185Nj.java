package p000X;

import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.quicklog.QuickPerformanceLogger;

/* renamed from: X.5Nj */
/* loaded from: classes4.dex */
public final class C112185Nj {
    public final C273418w A00 = C273518x.A00(16494);

    public int A00(ThreadKey threadKey) {
        C2M9 c2m9 = threadKey.A06;
        if (c2m9 == null) {
            return 0;
        }
        int iOrdinal = c2m9.ordinal();
        if (iOrdinal == 3 || iOrdinal == 9) {
            return 344075179;
        }
        return (iOrdinal == 0 || iOrdinal == 1) ? 937177503 : 0;
    }

    public void A01(int i, int i2, String str) {
        if (i != 0) {
            C0M4 c0m4 = this.A00.A00;
            if (((QuickPerformanceLogger) c0m4.get()).isMarkerOn(i, i2)) {
                ((QuickPerformanceLogger) c0m4.get()).markerPoint(i, i2, str);
            }
        }
    }

    public final void A02(ThreadKey threadKey, String str, int i) {
        C0M4 c0m4 = this.A00.A00;
        QuickPerformanceLogger quickPerformanceLogger = (QuickPerformanceLogger) c0m4.get();
        int iA00 = A00(threadKey);
        if (quickPerformanceLogger.isMarkerOn(iA00, i)) {
            ((QuickPerformanceLogger) c0m4.get()).markerPoint(iA00, i, str);
        }
    }
}
