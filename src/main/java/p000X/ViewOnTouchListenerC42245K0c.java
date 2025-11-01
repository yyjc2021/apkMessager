package p000X;

import android.os.Handler;
import android.view.MotionEvent;
import android.view.View;

/* renamed from: X.K0c */
/* loaded from: classes8.dex */
public final class ViewOnTouchListenerC42245K0c implements View.OnTouchListener {
    public C40612JLd A00;
    public final Runnable A02 = new KRQ(this);
    public final Handler A01 = new Handler();

    @Override // android.view.View.OnTouchListener
    public boolean onTouch(View view, MotionEvent motionEvent) {
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked != 0) {
            if (actionMasked != 1 && actionMasked != 3) {
                return false;
            }
            this.A01.removeCallbacks(this.A02);
            return false;
        }
        Handler handler = this.A01;
        Runnable runnable = this.A02;
        handler.removeCallbacks(runnable);
        handler.postDelayed(runnable, 400L);
        C40612JLd c40612JLd = this.A00;
        if (c40612JLd != null) {
            C39224Ijo.A01(c40612JLd.A00);
        }
        view.performHapticFeedback(3);
        return false;
    }
}
