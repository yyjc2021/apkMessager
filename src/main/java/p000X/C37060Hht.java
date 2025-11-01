package p000X;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.RadialGradient;
import android.graphics.Shader;
import android.graphics.drawable.Drawable;

/* renamed from: X.Hht */
/* loaded from: classes8.dex */
public final class C37060Hht extends Drawable {
    public Paint A00;
    public Drawable A01;

    @Override // android.graphics.drawable.Drawable
    public void draw(Canvas canvas) {
        C24750yX.A0G(canvas, 0);
        Drawable drawable = this.A01;
        AbstractC165617oR.A10(PorterDuff.Mode.SRC_IN, drawable, -1);
        Bitmap bitmapA00 = JBL.A00(Bitmap.Config.ALPHA_8, drawable, drawable.getIntrinsicWidth(), drawable.getIntrinsicHeight());
        float intrinsicHeight = drawable.getIntrinsicHeight();
        float fSqrt = (float) (intrinsicHeight * Math.sqrt(2.0d));
        Paint paint = this.A00;
        paint.setShader(new RadialGradient(0.0f, intrinsicHeight, fSqrt, new int[]{Color.parseColor("#0068ff"), Color.parseColor("#0068ff"), Color.parseColor("#0068ff"), Color.parseColor("#0068ff")}, new float[]{0.0f, 0.61f, 0.93f, 1.0f}, Shader.TileMode.CLAMP));
        canvas.drawBitmap(bitmapA00, (AbstractC22355AkG.A01(this) - drawable.getIntrinsicWidth()) / 2.0f, (AbstractC36437HSs.A0C(this) - drawable.getIntrinsicHeight()) / 2.0f, paint);
    }

    @Override // android.graphics.drawable.Drawable
    public int getOpacity() {
        return -3;
    }

    @Override // android.graphics.drawable.Drawable
    public void setAlpha(int i) {
        Paint paint = this.A00;
        if (paint.getAlpha() != i) {
            paint.setAlpha(i);
            invalidateSelf();
        }
    }

    @Override // android.graphics.drawable.Drawable
    public void setColorFilter(ColorFilter colorFilter) {
    }
}
