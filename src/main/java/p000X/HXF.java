package p000X;

import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;

/* loaded from: classes8.dex */
public final class HXF extends Drawable {
    public final Paint A00;
    public final Paint A01;
    public final int A02;
    public final int A03;
    public final int A04;
    public final int A05;
    public final int A06;
    public final Path A07;
    public final Path A08;
    public final RectF A09;
    public final RectF A0A;
    public final boolean A0B;

    public HXF(int i, int i2, int i3, int i4, int i5, boolean z) {
        Path path;
        this.A05 = i3;
        this.A03 = i4;
        this.A02 = i5;
        this.A0B = z;
        if (z || !(i4 == 0 || i3 == 15)) {
            this.A07 = new Path();
            path = new Path();
        } else {
            path = null;
        }
        this.A08 = path;
        Path path2 = this.A07;
        if (path2 != null && z) {
            path2.setFillType(Path.FillType.EVEN_ODD);
        }
        this.A04 = i;
        Paint paint = new Paint();
        this.A00 = paint;
        paint.setColor(i);
        paint.setStyle(Paint.Style.FILL);
        paint.setStrokeWidth(0.0f);
        if (i4 > 0) {
            paint.setAntiAlias(true);
        }
        this.A06 = i2;
        Paint paint2 = new Paint();
        this.A01 = paint2;
        paint2.setColor(i2);
        paint2.setStyle(Paint.Style.STROKE);
        paint2.setStrokeWidth(i5);
        if (i4 > 0) {
            paint2.setAntiAlias(true);
        }
        this.A09 = new RectF();
        this.A0A = new RectF();
    }

    private final void A00(Canvas canvas, Paint paint, Path path) {
        Paint.Style style = paint.getStyle();
        if (paint.getAlpha() == 0 && paint.getColorFilter() == null) {
            return;
        }
        if (style == Paint.Style.STROKE && this.A02 == 0) {
            return;
        }
        if (path != null) {
            canvas.drawPath(path, paint);
            return;
        }
        int i = this.A03;
        if (i <= 0) {
            canvas.drawRect(this.A0A, paint);
        } else {
            float f = i;
            canvas.drawRoundRect(this.A0A, f, f, paint);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public void draw(Canvas canvas) {
        C24750yX.A0G(canvas, 0);
        A00(canvas, this.A00, this.A07);
        A00(canvas, this.A01, this.A08);
    }

    @Override // android.graphics.drawable.Drawable
    public int getOpacity() {
        return (this.A03 == 0 && this.A00.getAlpha() == 255 && this.A01.getAlpha() == 255) ? -1 : -3;
    }

    @Override // android.graphics.drawable.Drawable
    public void onBoundsChange(Rect rect) {
        Path path;
        C24750yX.A0G(rect, 0);
        super.onBoundsChange(rect);
        RectF rectF = this.A09;
        rectF.set(rect);
        int i = this.A02 / 2;
        RectF rectF2 = this.A0A;
        rectF2.set(rect);
        float f = i + 0.0f;
        rectF2.inset(f, f);
        Path path2 = this.A07;
        if (path2 == null || (path = this.A08) == null) {
            return;
        }
        int i2 = this.A03;
        int i3 = this.A05;
        boolean z = this.A0B;
        float f2 = (i3 & 1) == 1 ? i2 : 0;
        float f3 = (i3 & 2) == 2 ? i2 : 0;
        float f4 = (i3 & 4) == 4 ? i2 : 0;
        if ((i3 & 8) != 8) {
            i2 = 0;
        }
        float[] fArr = {f2, f2, f3, f3, 0.0f, 0.0f, 0.0f, 0.0f};
        AbstractC36439HSu.A1Y(fArr, f4, i2);
        path2.reset();
        path.reset();
        if (z) {
            path2.addRect(rectF, Path.Direction.CW);
        }
        Path.Direction direction = Path.Direction.CW;
        path2.addRoundRect(rectF2, fArr, direction);
        path.addRoundRect(rectF2, fArr, direction);
    }

    @Override // android.graphics.drawable.Drawable
    public void setAlpha(int i) {
        float f = i / 255.0f;
        AbstractC36435HSq.A1P((Color.alpha(this.A04) / 255.0f) * f, 255.0f, this.A00);
        AbstractC36435HSq.A1P(f * (Color.alpha(this.A06) / 255.0f), 255.0f, this.A01);
    }

    @Override // android.graphics.drawable.Drawable
    public void setColorFilter(ColorFilter colorFilter) {
        this.A00.setColorFilter(colorFilter);
        this.A01.setColorFilter(colorFilter);
    }
}
