package p000X;

import android.view.MotionEvent;
import android.view.View;

/* renamed from: X.Nbc, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public final class ViewOnTouchListenerC48825Nbc implements View.OnTouchListener {
    public int A00;
    public float A01;
    public int A02;

    @Override // android.view.View.OnTouchListener
    public boolean onTouch(View view, MotionEvent motionEvent) {
        C24750yX.A0G(motionEvent, 1);
        int action = motionEvent.getAction();
        if (action == 0) {
            this.A01 = motionEvent.getY();
        } else if (action == 1 && this.A02 == 2 && Math.abs(motionEvent.getY() - this.A01) > 10.0f) {
            this.A00++;
        }
        this.A02 = motionEvent.getAction();
        return false;
    }
}
