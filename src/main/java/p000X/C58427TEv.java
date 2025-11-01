package p000X;

import android.view.MotionEvent;
import com.facebook.cameracore.mediapipeline.services.touch.implementation.TapGesture;
import com.facebook.cameracore.mediapipeline.services.touch.interfaces.Gesture;
import java.util.Set;

/* renamed from: X.TEv, reason: case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C58427TEv {
    public float A00;
    public float A01;
    public boolean A02 = true;
    public final /* synthetic */ TVk A03;

    public C58427TEv(TVk tVk) {
        this.A03 = tVk;
    }

    public boolean A00(MotionEvent motionEvent) {
        TVk tVk = this.A03;
        Set set = tVk.A0P;
        Gesture.GestureType gestureType = Gesture.GestureType.TAP;
        if (set.contains(gestureType)) {
            TVk.A05(tVk, new TapGesture(TVk.A00(tVk, gestureType), motionEvent.getX(), motionEvent.getY(), Gesture.GestureState.ENDED, this.A02, this.A00, this.A01));
            return true;
        }
        tVk.A0R = true;
        if (tVk.A00 != 0 || tVk.A01 != 0) {
            return false;
        }
        TVk.A01(tVk);
        return false;
    }
}
