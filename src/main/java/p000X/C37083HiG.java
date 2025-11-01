package p000X;

import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import dalvik.annotation.optimization.NeverInline;
import redex.C$StoreFenceHelper;

/* renamed from: X.HiG */
/* loaded from: classes8.dex */
public final class C37083HiG extends Drawable {
    public int A00;
    public int A01;
    public Paint A02;
    public Drawable A03;

    @NeverInline
    public C37083HiG(Drawable drawable, int i, int i2, int i3) {
        this.A03 = drawable;
        this.A01 = i;
        this.A00 = i2;
        Paint paintA0T = AbstractC36437HSs.A0T();
        this.A02 = paintA0T;
        paintA0T.setColor(i3);
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
    }

    @Override // android.graphics.drawable.Drawable
    public void draw(Canvas canvas) {
        C24750yX.A0G(canvas, 0);
        Rect rectA0J = AbstractC36436HSr.A0J(this);
        float f = rectA0J.left;
        float f2 = rectA0J.top;
        float f3 = this.A01;
        float f4 = f3 + f;
        float f5 = f3 + f2;
        float f6 = f3 / 2.0f;
        canvas.drawCircle(0.0f + f + f6, 0.0f + f2 + f6, f6, this.A02);
        Drawable drawable = this.A03;
        if (drawable != null) {
            int i = this.A00;
            drawable.setBounds(((int) f) + i, ((int) f2) + i, ((int) f4) - i, ((int) f5) - i);
            drawable.draw(canvas);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicHeight() {
        return this.A01;
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicWidth() {
        return this.A01;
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
