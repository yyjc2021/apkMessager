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

/* loaded from: classes8.dex */
public final class HVA extends Drawable {
    public final int A00;
    public final Paint A01;
    public final Paint A02;
    public final Path A03;
    public final C36846HeG A04;
    public final C36846HeG A05;
    public final C36846HeG A06;
    public final C36865Hea A07;
    public final boolean A08;
    public final float[] A09;

    public HVA(int i, float[] fArr) {
        this.A00 = i;
        this.A09 = fArr;
        int length = fArr.length;
        boolean z = false;
        int i2 = 0;
        while (true) {
            if (i2 >= length) {
                break;
            }
            if (fArr[i2] > 0.0f) {
                z = true;
                break;
            }
            i2++;
        }
        this.A08 = z;
        this.A03 = AbstractC36435HSq.A0W();
        this.A01 = AbstractC36435HSq.A0U();
        this.A06 = new C36846HeG(-11695, 100);
        this.A04 = new C36846HeG(-44416, 190);
        this.A05 = new C36846HeG(-6278145, 175);
        this.A07 = new C36865Hea();
        Paint paintA0U = AbstractC36435HSq.A0U();
        this.A02 = paintA0U;
        AbstractC36437HSs.A1D(paintA0U);
        paintA0U.setDither(true);
    }

