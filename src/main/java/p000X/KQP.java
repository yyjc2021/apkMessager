package p000X;

import android.os.SystemClock;
import android.view.MotionEvent;
import android.view.View;

/* loaded from: classes8.dex */
public final class KQP implements Runnable {
    public static final String __redex_internal_original_name = "ForwardingListener$TriggerLongPress";
    public final /* synthetic */ AbstractViewOnTouchListenerC42257K0o A00;

    public KQP(AbstractViewOnTouchListenerC42257K0o abstractViewOnTouchListenerC42257K0o) {
        this.A00 = abstractViewOnTouchListenerC42257K0o;
    }

    @Override // java.lang.Runnable
    public void run() {
        AbstractViewOnTouchListenerC42257K0o abstractViewOnTouchListenerC42257K0o = this.A00;
        AbstractViewOnTouchListenerC42257K0o.A00(abstractViewOnTouchListenerC42257K0o);
        View view = abstractViewOnTouchListenerC42257K0o.A07;
        if (view.isEnabled() && !view.isLongClickable() && abstractViewOnTouchListenerC42257K0o.A02()) {
            view.getParent().requestDisallowInterceptTouchEvent(true);
            long jUptimeMillis = SystemClock.uptimeMillis();
            MotionEvent motionEventObtain = MotionEvent.obtain(jUptimeMillis, jUptimeMillis, 3, 0.0f, 0.0f, 0);
            view.onTouchEvent(motionEventObtain);
            motionEventObtain.recycle();
            abstractViewOnTouchListenerC42257K0o.A03 = true;
        }
    }
}
