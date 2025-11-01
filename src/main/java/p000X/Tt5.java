package p000X;

import android.view.MotionEvent;
import com.facebook.cameracore.mediapipeline.services.touch.implementation.LongPressGesture;
import com.facebook.cameracore.mediapipeline.services.touch.interfaces.Gesture;
import java.util.Map;
import java.util.Set;

/* loaded from: classes11.dex */
public final class Tt5 implements Runnable {
    public static final String __redex_internal_original_name = "SingleTouchGestureDetector$1";
    public final /* synthetic */ TSB A00;

    public Tt5(TSB tsb) {
        this.A00 = tsb;
    }

    @Override // java.lang.Runnable
    public void run() {
        MotionEvent motionEvent;
        long jA00;
        TSB tsb = this.A00;
        Boolean boolA0g = C18N.A0g();
        int i = TSB.A0L;
        tsb.A0B = boolA0g;
        C58427TEv c58427TEv = tsb.A08;
        TVk tVk = c58427TEv.A03;
        boolean z = true;
        tVk.A0R = true;
        Set set = tVk.A0P;
        Gesture.GestureType gestureType = Gesture.GestureType.LONG_PRESS;
        if (!set.contains(gestureType)) {
            if (tVk.A00 == 0 && tVk.A01 == 0) {
                TVk.A01(tVk);
            }
            z = false;
        }
        Boolean boolValueOf = Boolean.valueOf(z);
        tsb.A0A = boolValueOf;
        if (!boolValueOf.booleanValue() || (motionEvent = tsb.A07) == null) {
            return;
        }
        tsb.A00 = motionEvent.getX();
        float y = tsb.A07.getY();
        tsb.A01 = y;
        float f = tsb.A00;
        TVk tVk2 = c58427TEv.A03;
        Map map = tVk2.A0J;
        if (map.containsKey(gestureType)) {
            jA00 = AbstractC56225RyY.A0T(gestureType, map);
            if (TVk.A08(tVk2, jA00)) {
                return;
            }
        } else {
            jA00 = TVk.A00(tVk2, gestureType);
            TVk.A05(tVk2, new LongPressGesture(jA00, f, y, Gesture.GestureState.BEGAN, c58427TEv.A02, c58427TEv.A00, c58427TEv.A01));
        }
        TVk.A05(tVk2, new LongPressGesture(jA00, f, y, Gesture.GestureState.CHANGED, c58427TEv.A02, c58427TEv.A00, c58427TEv.A01));
    }
}
