package p000X;

import android.os.SystemClock;
import android.view.MotionEvent;
import android.view.animation.AnimationUtils;

/* loaded from: classes8.dex */
public final class KQX implements Runnable {
    public static final String __redex_internal_original_name = "AutoScrollHelper$ScrollAnimationRunnable";
    public final /* synthetic */ ViewOnTouchListenerC42256K0n A00;

    public KQX(ViewOnTouchListenerC42256K0n viewOnTouchListenerC42256K0n) {
        this.A00 = viewOnTouchListenerC42256K0n;
    }

    @Override // java.lang.Runnable
    public void run() {
        ViewOnTouchListenerC42256K0n viewOnTouchListenerC42256K0n = this.A00;
        if (viewOnTouchListenerC42256K0n.A08) {
            if (viewOnTouchListenerC42256K0n.A0B) {
                viewOnTouchListenerC42256K0n.A0B = false;
                C41628Jkj c41628Jkj = viewOnTouchListenerC42256K0n.A05;
                long jCurrentAnimationTimeMillis = AnimationUtils.currentAnimationTimeMillis();
                c41628Jkj.A06 = jCurrentAnimationTimeMillis;
                c41628Jkj.A07 = -1L;
                c41628Jkj.A05 = jCurrentAnimationTimeMillis;
                c41628Jkj.A00 = 0.5f;
            }
            C41628Jkj c41628Jkj2 = viewOnTouchListenerC42256K0n.A05;
            if ((c41628Jkj2.A07 > 0 && AnimationUtils.currentAnimationTimeMillis() > c41628Jkj2.A07 + c41628Jkj2.A02) || !viewOnTouchListenerC42256K0n.A02()) {
                viewOnTouchListenerC42256K0n.A08 = false;
                return;
            }
            if (viewOnTouchListenerC42256K0n.A0A) {
                viewOnTouchListenerC42256K0n.A0A = false;
                long jUptimeMillis = SystemClock.uptimeMillis();
                MotionEvent motionEventObtain = MotionEvent.obtain(jUptimeMillis, jUptimeMillis, 3, 0.0f, 0.0f, 0);
                viewOnTouchListenerC42256K0n.A02.onTouchEvent(motionEventObtain);
                motionEventObtain.recycle();
            }
            if (c41628Jkj2.A05 == 0) {
                throw AnonymousClass001.A0T("Cannot compute scroll delta before calling start()");
            }
            long jCurrentAnimationTimeMillis2 = AnimationUtils.currentAnimationTimeMillis();
            float fA00 = C41628Jkj.A00(c41628Jkj2, jCurrentAnimationTimeMillis2);
            long j = jCurrentAnimationTimeMillis2 - c41628Jkj2.A05;
            c41628Jkj2.A05 = jCurrentAnimationTimeMillis2;
            viewOnTouchListenerC42256K0n.A04.scrollListBy((int) (j * (((-4.0f) * fA00 * fA00) + (fA00 * 4.0f)) * c41628Jkj2.A01));
            viewOnTouchListenerC42256K0n.A02.postOnAnimation(this);
        }
    }
}
