package p000X;

import com.facebook.quicklog.MarkerEditor;
import com.facebook.quicklog.QuickPerformanceLogger;
import java.util.concurrent.TimeUnit;

/* renamed from: X.3yp, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public abstract class AbstractC85643yp {
    public static final void A00(QuickPerformanceLogger quickPerformanceLogger, C85633yo c85633yo, TimeUnit timeUnit, int i, int i2, long j, boolean z) {
        C24750yX.A0G(quickPerformanceLogger, 0);
        quickPerformanceLogger.markerStartWithCancelPolicy(i, z, i2, j, timeUnit, c85633yo.A01);
        MarkerEditor markerEditorWithMarker = quickPerformanceLogger.withMarker(i, i2);
        C24750yX.A0C(markerEditorWithMarker);
        AbstractC85653yq.A00(markerEditorWithMarker, c85633yo);
        markerEditorWithMarker.markerEditingCompleted();
    }

    public static final void A01(QuickPerformanceLogger quickPerformanceLogger, Integer num, String str, TimeUnit timeUnit, int i, int i2) {
        int i3;
        C24750yX.A0H(quickPerformanceLogger, 0, num);
        switch (num.intValue()) {
            case 0:
            case 1:
                i3 = 1448;
                break;
            default:
                i3 = 1449;
                break;
        }
        quickPerformanceLogger.markerPoint(i, i2, AbstractC10760Rg.A0Z(C18M.A00(i3), str), -1L, timeUnit);
    }
}
