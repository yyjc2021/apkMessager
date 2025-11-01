package p000X;

import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;

/* renamed from: X.Hi0, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C37067Hi0 extends Drawable {
    public int A00;
    public int A01;
    public int A02;
    public int A03;
    public int A04;
    public int A05;
    public int A06;
    public int A07;
    public int A08;
    public Paint A09;
    public Rect A0A;
    public RectF A0B;

    @Override // android.graphics.drawable.Drawable
    public void draw(Canvas canvas) {
        Rect rect = this.A0A;
        copyBounds(rect);
        RectF rectF = this.A0B;
        rectF.set(rect);
        Paint paint = this.A09;
        paint.setColor(this.A06);
        Paint.Style style = Paint.Style.FILL;
        paint.setStyle(style);
        canvas.drawRect(rectF, paint);
        int i = this.A01;
        float f = i;
        float f2 = f / 2.0f;
        rectF.inset(f2, f2);
        float f3 = rectF.left + this.A05;
        rectF.left = f3;
        float f4 = rectF.right - this.A07;
        rectF.right = f4;
        if (f4 < f3) {
            rectF.right = f3;
        }
        float f5 = rectF.top + this.A08;
        rectF.top = f5;
        float f6 = rectF.bottom - this.A02;
        rectF.bottom = f6;
        if (f6 < f5) {
            rectF.bottom = f5;
        }
        paint.setColor(this.A04);
        paint.setStyle(style);
        int i2 = this.A03;
        if (i2 == 0) {
            canvas.drawRect(rectF, paint);
        } else {
            float f7 = i2;
            canvas.drawRoundRect(rectF, f7, f7, paint);
        }
        if (i > 0) {
            AbstractC36437HSs.A17(this.A00, paint);
            paint.setStrokeWidth(f);
            if (i2 == 0) {
                canvas.drawRect(rectF, paint);
            } else {
                float f8 = i2;
                canvas.drawRoundRect(rectF, f8, f8, paint);
            }
        }
    }

    @Override // android.graphics.drawable.Drawable
    public int getOpacity() {
        return -1;
    }

    @Override // android.graphics.drawable.Drawable
    public void setAlpha(int i) {
        this.A09.setAlpha(i);
    }

    @Override // android.graphics.drawable.Drawable
    public void setColorFilter(ColorFilter colorFilter) {
        this.A09.setColorFilter(colorFilter);
    }
}
