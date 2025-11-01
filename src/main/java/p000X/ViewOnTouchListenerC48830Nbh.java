package p000X;

import android.view.MotionEvent;
import android.view.View;
import android.view.WindowManager;

/* renamed from: X.Nbh */
/* loaded from: classes9.dex */
public final class ViewOnTouchListenerC48830Nbh implements View.OnTouchListener {
    public static final ViewOnTouchListenerC48830Nbh A00 = new ViewOnTouchListenerC48830Nbh();

    @Override // android.view.View.OnTouchListener
    public final boolean onTouch(View view, MotionEvent motionEvent) {
        WindowManager windowManager = NKT.A00;
        if (windowManager != null) {
            WindowManager.LayoutParams layoutParams = new WindowManager.LayoutParams(-1, -2, 0, (NKT.A00(windowManager) - ((int) motionEvent.getRawY())) - (view.getHeight() / 2), 2038, 40, -3);
            layoutParams.gravity = 87;
            windowManager.updateViewLayout(NKT.A01, layoutParams);
        }
        return true;
    }
}
