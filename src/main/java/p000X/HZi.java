package p000X;

import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.view.Gravity;

/* loaded from: classes8.dex */
public final class HZi extends Drawable {
    public final int A02;
    public final int A03;
    public final Bitmap A05;
    public final Paint A06;
    public final Paint A07;
    public final Rect A04 = AbstractC36435HSq.A0Y();
    public boolean A00 = true;
    public int A01 = 255;

    public HZi(Resources resources, Bitmap bitmap) {
        this.A05 = bitmap;
        Paint paintA0V = AbstractC36435HSq.A0V(6);
        this.A07 = paintA0V;
        AbstractC36437HSs.A1E(paintA0V, PorterDuff.Mode.DST_OUT);
        int i = resources.getDisplayMetrics().densityDpi;
        this.A03 = bitmap.getScaledWidth(i);
        this.A02 = bitmap.getScaledHeight(i);
        Paint paintA0V2 = AbstractC36435HSq.A0V(6);
        this.A06 = paintA0V2;
        paintA0V2.setAlpha(0);
        AbstractC36437HSs.A1F(paintA0V2, PorterDuff.Mode.SRC_ATOP, -1);
    }

    @Override // android.graphics.drawable.Drawable
    public void draw(Canvas canvas) {
        if (this.A00) {
            Gravity.apply(119, this.A03, this.A02, getBounds(), this.A04);
            this.A00 = false;
        }
        Bitmap bitmap = this.A05;
        Rect rect = this.A04;
        canvas.drawBitmap(bitmap, (Rect) null, rect, this.A07);
        if (this.A01 != 255) {
            canvas.drawBitmap(bitmap, (Rect) null, rect, this.A06);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicHeight() {
        return this.A02;
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicWidth() {
        return this.A03;
    }

    @Override // android.graphics.drawable.Drawable
    public int getOpacity() {
        return -1;
    }

    @Override // android.graphics.drawable.Drawable
    public void onBoundsChange(Rect rect) {
        this.A00 = true;
    }

    @Override // android.graphics.drawable.Drawable
    public void setAlpha(int i) {
        if (this.A01 != i) {
            this.A01 = i;
            this.A06.setAlpha(255 - i);
            invalidateSelf();
        }
    }

    @Override // android.graphics.drawable.Drawable
    public void setColorFilter(ColorFilter colorFilter) {
    }
}
