package p000X;

import android.view.GestureDetector;
import android.view.MotionEvent;

/* loaded from: classes10.dex */
public final class RFV implements InterfaceGestureDetectorOnGestureListenerC56104Rw4 {
    public final /* synthetic */ PaG A00;

    public RFV(PaG paG) {
        this.A00 = paG;
    }

    @Override // android.view.GestureDetector.OnDoubleTapListener
    public boolean onDoubleTap(MotionEvent motionEvent) {
        PaG paG = this.A00;
        return paG.A04(10) && ((GestureDetector.OnDoubleTapListener) paG.A06).onDoubleTap(motionEvent);
    }

    @Override // android.view.GestureDetector.OnDoubleTapListener
    public boolean onDoubleTapEvent(MotionEvent motionEvent) {
        PaG paG = this.A00;
        return paG.A04(11) && ((GestureDetector.OnDoubleTapListener) paG.A06).onDoubleTapEvent(motionEvent);
    }

    @Override // android.view.GestureDetector.OnGestureListener
    public boolean onDown(MotionEvent motionEvent) {
        PaG paG = this.A00;
        return paG.A04(9) && ((GestureDetector.OnGestureListener) paG.A06).onDown(motionEvent);
    }

    @Override // android.view.GestureDetector.OnGestureListener
    public boolean onFling(MotionEvent motionEvent, MotionEvent motionEvent2, float f, float f2) {
        PaG paG = this.A00;
        return paG.A04(7) && ((GestureDetector.OnGestureListener) paG.A06).onFling(motionEvent, motionEvent2, f, f2);
    }

    @Override // android.view.GestureDetector.OnGestureListener
    public void onLongPress(MotionEvent motionEvent) {
        PaG paG = this.A00;
        if (paG.A04(6)) {
            ((GestureDetector.OnGestureListener) paG.A06).onLongPress(motionEvent);
        }
    }

    @Override // android.view.GestureDetector.OnGestureListener
    public boolean onScroll(MotionEvent motionEvent, MotionEvent motionEvent2, float f, float f2) {
        PaG paG = this.A00;
        return paG.A04(0) && ((GestureDetector.OnGestureListener) paG.A06).onScroll(motionEvent, motionEvent2, f, f2);
    }

    @Override // android.view.GestureDetector.OnGestureListener
    public void onShowPress(MotionEvent motionEvent) {
        PaG paG = this.A00;
        if (paG.A04(8)) {
            ((GestureDetector.OnGestureListener) paG.A06).onShowPress(motionEvent);
        }
    }

    @Override // android.view.GestureDetector.OnDoubleTapListener
    public boolean onSingleTapConfirmed(MotionEvent motionEvent) {
        PaG paG = this.A00;
        return paG.A04(12) && ((GestureDetector.OnDoubleTapListener) paG.A06).onSingleTapConfirmed(motionEvent);
    }

    @Override // android.view.GestureDetector.OnGestureListener
    public boolean onSingleTapUp(MotionEvent motionEvent) {
        PaG paG = this.A00;
        return paG.A04(5) && ((GestureDetector.OnGestureListener) paG.A06).onSingleTapUp(motionEvent);
    }
}
