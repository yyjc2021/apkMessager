package p000X;

import android.util.SparseBooleanArray;
import com.facebook.quicklog.QuickPerformanceLogger;

/* renamed from: X.6IA */
/* loaded from: classes4.dex */
public final class C6IA {
    public final C273418w A01 = C273518x.A00(16494);
    public final SparseBooleanArray A00 = new SparseBooleanArray();

    public static final void A00(C6IA c6ia, int i) {
        C0M4 c0m4 = c6ia.A01.A00;
        if (((QuickPerformanceLogger) c0m4.get()).isMarkerOn(1900570, i)) {
            SparseBooleanArray sparseBooleanArray = c6ia.A00;
            synchronized (sparseBooleanArray) {
                if (!sparseBooleanArray.get(i)) {
                    sparseBooleanArray.put(i, true);
                    ((QuickPerformanceLogger) c0m4.get()).markerPoint(1900570, i, "TIME_TO_START");
                }
            }
        }
    }

    public final void A01(int i) {
        C0M4 c0m4 = this.A01.A00;
        if (((QuickPerformanceLogger) c0m4.get()).isMarkerOn(1900570, i)) {
            return;
        }
        ((QuickPerformanceLogger) c0m4.get()).markerStart(1900570, i);
    }
}
