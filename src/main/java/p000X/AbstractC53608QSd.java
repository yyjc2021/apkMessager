package p000X;

import android.util.Log;

/* renamed from: X.QSd */
/* loaded from: classes10.dex */
public abstract class AbstractC53608QSd {
    public static void A00(PeY peY, C54057QnH c54057QnH) {
        String flashMode;
        String strA0c = AnonymousClass001.A0c(peY, QDJ.A01);
        if (strA0c != null) {
            synchronized (c54057QnH) {
                flashMode = c54057QnH.A00.getFlashMode();
            }
            if (strA0c.equals(flashMode)) {
                return;
            }
            c54057QnH.A09(strA0c);
        }
    }

    public static void A01(C54057QnH c54057QnH, float f) {
        float exposureCompensationStep;
        int minExposureCompensation;
        int maxExposureCompensation;
        if (c54057QnH.A0F()) {
            synchronized (c54057QnH) {
                exposureCompensationStep = c54057QnH.A00.getExposureCompensationStep();
            }
            synchronized (c54057QnH) {
                minExposureCompensation = c54057QnH.A00.getMinExposureCompensation();
            }
            float f2 = minExposureCompensation * exposureCompensationStep;
            synchronized (c54057QnH) {
                maxExposureCompensation = c54057QnH.A00.getMaxExposureCompensation();
            }
            float f3 = maxExposureCompensation * exposureCompensationStep;
            if (f < f2) {
                Log.w("Camera1DeviceUtil", AbstractC10760Rg.A0U("Exposure input out of range: min supported compensation is ", f2));
                f = f2;
            } else if (f > f3) {
                Log.w("Camera1DeviceUtil", AbstractC10760Rg.A0U("Exposure input out of range: max supported compensation is ", f3));
                f = f3;
            }
            int iA03 = AbstractC50863Ofy.A03(f, exposureCompensationStep);
            synchronized (c54057QnH) {
                c54057QnH.A00.setExposureCompensation(iA03);
            }
        }
    }
}
