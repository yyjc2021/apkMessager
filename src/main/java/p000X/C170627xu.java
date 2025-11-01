package p000X;

import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Path;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;

/* renamed from: X.7xu, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C170627xu extends Drawable {
    public C1290065y A00;
    public final RectF A02 = new RectF();
    public final Path A01 = new Path();

    public static final void A00(C170627xu c170627xu) {
        Rect bounds = c170627xu.getBounds();
        C24750yX.A0C(bounds);
        if (c170627xu.A00 != null) {
            Path path = c170627xu.A01;
            path.rewind();
            float f = bounds.left;
            int i = bounds.top;
            C1290065y c1290065y = c170627xu.A00;
            if (c1290065y == null) {
                C24750yX.A0F(c1290065y);
            }
            path.moveTo(f, i + c1290065y.A02);
            C1290065y c1290065y2 = c170627xu.A00;
            if (c1290065y2 == null) {
                C24750yX.A0F(c1290065y2);
            }
            if (c1290065y2.A02 > 0) {
                RectF rectF = c170627xu.A02;
                int i2 = bounds.left;
                float f2 = i2;
                float f3 = bounds.top;
                C1290065y c1290065y3 = c170627xu.A00;
                if (c1290065y3 == null) {
                    C24750yX.A0F(c1290065y3);
                }
                float f4 = i2 + (c1290065y3.A02 * 2);
                int i3 = bounds.top;
                C1290065y c1290065y4 = c170627xu.A00;
                if (c1290065y4 == null) {
                    C24750yX.A0F(c1290065y4);
                }
                rectF.set(f2, f3, f4, i3 + (c1290065y4.A02 * 2));
                path.arcTo(rectF, 180.0f, 90.0f);
            }
            int i4 = bounds.right;
            C1290065y c1290065y5 = c170627xu.A00;
            if (c1290065y5 == null) {
                C24750yX.A0F(c1290065y5);
            }
            path.lineTo(i4 - c1290065y5.A03, bounds.top);
            C1290065y c1290065y6 = c170627xu.A00;
            if (c1290065y6 == null) {
                C24750yX.A0F(c1290065y6);
            }
            if (c1290065y6.A03 > 0) {
                RectF rectF2 = c170627xu.A02;
                int i5 = bounds.right;
                C1290065y c1290065y7 = c170627xu.A00;
                if (c1290065y7 == null) {
                    C24750yX.A0F(c1290065y7);
                }
                float f5 = i5 - (c1290065y7.A03 * 2);
                float f6 = bounds.top;
                float f7 = bounds.right;
                C1290065y c1290065y8 = c170627xu.A00;
                if (c1290065y8 == null) {
                    C24750yX.A0F(c1290065y8);
                }
                rectF2.set(f5, f6, f7, r4 + (c1290065y8.A03 * 2));
                path.arcTo(rectF2, 270.0f, 90.0f);
            }
            float f8 = bounds.right;
            int i6 = bounds.bottom;
            C1290065y c1290065y9 = c170627xu.A00;
            if (c1290065y9 == null) {
                C24750yX.A0F(c1290065y9);
            }
            path.lineTo(f8, i6 - c1290065y9.A01);
            C1290065y c1290065y10 = c170627xu.A00;
            if (c1290065y10 == null) {
                C24750yX.A0F(c1290065y10);
            }
            if (c1290065y10.A01 > 0) {
                RectF rectF3 = c170627xu.A02;
                int i7 = bounds.right;
                C1290065y c1290065y11 = c170627xu.A00;
                if (c1290065y11 == null) {
                    C24750yX.A0F(c1290065y11);
                }
                float f9 = i7 - (c1290065y11.A01 * 2);
                int i8 = bounds.bottom;
                C1290065y c1290065y12 = c170627xu.A00;
                if (c1290065y12 == null) {
                    C24750yX.A0F(c1290065y12);
                }
                rectF3.set(f9, i8 - (c1290065y12.A01 * 2), bounds.right, bounds.bottom);
                path.arcTo(rectF3, 0.0f, 90.0f);
            }
            int i9 = bounds.left;
            C1290065y c1290065y13 = c170627xu.A00;
            if (c1290065y13 == null) {
                C24750yX.A0F(c1290065y13);
            }
            path.lineTo(i9 + c1290065y13.A00, bounds.bottom);
            C1290065y c1290065y14 = c170627xu.A00;
            if (c1290065y14 == null) {
                C24750yX.A0F(c1290065y14);
            }
            if (c1290065y14.A00 > 0) {
                RectF rectF4 = c170627xu.A02;
                float f10 = bounds.left;
                int i10 = bounds.bottom;
                C1290065y c1290065y15 = c170627xu.A00;
                if (c1290065y15 == null) {
                    C24750yX.A0F(c1290065y15);
                }
                float f11 = i10 - (c1290065y15.A00 * 2);
                int i11 = bounds.left;
                C1290065y c1290065y16 = c170627xu.A00;
                if (c1290065y16 == null) {
                    C24750yX.A0F(c1290065y16);
                }
                rectF4.set(f10, f11, i11 + (c1290065y16.A00 * 2), bounds.bottom);
                path.arcTo(rectF4, 90.0f, 90.0f);
            }
            float f12 = bounds.left;
            int i12 = bounds.top;
            C1290065y c1290065y17 = c170627xu.A00;
            if (c1290065y17 == null) {
                C24750yX.A0F(c1290065y17);
            }
            path.lineTo(f12, i12 + c1290065y17.A02);
            path.close();
        }
    }

    @Override // android.graphics.drawable.Drawable
    public void draw(Canvas canvas) {
        C24750yX.A0G(canvas, 0);
        if (this.A00 != null) {
            canvas.save();
            canvas.clipPath(this.A01);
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
        A00(this);
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public void setAlpha(int i) {
    }

    @Override // android.graphics.drawable.Drawable
    public void setColorFilter(ColorFilter colorFilter) {
    }
}
