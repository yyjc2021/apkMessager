package p000X;

import android.util.Log;
import android.view.GestureDetector;
import android.view.MotionEvent;

/* renamed from: X.QxA */
/* loaded from: classes10.dex */
public final class GestureDetectorOnGestureListenerC54148QxA implements GestureDetector.OnGestureListener {
    public C54043Qmt A00;
    public boolean A01;
    public boolean A02;

    @Override // android.view.GestureDetector.OnGestureListener
    public boolean onDown(MotionEvent motionEvent) {
        return false;
    }

    @Override // android.view.GestureDetector.OnGestureListener
    public boolean onFling(MotionEvent motionEvent, MotionEvent motionEvent2, float f, float f2) {
        return false;
    }

    @Override // android.view.GestureDetector.OnGestureListener
    public void onLongPress(MotionEvent motionEvent) {
    }

    @Override // android.view.GestureDetector.OnGestureListener
    public boolean onScroll(MotionEvent motionEvent, MotionEvent motionEvent2, float f, float f2) {
        return false;
    }

    @Override // android.view.GestureDetector.OnGestureListener
    public void onShowPress(MotionEvent motionEvent) {
    }

    @Override // android.view.GestureDetector.OnGestureListener
    public boolean onSingleTapUp(MotionEvent motionEvent) {
        C54043Qmt c54043Qmt = this.A00;
        float x = motionEvent.getX();
        float y = motionEvent.getY();
        boolean z = this.A01;
        boolean z2 = this.A02;
        InterfaceC56033Ruf interfaceC56033Ruf = c54043Qmt.A0O;
        if (!interfaceC56033Ruf.isConnected()) {
            return true;
        }
        float[] fArr = {x, y};
        if (!interfaceC56033Ruf.Bi6(fArr)) {
            Log.e("CameraViewController", AbstractC36434HSp.A00(338));
            return true;
        }
        int i = (int) fArr[0];
        int i2 = (int) fArr[1];
        if (z2) {
            interfaceC56033Ruf.DBa(new C51795P3a(c54043Qmt, 19), i, i2);
        }
        if (!z) {
            return true;
        }
        interfaceC56033Ruf.AV9(i, i2);
        return true;
    }
}
