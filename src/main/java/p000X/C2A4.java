package p000X;

import com.facebook.quicklog.QuickPerformanceLogger;

/* renamed from: X.2A4 */
/* loaded from: classes2.dex */
public final class C2A4 extends AbstractC63092tJ {
    public final C273418w A00 = C273518x.A00(16494);

    public static final void A00(C2A4 c2a4, Integer num, String str, short s) {
        if (num != null) {
            C0M4 c0m4 = c2a4.A00.A00;
            QuickPerformanceLogger quickPerformanceLogger = (QuickPerformanceLogger) c0m4.get();
            int iIntValue = num.intValue();
            if (quickPerformanceLogger.isMarkerOn(454044920, iIntValue)) {
                c2a4.A0d(num, String.valueOf(str), "end_reason");
                ((QuickPerformanceLogger) c0m4.get()).markerEnd(454044920, iIntValue, s);
            }
        }
    }

    public final void A0d(Integer num, Object obj, String str) {
        C24750yX.A0G(obj, 2);
        if (num != null) {
            ((QuickPerformanceLogger) this.A00.A00.get()).markerAnnotate(454044920, num.intValue(), str, obj.toString());
        }
    }

    public final void A0e(Integer num, String str) {
        if (num != null) {
            ((QuickPerformanceLogger) this.A00.A00.get()).markerPoint(454044920, num.intValue(), str);
        }
    }
}
