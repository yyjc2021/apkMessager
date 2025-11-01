package p000X;

import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;

/* renamed from: X.Hig */
/* loaded from: classes8.dex */
public final class C37109Hig extends Drawable implements Drawable.Callback {
    public C273418w A00;
    public C37097HiU A01;

    @Override // android.graphics.drawable.Drawable
    public void draw(Canvas canvas) {
        C24750yX.A0G(canvas, 0);
        float fA0C = AbstractC36437HSs.A0C(this);
        C37097HiU c37097HiU = this.A01;
        float fMin = Math.min(1.0f, fA0C / c37097HiU.A00);
        canvas.save();
        canvas.scale(fMin, fMin, getBounds().exactCenterX(), getBounds().exactCenterY());
        c37097HiU.draw(canvas);
        canvas.restore();
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicHeight() {
        return this.A01.A00;
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicWidth() {
        return this.A01.A02;
    }

    @Override // android.graphics.drawable.Drawable
    public int getOpacity() {
        return -3;
    }

    @Override // android.graphics.drawable.Drawable.Callback
    public void invalidateDrawable(Drawable drawable) {
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public void onBoundsChange(Rect rect) {
        C24750yX.A0G(rect, 0);
        this.A01.setBounds((int) (rect.exactCenterX() - (this.A01.A02 / 2.0f)), (int) (rect.exactCenterY() - (this.A01.A00 / 2.0f)), (int) (rect.exactCenterX() + (this.A01.A02 / 2.0f)), (int) (rect.exactCenterY() + (this.A01.A00 / 2.0f)));
    }

    @Override // android.graphics.drawable.Drawable.Callback
    public void scheduleDrawable(Drawable drawable, Runnable runnable, long j) {
    }

    @Override // android.graphics.drawable.Drawable
    public void setAlpha(int i) {
        this.A01.setAlpha(i);
    }

    @Override // android.graphics.drawable.Drawable
    public void setColorFilter(ColorFilter colorFilter) {
        if (colorFilter != null) {
            this.A01.setColorFilter(colorFilter);
        }
    }

    @Override // android.graphics.drawable.Drawable.Callback
    public void unscheduleDrawable(Drawable drawable, Runnable runnable) {
    }
}
