package p000X;

import com.facebook.perf.background.BackgroundStartupDetector;
import com.facebook.proxygen.TraceFieldType;
import com.facebook.quicklog.QuickPerformanceLogger;
import kotlin.jvm.functions.Function0;

/* renamed from: X.1T0 */
/* loaded from: classes2.dex */
public final class C1T0 {
    public int A00;
    public boolean A01;
    public final C273418w A03 = C273518x.A00(16494);
    public final C273418w A02 = C273518x.A00(16750);

    public static final QuickPerformanceLogger A00(C1T0 c1t0) {
        return (QuickPerformanceLogger) c1t0.A03.A00.get();
    }

    public static final void A01(C1T0 c1t0, Function0 function0) {
        if (A00(c1t0).isMarkerOn(729359070)) {
            synchronized (c1t0) {
                function0.invoke();
            }
        }
    }

    public static final void A02(C1T0 c1t0, short s) {
        A00(c1t0).markerAnnotate(729359070, "in_fos_state", ((AbstractC90794Lp) C272118f.A01(114734)).A0T());
        A00(c1t0).markerAnnotate(729359070, TraceFieldType.RetryCount, c1t0.A00 - 1);
        A00(c1t0).markerAnnotate(729359070, "is_background", BackgroundStartupDetector.Companion.A07());
        A00(c1t0).markerEnd(729359070, s);
    }
}
