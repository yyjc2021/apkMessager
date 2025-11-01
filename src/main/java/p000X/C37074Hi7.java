package p000X;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import com.facebook.orca.R$drawable.C01892;

/* renamed from: X.Hi7, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C37074Hi7 extends Drawable {
    public int A00;
    public Context A01;
    public Paint A02;
    public boolean A03;

    @Override // android.graphics.drawable.Drawable
    public void draw(Canvas canvas) {
        C24750yX.A0G(canvas, 0);
        this.A00 = Math.min(this.A00, 99);
        Bitmap bitmapDecodeResource = BitmapFactory.decodeResource(this.A01.getResources(), C01892.fb_ic_square_outline_24);
        C24750yX.A0F(bitmapDecodeResource);
        Paint paint = this.A02;
        int color = paint.getColor();
        PorterDuff.Mode mode = PorterDuff.Mode.SRC_IN;
        AbstractC36437HSs.A1F(paint, mode, color);
        canvas.drawBitmap(bitmapDecodeResource, (AbstractC22355AkG.A01(this) - bitmapDecodeResource.getWidth()) / 2.0f, (AbstractC36437HSs.A0C(this) - bitmapDecodeResource.getHeight()) / 2.0f, paint);
        float height = bitmapDecodeResource.getHeight();
        float width = bitmapDecodeResource.getWidth();
        this.A02.setTypeface(Typeface.DEFAULT_BOLD);
        Paint paint2 = this.A02;
        AbstractC36435HSq.A1R(paint2);
        paint2.setTextAlign(Paint.Align.CENTER);
        canvas.drawText(String.valueOf(this.A00), AbstractC22355AkG.A01(this) / 2.0f, (AbstractC36437HSs.A0C(this) / 2.0f) - ((paint2.descent() + paint2.ascent()) / 2.0f), paint2);
        if (this.A03) {
            Paint paint3 = this.A02;
            paint3.setColor(AbstractC22353AkE.A03(this.A01, EnumC41571rt.A01));
            AbstractC36437HSs.A1F(paint3, mode, paint3.getColor());
            canvas.drawCircle(width + 9.0f, (AbstractC36437HSs.A0C(this) - height) - 9.0f, 9.0f, paint3);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public int getAlpha() {
        return this.A02.getAlpha();
    }

    @Override // android.graphics.drawable.Drawable
    public ColorFilter getColorFilter() {
        return this.A02.getColorFilter();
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
        this.A02.setAlpha(i);
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public void setColorFilter(ColorFilter colorFilter) {
        this.A02.setColorFilter(colorFilter);
    }
}
