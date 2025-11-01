package p000X;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.text.TextPaint;
import kotlin.Deprecated;

/* renamed from: X.HiK */
/* loaded from: classes8.dex */
public final class C37087HiK extends Drawable {
    public final Context A00;
    public final Bitmap A01;
    public final Paint A02;
    public final Paint A03;
    public final Rect A04;
    public final Typeface A05;
    public final TextPaint A06;
    public final C2I2 A07;
    public final String A08;

    public C37087HiK(Context context, Bitmap bitmap, String str, int i, int i2, int i3) {
        StringBuilder sbA0n;
        C18O.A1N(context, 1, str);
        this.A00 = context;
        this.A01 = bitmap;
        Paint paintA0U = AbstractC36435HSq.A0U();
        AbstractC36437HSs.A1D(paintA0U);
        paintA0U.setColor(i2);
        this.A02 = paintA0U;
        C2I2 c2i2DGH = AbstractC40516JHj.A00(this.A00).DGH(EnumC40028Iys.A0Z);
        this.A07 = c2i2DGH;
        Typeface typefaceCreate = Typeface.create(((InterfaceC879647w) c2i2DGH.A04).getValue(), 0);
        this.A05 = typefaceCreate;
        TextPaint textPaint = new TextPaint();
        textPaint.setAntiAlias(true);
        textPaint.setTypeface(Typeface.create(typefaceCreate, JC1.A00(c2i2DGH.A03), false));
        textPaint.setColor(i);
        textPaint.setTextSize(c2i2DGH.A00 * C18O.A08(context).scaledDensity);
        textPaint.setLetterSpacing(c2i2DGH.A01);
        this.A06 = textPaint;
        Paint paintA0U2 = AbstractC36435HSq.A0U();
        AbstractC36437HSs.A1F(paintA0U2, PorterDuff.Mode.SRC_IN, i3);
        this.A03 = paintA0U2;
        Rect rectA0Y = AbstractC36435HSq.A0Y();
        this.A04 = rectA0Y;
        if (str.length() > 16) {
            String strA05 = "...";
            if (AbstractC165617oR.A0A(context).getLayoutDirection() == 0) {
                sbA0n = AnonymousClass001.A0k();
                sbA0n.append(C24750yX.A05(str, 0, 16));
            } else {
                sbA0n = AnonymousClass001.A0n("...");
                strA05 = C24750yX.A05(str, 0, 16);
            }
            str = AnonymousClass001.A0e(strA05, sbA0n);
        }
        this.A08 = str;
        textPaint.getTextBounds(str, 0, str.length(), rectA0Y);
        textPaint.measureText(str);
    }

    public final float A00() {
        float f = this.A07.A00;
        Context context = this.A00;
        float f2 = f * C18O.A08(context).scaledDensity;
        C24750yX.A0G(context, 1);
        return f2 + (1.0f * AbstractC36438HSt.A05(context)) + (4.0f * AbstractC36438HSt.A05(context));
    }

    public final float A01() {
        Bitmap bitmap = this.A01;
        int width = bitmap != null ? bitmap.getWidth() : 0;
        float fA03 = AbstractC36435HSq.A03(this.A04);
        Context context = this.A00;
        C24750yX.A0G(context, 1);
        float fA05 = 2.0f * 6.0f * AbstractC36438HSt.A05(context);
        if (width > 0) {
            fA03 = fA03 + fA05 + width;
            fA05 = 2.0f * AbstractC36438HSt.A05(context);
        }
        return fA03 + fA05;
    }

    @Override // android.graphics.drawable.Drawable
    public void draw(Canvas canvas) {
        String str;
        float fA05;
        C24750yX.A0G(canvas, 0);
        float fA01 = A01();
        float fA00 = A00();
        Context context = this.A00;
        C24750yX.A0G(context, 1);
        canvas.drawRoundRect(0.0f, 0.0f, fA01, fA00, 10.0f * AbstractC36438HSt.A05(context), 10.0f * AbstractC36438HSt.A05(context), this.A02);
        Bitmap bitmap = this.A01;
        if (bitmap != null) {
            C24750yX.A0G(context, 1);
            canvas.drawBitmap(bitmap, 6.0f * AbstractC36438HSt.A05(context), (A00() - (10.0f * AbstractC36438HSt.A05(context))) / 2.0f, this.A03);
            str = this.A08;
            fA05 = (6.0f * AbstractC36438HSt.A05(context)) + bitmap.getWidth() + (2.0f * AbstractC36438HSt.A05(context));
        } else {
            str = this.A08;
            C24750yX.A0G(context, 1);
            fA05 = 6.0f * AbstractC36438HSt.A05(context);
        }
        canvas.drawText(str, fA05, A00() - (4.0f * AbstractC36438HSt.A05(context)), this.A06);
    }

    @Override // android.graphics.drawable.Drawable
    @Deprecated(message = "Deprecated in Java")
    public int getOpacity() {
        return -1;
    }

    @Override // android.graphics.drawable.Drawable
    public void setAlpha(int i) {
    }

    @Override // android.graphics.drawable.Drawable
    public void setColorFilter(ColorFilter colorFilter) {
    }
}
