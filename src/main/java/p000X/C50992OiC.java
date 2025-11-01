package p000X;

import com.facebook.quicklog.QuickPerformanceLogger;

/* renamed from: X.OiC, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C50992OiC {
    public final QuickPerformanceLogger A00;

    public C50992OiC(QuickPerformanceLogger quickPerformanceLogger) {
        this.A00 = quickPerformanceLogger;
    }

    public void A00(int i, String str, String str2) {
        C24750yX.A0J(str, str2);
        QuickPerformanceLogger quickPerformanceLogger = this.A00;
        if (quickPerformanceLogger != null) {
            quickPerformanceLogger.markerAnnotate(409476402, i, str, str2);
        }
    }
}
