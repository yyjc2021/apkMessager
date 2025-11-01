package p000X;

import android.graphics.drawable.Drawable;
import android.os.SystemClock;
import android.view.View;

/* renamed from: X.Jve */
/* loaded from: classes8.dex */
public final class C42111Jve implements Drawable.Callback {
    public final /* synthetic */ C37159Hjd A00;

    public C42111Jve(C37159Hjd c37159Hjd) {
        this.A00 = c37159Hjd;
    }

    @Override // android.graphics.drawable.Drawable.Callback
    public void invalidateDrawable(Drawable drawable) {
        C37159Hjd c37159Hjd = this.A00;
        View view = c37159Hjd.A01;
        if (view != null) {
            view.invalidate();
            return;
        }
        Drawable drawable2 = c37159Hjd.A00;
        if (drawable2 != null) {
            drawable2.invalidateSelf();
        }
    }

    @Override // android.graphics.drawable.Drawable.Callback
    public void scheduleDrawable(Drawable drawable, Runnable runnable, long j) {
        C37159Hjd c37159Hjd = this.A00;
        View view = c37159Hjd.A01;
        if (view != null) {
            view.postDelayed(runnable, j - SystemClock.uptimeMillis());
            return;
        }
        Drawable drawable2 = c37159Hjd.A00;
        if (drawable2 != null) {
            drawable2.scheduleSelf(runnable, j);
        }
    }

    @Override // android.graphics.drawable.Drawable.Callback
    public void unscheduleDrawable(Drawable drawable, Runnable runnable) {
        C37159Hjd c37159Hjd = this.A00;
        View view = c37159Hjd.A01;
        if (view != null) {
            view.removeCallbacks(runnable);
            return;
        }
        Drawable drawable2 = c37159Hjd.A00;
        if (drawable2 != null) {
            drawable2.unscheduleSelf(runnable);
        }
    }
}
