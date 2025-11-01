package p000X;

import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.RadialGradient;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Shader;
import android.graphics.drawable.Drawable;

/* renamed from: X.HiE, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C37081HiE extends Drawable {
    public float A00;
    public float A01;
    public float A02;
    public final float A03;
    public final float A04;
    public final int A05;
    public final int A06;
    public final Paint A07;
    public final RectF A08;

    public C37081HiE(int i, int i2, float f) {
        Paint paintA0U = AbstractC36435HSq.A0U();
        this.A07 = paintA0U;
        paintA0U.setAntiAlias(false);
        paintA0U.setDither(true);
        AbstractC36435HSq.A1R(paintA0U);
        this.A04 = f;
        this.A06 = i;
        this.A05 = i2;
        this.A08 = AbstractC36435HSq.A0a();
        this.A03 = Color.alpha(i) / 255.0f;
    }

    @Override // android.graphics.drawable.Drawable
    public void draw(Canvas canvas) {
        C24750yX.A0G(canvas, 0);
        int iSave = canvas.save();
        canvas.drawCircle(this.A00, this.A01, this.A02, this.A07);
        canvas.restoreToCount(iSave);
    }

    @Override // android.graphics.drawable.Drawable
    public int getOpacity() {
        return -3;
    }

    @Override // android.graphics.drawable.Drawable
    public void onBoundsChange(Rect rect) {
        C24750yX.A0G(rect, 0);
        super.onBoundsChange(rect);
        RectF rectF = this.A08;
        float f = rect.left;
        float f2 = this.A04;
        AbstractC36439HSu.A15(rect, rectF, f2, f + f2);
        this.A00 = rectF.centerX();
        this.A01 = rectF.centerY();
        float fA01 = AbstractC36435HSq.A01(rect.width());
        this.A02 = fA01;
        if (fA01 > 0.0f) {
            float f3 = f2 / fA01;
            float f4 = 1.0f - f3;
            float f5 = (f3 * 0.25f) + f4;
            if (f5 > 1.0f) {
                AbstractC36971HgL.A02("CDSCircularShadowDrawable", AbstractC10760Rg.A0U("Gradient quarter fraction cannot be greater than 1, value is: ", f5));
                return;
            }
            float[] fArr = {0.0f, 0.0f, f4, f5, 1.0f};
            AbstractC36436HSr.A1X(fArr, 0.0f, f4);
            int i = this.A05;
            int i2 = this.A06;
            float f6 = this.A03;
            this.A07.setShader(new RadialGradient(this.A00, this.A01, fA01, new int[]{i, i, AbstractC36835He4.A00(i2, f6), AbstractC36835He4.A00(i2, f6 * 0.66f), 16777215}, fArr, Shader.TileMode.CLAMP));
        }
    }

    @Override // android.graphics.drawable.Drawable
    public void setAlpha(int i) {
        this.A07.setAlpha(i);
    }

    @Override // android.graphics.drawable.Drawable
    public void setColorFilter(ColorFilter colorFilter) {
        this.A07.setColorFilter(colorFilter);
    }
}
