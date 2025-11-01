package p000X;

import android.os.Handler;
import android.view.GestureDetector;
import android.view.MotionEvent;
import com.facebook.cameracore.mediapipeline.services.touch.interfaces.Gesture;

/* loaded from: classes11.dex */
public final class TXm implements GestureDetector.OnGestureListener, GestureDetector.OnDoubleTapListener {
    public final /* synthetic */ TSB A00;

    public TXm(TSB tsb) {
        this.A00 = tsb;
    }

    @Override // android.view.GestureDetector.OnDoubleTapListener
    public boolean onDoubleTap(MotionEvent motionEvent) {
        return false;
    }

    @Override // android.view.GestureDetector.OnDoubleTapListener
    public boolean onDoubleTapEvent(MotionEvent motionEvent) {
        if (motionEvent.getAction() != 1) {
            return false;
        }
        TSB tsb = this.A00;
        int i = TSB.A0L;
        C58427TEv c58427TEv = tsb.A08;
        c58427TEv.A03.A0Q = true;
        c58427TEv.A00(motionEvent);
        return true;
    }

    @Override // android.view.GestureDetector.OnGestureListener
    public boolean onDown(MotionEvent motionEvent) {
        TSB tsb = this.A00;
        int i = TSB.A0L;
        if (!tsb.A09.booleanValue()) {
            return false;
        }
        MotionEvent motionEvent2 = tsb.A07;
        if (motionEvent2 != null) {
            motionEvent2.recycle();
        }
        tsb.A07 = MotionEvent.obtain(motionEvent);
        Handler handler = tsb.A05;
        Runnable runnable = tsb.A0I;
        handler.removeCallbacks(runnable);
        handler.postDelayed(runnable, TSB.A0M + TSB.A0L);
        tsb.A0B = AnonymousClass001.A0K();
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
        float y;
        TSB tsb = this.A00;
        int i = TSB.A0L;
        if (tsb.A0K && (!tsb.A09.booleanValue() || !tsb.A0A.booleanValue())) {
            tsb.A05.removeCallbacks(tsb.A0I);
            tsb.A0B = false;
            float x = motionEvent2.getX();
            float y2 = motionEvent2.getY();
            Boolean boolValueOf = tsb.A0D;
            if (boolValueOf == null) {
                if (motionEvent != null) {
                    tsb.A0G = Float.valueOf(motionEvent.getX());
                    y = motionEvent.getY();
                } else {
                    tsb.A0G = Float.valueOf(motionEvent2.getX());
                    y = motionEvent2.getY();
                }
                tsb.A0H = Float.valueOf(y);
                TVk tVk = tsb.A08.A03;
                tVk.A0R = true;
                boolValueOf = Boolean.valueOf(tVk.A0P.contains(Gesture.GestureType.PAN));
                tsb.A0D = boolValueOf;
                Float fValueOf = tsb.A0E;
                if (fValueOf == null) {
                    fValueOf = Float.valueOf(x);
                    tsb.A0E = fValueOf;
                    tsb.A0F = Float.valueOf(y2);
                }
                tsb.A02 = x - fValueOf.floatValue();
                tsb.A03 = y2 - tsb.A0F.floatValue();
            }
            if (boolValueOf.booleanValue()) {
                tsb.A02(x, y2, tsb.A0G.floatValue(), tsb.A0H.floatValue());
                return true;
            }
        }
        return false;
    }

    @Override // android.view.GestureDetector.OnGestureListener
    public void onShowPress(MotionEvent motionEvent) {
    }

    @Override // android.view.GestureDetector.OnDoubleTapListener
    public boolean onSingleTapConfirmed(MotionEvent motionEvent) {
        return false;
    }

    @Override // android.view.GestureDetector.OnGestureListener
    public boolean onSingleTapUp(MotionEvent motionEvent) {
        TSB tsb = this.A00;
        int i = TSB.A0L;
        if (tsb.A09.booleanValue() && tsb.A0A.booleanValue()) {
            return false;
        }
        if (tsb.A0G == null || tsb.A0E == null) {
            return tsb.A08.A00(motionEvent);
        }
        return false;
    }
}
