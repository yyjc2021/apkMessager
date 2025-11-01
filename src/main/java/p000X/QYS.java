package p000X;

import android.hardware.camera2.CaptureResult;

/* loaded from: classes10.dex */
public final class QYS {
    public int A00;
    public final C53729QZs[] A01 = new C53729QZs[3];

    public static void A00(CaptureResult.Key key, QMb qMb, QFf qFf, C53729QZs c53729QZs) {
        c53729QZs.A01(qFf, qMb.A00(key));
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x0091  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public C53729QZs A01(QMb qMb) {
        boolean z;
        C53729QZs[] c53729QZsArr = this.A01;
        int i = this.A00;
        C53729QZs c53729QZs = c53729QZsArr[i];
        if (c53729QZs == null) {
            c53729QZs = new C53729QZs();
            c53729QZsArr[i] = c53729QZs;
        }
        A00(CaptureResult.LENS_INTRINSIC_CALIBRATION, qMb, C53729QZs.A0Q, c53729QZs);
        A00(CaptureResult.LENS_FOCUS_RANGE, qMb, C53729QZs.A0N, c53729QZs);
        A00(CaptureResult.SENSOR_ROLLING_SHUTTER_SKEW, qMb, C53729QZs.A0O, c53729QZs);
        A00(CaptureResult.LENS_FOCAL_LENGTH, qMb, C53729QZs.A0M, c53729QZs);
        A00(CaptureResult.SENSOR_EXPOSURE_TIME, qMb, C53729QZs.A0K, c53729QZs);
        A00(CaptureResult.SENSOR_TIMESTAMP, qMb, C53729QZs.A0P, c53729QZs);
        Number number = (Number) qMb.A00(CaptureResult.CONTROL_POST_RAW_SENSITIVITY_BOOST);
        Number numberValueOf = (Number) qMb.A00(CaptureResult.SENSOR_SENSITIVITY);
        if (numberValueOf != null) {
            QFf qFf = C53729QZs.A0R;
            if (number != null) {
                numberValueOf = Integer.valueOf((numberValueOf.intValue() * number.intValue()) / 100);
            }
            c53729QZs.A01(qFf, numberValueOf);
        }
        A00(CaptureResult.LENS_APERTURE, qMb, C53729QZs.A0F, c53729QZs);
        A00(CaptureResult.CONTROL_AWB_MODE, qMb, C53729QZs.A0G, c53729QZs);
        A00(CaptureResult.JPEG_ORIENTATION, qMb, C53729QZs.A0T, c53729QZs);
        A00(CaptureResult.LENS_FOCUS_DISTANCE, qMb, C53729QZs.A0S, c53729QZs);
        Number number2 = (Number) qMb.A00(CaptureResult.FLASH_STATE);
        QFf qFf2 = C53729QZs.A0J;
        if (number2 != null) {
            z = number2.intValue() == 3;
        }
        c53729QZs.A01(qFf2, Boolean.valueOf(z));
        c53729QZs.A01(C53729QZs.A0L, number2);
        this.A00 = (this.A00 + 1) % 3;
        return c53729QZs;
    }
}
