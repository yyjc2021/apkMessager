package p000X;

import com.facebook.quicklog.QuickPerformanceLogger;
import java.util.concurrent.atomic.AtomicBoolean;

/* renamed from: X.647 */
/* loaded from: classes4.dex */
public final class AnonymousClass647 {
    public final C273418w A01 = C273518x.A00(16494);
    public final AtomicBoolean A00 = new AtomicBoolean(false);

    public static final QuickPerformanceLogger A00(AnonymousClass647 anonymousClass647) {
        return (QuickPerformanceLogger) anonymousClass647.A01.A00.get();
    }

    public final void A01() {
        if (A00(this).isMarkerOn(5505216)) {
            A00(this).markerPoint(5505216, "stories_load_start");
        }
    }

    public final void A02(String str) {
        if (A00(this).isMarkerOn(5505216)) {
            A00(this).markerAnnotate(5505216, "cancel_reason", str);
            A00(this).markerEnd(5505216, (short) 4);
            this.A00.set(false);
        }
    }

    public final void A03(boolean z) {
        if (A00(this).isMarkerOn(5505216)) {
            A00(this).markerAnnotate(5505216, "first_load", z);
        }
    }
}
