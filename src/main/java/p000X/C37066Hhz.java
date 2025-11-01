package p000X;

import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.LinearGradient;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.Shader;
import android.graphics.drawable.Drawable;

/* renamed from: X.Hhz, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C37066Hhz extends Drawable {
    public float A00;
    public float A01;
    public float A02;
    public Paint A03;
    public Paint A04;
    public int[] A05;

    @Override // android.graphics.drawable.Drawable
    public void draw(Canvas canvas) {
        C24750yX.A0G(canvas, 0);
        Rect rectA0J = AbstractC36436HSr.A0J(this);
        int[] iArr = this.A05;
        int length = iArr.length;
        Paint paint = this.A04;
        if (length == 1) {
            paint.setColor(iArr[0]);
        } else {
            float f = this.A02;
            float f2 = f + (this.A01 * 2.0f);
            float[] fArr = new float[length];
            float f3 = 1.0f / (length - 1);
            int i = length - 1;
            for (int i2 = 0; i2 < i; i2++) {
                fArr[i2] = i2 * f3;
            }
            fArr[i] = 1.0f;
            paint.setShader(new LinearGradient(0.0f, f, 0.0f, f2, iArr, fArr, Shader.TileMode.CLAMP));
        }
        float f4 = this.A01;
        float f5 = f4 + this.A02;
        AbstractC36438HSt.A14(canvas, rectA0J);
        canvas.drawCircle(f5, f5, f4, paint);
        canvas.drawCircle(f5, f5, this.A00, this.A03);
    }

    @Override // android.graphics.drawable.Drawable
    public int getOpacity() {
        return -3;
    }

    @Override // android.graphics.drawable.Drawable
    public void setAlpha(int i) {
        this.A04.setAlpha(i);
    }

    @Override // android.graphics.drawable.Drawable
    public void setColorFilter(ColorFilter colorFilter) {
        this.A04.setColorFilter(colorFilter);
    }
}
