package p000X;

import android.graphics.PointF;
import android.view.GestureDetector;
import android.view.MotionEvent;

/* renamed from: X.HkR, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C37209HkR extends GestureDetector.SimpleOnGestureListener {
    public C42027Ju7 A00;

    @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnDoubleTapListener
    public boolean onDoubleTapEvent(MotionEvent motionEvent) {
        return true;
    }

    @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnDoubleTapListener
    public boolean onSingleTapConfirmed(MotionEvent motionEvent) {
        C24750yX.A0G(motionEvent, 0);
        C42027Ju7 c42027Ju7 = this.A00;
        if (c42027Ju7.A0A()) {
            return false;
        }
        PointF pointFA0P = AbstractC36438HSt.A0P(motionEvent);
        PointF pointFA08 = c42027Ju7.A08(pointFA0P);
        float f = c42027Ju7.A01;
        C24750yX.A0G(pointFA08, 1);
        c42027Ju7.A09(pointFA08, pointFA0P, f, 0L);
        return true;
    }
}
