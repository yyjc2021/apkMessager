package p000X;

import android.view.GestureDetector;
import android.view.MotionEvent;
import android.widget.ImageView;

/* renamed from: X.HnO, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C37318HnO extends ImageView {
    public GestureDetector A00;
    public C111895Mg A01;

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        int iA09 = AbstractC165627oS.A09(motionEvent, -1440222486);
        GestureDetector gestureDetector = this.A00;
        if (gestureDetector != null) {
            gestureDetector.onTouchEvent(motionEvent);
        }
        if (this.A01.A04.A0B(motionEvent)) {
            C0DX.A0B(1673966020, iA09);
            return true;
        }
        boolean zOnTouchEvent = super.onTouchEvent(motionEvent);
        C0DX.A0B(189632157, iA09);
        return zOnTouchEvent;
    }
}
