package p000X;

import android.content.res.Resources;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;

/* renamed from: X.Api, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C22682Api extends Drawable {
    public int A00;
    public final C22683Apj A01;

    public C22682Api(C22683Apj c22683Apj) {
        this.A01 = c22683Apj;
    }

    @Override // android.graphics.drawable.Drawable
    public void draw(Canvas canvas) throws Resources.NotFoundException {
        C24750yX.A0G(canvas, 0);
        Rect bounds = getBounds();
        C24750yX.A0C(bounds);
        C22683Apj c22683Apj = this.A01;
        int i = this.A00;
        int i2 = bounds.left;
        int i3 = bounds.top;
        float f = c22683Apj.A01 / 2;
        float f2 = i2 + f;
        float f3 = i3 + f;
        canvas.drawCircle(f2, f3, f, c22683Apj.A03);
        if (c22683Apj.A00 <= 0) {
            Rect rect = new Rect();
            String strA11 = AbstractC22359AkK.A11(c22683Apj.A02, 123456789, 2132029782);
            c22683Apj.A04.getTextBounds(strA11, 0, strA11.length(), rect);
            c22683Apj.A00 = rect.height();
        }
        canvas.drawText(AbstractC22359AkK.A11(c22683Apj.A02, Integer.valueOf(i), 2132029782), f2, f3 + (c22683Apj.A00 / 2), c22683Apj.A04);
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicHeight() {
        return this.A01.A01;
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicWidth() {
        return this.A01.A01;
    }

    @Override // android.graphics.drawable.Drawable
    public int getOpacity() {
        int alpha = this.A01.A04.getAlpha();
        if (alpha != 0) {
            return alpha != 255 ? -3 : -1;
        }
        return -2;
    }

    @Override // android.graphics.drawable.Drawable
    public void setAlpha(int i) {
        C22683Apj c22683Apj = this.A01;
        c22683Apj.A03.setAlpha(i);
        c22683Apj.A04.setAlpha(i);
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public void setColorFilter(ColorFilter colorFilter) {
        C22683Apj c22683Apj = this.A01;
        c22683Apj.A03.setColorFilter(colorFilter);
        c22683Apj.A04.setColorFilter(colorFilter);
        invalidateSelf();
    }
}
