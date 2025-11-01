package p000X;

import android.view.GestureDetector;
import android.view.MotionEvent;
import android.view.View;

/* renamed from: X.Qxc, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public final class ViewOnTouchListenerC54170Qxc implements View.OnTouchListener {
    public long A00;
    public GestureDetector A01;

    @Override // android.view.View.OnTouchListener
    public boolean onTouch(View view, MotionEvent motionEvent) {
        if (motionEvent != null) {
            this.A01.onTouchEvent(motionEvent);
        }
        return false;
    }
}
