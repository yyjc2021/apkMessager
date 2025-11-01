package p000X;

import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;

/* renamed from: X.Hi6, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C37073Hi6 extends Drawable {
    public float A00;
    public Drawable A01;
    public Drawable A02;

    @Override // android.graphics.drawable.Drawable
    public void draw(Canvas canvas) {
        C24750yX.A0G(canvas, 0);
        this.A01.draw(canvas);
        int iSave = canvas.save();
        Drawable drawable = this.A02;
        Rect rectA0J = AbstractC36436HSr.A0J(drawable);
        float f = rectA0J.left;
        canvas.clipRect(f, rectA0J.top, (this.A00 * AbstractC36435HSq.A03(rectA0J)) + f, rectA0J.bottom);
        drawable.draw(canvas);
        canvas.restoreToCount(iSave);
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicHeight() {
        return this.A02.getIntrinsicHeight();
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicWidth() {
        return this.A02.getIntrinsicWidth();
    }

    @Override // android.graphics.drawable.Drawable
    public int getOpacity() {
        int opacity = this.A02.getOpacity();
        if (opacity != this.A01.getOpacity()) {
            return 0;
        }
        return opacity;
    }

    @Override // android.graphics.drawable.Drawable
    public void setAlpha(int i) {
        this.A01.setAlpha(i);
        this.A02.setAlpha(i);
    }

    @Override // android.graphics.drawable.Drawable
    public void setBounds(Rect rect) {
        C24750yX.A0G(rect, 0);
        super.setBounds(rect);
        this.A02.setBounds(rect);
        this.A01.setBounds(rect);
    }

    @Override // android.graphics.drawable.Drawable
    public void setColorFilter(ColorFilter colorFilter) {
        this.A01.setColorFilter(colorFilter);
        this.A02.setColorFilter(colorFilter);
    }

    @Override // android.graphics.drawable.Drawable
    public void setBounds(int i, int i2, int i3, int i4) {
        super.setBounds(i, i2, i3, i4);
        this.A02.setBounds(i, i2, i3, i4);
        this.A01.setBounds(i, i2, i3, i4);
    }
}
