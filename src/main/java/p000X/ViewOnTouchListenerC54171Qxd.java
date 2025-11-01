package p000X;

import android.view.GestureDetector;
import android.view.MotionEvent;
import android.view.ScaleGestureDetector;
import android.view.View;
import java.util.Iterator;
import java.util.List;

/* renamed from: X.Qxd */
/* loaded from: classes10.dex */
public final class ViewOnTouchListenerC54171Qxd implements View.OnTouchListener {
    public GestureDetector A00;
    public ScaleGestureDetector A01;
    public C54043Qmt A02;
    public GestureDetectorOnGestureListenerC54148QxA A03;
    public ScaleGestureDetectorOnScaleGestureListenerC54150QxC A04;
    public List A05;

    @Override // android.view.View.OnTouchListener
    public boolean onTouch(View view, MotionEvent motionEvent) {
        C54043Qmt c54043Qmt = this.A02;
        if (c54043Qmt.A0P.BYa() && c54043Qmt.A0O.isConnected()) {
            List list = this.A05;
            if (list != null) {
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    if (((View.OnTouchListener) it.next()).onTouch(view, motionEvent)) {
                        break;
                    }
                }
            }
            boolean zOnTouchEvent = this.A00.onTouchEvent(motionEvent);
            boolean zOnTouchEvent2 = this.A01.onTouchEvent(motionEvent);
            if (zOnTouchEvent || zOnTouchEvent2) {
                return true;
            }
        }
        return false;
    }
}
