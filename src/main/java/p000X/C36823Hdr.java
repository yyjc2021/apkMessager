package p000X;

import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;

/* renamed from: X.Hdr */
/* loaded from: classes8.dex */
public final class C36823Hdr extends Drawable {
    public boolean A00;
    public final Paint A01;
    public final Path A02 = AbstractC36435HSq.A0W();
    public final RectF A03;
    public final float[] A04;

    public C36823Hdr() {
        Paint paintA0U = AbstractC36435HSq.A0U();
        this.A01 = paintA0U;
        this.A03 = AbstractC36435HSq.A0a();
        this.A04 = new float[8];
        this.A00 = true;
        AbstractC36437HSs.A1D(paintA0U);
    }

    @Override // android.graphics.drawable.Drawable
    public void draw(Canvas canvas) {
        C24750yX.A0G(canvas, 0);
        if (!this.A00) {
            canvas.drawPath(this.A02, this.A01);
            return;
        }
        RectF rectF = this.A03;
        float f = this.A04[0];
        canvas.drawRoundRect(rectF, f, f, this.A01);
    }

    @Override // android.graphics.drawable.Drawable
    public int getOpacity() {
        for (float f : this.A04) {
            if (Float.compare(f, 0.0f) == 0) {
                return -3;
            }
        }
        return this.A01.getAlpha() == 255 ? -1 : -3;
    }

    @Override // android.graphics.drawable.Drawable
    public void onBoundsChange(Rect rect) {
        C24750yX.A0G(rect, 0);
        super.onBoundsChange(rect);
        RectF rectF = this.A03;
        rectF.set(rect);
        if (this.A00) {
            return;
        }
        Path path = this.A02;
        path.reset();
        path.addRoundRect(rectF, this.A04, Path.Direction.CW);
    }

    @Override // android.graphics.drawable.Drawable
    public void setAlpha(int i) {
        Paint paint = this.A01;
        if (i != paint.getAlpha()) {
            paint.setAlpha(i);
            invalidateSelf();
        }
    }

    @Override // android.graphics.drawable.Drawable
    public void setColorFilter(ColorFilter colorFilter) {
        this.A01.setColorFilter(colorFilter);
        invalidateSelf();
    }
}
