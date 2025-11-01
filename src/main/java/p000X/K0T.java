package p000X;

import android.view.MotionEvent;
import android.view.View;
import android.widget.PopupWindow;

/* loaded from: classes8.dex */
public final class K0T implements View.OnTouchListener {
    public final /* synthetic */ K24 A00;

    public K0T(K24 k24) {
        this.A00 = k24;
    }

    @Override // android.view.View.OnTouchListener
    public boolean onTouch(View view, MotionEvent motionEvent) {
        int action = motionEvent.getAction();
        int iA0K = AbstractC36435HSq.A0K(motionEvent);
        int iA0L = AbstractC36435HSq.A0L(motionEvent);
        if (action != 0) {
            if (action != 1) {
                return false;
            }
            K24 k24 = this.A00;
            k24.A0I.removeCallbacks(k24.A0K);
            return false;
        }
        K24 k242 = this.A00;
        PopupWindow popupWindow = k242.A09;
        if (popupWindow == null || !popupWindow.isShowing() || iA0K < 0 || iA0K >= popupWindow.getWidth() || iA0L < 0 || iA0L >= popupWindow.getHeight()) {
            return false;
        }
        k242.A0I.postDelayed(k242.A0K, 250L);
        return false;
    }
}
