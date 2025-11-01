package p000X;

import com.facebook.quicklog.QuickPerformanceLogger;
import java.util.Map;

/* loaded from: classes9.dex */
public final class MZV {
    public MUn A00;
    public C47678MmO A01;
    public Map A02;
    public Map A03;

    public void A00(C48168MvA c48168MvA, String str, boolean z) {
        MUn mUn = this.A00;
        String str2 = c48168MvA.A01;
        int i = c48168MvA.A04 ? 22413315 : 22413316;
        int iA03 = AbstractC93744aC.A03(str2, str);
        short s = z ? (short) 2 : (short) 3;
        QuickPerformanceLogger quickPerformanceLogger = mUn.A05;
        if (quickPerformanceLogger.isMarkerOn(i, iA03)) {
            quickPerformanceLogger.markerEnd(i, iA03, s);
        }
    }

    public void A01(String str) {
        if (this.A02.get(str) != null) {
            Object obj = this.A03.get(str);
            C0CO.A02(obj);
            String str2 = ((C48168MvA) obj).A01;
            C0CO.A02(str2);
            MUn mUn = this.A00;
            int iHashCode = str2.hashCode();
            QuickPerformanceLogger quickPerformanceLogger = mUn.A05;
            if (quickPerformanceLogger.isMarkerOn(22413313, iHashCode)) {
                quickPerformanceLogger.markerPoint(22413313, iHashCode, "user_download_slam_start");
            }
        }
    }

    public void A02(String str, boolean z) {
        if (this.A02.get(str) != null) {
            Object obj = this.A03.get(str);
            C0CO.A02(obj);
            String str2 = ((C48168MvA) obj).A01;
            C0CO.A02(str2);
            MUn mUn = this.A00;
            int iHashCode = str2.hashCode();
            QuickPerformanceLogger quickPerformanceLogger = mUn.A05;
            if (quickPerformanceLogger.isMarkerOn(22413313, iHashCode)) {
                if (z) {
                    quickPerformanceLogger.markerPoint(22413313, iHashCode, "user_download_slam_finish");
                } else {
                    quickPerformanceLogger.markerPoint(22413313, iHashCode, "user_download_slam_fail");
                    quickPerformanceLogger.markerEnd(22413313, iHashCode, (short) 3);
                }
            }
        }
    }
}
