package p000X;

import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;

/* renamed from: X.Avb, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public abstract class AbstractC23022Avb extends Drawable implements Drawable.Callback {
    public static int A00(Canvas canvas, Drawable drawable, float f) {
        float fCenterX = drawable.getBounds().centerX();
        float f2 = drawable.getBounds().top;
        int iSave = canvas.save();
        canvas.scale(1.0f, f, fCenterX, f2);
        return iSave;
    }

    public static void A01(Rect rect, RectF rectF) {
        rectF.set(new RectF(rect.left, rect.top, rect.right, rect.bottom));
    }

    @Override // android.graphics.drawable.Drawable.Callback
    public void invalidateDrawable(Drawable drawable) {
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable.Callback
    public void scheduleDrawable(Drawable drawable, Runnable runnable, long j) {
        C24750yX.A0G(runnable, 1);
        scheduleSelf(runnable, j);
    }

    @Override // android.graphics.drawable.Drawable.Callback
    public void unscheduleDrawable(Drawable drawable, Runnable runnable) {
        C24750yX.A0G(runnable, 1);
        unscheduleSelf(runnable);
    }
}
