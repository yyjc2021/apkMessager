package p000X;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;

/* renamed from: X.HiN, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C37090HiN extends Drawable {
    public int A00;
    public Context A01;
    public C0K4 A02;
    public C0K4 A03;
    public C0K4 A04;
    public boolean A05;

    public static Paint A00(C37090HiN c37090HiN) {
        return (Paint) c37090HiN.A04.getValue();
    }

    @Override // android.graphics.drawable.Drawable
    public void draw(Canvas canvas) {
        C24750yX.A0G(canvas, 0);
        this.A00 = Math.min(this.A00, 99);
        Bitmap bitmap = (Bitmap) this.A02.getValue();
        C24750yX.A0C(bitmap);
        A00(this).setColorFilter((ColorFilter) this.A03.getValue());
        canvas.drawBitmap(bitmap, (AbstractC22355AkG.A01(this) - bitmap.getWidth()) / 2.0f, (AbstractC36437HSs.A0C(this) - bitmap.getHeight()) / 2.0f, A00(this));
        float height = ((Bitmap) this.A02.getValue()).getHeight();
        float width = ((Bitmap) this.A02.getValue()).getWidth();
        A00(this).setTypeface(Typeface.DEFAULT_BOLD);
        AbstractC36435HSq.A1R(A00(this));
        A00(this).setTextAlign(Paint.Align.CENTER);
        canvas.drawText(String.valueOf(this.A00), AbstractC22355AkG.A01(this) / 2.0f, (AbstractC36437HSs.A0C(this) / 2.0f) - ((A00(this).descent() + A00(this).ascent()) / 2.0f), A00(this));
        if (this.A05) {
            A00(this).setColor(AbstractC22353AkE.A03(this.A01, EnumC41571rt.A01));
            AbstractC36437HSs.A1F(A00(this), PorterDuff.Mode.SRC_IN, A00(this).getColor());
            canvas.drawCircle(width + 9.0f, (AbstractC36437HSs.A0C(this) - height) - 9.0f, 9.0f, A00(this));
        }
    }

    @Override // android.graphics.drawable.Drawable
    public int getAlpha() {
        return A00(this).getAlpha();
    }

    @Override // android.graphics.drawable.Drawable
    public ColorFilter getColorFilter() {
        return A00(this).getColorFilter();
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicHeight() {
        return 100;
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicWidth() {
        return 100;
    }

    @Override // android.graphics.drawable.Drawable
    public int getOpacity() {
        return -3;
    }

    @Override // android.graphics.drawable.Drawable
    public void setAlpha(int i) {
        A00(this).setAlpha(i);
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public void setColorFilter(ColorFilter colorFilter) {
        A00(this).setColorFilter(colorFilter);
    }
}
