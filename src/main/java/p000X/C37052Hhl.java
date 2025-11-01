package p000X;

import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.drawable.BitmapDrawable;

/* renamed from: X.Hhl, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C37052Hhl extends BitmapDrawable {
    public int A00;
    public JZA A01;
    public int A02;
    public final Paint A03;

    public C37052Hhl(Resources resources, Bitmap bitmap, JZA jza) {
        super(resources, bitmap);
        this.A01 = jza;
        Paint paintA0T = AbstractC36437HSs.A0T();
        this.A03 = paintA0T;
        this.A00 = 255;
        AbstractC36435HSq.A1Q(paintA0T);
        JZA jza2 = this.A01;
        if (jza2 != null) {
            Paint paint = this.A03;
            paint.setStrokeWidth(jza2.A01);
            paint.setColor(AbstractC111625Lf.A00(jza2.A02, this.A00));
        }
    }

    @Override // android.graphics.drawable.BitmapDrawable, android.graphics.drawable.Drawable
    public void draw(Canvas canvas) {
        C24750yX.A0G(canvas, 0);
        int i = this.A02;
        if (i != 0) {
            JZA jza = this.A01;
            if (jza != null) {
                float f = jza.A00;
                if (f >= 0.0f) {
                    float f2 = jza.A01;
                    if (f2 >= 0.0f) {
                        if (jza.A03) {
                            f += f2;
                        }
                        if (f <= i) {
                            float fExactCenterX = getBounds().exactCenterX();
                            float fExactCenterY = getBounds().exactCenterY();
                            if (f > 0.0f) {
                                float f3 = this.A02;
                                float f4 = (f3 - f) / f3;
                                canvas.save();
                                canvas.scale(f4, f4, fExactCenterX, fExactCenterY);
                                super.draw(canvas);
                                canvas.restore();
                            } else {
                                super.draw(canvas);
                            }
                            if (f2 > 0.0f) {
                                canvas.drawCircle(fExactCenterX, fExactCenterY, this.A02 - (f2 / 2.0f), this.A03);
                                return;
                            }
                            return;
                        }
                        return;
                    }
                }
            }
            super.draw(canvas);
        }
    }

    @Override // android.graphics.drawable.BitmapDrawable, android.graphics.drawable.Drawable
    public void onBoundsChange(Rect rect) {
        C24750yX.A0G(rect, 0);
        super.onBoundsChange(rect);
        this.A02 = Math.min(rect.width(), rect.height()) / 2;
    }

    @Override // android.graphics.drawable.BitmapDrawable, android.graphics.drawable.Drawable
    public void setAlpha(int i) {
        super.setAlpha(i);
        this.A00 = i;
        JZA jza = this.A01;
        if (jza != null) {
            Paint paint = this.A03;
            paint.setStrokeWidth(jza.A01);
            paint.setColor(AbstractC111625Lf.A00(jza.A02, this.A00));
        }
    }
}
