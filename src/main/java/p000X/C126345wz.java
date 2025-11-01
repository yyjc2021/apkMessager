package p000X;

import com.facebook.quicklog.QuickPerformanceLogger;

/* renamed from: X.5wz, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C126345wz {
    public final C126115wb A00;

    public C126345wz(C126115wb c126115wb) {
        this.A00 = c126115wb;
    }

    public final void A00(String str) {
        this.A00.A02(str);
    }

    public final void A01(String str) {
        C126115wb c126115wb = this.A00;
        QuickPerformanceLogger quickPerformanceLoggerA00 = C126115wb.A00(c126115wb);
        int i = c126115wb.A00;
        if (quickPerformanceLoggerA00.isMarkerOn(3488631, i)) {
            C126115wb.A00(c126115wb).markerPoint(3488631, i, "fetch_thread_image_end", str);
        }
    }

    public final void A02(String str, String str2) {
        C126115wb c126115wb = this.A00;
        QuickPerformanceLogger quickPerformanceLoggerA00 = C126115wb.A00(c126115wb);
        int i = c126115wb.A00;
        if (quickPerformanceLoggerA00.isMarkerOn(3488631, i)) {
            C126115wb.A00(c126115wb).markerPoint(3488631, i, str, str2);
        }
        c126115wb.A06((short) 216);
    }
}