    @Override // android.graphics.drawable.Drawable
    public void draw(Canvas canvas) {
        C24750yX.A0G(canvas, 0);
        int iSave = canvas.save();
        try {
            try {
                if (this.A08) {
                    canvas.clipPath(this.A03);
                }
                canvas.drawColor(this.A00);
                int iA0C = AbstractC36437HSs.A0C(this);
                float fA01 = AbstractC22355AkG.A01(this);
                canvas.drawRect(0.0f, 0.0f, fA01, iA0C, this.A01);
                canvas.drawCircle(fA01, 0.0f, (int) Math.sqrt(((r0 * r0) / 4.0f) + ((iA0C * iA0C) / 4.0f)), this.A02);
                C36865Hea c36865Hea = this.A07;
                canvas.drawPath(c36865Hea.A01, c36865Hea.A00);
                C36846HeG c36846HeG = this.A05;
                canvas.drawPath(c36846HeG.A01, c36846HeG.A00);
                C36846HeG c36846HeG2 = this.A04;
                canvas.drawPath(c36846HeG2.A01, c36846HeG2.A00);
                C36846HeG c36846HeG3 = this.A06;
                canvas.drawPath(c36846HeG3.A01, c36846HeG3.A00);
            } catch (Exception unused) {
                AbstractC36971HgL.A02("CDSHarmonizationCompanyGradientDrawable", "Exception when drawing CDSHarmonizationCompanyGradientDrawable");
            }
        } finally {
            canvas.restoreToCount(iSave);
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
        if (this.A08) {
            Path path = this.A03;
            path.reset();
            path.addRoundRect(new RectF(rect), this.A09, Path.Direction.CW);
            path.close();
        }
        int iHeight = rect.height();
        float f = iHeight;
        float fWidth = rect.width();
        Shader.TileMode tileMode = Shader.TileMode.CLAMP;
        this.A01.setShader(new LinearGradient(0.0f, f, fWidth, 0.0f, -16751392, -16743685, tileMode));
        float f2 = fWidth * (-0.333f);
        float f3 = f * (-0.333f);
        float f4 = fWidth * 1.333f;
        float f5 = 1.333f * f;
        C36865Hea c36865Hea = this.A07;
        C36864HeZ c36864HeZ = c36865Hea.A03;
        c36864HeZ.A00 = f4;
        c36864HeZ.A01 = f5;
        C36864HeZ c36864HeZ2 = c36865Hea.A04;
        c36864HeZ2.A00 = f4;
        c36864HeZ2.A01 = 0.55f * f;
        C36864HeZ c36864HeZ3 = c36865Hea.A02;
        c36864HeZ3.A00 = (-0.37f) * fWidth;
        c36864HeZ3.A01 = f5;
        C36846HeG c36846HeG = this.A06;
        C36864HeZ c36864HeZ4 = c36846HeG.A05;
        c36864HeZ4.A00 = f2;
        c36864HeZ4.A01 = f3;
        C36864HeZ c36864HeZ5 = c36846HeG.A06;
        c36864HeZ5.A00 = 0.032f * fWidth;
        c36864HeZ5.A01 = f3;
        C36864HeZ c36864HeZ6 = c36846HeG.A04;
        c36864HeZ6.A00 = f2;
        c36864HeZ6.A01 = 1.078f * f;
        C36864HeZ c36864HeZ7 = c36846HeG.A02;
        c36864HeZ7.A00 = 0.122f * fWidth;
        c36864HeZ7.A01 = 0.415f * f;
        C36864HeZ c36864HeZ8 = c36846HeG.A03;
        c36864HeZ8.A00 = (-0.01f) * fWidth;
        c36864HeZ8.A01 = 0.753f * f;
        C36846HeG c36846HeG2 = this.A04;
        C36864HeZ c36864HeZ9 = c36846HeG2.A05;
        c36864HeZ9.A00 = f2;
        c36864HeZ9.A01 = f3;
        C36864HeZ c36864HeZ10 = c36846HeG2.A06;
        c36864HeZ10.A00 = 0.19f * fWidth;
        c36864HeZ10.A01 = f3;
        C36864HeZ c36864HeZ11 = c36846HeG2.A04;
        c36864HeZ11.A00 = f2;
        c36864HeZ11.A01 = 1.087f * f;
        C36864HeZ c36864HeZ12 = c36846HeG2.A02;
        c36864HeZ12.A00 = 0.197f * fWidth;
        c36864HeZ12.A01 = 0.473f * f;
        C36864HeZ c36864HeZ13 = c36846HeG2.A03;
        c36864HeZ13.A00 = 0.025f * fWidth;
        c36864HeZ13.A01 = 0.803f * f;
        C36846HeG c36846HeG3 = this.A05;
        C36864HeZ c36864HeZ14 = c36846HeG3.A05;
        c36864HeZ14.A00 = f2;
        c36864HeZ14.A01 = f3;
        C36864HeZ c36864HeZ15 = c36846HeG3.A06;
        c36864HeZ15.A00 = 0.355f * fWidth;
        c36864HeZ15.A01 = f3;
        C36864HeZ c36864HeZ16 = c36846HeG3.A04;
        c36864HeZ16.A00 = f2;
        c36864HeZ16.A01 = 1.043f * f;
        C36864HeZ c36864HeZ17 = c36846HeG3.A02;
        c36864HeZ17.A00 = 0.27f * fWidth;
        c36864HeZ17.A01 = 0.49f * f;
        C36864HeZ c36864HeZ18 = c36846HeG3.A03;
        c36864HeZ18.A00 = 0.057f * fWidth;
        c36864HeZ18.A01 = f * 0.807f;
        this.A02.setShader(new RadialGradient(fWidth, 0.0f, (float) Math.max((float) Math.sqrt(((r1 * r1) / 4.0f) + ((iHeight * iHeight) / 4.0f)), 1.401298464324817E-45d), new int[]{AbstractC36835He4.A00(-1, 0.25f), AbstractC36835He4.A00(-1, 0.0f)}, (float[]) null, tileMode));
        Path path2 = c36865Hea.A01;
        path2.reset();
        path2.moveTo(c36864HeZ2.A00, c36864HeZ2.A01);
        path2.lineTo(c36864HeZ3.A00, c36864HeZ3.A01);
        path2.lineTo(c36864HeZ.A00, c36864HeZ.A01);
        path2.close();
        c36846HeG3.A00();
        c36846HeG2.A00();
        c36846HeG.A00();
    }

    @Override // android.graphics.drawable.Drawable
    public void setAlpha(int i) {
    }

    @Override // android.graphics.drawable.Drawable
    public void setColorFilter(ColorFilter colorFilter) {
        this.A01.setColorFilter(colorFilter);
        this.A07.A00.setColorFilter(colorFilter);
        this.A06.A00.setColorFilter(colorFilter);
        this.A04.A00.setColorFilter(colorFilter);
        this.A05.A00.setColorFilter(colorFilter);
        this.A02.setColorFilter(colorFilter);
    }
}
