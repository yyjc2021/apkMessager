package p000X;

import com.facebook.quicklog.QuickPerformanceLogger;
import com.facebook.systrace.Systrace;

/* renamed from: X.1R0, reason: invalid class name */
/* loaded from: classes2.dex */
public final class C1R0 implements InterfaceC16480iN {
    public static QuickPerformanceLogger A00;

    static {
        C1R0 c1r0 = new C1R0();
        long j = Systrace.A00;
        AbstractC23620vY.A01(c1r0);
    }

    @Override // p000X.InterfaceC16480iN
    public void Car() {
        if (A00 == null || !Systrace.A0F(4L)) {
            return;
        }
        QuickPerformanceLogger quickPerformanceLogger = A00;
        C24750yX.A0F(quickPerformanceLogger);
        quickPerformanceLogger.updateListenerMarkers();
    }

    @Override // p000X.InterfaceC16480iN
    public void Cas() {
        QuickPerformanceLogger quickPerformanceLogger = A00;
        if (quickPerformanceLogger != null) {
            quickPerformanceLogger.updateListenerMarkers();
        }
    }
}
