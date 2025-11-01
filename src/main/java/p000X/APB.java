package p000X;

import android.os.Handler;
import android.os.SystemClock;
import com.facebook.proxygen.LigerSamplePolicy;

/* loaded from: classes5.dex */
public final class APB implements Runnable {
    public static final String __redex_internal_original_name = "AnomalyDetector$FreezeDetector$1";
    public final /* synthetic */ C21068A0z A00;

    public APB(C21068A0z c21068A0z) {
        this.A00 = c21068A0z;
    }

    @Override // java.lang.Runnable
    public void run() {
        C21068A0z c21068A0z = this.A00;
        if (SystemClock.uptimeMillis() - c21068A0z.A00 > LigerSamplePolicy.CERT_DATA_SAMPLE_WEIGHT) {
            C18960nH.A0N("AnomalyDetector", "Freeze Detected - we did not receive input frames for over %d ms", AnonymousClass001.A1Z(5000));
            c21068A0z.A01 = 1 + c21068A0z.A01;
            if (c21068A0z.A03 != null) {
                C18960nH.A0E("AnomalyDetector", "Freeze detected");
            }
        }
        Handler handler = c21068A0z.A02;
        if (handler != null) {
            handler.postDelayed(c21068A0z.A04, LigerSamplePolicy.CERT_DATA_SAMPLE_WEIGHT);
        }
    }
}
