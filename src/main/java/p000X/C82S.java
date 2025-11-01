package p000X;

import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.LinearGradient;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Shader;
import android.graphics.drawable.Drawable;

/* renamed from: X.82S, reason: invalid class name */
/* loaded from: classes5.dex */
public class C82S extends Drawable {
    public int A00;
    public C21060A0n A01;
    public int A02;
    public int A03;
    public C1290065y A04;
    public boolean A05;
    public boolean A06;
    public final Path A07;
    public final Path A08;
    public final Rect A09;
    public final Paint A0A;
    public final Paint A0B;
    public final RectF A0C;
    public final C139036fE A0D = (C139036fE) AbstractC272018e.A05(67267);

    public C82S() {
        Paint paint = new Paint(1);
        this.A0B = paint;
        Paint paint2 = new Paint(1);
        this.A0A = paint2;
        this.A0C = new RectF();
        this.A08 = new Path();
        this.A07 = new Path();
        this.A09 = new Rect();
        this.A02 = 255;
        this.A00 = -1;
        paint.setColor(-1);
        paint2.setColor(-1);
        paint2.setAlpha(0);
        paint2.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.OVERLAY));
    }

    private final void A00() {
        C1290065y c1290065y;
        Rect bounds = getBounds();
        if (bounds == null || (c1290065y = this.A04) == null) {
            return;
        }
        if (!this.A05 || bounds.height() <= this.A03) {
            Path path = this.A08;
            path.reset();
            this.A07.reset();
            this.A09.setEmpty();
            path.moveTo(bounds.left, bounds.top + c1290065y.A02);
            A03(path, bounds, c1290065y);
            path.lineTo(bounds.right, bounds.bottom - c1290065y.A01);
            A02(path, bounds, c1290065y);
            path.close();
            return;
        }
        Path path2 = this.A08;
        path2.reset();
        Path path3 = this.A07;
        path3.reset();
        int i = c1290065y.A02;
        int i2 = c1290065y.A03;
        int iMax = (int) Math.max(i, i2);
        if (iMax > 0) {
            path2.moveTo(bounds.left, bounds.top + iMax);
            if (i < iMax) {
                path2.lineTo(bounds.left, bounds.top + i);
            }
            A03(path2, bounds, c1290065y);
            if (i2 < iMax) {
                path2.lineTo(bounds.right, bounds.top + iMax);
            }
            path2.close();
        }
        int i3 = c1290065y.A00;
        int i4 = c1290065y.A01;
        int iMax2 = (int) Math.max(i3, i4);
        if (iMax2 > 0) {
            path3.moveTo(bounds.right, bounds.bottom - iMax2);
            if (i4 < iMax2) {
                path3.lineTo(bounds.right, bounds.bottom - i4);
            }
            A02(path3, bounds, c1290065y);
            if (i3 < iMax2) {
                path3.lineTo(bounds.left, bounds.bottom - iMax2);
            }
            path3.close();
        }
        if (iMax + iMax2 < bounds.height()) {
            this.A09.set(bounds.left, bounds.top + iMax, bounds.right, bounds.bottom - iMax2);
        } else {
            this.A09.setEmpty();
        }
    }

    private final void A01(Canvas canvas, Paint paint) {
        Path path = this.A08;
        if (!path.isEmpty()) {
            canvas.drawPath(path, paint);
        }
        Path path2 = this.A07;
        if (!path2.isEmpty()) {
            canvas.drawPath(path2, paint);
        }
        Rect rect = this.A09;
        if (rect.isEmpty()) {
            return;
        }
        canvas.drawRect(rect, paint);
    }

    private final void A02(Path path, Rect rect, C1290065y c1290065y) {
        int i = c1290065y.A01;
        if (i > 0) {
            RectF rectF = this.A0C;
            int i2 = i * 2;
            rectF.set(r8 - i2, r3 - i2, rect.right, rect.bottom);
            path.arcTo(rectF, 0.0f, 90.0f);
        }
        path.lineTo(rect.left + i, rect.bottom);
        int i3 = c1290065y.A00;
        if (i3 > 0) {
            RectF rectF2 = this.A0C;
            int i4 = i3 * 2;
            rectF2.set(rect.left, r3 - i4, r5 + i4, rect.bottom);
            path.arcTo(rectF2, 90.0f, 90.0f);
        }
    }

    private final void A03(Path path, Rect rect, C1290065y c1290065y) {
        int i = c1290065y.A02;
        if (i > 0) {
            RectF rectF = this.A0C;
            int i2 = i * 2;
            rectF.set(rect.left, rect.top, r1 + i2, r3 + i2);
            path.arcTo(rectF, 180.0f, 90.0f);
        }
        int i3 = rect.right;
        int i4 = c1290065y.A03;
        path.lineTo(i3 - i4, rect.top);
        if (i4 > 0) {
            RectF rectF2 = this.A0C;
            int i5 = rect.right;
            int i6 = i4 * 2;
            rectF2.set(i5 - i6, rect.top, i5, r0 + i6);
            path.arcTo(rectF2, 270.0f, 90.0f);
        }
    }

    public static final void A04(C82S c82s) {
        Paint paint = c82s.A0A;
        paint.setColor(c82s.A00);
        paint.setAlpha(255 - c82s.A02);
        c82s.A0B.setAlpha(c82s.A02);
    }

    public final void A05(int i, boolean z) {
        Paint paint = this.A0B;
        if (i == paint.getColor() && z == this.A06) {
            return;
        }
        paint.setColor(i);
        paint.setXfermode(z ? this.A0D.A00 : null);
        this.A06 = z;
        A04(this);
        invalidateSelf();
    }

    public final void A06(C1290065y c1290065y) {
        if (c1290065y.equals(this.A04)) {
            return;
        }
        this.A04 = c1290065y;
        A00();
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public void draw(Canvas canvas) {
        LinearGradient linearGradient;
        C24750yX.A0G(canvas, 0);
        if (this.A04 != null) {
            if (!this.A05) {
                this.A03 = canvas.getMaximumBitmapHeight();
                this.A05 = true;
                if (getBounds().height() > this.A03) {
                    A00();
                }
            }
            Paint paint = this.A0B;
            C21060A0n c21060A0n = this.A01;
            if (c21060A0n != null) {
                Rect bounds = getBounds();
                C24750yX.A0C(bounds);
                if (c21060A0n.A01 == C0RG.A00) {
                    float f = bounds.top;
                    float f2 = c21060A0n.A00;
                    linearGradient = new LinearGradient(0.0f, f + f2, 0.0f, bounds.bottom - f2, c21060A0n.A02, (float[]) null, Shader.TileMode.CLAMP);
                } else {
                    float f3 = bounds.left;
                    float f4 = c21060A0n.A00;
                    linearGradient = new LinearGradient(f3 - f4, 0.0f, bounds.right + f4, 0.0f, c21060A0n.A02, (float[]) null, Shader.TileMode.CLAMP);
                }
            } else {
                linearGradient = null;
            }
            paint.setShader(linearGradient);
            A01(canvas, paint);
            if (!this.A06 || this.A02 == 255) {
                return;
            }
            A01(canvas, this.A0A);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public int getOpacity() {
        return -1;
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
        if (i != this.A02) {
            this.A02 = i;
            A04(this);
            invalidateSelf();
        }
    }

    @Override // android.graphics.drawable.Drawable
    public void setColorFilter(ColorFilter colorFilter) {
        Paint paint = this.A0B;
        if (C24750yX.areEqual(colorFilter, paint.getColorFilter())) {
            return;
        }
        paint.setColorFilter(colorFilter);
        invalidateSelf();
    }
}
