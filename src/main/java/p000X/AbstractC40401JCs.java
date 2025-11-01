package p000X;

import com.facebook.acra.anr.processmonitor.detector.ProcessErrorMonitorANRDetector;

/* renamed from: X.JCs, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public abstract class AbstractC40401JCs {
    public static int A00(Integer num) {
        switch (num.intValue()) {
            case 1:
                return ProcessErrorMonitorANRDetector.START_DELAY_MS;
            case 2:
                return 12000;
            case 3:
                return 0;
            default:
                return 8000;
        }
    }
}
