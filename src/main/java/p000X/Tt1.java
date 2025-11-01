package p000X;

import android.view.MotionEvent;

/* loaded from: classes11.dex */
public final class Tt1 implements Runnable {
    public static final String __redex_internal_original_name = "GestureExtensionBinderUtils$GestureController$1";
    public final /* synthetic */ C58778TcW A00;

    public Tt1(C58778TcW c58778TcW) {
        this.A00 = c58778TcW;
    }

    @Override // java.lang.Runnable
    public void run() {
        C58778TcW c58778TcW = this.A00;
        TXw tXw = c58778TcW.A00;
        if (tXw != null) {
            MotionEvent motionEventObtain = MotionEvent.obtain(0L, 0L, 3, 0.0f, 0.0f, 0);
            try {
                tXw.A02.onTouchEvent(motionEventObtain);
                motionEventObtain.recycle();
                c58778TcW.A00 = null;
            } catch (Throwable th) {
                motionEventObtain.recycle();
                throw th;
            }
        }
        c58778TcW.A01 = null;
        c58778TcW.A02 = false;
    }
}
