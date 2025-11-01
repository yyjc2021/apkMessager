package p000X;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.text.TextPaint;
import android.util.TypedValue;
import kotlin.Deprecated;

/* renamed from: X.Hi9 */
/* loaded from: classes8.dex */
public final class C37076Hi9 extends Drawable {
    public final float A00;
    public final Context A01;
    public final Paint A02;
    public final Rect A03;
    public final TextPaint A04;
    public final String A05;

    public C37076Hi9(Context context, String str, int i, int i2) {
        C18O.A1M(context, 1, str);
        this.A01 = context;
        this.A05 = str;
        Paint paintA0U = AbstractC36435HSq.A0U();
        AbstractC36437HSs.A1D(paintA0U);
        paintA0U.setColor(i2);
        this.A02 = paintA0U;
        TextPaint textPaint = new TextPaint();
        textPaint.setAntiAlias(true);
        textPaint.setTypeface(Typeface.create("sans-serif", 0));
        textPaint.setColor(i);
        textPaint.setTextSize(TypedValue.applyDimension(2, 12.0f, C18O.A08(context)));
        this.A04 = textPaint;
        Rect rectA0Y = AbstractC36435HSq.A0Y();
        this.A03 = rectA0Y;
        textPaint.getTextBounds(str, 0, str.length(), rectA0Y);
        this.A00 = textPaint.measureText(str);
    }

    @Override // android.graphics.drawable.Drawable
    public void draw(Canvas canvas) {
        C24750yX.A0G(canvas, 0);
        canvas.drawCircle(AbstractC22355AkG.A01(this) / 2.0f, AbstractC36437HSs.A0C(this) / 2.0f, AbstractC22355AkG.A01(this) / 2.0f, this.A02);
        canvas.drawText(this.A05, (AbstractC22355AkG.A01(this) / 2.0f) - (this.A00 / 2.0f), (AbstractC36437HSs.A0C(this) / 2.0f) + (this.A03.height() / 2.0f), this.A04);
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
