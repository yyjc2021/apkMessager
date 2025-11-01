package p000X;

import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;

/* renamed from: X.99P, reason: invalid class name */
/* loaded from: classes5.dex */
public final class C99P extends Drawable {
    public int A00;
    public Paint A01;
    public Path A02;

    @Override // android.graphics.drawable.Drawable
    public void draw(Canvas canvas) {
        C24750yX.A0G(canvas, 0);
        Path path = this.A02;
        if (path == null) {
            path = new Path();
            this.A02 = path;
            Rect bounds = getBounds();
            C24750yX.A0C(bounds);
            Paint paint = this.A01;
            float strokeWidth = paint.getStrokeCap() == Paint.Cap.BUTT ? 0.0f : paint.getStrokeWidth() / 2.0f;
            if (this.A00 == 1) {
                float fCenterX = bounds.centerX();
                path.moveTo(fCenterX, bounds.top + strokeWidth);
                path.lineTo(fCenterX, bounds.bottom - strokeWidth);
            } else {
                float fCenterY = bounds.centerY();
                path.moveTo(bounds.left + strokeWidth, fCenterY);
                path.lineTo(bounds.right - strokeWidth, fCenterY);
            }
        }
        canvas.drawPath(path, this.A01);
    }

    @Override // android.graphics.drawable.Drawable
    public int getOpacity() {
        return -3;
    }

    @Override // android.graphics.drawable.Drawable
    public void setAlpha(int i) {
        this.A01.setAlpha(i);
    }

    @Override // android.graphics.drawable.Drawable
    public void setColorFilter(ColorFilter colorFilter) {
        this.A01.setColorFilter(colorFilter);
    }
}
