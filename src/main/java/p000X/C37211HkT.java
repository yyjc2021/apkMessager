package p000X;

import android.view.GestureDetector;
import android.view.MotionEvent;
import com.facebook.fig.mediagrid.FigMediaGrid;

/* renamed from: X.HkT */
/* loaded from: classes8.dex */
public final class C37211HkT extends GestureDetector.SimpleOnGestureListener {
    public final /* synthetic */ FigMediaGrid A00;

    public C37211HkT(FigMediaGrid figMediaGrid) {
        this.A00 = figMediaGrid;
    }

    @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
    public boolean onDown(MotionEvent motionEvent) {
        return false;
    }

    @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnDoubleTapListener
    public boolean onSingleTapConfirmed(MotionEvent motionEvent) {
        C24750yX.A0G(motionEvent, 0);
        return false;
    }
}
