package p000X;

import android.view.MotionEvent;
import android.view.View;
import android.view.WindowManager;

/* renamed from: X.Nbd */
/* loaded from: classes9.dex */
public final class ViewOnTouchListenerC48826Nbd implements View.OnTouchListener {
    public float A00;
    public float A01;
    public int A02;
    public int A03;
    public final /* synthetic */ M2I A04;

    public ViewOnTouchListenerC48826Nbd(M2I m2i) {
        this.A04 = m2i;
    }

    @Override // android.view.View.OnTouchListener
    public boolean onTouch(View view, MotionEvent motionEvent) {
        boolean zA0Q = C24750yX.A0Q(0, view, motionEvent);
        M2I m2i = this.A04;
        if (m2i.A03 != null) {
            int action = motionEvent.getAction();
            if (action == 0) {
                this.A00 = motionEvent.getRawX();
                this.A01 = motionEvent.getRawY();
                WindowManager.LayoutParams layoutParams = m2i.A02;
                this.A02 = layoutParams.x;
                this.A03 = layoutParams.y;
                return zA0Q;
            }
            if (action == 2) {
                float rawX = motionEvent.getRawX() - this.A00;
                float rawY = motionEvent.getRawY() - this.A01;
                WindowManager.LayoutParams layoutParams2 = m2i.A02;
                layoutParams2.x = (int) (rawX + this.A02);
                layoutParams2.y = (int) (rawY + this.A03);
                WindowManager windowManager = m2i.A03;
                if (windowManager != null) {
                    windowManager.updateViewLayout(view, layoutParams2);
                }
                return zA0Q;
            }
        }
        return false;
    }
}
