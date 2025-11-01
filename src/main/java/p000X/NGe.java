package p000X;

import com.facebook.quicklog.QuickPerformanceLogger;
import java.io.IOException;
import java.io.Reader;

/* loaded from: classes9.dex */
public final class NGe {
    public final QuickPerformanceLogger A00;

    public NGe() {
        C29051Hk c29051Hk = AbstractC47556MkM.A01;
        this.A00 = AbstractC22359AkK.A0m();
    }

    public static void A00(NGe nGe, Reader reader, String str, int i) throws IOException {
        reader.close();
        if (str.length() == 0) {
            nGe.A03(i, "empty_content_read_from_file");
            nGe.A01(i);
        } else {
            QuickPerformanceLogger quickPerformanceLogger = nGe.A00;
            if (quickPerformanceLogger != null) {
                quickPerformanceLogger.markerEnd(646459195, i, (short) 2);
            }
        }
    }

    public void A01(int i) {
        QuickPerformanceLogger quickPerformanceLogger = this.A00;
        if (quickPerformanceLogger != null) {
            quickPerformanceLogger.markerEnd(646459195, i, (short) 3);
        }
    }

    public void A02(int i) {
        QuickPerformanceLogger quickPerformanceLogger = this.A00;
        if (quickPerformanceLogger != null) {
            quickPerformanceLogger.markerStart(646459195, i);
        }
    }

    public void A03(int i, String str) {
        C24750yX.A0G(str, 1);
        QuickPerformanceLogger quickPerformanceLogger = this.A00;
        if (quickPerformanceLogger != null) {
            quickPerformanceLogger.markerPoint(646459195, i, str);
        }
    }

    public void A04(int i, String str, String str2) {
        QuickPerformanceLogger quickPerformanceLogger = this.A00;
        if (quickPerformanceLogger != null) {
            quickPerformanceLogger.markerAnnotate(646459195, i, str, str2);
        }
    }
}
