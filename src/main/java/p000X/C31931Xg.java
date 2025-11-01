package p000X;

import com.facebook.quicklog.QuickPerformanceLogger;
import dalvik.annotation.optimization.NeverInline;

/* renamed from: X.1Xg */
/* loaded from: classes2.dex */
public final class C31931Xg {
    public final C273418w A02 = C273518x.A00(16494);
    public final C273418w A01 = C273518x.A00(16604);
    public final C273418w A00 = C273518x.A00(83206);

    @NeverInline
    public static final QuickPerformanceLogger A00(C31931Xg c31931Xg) {
        return (QuickPerformanceLogger) c31931Xg.A02.A00.get();
    }

    @NeverInline
    public final void A01(String str, int i) {
        if (A00(this).isMarkerOn(91361775)) {
            A00(this).markerPoint(91361775, str, String.valueOf(i));
        }
    }

    public final void A02(String str, int i, int i2) {
        if (A00(this).isMarkerOn(91361775)) {
            A00(this).markerAnnotate(91361775, "data_type", str);
            A00(this).markerAnnotate(91361775, "item_count", i);
            A00(this).markerAnnotate(91361775, "notes_count", i2);
            A00(this).markerEnd(91361775, (short) 2);
        }
    }
}
