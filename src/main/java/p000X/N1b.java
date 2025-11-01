package p000X;

import com.facebook.quicklog.QuickPerformanceLogger;
import com.facebook.quicklog.QuickPerformanceLoggerProvider;

/* loaded from: classes9.dex */
public final class N1b {
    public final QuickPerformanceLogger A00 = QuickPerformanceLoggerProvider.getQPLInstance();

    public void A00(Integer num) {
        String str;
        QuickPerformanceLogger quickPerformanceLogger = this.A00;
        if (quickPerformanceLogger != null) {
            switch (num.intValue()) {
                case 0:
                    str = "BACKGROUND";
                    break;
                case 1:
                    str = "TREE_GENERATED";
                    break;
                default:
                    str = "EVALUATIONS_PREPROCESSED";
                    break;
            }
            quickPerformanceLogger.markerPoint(45219841, str);
        }
    }

    public void A01(String str) {
        QuickPerformanceLogger quickPerformanceLogger = this.A00;
        if (quickPerformanceLogger != null) {
            quickPerformanceLogger.markEvent(45224773, str, 9);
        }
    }
}
