package p000X;

import com.facebook.quicklog.QuickPerformanceLogger;

/* renamed from: X.861, reason: invalid class name */
/* loaded from: classes5.dex */
public abstract class AnonymousClass861 {
    public static final C273418w A00 = C273518x.A00(16494);

    public static final void A00(String str, String str2) {
        ((QuickPerformanceLogger) A00.A00.get()).markerPoint(5512460, str.hashCode(), str2);
    }

    public static final void A01(String str, boolean z) {
        C0M4 c0m4 = A00.A00;
        QuickPerformanceLogger quickPerformanceLogger = (QuickPerformanceLogger) c0m4.get();
        int iHashCode = str.hashCode();
        quickPerformanceLogger.markerStart(5512460, iHashCode);
        ((QuickPerformanceLogger) c0m4.get()).markerAnnotate(5512460, iHashCode, "is_self_sent", z);
        ((QuickPerformanceLogger) c0m4.get()).markerAnnotate(5512460, iHashCode, "messageId", str);
    }
}
