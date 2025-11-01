package p000X;

import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;

/* renamed from: X.Hih, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C37110Hih extends Drawable implements Drawable.Callback {
    public float A00;
    public int A01;
    public Path A02;
    public boolean A03;
    public boolean A04;
    public boolean A05;
    public final Paint A06;
    public final RectF A07;

    public C37110Hih() {
        Paint paintA0U = AbstractC36435HSq.A0U();
        this.A06 = paintA0U;
        paintA0U.setFlags(1);
        paintA0U.setTextAlign(Paint.Align.CENTER);
        this.A07 = AbstractC36435HSq.A0a();
        this.A04 = false;
        this.A05 = false;
    }

    @Override // android.graphics.drawable.Drawable
    public void draw(Canvas canvas) {
        Rect bounds = getBounds();
        canvas.save();
        Path path = this.A02;
        if (path != null) {
            canvas.clipPath(path);
        }
        if (this.A03) {
            Paint paint = this.A06;
            int color = paint.getColor();
            paint.setColor(this.A01);
            RectF rectF = this.A07;
            rectF.set(bounds);
            if (this.A04) {
                canvas.drawOval(rectF, paint);
            } else if (this.A05) {
                float f = this.A00;
                canvas.drawRoundRect(rectF, f, f, paint);
            } else {
                canvas.drawRect(rectF, paint);
            }
            AbstractC36435HSq.A1Q(paint);
            paint.setStrokeWidth(0.0f);
            paint.setColor(0);
            if (this.A04) {
                canvas.drawOval(rectF, paint);
            } else if (this.A05) {
                float f2 = this.A00;
                canvas.drawRoundRect(rectF, f2, f2, paint);
            } else {
                canvas.drawRect(rectF, paint);
            }
            AbstractC36435HSq.A1R(paint);
            paint.setColor(color);
        }
        canvas.restore();
    }

    @Override // android.graphics.drawable.Drawable
    public int getOpacity() {
        return -3;
    }

    @Override // android.graphics.drawable.Drawable.Callback
    public void invalidateDrawable(Drawable drawable) {
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable.Callback
    public void scheduleDrawable(Drawable drawable, Runnable runnable, long j) {
        scheduleSelf(runnable, j);
    }

    @Override // android.graphics.drawable.Drawable
    public void setAlpha(int i) {
        this.A06.setAlpha(i);
    }

    @Override // android.graphics.drawable.Drawable
    public void setColorFilter(ColorFilter colorFilter) {
        this.A06.setColorFilter(colorFilter);
    }

    @Override // android.graphics.drawable.Drawable.Callback
    public void unscheduleDrawable(Drawable drawable, Runnable runnable) {
        unscheduleSelf(runnable);
    }
}
