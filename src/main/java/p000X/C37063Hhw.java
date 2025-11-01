package p000X;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.RadialGradient;
import android.graphics.Shader;
import android.graphics.drawable.Drawable;

/* renamed from: X.Hhw, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C37063Hhw extends Drawable {
    public float A00;
    public Context A01;
    public Paint A02;
    public boolean A03;

    @Override // android.graphics.drawable.Drawable
    public void draw(Canvas canvas) {
        C24750yX.A0G(canvas, 0);
        Context context = this.A01;
        float fA02 = AbstractC36435HSq.A02(context, this.A00);
        float fA022 = AbstractC36435HSq.A02(context, 3.0f);
        float fSqrt = (float) (((2.0f * fA022) + fA02) * Math.sqrt(2.0d));
        Paint paint = this.A02;
        paint.setShader(new RadialGradient(-fA022, fA02 + fA022, fSqrt, new int[]{Color.parseColor("#0099FF"), Color.parseColor("#A033FF"), Color.parseColor("#FF5280"), Color.parseColor("#FF7061")}, new float[]{0.0f, 0.61f, 0.93f, 1.0f}, Shader.TileMode.CLAMP));
        paint.setAlpha(this.A03 ? 102 : 51);
        float f = fA02 / 2.0f;
        canvas.drawCircle(f, f, f, paint);
    }

    @Override // android.graphics.drawable.Drawable
    public int getOpacity() {
        return -3;
    }

    @Override // android.graphics.drawable.Drawable
    public void setAlpha(int i) {
        Paint paint = this.A02;
        if (paint.getAlpha() != i) {
            paint.setAlpha(i);
            invalidateSelf();
        }
    }

    @Override // android.graphics.drawable.Drawable
    public void setColorFilter(ColorFilter colorFilter) {
    }
}
