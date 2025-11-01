package p000X;

import com.facebook.quicklog.QuickPerformanceLogger;

/* renamed from: X.80r, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C1719180r {
    public QuickPerformanceLogger A00;

    public final void A00(String str, int i, String str2) {
        C24750yX.A0G(str, 0);
        if (str2 != null) {
            this.A00.markerAnnotate(192480909, i, "fail_stacktrace", str2);
        }
        QuickPerformanceLogger quickPerformanceLogger = this.A00;
        quickPerformanceLogger.markerAnnotate(192480909, i, "fail_reason", str);
        quickPerformanceLogger.markerEnd(192480909, i, (short) 3);
    }
}
