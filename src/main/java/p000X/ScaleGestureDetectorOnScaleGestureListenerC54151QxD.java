package p000X;

import android.view.ScaleGestureDetector;
import android.view.VelocityTracker;

/* renamed from: X.QxD */
/* loaded from: classes10.dex */
public final class ScaleGestureDetectorOnScaleGestureListenerC54151QxD implements ScaleGestureDetector.OnScaleGestureListener {
    public final /* synthetic */ PaM A00;

    public ScaleGestureDetectorOnScaleGestureListenerC54151QxD(PaM paM) {
        this.A00 = paM;
    }

    @Override // android.view.ScaleGestureDetector.OnScaleGestureListener
    public boolean onScale(ScaleGestureDetector scaleGestureDetector) {
        PaM paM = this.A00;
        float currentSpan = paM.A02;
        if (currentSpan == 0.0f) {
            currentSpan = scaleGestureDetector.getCurrentSpan();
            paM.A02 = currentSpan;
        }
        paM.A00 = AbstractC165607oQ.A01(currentSpan, scaleGestureDetector.getCurrentSpan());
        if (((PaN) paM).A03 || !paM.A04(1) || paM.A00 < paM.A01) {
            if (((PaN) paM).A03) {
                paM.A05 = scaleGestureDetector.getScaleFactor() < 1.0f;
                ((InterfaceC55889Rrk) ((QQ6) paM).A06).onScale(paM);
                return true;
            }
        } else {
            if (!((InterfaceC55889Rrk) ((QQ6) paM).A06).onScaleBegin(paM)) {
                return false;
            }
            paM.A08();
        }
        return true;
    }

    @Override // android.view.ScaleGestureDetector.OnScaleGestureListener
    public boolean onScaleBegin(ScaleGestureDetector scaleGestureDetector) {
        PaM paM = this.A00;
        paM.A02 = scaleGestureDetector.getCurrentSpan();
        if (!paM.A04(1)) {
            return false;
        }
        ((PaN) paM).A02 = VelocityTracker.obtain();
        if (paM.A01 == 0.0f && ((InterfaceC55889Rrk) ((QQ6) paM).A06).onScaleBegin(paM)) {
            paM.A08();
        }
        return true;
    }

    @Override // android.view.ScaleGestureDetector.OnScaleGestureListener
    public void onScaleEnd(ScaleGestureDetector scaleGestureDetector) {
        PaM paM = this.A00;
        paM.A06 = true;
        paM.A09();
    }
}
