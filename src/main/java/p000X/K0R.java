package p000X;

import android.R;
import android.app.Dialog;
import android.view.MotionEvent;
import android.view.View;

/* loaded from: classes8.dex */
public final class K0R implements View.OnTouchListener {
    public int A00;
    public int A01;
    public Dialog A02;

    @Override // android.view.View.OnTouchListener
    public boolean onTouch(View view, MotionEvent motionEvent) {
        View viewFindViewById = view.findViewById(R.id.content);
        int left = this.A00 + viewFindViewById.getLeft();
        int width = viewFindViewById.getWidth() + left;
        if (AbstractC36435HSq.A0b(left, this.A01 + viewFindViewById.getTop(), width, viewFindViewById.getHeight() + r1).contains(motionEvent.getX(), motionEvent.getY())) {
            return false;
        }
        MotionEvent motionEventObtain = MotionEvent.obtain(motionEvent);
        if (motionEvent.getAction() == 1) {
            motionEventObtain.setAction(4);
        }
        view.performClick();
        return this.A02.onTouchEvent(motionEventObtain);
    }
}
