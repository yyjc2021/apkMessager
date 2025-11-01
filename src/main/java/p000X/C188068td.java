package p000X;

import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;

/* renamed from: X.8td, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public class C188068td extends Drawable {
    public float A00;
    public int A01;
    public ColorFilter A02;
    public final Paint A03;
    public final Paint A04;
    public final Paint A05;
    public final int A06;
    public final int A07;
    public final RectF A08;

    public C188068td(C41731sB c41731sB) {
        this.A06 = C2H6.A00(c41731sB, Double.doubleToRawLongBits(52.0d));
        this.A07 = C2H6.A00(c41731sB, Double.doubleToRawLongBits(36.0d));
        int iA00 = C2H6.A00(c41731sB, Double.doubleToRawLongBits(3.0d));
        this.A08 = new RectF();
        this.A01 = 255;
        Paint paint = new Paint();
        paint.setColor(Color.argb(97, 0, 0, 0));
        paint.setStyle(Paint.Style.FILL);
        this.A03 = paint;
        Paint paint2 = new Paint();
        paint2.setColor(Color.argb(74, 255, 255, 255));
        Paint.Style style = Paint.Style.STROKE;
        paint2.setStyle(style);
        float f = iA00;
        paint2.setStrokeWidth(f);
        this.A05 = paint2;
        Paint paint3 = new Paint();
        paint3.setColor(-1);
        paint3.setStyle(style);
        paint3.setStrokeWidth(f);
        paint3.setStrokeCap(Paint.Cap.ROUND);
        this.A04 = paint3;
    }

    public float A00() {
        return this instanceof C1729685v ? (float) ((C1729685v) this).A00.A09.A00 : this.A00;
    }

    @Override // android.graphics.drawable.Drawable
    public void draw(Canvas canvas) {
        C24750yX.A0G(canvas, 0);
        float fCenterX = getBounds().centerX();
        float fCenterY = getBounds().centerY();
        canvas.drawCircle(fCenterX, fCenterY, this.A06 * 0.5f, this.A03);
        float f = this.A07 * 0.5f;
        if (A00() >= 1.0f) {
            canvas.drawCircle(fCenterX, fCenterY, f, this.A04);
            return;
        }
        canvas.drawCircle(fCenterX, fCenterY, f, this.A05);
        if (A00() >= 0.0f) {
            RectF rectF = this.A08;
            rectF.set(fCenterX - f, fCenterY - f, fCenterX + f, fCenterY + f);
            canvas.drawArc(rectF, 270.0f, A00() * 360.0f, false, this.A04);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicHeight() {
        return this.A06;
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicWidth() {
        return this.A06;
    }

    @Override // android.graphics.drawable.Drawable
    public int getOpacity() {
        return -3;
    }

    @Override // android.graphics.drawable.Drawable
    public void setAlpha(int i) {
        if (this.A01 != i) {
            this.A01 = i;
            C22397Akx c22397Akx = new C22397Akx(i, 25);
            c22397Akx.invoke(this.A03);
            c22397Akx.invoke(this.A05);
            c22397Akx.invoke(this.A04);
            invalidateSelf();
        }
    }

    @Override // android.graphics.drawable.Drawable
    public void setColorFilter(ColorFilter colorFilter) {
        if (C24750yX.areEqual(this.A02, colorFilter)) {
            return;
        }
        this.A02 = colorFilter;
        C187238rR c187238rR = new C187238rR(colorFilter, 44);
        c187238rR.invoke(this.A03);
        c187238rR.invoke(this.A05);
        c187238rR.invoke(this.A04);
        invalidateSelf();
    }
}
