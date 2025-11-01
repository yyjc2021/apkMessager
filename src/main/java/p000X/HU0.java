package p000X;

import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Matrix;
import android.graphics.Path;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import java.util.Arrays;

/* loaded from: classes8.dex */
public abstract class HU0 extends Drawable implements InterfaceC44597KzH, InterfaceC162117iD {
    public Matrix A00;
    public Matrix A01;
    public RectF A02;
    public float[] A04;
    public InterfaceC44418KwM A06;
    public final Drawable A0N;
    public boolean A0B = false;
    public boolean A0C = false;
    public float A09 = 0.0f;
    public final Path A0R = AbstractC36435HSq.A0W();
    public boolean A03 = true;
    public int A0A = 0;
    public final Path A0Q = AbstractC36435HSq.A0W();
    public final float[] A0P = new float[8];
    public final float[] A0O = new float[8];
    public final RectF A0M = AbstractC36435HSq.A0a();
    public final RectF A0L = AbstractC36435HSq.A0a();
    public final RectF A0J = AbstractC36435HSq.A0a();
    public final RectF A0K = AbstractC36435HSq.A0a();
    public final Matrix A0D = AbstractC36435HSq.A0T();
    public final Matrix A0G = AbstractC36435HSq.A0T();
    public final Matrix A0F = AbstractC36435HSq.A0T();
    public final Matrix A0H = AbstractC36435HSq.A0T();
    public final Matrix A0E = AbstractC36435HSq.A0T();
    public final Matrix A0I = AbstractC36435HSq.A0T();
    public float A05 = 0.0f;
    public boolean A08 = false;
    public boolean A07 = true;

    public HU0(Drawable drawable) {
        this.A0N = drawable;
    }

    public void A00() {
        float[] fArr;
        float[] fArr2;
        if (this.A07) {
            Path path = this.A0Q;
            path.reset();
            RectF rectF = this.A0M;
            float f = this.A09 / 2.0f;
            rectF.inset(f, f);
            if (this.A0B) {
                path.addCircle(rectF.centerX(), rectF.centerY(), AbstractC36438HSt.A06(rectF), Path.Direction.CW);
            } else {
                int i = 0;
                while (true) {
                    fArr = this.A0O;
                    if (i >= fArr.length) {
                        break;
                    }
                    fArr[i] = (this.A0P[i] + this.A05) - (this.A09 / 2.0f);
                    i++;
                }
                path.addRoundRect(rectF, fArr, Path.Direction.CW);
            }
            float f2 = (-this.A09) / 2.0f;
            rectF.inset(f2, f2);
            Path path2 = this.A0R;
            path2.reset();
            float f3 = this.A05 + (this.A08 ? this.A09 : 0.0f);
            rectF.inset(f3, f3);
            if (this.A0B) {
                path2.addCircle(rectF.centerX(), rectF.centerY(), AbstractC36438HSt.A06(rectF), Path.Direction.CW);
            } else {
                if (this.A08) {
                    fArr2 = this.A04;
                    if (fArr2 == null) {
                        fArr2 = new float[8];
                        this.A04 = fArr2;
                    }
                    for (int i2 = 0; i2 < this.A0O.length; i2++) {
                        fArr2[i2] = this.A0P[i2] - this.A09;
                    }
                } else {
                    fArr2 = this.A0P;
                }
                path2.addRoundRect(rectF, fArr2, Path.Direction.CW);
            }
            float f4 = -f3;
            rectF.inset(f4, f4);
            path2.setFillType(Path.FillType.WINDING);
            this.A07 = false;
        }
    }

    public void A01() {
        RectF rectF;
        Matrix matrix;
        Matrix matrix2;
        Matrix matrix3;
        InterfaceC44418KwM interfaceC44418KwM = this.A06;
        Matrix matrix4 = this.A0F;
        if (interfaceC44418KwM != null) {
            interfaceC44418KwM.BKq(matrix4);
            InterfaceC44418KwM interfaceC44418KwM2 = this.A06;
            rectF = this.A0M;
            interfaceC44418KwM2.BBD(rectF);
        } else {
            matrix4.reset();
            rectF = this.A0M;
            AbstractC36436HSr.A15(rectF, this);
        }
        RectF rectF2 = this.A0J;
        Drawable drawable = this.A0N;
        rectF2.set(0.0f, 0.0f, drawable.getIntrinsicWidth(), drawable.getIntrinsicHeight());
        RectF rectF3 = this.A0K;
        AbstractC36436HSr.A15(rectF3, drawable);
        Matrix matrix5 = this.A0D;
        Matrix.ScaleToFit scaleToFit = Matrix.ScaleToFit.FILL;
        matrix5.setRectToRect(rectF2, rectF3, scaleToFit);
        if (this.A08) {
            RectF rectF4 = this.A02;
            if (rectF4 == null) {
                this.A02 = new RectF(rectF);
            } else {
                rectF4.set(rectF);
            }
            RectF rectF5 = this.A02;
            float f = this.A09;
            rectF5.inset(f, f);
            Matrix matrixA0T = this.A00;
            if (matrixA0T == null) {
                matrixA0T = AbstractC36435HSq.A0T();
                this.A00 = matrixA0T;
            }
            matrixA0T.setRectToRect(rectF, this.A02, scaleToFit);
        } else {
            Matrix matrix6 = this.A00;
            if (matrix6 != null) {
                matrix6.reset();
            }
        }
        Matrix matrix7 = this.A0H;
        if (!matrix4.equals(matrix7) || !matrix5.equals(this.A0G) || ((matrix2 = this.A00) != null && ((matrix3 = this.A01) == null || !matrix2.equals(matrix3)))) {
            this.A03 = true;
            matrix4.invert(this.A0E);
            Matrix matrix8 = this.A0I;
            matrix8.set(matrix4);
            if (this.A08 && (matrix = this.A00) != null) {
                matrix8.postConcat(matrix);
            }
            matrix8.preConcat(matrix5);
            matrix7.set(matrix4);
            this.A0G.set(matrix5);
            boolean z = this.A08;
            Matrix matrix9 = this.A01;
            if (z) {
                if (matrix9 == null) {
                    Matrix matrix10 = this.A00;
                    this.A01 = matrix10 == null ? null : new Matrix(matrix10);
                } else {
                    matrix9.set(this.A00);
                }
            } else if (matrix9 != null) {
                matrix9.reset();
            }
        }
        RectF rectF6 = this.A0L;
        if (rectF.equals(rectF6)) {
            return;
        }
        this.A07 = true;
        rectF6.set(rectF);
    }

