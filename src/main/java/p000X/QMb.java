package p000X;

import android.hardware.camera2.CaptureResult;
import android.hardware.camera2.TotalCaptureResult;

/* loaded from: classes10.dex */
public final class QMb {
    public TotalCaptureResult A00;

    public Object A00(CaptureResult.Key key) {
        try {
            TotalCaptureResult totalCaptureResult = this.A00;
            if (totalCaptureResult != null) {
                return totalCaptureResult.get(key);
            }
        } catch (Throwable unused) {
        }
        return null;
    }
}
