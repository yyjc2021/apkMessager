package p000X;

import android.os.Handler;
import android.view.MotionEvent;
import android.view.View;

/* renamed from: X.8sh */
/* loaded from: classes5.dex */
public abstract class AbstractViewOnTouchListenerC187858sh implements View.OnTouchListener {
    public MotionEvent A00;
    public View A01;
    public final Handler A03 = AnonymousClass001.A09();
    public Runnable A02 = new Runnable() { // from class: X.6dY
        public static final String __redex_internal_original_name = "SimpleGestureDetectingTouchListener$longPressed$1";

        public RunnableC138166dY() {
        }

        @Override // java.lang.Runnable
        public final void run() {
            String str;
            AbstractViewOnTouchListenerC187858sh abstractViewOnTouchListenerC187858sh = this.A00;
            View view = abstractViewOnTouchListenerC187858sh.A01;
            if (view == null) {
                str = "longPressedView";
            } else {
                MotionEvent motionEvent = abstractViewOnTouchListenerC187858sh.A00;
                if (motionEvent != null) {
                    abstractViewOnTouchListenerC187858sh.A00(view, motionEvent);
                    return;
                }
                str = "longPressedMotionEvent";
            }
            C24750yX.A0O(str);
            throw C0RU.createAndThrow();
        }
    };

    public abstract void A00(View view, MotionEvent motionEvent);

    @Override // android.view.View.OnTouchListener
    public boolean onTouch(View view, MotionEvent motionEvent) {
        boolean zA0V = C24750yX.A0V(view, motionEvent);
        int action = motionEvent.getAction();
        if (action == 0) {
            this.A00 = motionEvent;
            this.A01 = view;
            this.A03.postDelayed(this.A02, 200L);
            return zA0V;
        }
        if (action != zA0V && action != 3 && action != 8) {
            return zA0V;
        }
        this.A03.removeCallbacks(this.A02);
        return zA0V;
    }
}
