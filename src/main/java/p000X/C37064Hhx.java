package p000X;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.drawable.Drawable;

/* renamed from: X.Hhx, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C37064Hhx extends Drawable {
    public float A00;
    public Context A01;
    public Paint A02;
    public boolean A03;

    @Override // android.graphics.drawable.Drawable
    public void draw(Canvas canvas) {
        C24750yX.A0G(canvas, 0);
        float fA02 = AbstractC36435HSq.A02(this.A01, this.A00);
        Paint paint = this.A02;
        paint.setColor(-16226561);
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
