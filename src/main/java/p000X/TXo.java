package p000X;

import android.view.ScaleGestureDetector;
import com.facebook.cameracore.mediapipeline.services.touch.implementation.PinchGesture;
import com.facebook.cameracore.mediapipeline.services.touch.interfaces.Gesture;
import java.util.Map;
import redex.C$StoreFenceHelper;

/* loaded from: classes11.dex */
public final class TXo implements ScaleGestureDetector.OnScaleGestureListener {
    public float A00;
    public float A01;
    public float A02;
    public boolean A03 = true;
    public float A04;
    public float A05;
    public final /* synthetic */ TVk A06;

    public TXo(TVk tVk) {
        this.A06 = tVk;
    }

    @Override // android.view.ScaleGestureDetector.OnScaleGestureListener
    public boolean onScale(ScaleGestureDetector scaleGestureDetector) {
        long jA00;
        TVk tVk = this.A06;
        TSB tsb = tVk.A0B;
        if (tsb != null) {
            tsb.A02(scaleGestureDetector.getFocusX(), scaleGestureDetector.getFocusY(), this.A04, this.A05);
        }
        float currentSpan = scaleGestureDetector.getCurrentSpan();
        float f = this.A00;
        float f2 = f > 0.0f ? currentSpan / f : 1.0f;
        Map map = tVk.A0J;
        Gesture.GestureType gestureType = Gesture.GestureType.PINCH;
        if (!map.containsKey(gestureType) && AbstractC165607oQ.A01(1.0f, f2) < 0.1f) {
            return true;
        }
        tVk.A0R = true;
        float focusX = scaleGestureDetector.getFocusX();
        float focusY = scaleGestureDetector.getFocusY();
        if (map.containsKey(gestureType)) {
            jA00 = AbstractC56225RyY.A0T(gestureType, map);
            if (TVk.A08(tVk, jA00)) {
                return true;
            }
        } else {
            jA00 = TVk.A00(tVk, gestureType);
            PinchGesture pinchGesture = new PinchGesture(jA00, focusX, focusY, Gesture.GestureState.BEGAN, this.A03, this.A01, this.A02);
            pinchGesture.scale = f2;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            TVk.A05(tVk, pinchGesture);
        }
        PinchGesture pinchGesture2 = new PinchGesture(jA00, focusX, focusY, Gesture.GestureState.CHANGED, this.A03, this.A01, this.A02);
        pinchGesture2.scale = f2;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        TVk.A05(tVk, pinchGesture2);
        return true;
    }

    @Override // android.view.ScaleGestureDetector.OnScaleGestureListener
    public boolean onScaleBegin(ScaleGestureDetector scaleGestureDetector) {
        TVk tVk = this.A06;
        if (tVk.A0B == null) {
            return false;
        }
        this.A04 = scaleGestureDetector.getFocusX();
        float focusY = scaleGestureDetector.getFocusY();
        this.A05 = focusY;
        TSB tsb = tVk.A0B;
        float f = this.A04;
        tsb.A0K = false;
        Float fValueOf = tsb.A0E;
        if (fValueOf == null) {
            fValueOf = Float.valueOf(f);
            tsb.A0E = fValueOf;
            tsb.A0F = Float.valueOf(focusY);
        }
        tsb.A02 = f - fValueOf.floatValue();
        tsb.A03 = focusY - tsb.A0F.floatValue();
        tsb.A0D = null;
        TVk tVk2 = tsb.A08.A03;
        tVk2.A0R = true;
        tsb.A0D = Boolean.valueOf(tVk2.A0P.contains(Gesture.GestureType.PAN));
        boolean zContains = tVk.A0P.contains(Gesture.GestureType.PINCH);
        if (!zContains) {
            return zContains;
        }
        this.A00 = scaleGestureDetector.getCurrentSpan();
        return zContains;
    }

    @Override // android.view.ScaleGestureDetector.OnScaleGestureListener
    public void onScaleEnd(ScaleGestureDetector scaleGestureDetector) {
        TVk tVk = this.A06;
        TSB tsb = tVk.A0B;
        if (tsb != null) {
            tsb.A0K = true;
            tsb.A0D = null;
        }
        Map map = tVk.A0J;
        Gesture.GestureType gestureType = Gesture.GestureType.PINCH;
        if (map.containsKey(gestureType)) {
            long jA0T = AbstractC56225RyY.A0T(gestureType, map);
            if (TVk.A08(tVk, jA0T)) {
                tVk.A0N.add(gestureType);
                return;
            }
            float currentSpan = scaleGestureDetector.getCurrentSpan();
            float f = this.A00;
            float f2 = f > 0.0f ? currentSpan / f : 1.0f;
            PinchGesture pinchGesture = new PinchGesture(jA0T, scaleGestureDetector.getFocusX(), scaleGestureDetector.getFocusY(), Gesture.GestureState.ENDED, this.A03, this.A01, this.A02);
            pinchGesture.scale = f2;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            TVk.A05(tVk, pinchGesture);
        }
    }
}
