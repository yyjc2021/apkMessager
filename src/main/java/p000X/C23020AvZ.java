package p000X;

import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.LinearGradient;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RadialGradient;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Shader;
import android.graphics.drawable.Drawable;

/* renamed from: X.AvZ, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C23020AvZ extends Drawable {
    public float A00;
    public float A05;
    public int A06;
    public int A07;
    public boolean A09;
    public boolean A0A;
    public final Paint A0B;
    public final Paint A0C;
    public final Paint A0D;
    public final Path A0G = new Path();
    public final Path A0E = new Path();
    public final Path A0H = new Path();
    public final Path A0F = new Path();
    public float A03 = -1.0f;
    public float A04 = -1.0f;
    public float A01 = -1.0f;
    public float A02 = -1.0f;
    public boolean A08 = true;

    public C23020AvZ() {
        Paint paint = new Paint(5);
        this.A0B = paint;
        Paint.Style style = Paint.Style.FILL;
        paint.setStyle(style);
        Paint paint2 = new Paint(5);
        this.A0C = paint2;
        paint2.setStyle(style);
        Paint paint3 = new Paint(paint);
        this.A0D = paint3;
        paint3.setAntiAlias(false);
    }

    public static final void A00(Path path, float f, int i, int i2) {
        float f2 = i;
        float f3 = i2;
        float f4 = 2.0f * f;
        RectF rectF = new RectF(f2, f3, f2 + f4, f3 + f4);
        RectF rectF2 = new RectF(0.0f, 0.0f, f4, f4);
        path.reset();
        path.setFillType(Path.FillType.EVEN_ODD);
        float f5 = f2 + f;
        path.moveTo(f5, f3);
        path.arcTo(rectF, 270.0f, -90.0f, true);
        path.rLineTo(-f2, 0.0f);
        path.lineTo(0.0f, f);
        path.arcTo(rectF2, 180.0f, 90.0f, true);
        path.lineTo(f5, 0.0f);
        path.rLineTo(0.0f, f3);
        path.close();
    }

    @Override // android.graphics.drawable.Drawable
    public void draw(Canvas canvas) {
        int iSave;
        int iSave2;
        int iSave3;
        C24750yX.A0G(canvas, 0);
        if (this.A08) {
            float f = this.A03;
            if (f == -1.0f) {
                f = this.A05;
            }
            float f2 = this.A04;
            if (f2 == -1.0f) {
                f2 = this.A05;
            }
            float f3 = this.A00;
            float f4 = f + f3;
            float f5 = f3 + f2;
            Paint paint = this.A0B;
            int i = this.A07;
            Shader.TileMode tileMode = Shader.TileMode.CLAMP;
            paint.setShader(new RadialGradient(f4, f4, f4, new int[]{i, i, this.A06}, new float[]{0.0f, 0.2f, 1.0f}, tileMode));
            Paint paint2 = this.A0C;
            int i2 = this.A07;
            paint2.setShader(new RadialGradient(f5, f5, f5, new int[]{i2, i2, this.A06}, new float[]{0.0f, 0.2f, 1.0f}, tileMode));
            float f6 = this.A01;
            if (f6 == -1.0f) {
                f6 = 0.0f;
            }
            float f7 = this.A02;
            if (f7 == -1.0f) {
                int i3 = (int) (this.A05 + 0.5f);
                if (i3 % 2 == 1) {
                    i3--;
                }
                f7 = i3 * 0.5f;
            }
            int i4 = (int) (f + 0.5f);
            if (i4 % 2 == 1) {
                i4--;
            }
            int iCeil = (int) Math.ceil(i4 - f6);
            int i5 = (int) (f2 + 0.5f);
            if (i5 % 2 == 1) {
                i5--;
            }
            int iCeil2 = (int) Math.ceil(i5 + f6);
            int i6 = (int) (this.A05 + 0.5f);
            int i7 = i6;
            int i8 = i6 % 2;
            if (i8 == 1) {
                i6--;
            }
            int iCeil3 = (int) Math.ceil(i6 - f7);
            if (i8 == 1) {
                i7--;
            }
            int iCeil4 = (int) Math.ceil(i7 + f7);
            A00(this.A0G, this.A00, iCeil, iCeil3);
            A00(this.A0H, this.A00, iCeil2, iCeil3);
            A00(this.A0E, this.A00, iCeil, iCeil4);
            A00(this.A0F, this.A00, iCeil2, iCeil4);
            Paint paint3 = this.A0D;
            int i9 = this.A07;
            paint3.setShader(new LinearGradient(0.0f, f4, 0.0f, 0.0f, new int[]{i9, i9, this.A06}, new float[]{0.0f, 0.2f, 1.0f}, tileMode));
            paint3.setAntiAlias(false);
            this.A08 = false;
        }
        Rect bounds = getBounds();
        C24750yX.A0C(bounds);
        if (!this.A0A) {
            iSave3 = canvas.save();
            try {
                canvas.translate(bounds.left, bounds.top);
                Path path = this.A0G;
                Paint paint4 = this.A0B;
                canvas.drawPath(path, paint4);
                canvas.restoreToCount(iSave3);
                iSave2 = canvas.save();
                canvas.translate(bounds.right, bounds.top);
                canvas.scale(-1.0f, 1.0f);
                canvas.drawPath(this.A0H, paint4);
            } finally {
            }
        }
        if (!this.A09) {
            int iSave4 = canvas.save();
            canvas.translate(bounds.right, bounds.bottom);
            canvas.scale(-1.0f, -1.0f);
            Path path2 = this.A0F;
            Paint paint5 = this.A0C;
            canvas.drawPath(path2, paint5);
            canvas.restoreToCount(iSave4);
            iSave3 = canvas.save();
            canvas.translate(bounds.left, bounds.bottom);
            canvas.scale(1.0f, -1.0f);
            canvas.drawPath(this.A0E, paint5);
        }
        float f8 = this.A01;
        if (f8 == -1.0f) {
            f8 = 0.0f;
        }
        float f9 = this.A02;
        if (f9 == -1.0f) {
            int i10 = (int) (this.A05 + 0.5f);
            if (i10 % 2 == 1) {
                i10--;
            }
            f9 = i10 * 0.5f;
        }
        float f10 = this.A03;
        if (f10 == -1.0f) {
            f10 = this.A05;
        }
        float f11 = this.A04;
        if (f11 == -1.0f) {
            f11 = this.A05;
        }
        int i11 = (int) (f10 + 0.5f);
        if (i11 % 2 == 1) {
            i11--;
        }
        int iCeil5 = (int) Math.ceil(i11 - f8);
        int i12 = (int) (f11 + 0.5f);
        if (i12 % 2 == 1) {
            i12--;
        }
        int iCeil6 = (int) Math.ceil(i12 + f8);
        int i13 = (int) (this.A05 + 0.5f);
        int i14 = i13;
        int i15 = i13 % 2;
        if (i15 == 1) {
            i13--;
        }
        int iCeil7 = (int) Math.ceil(i13 - f9);
        if (i15 == 1) {
            i14--;
        }
        int iCeil8 = (int) Math.ceil(i14 + f9);
        if (!this.A0A) {
            iSave = canvas.save();
            try {
                canvas.translate(bounds.left, bounds.top);
                canvas.drawRect(this.A00 + iCeil5, 0.0f, (bounds.width() - this.A00) - iCeil6, iCeil7, this.A0D);
                canvas.restoreToCount(iSave);
            } finally {
            }
        }
        if (!this.A09) {
            iSave2 = canvas.save();
            canvas.translate(bounds.right, bounds.bottom);
            canvas.rotate(180.0f);
            canvas.drawRect(this.A00 + iCeil6, 0.0f, (bounds.width() - this.A00) - iCeil5, iCeil8, this.A0D);
        }
        iSave = canvas.save();
        canvas.translate(bounds.left, bounds.bottom);
        canvas.rotate(270.0f);
        float f12 = this.A09 ? 0.0f : iCeil8 + this.A00;
        float fHeight = bounds.height();
        float f13 = this.A0A ? 0.0f : this.A00 + iCeil7;
        Paint paint6 = this.A0D;
        canvas.drawRect(f12, 0.0f, fHeight - f13, iCeil5, paint6);
        canvas.restoreToCount(iSave);
        iSave2 = canvas.save();
        try {
            canvas.translate(bounds.right, bounds.top);
            canvas.rotate(90.0f);
            canvas.drawRect(this.A0A ? 0.0f : iCeil7 + this.A00, 0.0f, bounds.height() - (this.A09 ? 0.0f : this.A00 + iCeil8), iCeil6, paint6);
        } finally {
            canvas.restoreToCount(iSave2);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public int getOpacity() {
        return -3;
    }

    @Override // android.graphics.drawable.Drawable
    public void setAlpha(int i) {
        this.A0B.setAlpha(i);
        this.A0C.setAlpha(i);
        this.A0D.setAlpha(i);
    }

    @Override // android.graphics.drawable.Drawable
    public void setColorFilter(ColorFilter colorFilter) {
        this.A0B.setColorFilter(colorFilter);
        this.A0C.setColorFilter(colorFilter);
        this.A0D.setColorFilter(colorFilter);
    }
}
