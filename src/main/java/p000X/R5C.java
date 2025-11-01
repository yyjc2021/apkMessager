package p000X;

import com.facebook.quicklog.QuickPerformanceLogger;
import java.util.concurrent.TimeUnit;

/* loaded from: classes10.dex */
public final class R5C implements InterfaceC164947n1 {
    public QuickPerformanceLogger A00;

    @Override // p000X.InterfaceC164947n1
    public long currentMonotonicTimestampNanos() {
        QuickPerformanceLogger quickPerformanceLogger = this.A00;
        if (quickPerformanceLogger != null) {
            return quickPerformanceLogger.currentMonotonicTimestampNanos();
        }
        return 0L;
    }

    @Override // p000X.InterfaceC164947n1
    public boolean isMarkerOn(int i) {
        QuickPerformanceLogger quickPerformanceLogger = this.A00;
        return quickPerformanceLogger != null && quickPerformanceLogger.isMarkerOn(1904926);
    }

    @Override // p000X.InterfaceC164947n1
    public void markerAnnotate(int i, String str, int i2) {
        QuickPerformanceLogger quickPerformanceLogger = this.A00;
        if (quickPerformanceLogger != null) {
            quickPerformanceLogger.markerAnnotate(1904926, str, i2);
        }
    }

    @Override // p000X.InterfaceC164947n1
    public void markerEnd(int i, short s) {
    }

    @Override // p000X.InterfaceC164947n1
    public void markerPoint(int i, String str) {
        QuickPerformanceLogger quickPerformanceLogger = this.A00;
        if (quickPerformanceLogger != null) {
            quickPerformanceLogger.markerPoint(1904926, i, str);
        }
    }

    @Override // p000X.InterfaceC164947n1
    public void markerStart(int i) {
    }

    @Override // p000X.InterfaceC164947n1
    public void markerAnnotate(int i, String str, long j) {
        QuickPerformanceLogger quickPerformanceLogger = this.A00;
        if (quickPerformanceLogger != null) {
            quickPerformanceLogger.markerAnnotate(1904926, str, j);
        }
    }

    @Override // p000X.InterfaceC164947n1
    public void markerEnd(int i, short s, long j, TimeUnit timeUnit) {
    }

    @Override // p000X.InterfaceC164947n1
    public void markerAnnotate(int i, String str, String str2) {
        QuickPerformanceLogger quickPerformanceLogger = this.A00;
        if (quickPerformanceLogger != null) {
            quickPerformanceLogger.markerAnnotate(1904926, str, str2);
        }
    }

    @Override // p000X.InterfaceC164947n1
    public void markerAnnotate(int i, String str, boolean z) {
        QuickPerformanceLogger quickPerformanceLogger = this.A00;
        if (quickPerformanceLogger != null) {
            quickPerformanceLogger.markerAnnotate(1904926, str, z);
        }
    }
}
