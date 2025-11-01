package p000X;

import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;

/* renamed from: X.AvW, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C23017AvW extends Drawable {
    public float A00;
    public final Paint A01;
    public final Paint A02;
    public final RectF A03 = new RectF();

    public C23017AvW() {
        Paint paint = new Paint(1);
        this.A02 = paint;
        Paint.Style style = Paint.Style.STROKE;
        paint.setStyle(style);
        Paint paint2 = new Paint(1);
        this.A01 = paint2;
        paint2.setStyle(style);
        paint2.setColor(-1);
        paint2.setAlpha(80);
    }

    @Override // android.graphics.drawable.Drawable
    public void draw(Canvas canvas) {
        C24750yX.A0G(canvas, 0);
        C24750yX.A0C(getBounds());
        RectF rectF = this.A03;
        rectF.left = r1.left;
        rectF.top = r1.top;
        rectF.right = r1.right;
        rectF.bottom = r1.bottom;
        canvas.drawArc(rectF, 0.0f, 360.0f, false, this.A01);
        canvas.drawArc(rectF, -90.0f, this.A00 * 360.0f, false, this.A02);
    }

    @Override // android.graphics.drawable.Drawable
    public int getOpacity() {
        return 1;
    }

    @Override // android.graphics.drawable.Drawable
    public void setAlpha(int i) {
        this.A02.setAlpha(i);
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public void setColorFilter(ColorFilter colorFilter) {
    }
}