    public boolean A02() {
        return this.A0B || this.A0C || this.A09 > 0.0f;
    }

    @Override // p000X.InterfaceC44597KzH
    public void Cwh(int i, float f) {
        if (this.A0A == i && this.A09 == f) {
            return;
        }
        this.A0A = i;
        this.A09 = f;
        this.A07 = true;
        invalidateSelf();
    }

    @Override // p000X.InterfaceC44597KzH
    public void CxJ(boolean z) {
        this.A0B = z;
        this.A07 = true;
        invalidateSelf();
    }

    @Override // p000X.InterfaceC44597KzH
    public void D2T(float f) {
        if (this.A05 != f) {
            this.A05 = f;
            this.A07 = true;
            invalidateSelf();
        }
    }

    @Override // p000X.InterfaceC44597KzH
    public void D3o(float[] fArr) {
        int i = 0;
        if (fArr == null) {
            Arrays.fill(this.A0P, 0.0f);
            this.A0C = false;
        } else {
            boolean zA1P = AnonymousClass001.A1P(fArr.length, 8);
            if (!zA1P) {
                C0CO.A05(zA1P, "radii should have exactly 8 values");
                throw C0RU.createAndThrow();
            }
            System.arraycopy(fArr, 0, this.A0P, 0, 8);
            this.A0C = false;
            boolean z = false;
            do {
                z |= fArr[i] > 0.0f;
                this.A0C = z;
                i++;
            } while (i < 8);
        }
        this.A07 = true;
        invalidateSelf();
    }

    @Override // p000X.InterfaceC44597KzH
    public void D3p(float f) {
        if (f < 0.0f) {
            C0CO.A04(false);
            throw C0RU.createAndThrow();
        }
        Arrays.fill(this.A0P, f);
        this.A0C = f != 0.0f;
        this.A07 = true;
        invalidateSelf();
    }

    public void D44() {
    }

    @Override // p000X.InterfaceC44597KzH
    public void D4G(boolean z) {
        if (this.A08 != z) {
            this.A08 = z;
            this.A07 = true;
            invalidateSelf();
        }
    }

    @Override // p000X.InterfaceC162117iD
    public void D5k(InterfaceC44418KwM interfaceC44418KwM) {
        this.A06 = interfaceC44418KwM;
    }

    @Override // android.graphics.drawable.Drawable
    public void clearColorFilter() {
        this.A0N.clearColorFilter();
    }

    @Override // android.graphics.drawable.Drawable
    public void draw(Canvas canvas) {
        if (C2B6.A04()) {
            C2B6.A03("RoundedDrawable#draw");
        }
        this.A0N.draw(canvas);
        if (C2B6.A04()) {
            C2B6.A02();
        }
    }

    @Override // android.graphics.drawable.Drawable
    public int getAlpha() {
        return this.A0N.getAlpha();
    }

    @Override // android.graphics.drawable.Drawable
    public ColorFilter getColorFilter() {
        return this.A0N.getColorFilter();
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicHeight() {
        return this.A0N.getIntrinsicHeight();
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicWidth() {
        return this.A0N.getIntrinsicWidth();
    }

    @Override // android.graphics.drawable.Drawable
    public int getOpacity() {
        return this.A0N.getOpacity();
    }

    @Override // android.graphics.drawable.Drawable
    public void onBoundsChange(Rect rect) {
        this.A0N.setBounds(rect);
    }

    @Override // android.graphics.drawable.Drawable
    public void setAlpha(int i) {
        this.A0N.setAlpha(i);
    }

    @Override // android.graphics.drawable.Drawable
    public void setColorFilter(int i, PorterDuff.Mode mode) {
        this.A0N.setColorFilter(i, mode);
    }

    @Override // android.graphics.drawable.Drawable
    public void setColorFilter(ColorFilter colorFilter) {
        this.A0N.setColorFilter(colorFilter);
    }
}
