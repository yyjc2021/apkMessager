package p000X;

import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;

/* renamed from: X.HiI, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C37085HiI extends Drawable {
    public static final Typeface A05 = Typeface.create("sans-serif-medium", 0);
    public float A00;
    public float A01;
    public Paint A02;
    public Paint A03;
    public String A04;

    @Override // android.graphics.drawable.Drawable
    public void draw(Canvas canvas) {
        Rect bounds = getBounds();
        float fCenterX = bounds.centerX();
        float fCenterY = bounds.centerY();
        float f = this.A00;
        canvas.drawCircle(fCenterX, fCenterY, f * this.A01 * 11.5f, this.A02);
        canvas.drawText(this.A04, bounds.centerX(), bounds.centerY() + (f * this.A01 * 5.5f), this.A03);
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicHeight() {
        return (int) (this.A00 * this.A01 * 11.5f * 2.0f);
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicWidth() {
        return (int) (this.A00 * this.A01 * 11.5f * 2.0f);
    }

    @Override // android.graphics.drawable.Drawable
    public int getOpacity() {
        int color = this.A02.getColor() >>> 24;
        if (color != 0) {
            return color != 255 ? -3 : -1;
        }
        return -2;
    }

    @Override // android.graphics.drawable.Drawable
    public void setAlpha(int i) {
        this.A02.setAlpha(i);
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public void setColorFilter(ColorFilter colorFilter) {
        this.A02.setColorFilter(colorFilter);
        invalidateSelf();
    }
}
