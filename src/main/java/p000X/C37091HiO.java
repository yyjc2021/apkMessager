package p000X;

import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.ShapeDrawable;

/* renamed from: X.HiO, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public class C37091HiO extends Drawable {
    public final ShapeDrawable A00;
    public final C37054Hhn A01;

    public C37091HiO(C37054Hhn c37054Hhn) {
        this.A01 = c37054Hhn;
        ShapeDrawable shapeDrawableA0G = AbstractC22358AkJ.A0G();
        this.A00 = shapeDrawableA0G;
        int i = c37054Hhn.A01;
        shapeDrawableA0G.setIntrinsicWidth(i);
        shapeDrawableA0G.setIntrinsicHeight(i);
        shapeDrawableA0G.getPaint().setColor(c37054Hhn.A00);
    }

    @Override // android.graphics.drawable.Drawable
    public void draw(Canvas canvas) {
        C24750yX.A0G(canvas, 0);
        this.A00.draw(canvas);
    }

    @Override // android.graphics.drawable.Drawable
    public int getAlpha() {
        return this.A00.getAlpha();
    }

    @Override // android.graphics.drawable.Drawable
    public Drawable.ConstantState getConstantState() {
        return this.A01;
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicHeight() {
        return this.A01.A02;
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicWidth() {
        return this.A01.A03;
    }

    @Override // android.graphics.drawable.Drawable
    public int getOpacity() {
        return this.A00.getOpacity();
    }

    @Override // android.graphics.drawable.Drawable
    public void setAlpha(int i) {
        this.A00.setAlpha(i);
    }

    @Override // android.graphics.drawable.Drawable
    public void setBounds(int i, int i2, int i3, int i4) {
        super.setBounds(i, i2, i3, i4);
        Rect rectA0J = AbstractC36436HSr.A0J(this);
        int i5 = (rectA0J.left + rectA0J.right) / 2;
        int i6 = this.A01.A01;
        int i7 = i6 / 2;
        int i8 = i5 + i7;
        int i9 = (((rectA0J.top + rectA0J.bottom) / 2) - i6) - i7;
        this.A00.setBounds(i8, i9, i6 + i8, i6 + i9);
    }

    @Override // android.graphics.drawable.Drawable
    public void setColorFilter(ColorFilter colorFilter) {
        this.A00.setColorFilter(colorFilter);
    }
}
