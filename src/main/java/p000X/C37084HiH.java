package p000X;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.drawable.Drawable;

/* renamed from: X.HiH */
/* loaded from: classes8.dex */
public final class C37084HiH extends Drawable {
    public float A00;
    public int A01;
    public int A02;
    public final int A03;
    public final Paint A04;

    public C37084HiH(Context context) {
        C24750yX.A0G(context, 1);
        this.A04 = AbstractC36435HSq.A0V(1);
        this.A01 = -1;
        this.A03 = AbstractC36436HSr.A09(context.getResources());
    }

    @Override // android.graphics.drawable.Drawable
    public void draw(Canvas canvas) {
        C24750yX.A0G(canvas, 0);
        float fExactCenterX = getBounds().exactCenterX();
        float fExactCenterY = getBounds().exactCenterY();
        Paint paint = this.A04;
        paint.setColor(this.A02);
        canvas.drawCircle(fExactCenterX, fExactCenterY, this.A00, paint);
        paint.setColor(this.A01);
        canvas.drawCircle(fExactCenterX, fExactCenterY, this.A00 - this.A03, paint);
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicHeight() {
        return (int) (this.A00 * 2.0f);
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicWidth() {
        return (int) (this.A00 * 2.0f);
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
