package p000X;

import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;

/* renamed from: X.Hhv, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C37062Hhv extends Drawable {
    public int A00;
    public Drawable A01;
    public float[] A02;

    @Override // android.graphics.drawable.Drawable
    public void draw(Canvas canvas) {
        C24750yX.A0G(canvas, 0);
        if (this.A02 != null) {
            Drawable drawable = this.A01;
            int intrinsicWidth = drawable.getIntrinsicWidth();
            int intrinsicHeight = drawable.getIntrinsicHeight();
            if (intrinsicWidth <= 0) {
                intrinsicWidth = AbstractC81593qX.A02(this.A00);
            }
            if (intrinsicHeight <= 0) {
                intrinsicHeight = AbstractC81593qX.A02(6.0f);
            }
            Rect rectA0J = AbstractC36436HSr.A0J(this);
            int iWidth = rectA0J.width();
            int iHeight = rectA0J.height();
            if (intrinsicHeight > iHeight) {
                intrinsicHeight = iHeight;
            }
            float f = ((iHeight / 2.0f) - (intrinsicHeight / 2.0f)) + rectA0J.top;
            int i = iWidth - intrinsicWidth;
            float[] fArr = this.A02;
            if (fArr == null) {
                throw AnonymousClass001.A0O();
            }
            for (float f2 : fArr) {
                float f3 = ((f2 * iWidth) - (intrinsicWidth / 2.0f)) + rectA0J.left;
                if (f3 < 0.0f) {
                    f3 = 0.0f;
                } else {
                    float f4 = i;
                    if (f3 > f4) {
                        f3 = f4;
                    }
                }
                int i2 = (int) f3;
                int i3 = (int) f;
                drawable.setBounds(i2, i3, i2 + intrinsicWidth, i3 + intrinsicHeight);
                drawable.draw(canvas);
            }
        }
    }

    @Override // android.graphics.drawable.Drawable
    public int getOpacity() {
        return this.A01.getOpacity();
    }

    @Override // android.graphics.drawable.Drawable
    public void setAlpha(int i) {
        this.A01.setAlpha(i);
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public void setColorFilter(ColorFilter colorFilter) {
        this.A01.setColorFilter(colorFilter);
        invalidateSelf();
    }
}
