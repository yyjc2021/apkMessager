package p000X;

import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PathMeasure;
import android.graphics.drawable.Drawable;

/* renamed from: X.AvS, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C23013AvS extends Drawable {
    public float A00;
    public int A01;
    public ColorFilter A02;

    @Override // android.graphics.drawable.Drawable
    public void draw(Canvas canvas) {
        C24750yX.A0G(canvas, 0);
        Paint paint = new Paint();
        paint.setColor(-1);
        paint.setStyle(Paint.Style.STROKE);
        paint.setStrokeWidth(8.0f);
        paint.setAlpha(255);
        paint.setAntiAlias(true);
        Path path = new Path();
        PathMeasure pathMeasure = new PathMeasure(JFU.A00(AbstractC22355AkG.A01(this)), false);
        pathMeasure.getSegment(0.0f, this.A00 * pathMeasure.getLength(), path, true);
        canvas.drawPath(path, paint);
    }

    @Override // android.graphics.drawable.Drawable
    public int getOpacity() {
        return -1;
    }

    @Override // android.graphics.drawable.Drawable
    public void setAlpha(int i) {
        if (this.A01 != i) {
            this.A01 = i;
            invalidateSelf();
        }
    }

    @Override // android.graphics.drawable.Drawable
    public void setColorFilter(ColorFilter colorFilter) {
        if (C24750yX.areEqual(this.A02, colorFilter)) {
            return;
        }
        this.A02 = colorFilter;
        invalidateSelf();
    }
}
