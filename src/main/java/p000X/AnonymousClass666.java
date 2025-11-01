package p000X;

import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;

/* renamed from: X.666, reason: invalid class name */
/* loaded from: classes4.dex */
public final class AnonymousClass666 extends Drawable {
    public C1290065y A00;
    public boolean A01;
    public final Paint A02;
    public final Paint A03;
    public final Path A04;
    public final Path A05;
    public final Path A06;
    public final Path A07;
    public final RectF A08;

    public AnonymousClass666() {
        Paint paint = new Paint(1);
        this.A03 = paint;
        Paint paint2 = new Paint(1);
        this.A02 = paint2;
        this.A08 = new RectF();
        this.A06 = new Path();
        this.A07 = new Path();
        this.A04 = new Path();
        this.A05 = new Path();
        paint.setColor(-1);
        paint2.setColor(0);
        paint2.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.CLEAR));
    }

    private final void A00() {
        Rect bounds = getBounds();
        C24750yX.A0C(bounds);
        C1290065y c1290065y = this.A00;
        if (c1290065y != null) {
            int i = c1290065y.A02;
            if (i > 0) {
                RectF rectF = this.A08;
                int i2 = i * 2;
                rectF.set(bounds.left, bounds.top, r1 + i2, r7 + i2);
                Path path = this.A06;
                path.reset();
                path.moveTo(bounds.left, bounds.top);
                C1290065y c1290065y2 = this.A00;
                if (c1290065y2 == null) {
                    C24750yX.A0F(c1290065y2);
                }
                path.rLineTo(0.0f, c1290065y2.A02);
                path.arcTo(rectF, 180.0f, 90.0f);
                path.close();
            }
            C1290065y c1290065y3 = this.A00;
            if (c1290065y3 == null) {
                C24750yX.A0F(c1290065y3);
            }
            if (c1290065y3.A03 > 0) {
                RectF rectF2 = this.A08;
                int i3 = bounds.right;
                C1290065y c1290065y4 = this.A00;
                if (c1290065y4 == null) {
                    C24750yX.A0F(c1290065y4);
                }
                float f = i3 - (c1290065y4.A03 * 2);
                float f2 = bounds.top;
                float f3 = bounds.right;
                C1290065y c1290065y5 = this.A00;
                if (c1290065y5 == null) {
                    C24750yX.A0F(c1290065y5);
                }
                rectF2.set(f, f2, f3, r9 + (c1290065y5.A03 * 2));
                Path path2 = this.A07;
                path2.reset();
                path2.moveTo(bounds.right, bounds.top);
                C1290065y c1290065y6 = this.A00;
                if (c1290065y6 == null) {
                    C24750yX.A0F(c1290065y6);
                }
                path2.rLineTo(0.0f, c1290065y6.A03);
                path2.arcTo(rectF2, 0.0f, -90.0f);
                path2.close();
            }
            C1290065y c1290065y7 = this.A00;
            if (c1290065y7 == null) {
                C24750yX.A0F(c1290065y7);
            }
            if (c1290065y7.A00 > 0) {
                RectF rectF3 = this.A08;
                float f4 = bounds.left;
                int i4 = bounds.bottom;
                C1290065y c1290065y8 = this.A00;
                if (c1290065y8 == null) {
                    C24750yX.A0F(c1290065y8);
                }
                float f5 = i4 - (c1290065y8.A00 * 2);
                int i5 = bounds.left;
                C1290065y c1290065y9 = this.A00;
                if (c1290065y9 == null) {
                    C24750yX.A0F(c1290065y9);
                }
                rectF3.set(f4, f5, i5 + (c1290065y9.A00 * 2), bounds.bottom);
                Path path3 = this.A04;
                path3.reset();
                path3.moveTo(bounds.left, bounds.bottom);
                C1290065y c1290065y10 = this.A00;
                if (c1290065y10 == null) {
                    C24750yX.A0F(c1290065y10);
                }
                path3.rLineTo(0.0f, -c1290065y10.A00);
                path3.arcTo(rectF3, 180.0f, -90.0f);
                path3.close();
            }
            C1290065y c1290065y11 = this.A00;
            if (c1290065y11 == null) {
                C24750yX.A0F(c1290065y11);
            }
            if (c1290065y11.A01 > 0) {
                RectF rectF4 = this.A08;
                int i6 = bounds.right;
                C1290065y c1290065y12 = this.A00;
                if (c1290065y12 == null) {
                    C24750yX.A0F(c1290065y12);
                }
                float f6 = i6 - (c1290065y12.A01 * 2);
                int i7 = bounds.bottom;
                C1290065y c1290065y13 = this.A00;
                if (c1290065y13 == null) {
                    C24750yX.A0F(c1290065y13);
                }
                rectF4.set(f6, i7 - (c1290065y13.A01 * 2), bounds.right, bounds.bottom);
                Path path4 = this.A05;
                path4.reset();
                path4.moveTo(bounds.right, bounds.bottom);
                C1290065y c1290065y14 = this.A00;
                if (c1290065y14 == null) {
                    C24750yX.A0F(c1290065y14);
                }
                path4.rLineTo(0.0f, -c1290065y14.A01);
                path4.arcTo(rectF4, 0.0f, 90.0f);
                path4.close();
            }
        }
    }

    public final void A01(C1290065y c1290065y) {
        if (C24750yX.areEqual(c1290065y, this.A00)) {
            return;
        }
        this.A00 = c1290065y;
        A00();
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public void draw(Canvas canvas) {
        C24750yX.A0G(canvas, 0);
        C1290065y c1290065y = this.A00;
        if (c1290065y != null) {
            if (c1290065y.A02 > 0) {
                canvas.drawPath(this.A06, this.A01 ? this.A02 : this.A03);
            }
            C1290065y c1290065y2 = this.A00;
            if (c1290065y2 == null) {
                C24750yX.A0F(c1290065y2);
            }
            if (c1290065y2.A03 > 0) {
                canvas.drawPath(this.A07, this.A01 ? this.A02 : this.A03);
            }
            C1290065y c1290065y3 = this.A00;
            if (c1290065y3 == null) {
                C24750yX.A0F(c1290065y3);
            }
            if (c1290065y3.A00 > 0) {
                canvas.drawPath(this.A04, this.A01 ? this.A02 : this.A03);
            }
            C1290065y c1290065y4 = this.A00;
            if (c1290065y4 == null) {
                C24750yX.A0F(c1290065y4);
            }
            if (c1290065y4.A01 > 0) {
                canvas.drawPath(this.A05, this.A01 ? this.A02 : this.A03);
            }
        }
    }

    @Override // android.graphics.drawable.Drawable
    public int getOpacity() {
        return -3;
    }

    @Override // android.graphics.drawable.Drawable
    public void onBoundsChange(Rect rect) {
        C24750yX.A0G(rect, 0);
        super.onBoundsChange(rect);
        A00();
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public void setAlpha(int i) {
        Paint paint = this.A03;
        if (i != paint.getAlpha()) {
            paint.setAlpha(i);
            invalidateSelf();
        }
    }

    @Override // android.graphics.drawable.Drawable
    public void setColorFilter(ColorFilter colorFilter) {
        Paint paint = this.A03;
        if (C24750yX.areEqual(colorFilter, paint.getColorFilter())) {
            return;
        }
        paint.setColorFilter(colorFilter);
        invalidateSelf();
    }
}
